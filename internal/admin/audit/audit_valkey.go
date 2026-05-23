package audit

import (
	"context"
	"fmt"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

func NewValkeyAuditLog(client valkey.Client, maxEntries int, retention time.Duration) *ValkeyAuditLog {
	if maxEntries <= 0 {
		maxEntries = 500
	}

	return &ValkeyAuditLog{
		client:     client,
		key:        DefaultAuditLogKey,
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

	if pruneErr := l.pruneExpiredLocked(ctx); pruneErr != nil {
		return AuditListPage{}, fmt.Errorf("prune expired admin audit entries before list: %w", pruneErr)
	}

	page, err := l.listEntriesLocked(ctx, normalized, options.Since.UTC())
	if err != nil {
		return AuditListPage{}, fmt.Errorf("list admin audit entries: %w", err)
	}

	return page, nil
}

func (l *ValkeyAuditLog) clientOrError() (valkey.Client, error) {
	if l == nil {
		return nil, ErrAuditLogUnavailable
	}

	if l.client == nil {
		return nil, ErrAuditLogUnavailable
	}

	return l.client, nil
}
