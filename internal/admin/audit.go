package admin

import (
	"context"
	"fmt"
	"strings"
	"sync"
	"time"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/valkey-io/valkey-go"
)

const defaultAuditLogKey = "chatbot:admin:audit"

const auditListMaxLimit = 200

type AuditEntry struct {
	Action             string `json:"action"`
	AdminUserID        string `json:"adminUserId"`
	RoomID             string `json:"roomId,omitempty"`
	ThreadID           string `json:"threadId,omitempty"`
	UserID             string `json:"userId,omitempty"`
	MemoryID           string `json:"memoryId,omitempty"`
	CustomPromptLength int    `json:"customPromptLength,omitempty"`
	FromScope          string `json:"fromScope,omitempty"`
	ToScope            string `json:"toScope,omitempty"`
	CreatedAt          string `json:"createdAt"`
}

type AuditLogger interface {
	Append(ctx context.Context, entry AuditEntry) error
	List(ctx context.Context, options AuditListOptions) (AuditListPage, error)
}

type AuditListOptions struct {
	Limit  int
	Offset int
	Since  time.Time
}

type AuditListPage struct {
	Items   []AuditEntry `json:"items"`
	HasMore bool         `json:"hasMore"`
}

type ValkeyAuditLog struct {
	client     valkey.Client
	key        string
	maxEntries int
	retention  time.Duration
	now        func() time.Time
	mu         sync.Mutex
}

func NewValkeyAuditLog(client valkey.Client, maxEntries int, retention time.Duration) *ValkeyAuditLog {
	if maxEntries <= 0 {
		maxEntries = 500
	}
	return &ValkeyAuditLog{
		client:     client,
		key:        defaultAuditLogKey,
		maxEntries: maxEntries,
		retention:  retention,
		now:        func() time.Time { return time.Now().UTC() },
	}
}

func (l *ValkeyAuditLog) Append(ctx context.Context, entry AuditEntry) error {
	if l == nil || l.client == nil {
		return nil
	}
	l.mu.Lock()
	defer l.mu.Unlock()
	entry.Action = strings.TrimSpace(entry.Action)
	entry.AdminUserID = strings.TrimSpace(entry.AdminUserID)
	entry.RoomID = strings.TrimSpace(entry.RoomID)
	entry.ThreadID = strings.TrimSpace(entry.ThreadID)
	entry.UserID = strings.TrimSpace(entry.UserID)
	entry.MemoryID = strings.TrimSpace(entry.MemoryID)
	entry.FromScope = strings.TrimSpace(entry.FromScope)
	entry.ToScope = strings.TrimSpace(entry.ToScope)
	if entry.CreatedAt == "" {
		entry.CreatedAt = time.Now().UTC().Format(time.RFC3339)
	}

	raw, err := jsonx.Marshal(entry)
	if err != nil {
		return fmt.Errorf("encode admin audit entry: %w", err)
	}

	results := l.client.DoMulti(ctx,
		l.client.B().Lpush().Key(l.key).Element(string(raw)).Build(),
		l.client.B().Ltrim().Key(l.key).Start(0).Stop(int64(l.maxEntries-1)).Build(),
	)
	for _, result := range results {
		if err := result.Error(); err != nil {
			return fmt.Errorf("append admin audit entry: %w", err)
		}
	}
	return l.pruneExpiredLocked(ctx)
}

func (l *ValkeyAuditLog) List(ctx context.Context, options AuditListOptions) (AuditListPage, error) {
	if l == nil || l.client == nil {
		return AuditListPage{}, nil
	}
	l.mu.Lock()
	defer l.mu.Unlock()
	limit := options.Limit
	if limit <= 0 {
		limit = 50
	}
	if limit > auditListMaxLimit {
		limit = auditListMaxLimit
	}
	offset := options.Offset
	if offset < 0 {
		offset = 0
	}
	if err := l.pruneExpiredLocked(ctx); err != nil {
		return AuditListPage{}, err
	}

	resp := l.client.Do(ctx, l.client.B().Lrange().Key(l.key).Start(0).Stop(-1).Build())
	if err := resp.Error(); err != nil && !valkey.IsValkeyNil(err) {
		return AuditListPage{}, fmt.Errorf("load admin audit entries: %w", err)
	}
	values, err := resp.AsStrSlice()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return AuditListPage{}, nil
		}
		return AuditListPage{}, fmt.Errorf("decode admin audit entries: %w", err)
	}

	since := options.Since.UTC()
	entries := make([]AuditEntry, 0, len(values))
	for _, value := range values {
		var entry AuditEntry
		if err := jsonx.Unmarshal([]byte(value), &entry); err != nil {
			continue
		}
		createdAt, ok := parseAuditCreatedAt(entry.CreatedAt)
		if !ok {
			continue
		}
		if !since.IsZero() && createdAt.Before(since) {
			continue
		}
		entries = append(entries, entry)
	}
	if offset > len(entries) {
		offset = len(entries)
	}
	end := min(len(entries), offset+limit)
	page := AuditListPage{
		Items:   append([]AuditEntry(nil), entries[offset:end]...),
		HasMore: end < len(entries),
	}
	return page, nil
}

func (l *ValkeyAuditLog) pruneExpiredLocked(ctx context.Context) error {
	if l == nil || l.client == nil || l.retention <= 0 {
		return nil
	}
	resp := l.client.Do(ctx, l.client.B().Lrange().Key(l.key).Start(0).Stop(-1).Build())
	if err := resp.Error(); err != nil && !valkey.IsValkeyNil(err) {
		return fmt.Errorf("load admin audit entries for pruning: %w", err)
	}
	values, err := resp.AsStrSlice()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return nil
		}
		return fmt.Errorf("decode admin audit entries for pruning: %w", err)
	}
	if len(values) == 0 {
		return nil
	}

	cutoff := l.now().Add(-l.retention)
	kept := make([]string, 0, min(len(values), l.maxEntries))
	for _, value := range values {
		if len(kept) >= l.maxEntries {
			break
		}
		var entry AuditEntry
		if err := jsonx.Unmarshal([]byte(value), &entry); err != nil {
			continue
		}
		createdAt, ok := parseAuditCreatedAt(entry.CreatedAt)
		if !ok {
			continue
		}
		if createdAt.Before(cutoff) {
			continue
		}
		kept = append(kept, value)
	}
	if len(kept) == len(values) {
		return nil
	}

	cmds := []valkey.Completed{
		l.client.B().Del().Key(l.key).Build(),
	}
	if len(kept) > 0 {
		cmds = append(cmds, l.client.B().Rpush().Key(l.key).Element(kept...).Build())
	}
	for _, result := range l.client.DoMulti(ctx, cmds...) {
		if err := result.Error(); err != nil {
			return fmt.Errorf("rewrite pruned admin audit entries: %w", err)
		}
	}
	return nil
}

func parseAuditCreatedAt(raw string) (time.Time, bool) {
	createdAt, err := time.Parse(time.RFC3339Nano, strings.TrimSpace(raw))
	if err != nil {
		return time.Time{}, false
	}
	return createdAt.UTC(), true
}
