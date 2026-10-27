package audit

import (
	"context"
	jsonv2 "encoding/json/v2"
	"fmt"
	"log/slog"
	"strings"
	"time"

	"github.com/valkey-io/valkey-go"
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

	if entry.CreatedAt == "" {
		entry.CreatedAt = time.Now().UTC().Format(time.RFC3339)
	}

	raw, err := jsonv2.Marshal(entry)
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

	// 기록은 LPUSH·LTRIM으로 이미 커밋됐다. 만료 정리 실패를 기록 실패로 돌려주면 성공한 reset이 500이 되므로
	// 경고만 남기고, 남은 만료 항목은 목록 필터가 숨기며 다음 Append가 다시 정리한다.
	if err := l.pruneExpiredLocked(ctx); err != nil {
		slog.WarnContext(ctx, "admin_audit_prune_failed", slog.Any("error", err))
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
