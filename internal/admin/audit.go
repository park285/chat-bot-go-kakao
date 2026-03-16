package admin

import (
	"context"
	"encoding/base64"
	"errors"
	"fmt"
	"strings"
	"sync"
	"time"

	"github.com/valkey-io/valkey-go"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

const defaultAuditLogKey = "chatbot:admin:audit"

const auditListMaxLimit = 200

var (
	errAuditLogUnavailable = errors.New("admin audit log unavailable")
	errInvalidAuditCursor  = errors.New("invalid admin audit cursor")
)

const auditCursorPrefix = "offset:"

type AuditEntry struct {
	Action      string `json:"action"`
	AdminUserID string `json:"adminUserId"`
	RoomID      string `json:"roomId,omitempty"`
	ThreadID    string `json:"threadId,omitempty"`
	UserID      string `json:"userId,omitempty"`
	MemoryID    string `json:"memoryId,omitempty"`
	FromScope   string `json:"fromScope,omitempty"`
	ToScope     string `json:"toScope,omitempty"`
	CreatedAt   string `json:"createdAt"`
}

type AuditLogger interface {
	Append(ctx context.Context, entry *AuditEntry) error
	List(ctx context.Context, options AuditListOptions) (AuditListPage, error)
}

type AuditListOptions struct {
	Limit  int
	Offset int
	Since  time.Time
	Cursor string
}

type AuditListPage struct {
	Items      []AuditEntry `json:"items"`
	HasMore    bool         `json:"hasMore"`
	TotalCount int          `json:"totalCount"`
	NextCursor string       `json:"nextCursor,omitempty"`
}

type normalizedAuditListOptions struct {
	limit  int
	offset int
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

func (l *ValkeyAuditLog) Append(ctx context.Context, entry *AuditEntry) error {
	client, err := l.clientOrError()
	if err != nil {
		return fmt.Errorf("get admin audit client: %w", err)
	}

	if client == nil {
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

	results := client.DoMulti(ctx,
		client.B().Lpush().Key(l.key).Element(string(raw)).Build(),
		client.B().Ltrim().Key(l.key).Start(0).Stop(int64(l.maxEntries-1)).Build(),
	)
	for _, result := range results {
		if err := result.Error(); err != nil {
			return fmt.Errorf("append admin audit entry: %w", err)
		}
	}

	if err := l.pruneExpiredLocked(ctx); err != nil {
		return fmt.Errorf("prune expired admin audit entries: %w", err)
	}

	return nil
}

func (l *ValkeyAuditLog) List(ctx context.Context, options AuditListOptions) (AuditListPage, error) {
	client, err := l.clientOrError()
	if err != nil {
		return AuditListPage{}, fmt.Errorf("get admin audit client: %w", err)
	}

	if client == nil {
		return AuditListPage{}, nil
	}

	l.mu.Lock()
	defer l.mu.Unlock()

	normalized, err := normalizeAuditListOptions(options)
	if err != nil {
		return AuditListPage{}, fmt.Errorf("normalize audit list options: %w", err)
	}

	entries, err := l.listEntriesLocked(ctx, options.Since.UTC())
	if err != nil {
		return AuditListPage{}, fmt.Errorf("list admin audit entries: %w", err)
	}

	offset := min(normalized.offset, len(entries))

	end := min(len(entries), offset+normalized.limit)

	page := AuditListPage{
		Items:      append([]AuditEntry(nil), entries[offset:end]...),
		HasMore:    end < len(entries),
		TotalCount: len(entries),
	}
	if page.HasMore {
		page.NextCursor = encodeAuditCursor(end)
	}

	return page, nil
}

func (l *ValkeyAuditLog) pruneExpiredLocked(ctx context.Context) error {
	if l == nil {
		return nil
	}

	if l.client == nil {
		return errAuditLogUnavailable
	}

	if l.retention <= 0 {
		return nil
	}

	values, err := l.loadValuesLocked(ctx, "load admin audit entries for pruning")
	if err != nil {
		return fmt.Errorf("load admin audit entries for pruning: %w", err)
	}

	_, kept, rewrite := l.filterValues(values, time.Time{})
	if !rewrite {
		return nil
	}

	if err := l.rewriteValuesLocked(ctx, kept, "rewrite pruned admin audit entries"); err != nil {
		return fmt.Errorf("rewrite pruned admin audit entries: %w", err)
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

func normalizeAuditListOptions(options AuditListOptions) (normalizedAuditListOptions, error) {
	limit := options.Limit
	if limit <= 0 {
		limit = 50
	}

	if limit > auditListMaxLimit {
		limit = auditListMaxLimit
	}

	offset := options.Offset
	if strings.TrimSpace(options.Cursor) != "" {
		parsed, err := decodeAuditCursor(options.Cursor)
		if err != nil {
			return normalizedAuditListOptions{}, fmt.Errorf("decode audit cursor: %w", err)
		}

		offset = parsed
	}

	if offset < 0 {
		offset = 0
	}

	return normalizedAuditListOptions{limit: limit, offset: offset}, nil
}

func (l *ValkeyAuditLog) listEntriesLocked(ctx context.Context, since time.Time) ([]AuditEntry, error) {
	values, err := l.loadValuesLocked(ctx, "load admin audit entries")
	if err != nil {
		return nil, fmt.Errorf("load admin audit entries: %w", err)
	}

	entries, kept, rewrite := l.filterValues(values, since)
	if !rewrite {
		return entries, nil
	}

	if err := l.rewriteValuesLocked(ctx, kept, "rewrite pruned admin audit entries"); err != nil {
		return nil, fmt.Errorf("rewrite pruned admin audit entries: %w", err)
	}

	return entries, nil
}

func (l *ValkeyAuditLog) loadValuesLocked(ctx context.Context, operation string) ([]string, error) {
	resp := l.client.Do(ctx, l.client.B().Lrange().Key(l.key).Start(0).Stop(-1).Build())
	if err := resp.Error(); err != nil && !valkey.IsValkeyNil(err) {
		return nil, fmt.Errorf("%s: %w", operation, err)
	}

	values, err := resp.AsStrSlice()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return []string{}, nil
		}

		return nil, fmt.Errorf("decode %s: %w", operation, err)
	}

	return values, nil
}

func (l *ValkeyAuditLog) filterValues(values []string, since time.Time) ([]AuditEntry, []string, bool) {
	pruneExpired, cutoff := l.auditFilterCutoff()

	entries := make([]AuditEntry, 0, len(values))
	kept := make([]string, 0, min(len(values), l.maxEntries))
	rewrite := false

	for _, value := range values {
		entry, createdAt, ok := decodeAuditValue(value)
		if !ok {
			rewrite = rewrite || pruneExpired
			continue
		}

		if !l.keepAuditValue(&kept, value, createdAt, pruneExpired, cutoff) {
			rewrite = rewrite || pruneExpired
			continue
		}

		if !since.IsZero() && createdAt.Before(since) {
			continue
		}

		entries = append(entries, entry)
	}

	return entries, kept, rewrite
}

func (l *ValkeyAuditLog) auditFilterCutoff() (bool, time.Time) {
	if l.retention <= 0 {
		return false, time.Time{}
	}

	return true, l.now().Add(-l.retention)
}

func (l *ValkeyAuditLog) keepAuditValue(kept *[]string, value string, createdAt time.Time, pruneExpired bool, cutoff time.Time) bool {
	if !pruneExpired {
		return true
	}

	if createdAt.Before(cutoff) {
		return false
	}

	if len(*kept) >= l.maxEntries {
		return false
	}

	*kept = append(*kept, value)

	return true
}

func decodeAuditValue(value string) (AuditEntry, time.Time, bool) {
	var entry AuditEntry
	if err := jsonx.Unmarshal([]byte(value), &entry); err != nil {
		return AuditEntry{}, time.Time{}, false
	}

	createdAt, ok := parseAuditCreatedAt(entry.CreatedAt)
	if !ok {
		return AuditEntry{}, time.Time{}, false
	}

	return entry, createdAt, true
}

func (l *ValkeyAuditLog) rewriteValuesLocked(ctx context.Context, values []string, operation string) error {
	cmds := []valkey.Completed{
		l.client.B().Del().Key(l.key).Build(),
	}

	if len(values) > 0 {
		cmds = append(cmds, l.client.B().Rpush().Key(l.key).Element(values...).Build())
	}

	for _, result := range l.client.DoMulti(ctx, cmds...) {
		if err := result.Error(); err != nil {
			return fmt.Errorf("%s: %w", operation, err)
		}
	}

	return nil
}

func (l *ValkeyAuditLog) clientOrError() (valkey.Client, error) {
	if l == nil {
		return nil, errAuditLogUnavailable
	}

	if l.client == nil {
		return nil, errAuditLogUnavailable
	}

	return l.client, nil
}

func encodeAuditCursor(offset int) string {
	if offset < 0 {
		offset = 0
	}

	raw := fmt.Sprintf("%s%d", auditCursorPrefix, offset)

	return base64.RawURLEncoding.EncodeToString([]byte(raw))
}

func decodeAuditCursor(raw string) (int, error) {
	raw = strings.TrimSpace(raw)
	if raw == "" {
		return 0, nil
	}

	decoded, err := base64.RawURLEncoding.DecodeString(raw)
	if err != nil {
		return 0, errInvalidAuditCursor
	}

	text := string(decoded)
	if !strings.HasPrefix(text, auditCursorPrefix) {
		return 0, errInvalidAuditCursor
	}

	offsetText := strings.TrimPrefix(text, auditCursorPrefix)
	if offsetText == "" {
		return 0, errInvalidAuditCursor
	}

	var offset int
	if _, err := fmt.Sscanf(offsetText, "%d", &offset); err != nil || offset < 0 {
		return 0, errInvalidAuditCursor
	}

	return offset, nil
}
