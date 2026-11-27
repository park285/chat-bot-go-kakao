package audit

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

const utcInstant = "2006-01-02T15:04:05.000000000Z"

func NewStateAuditLog(db *statedb.DB, maxEntries int, retention time.Duration) *StateAuditLog {
	return &StateAuditLog{db: db, maxEntries: maxEntries, retention: retention, now: time.Now}
}

func (l *StateAuditLog) Append(ctx context.Context, entry *AuditEntry) error {
	if l == nil || l.db == nil {
		return ErrAuditLogUnavailable
	}

	if entry == nil {
		return errors.New("missing admin audit entry")
	}

	entry.Action = strings.TrimSpace(entry.Action)
	entry.AdminUserID = strings.TrimSpace(entry.AdminUserID)
	entry.RoomID = strings.TrimSpace(entry.RoomID)
	entry.ThreadID = strings.TrimSpace(entry.ThreadID)
	entry.UserID = strings.TrimSpace(entry.UserID)

	now := l.now().UTC()

	if entry.CreatedAt == "" {
		entry.CreatedAt = now.Format(time.RFC3339)
	}

	created, ok := parseAuditCreatedAt(entry.CreatedAt)
	if !ok {
		return errors.New("invalid admin audit creation time")
	}

	payload, err := jsonv2.Marshal(entry)
	if err != nil {
		return errors.New("encode admin audit entry")
	}

	appendErr := statedb.Run(ctx, l.db, ErrAuditLogUnavailable, func(tx *statedb.Tx) error {
		if _, err := tx.ExecContext(ctx, insertAdminAuditSQL, created.Format(utcInstant), payload, tx.NowMS()); err != nil {
			return fmt.Errorf("insert audit entry: %w", err)
		}

		if l.maxEntries > 0 {
			if _, err := tx.ExecContext(ctx, trimAdminAuditSQL, l.maxEntries); err != nil {
				return fmt.Errorf("trim audit entries: %w", err)
			}
		}

		_, err := l.PruneExpired(ctx, tx, 2*AuditListChunkSize)

		return err
	})
	if appendErr != nil {
		return fmt.Errorf("append audit entry: %w", appendErr)
	}

	return nil
}

func (l *StateAuditLog) cutoff(now, since time.Time) string {
	if l.retention > 0 && (since.IsZero() || now.Add(-l.retention).After(since)) {
		since = now.Add(-l.retention)
	}

	if since.IsZero() {
		return ""
	}

	return since.UTC().Format(utcInstant)
}

func (l *StateAuditLog) List(ctx context.Context, options AuditListOptions) (AuditListPage, error) {
	if l == nil || l.db == nil {
		return AuditListPage{}, ErrAuditLogUnavailable
	}

	normalized, err := normalizeAuditListOptions(options)
	if err != nil {
		return AuditListPage{}, fmt.Errorf("normalize audit list: %w", err)
	}

	rows, err := l.db.Reader().QueryContext(ctx, listAdminAuditSQL, l.cutoff(l.now(), options.Since), normalized.limit, normalized.offset, time.Now().UnixMilli())
	if err != nil {
		return AuditListPage{}, errors.Join(ErrAuditLogUnavailable, ctx.Err())
	}
	defer rows.Close()

	var page AuditListPage

	for rows.Next() {
		var payload []byte

		if err := rows.Scan(&page.TotalCount, &payload); err != nil {
			return AuditListPage{}, errors.Join(ErrAuditLogUnavailable, ctx.Err())
		}

		if payload != nil {
			var entry AuditEntry

			if err := jsonv2.Unmarshal(payload, &entry); err != nil {
				return AuditListPage{}, errors.New("invalid stored admin audit entry")
			}

			page.Items = append(page.Items, entry)
		}
	}

	if err := rows.Err(); err != nil {
		return AuditListPage{}, errors.Join(ErrAuditLogUnavailable, ctx.Err())
	}

	if len(page.Items) < page.TotalCount-normalized.offset {
		page.HasMore = true
		page.NextCursor = EncodeAuditCursor(normalized.offset + len(page.Items))
	}

	return page, nil
}

func (l *StateAuditLog) PruneExpired(ctx context.Context, tx *statedb.Tx, limit int) (int64, error) {
	if l == nil || tx == nil || limit < 1 {
		return 0, ErrAuditLogUnavailable
	}

	result, err := tx.ExecContext(ctx, pruneAdminAuditSQL, l.cutoff(l.now(), time.Time{}), limit, tx.NowMS())
	if err != nil {
		return 0, errors.Join(ErrAuditLogUnavailable, ctx.Err())
	}

	affected, err := result.RowsAffected()
	if err != nil {
		return 0, errors.Join(ErrAuditLogUnavailable, err)
	}

	return affected, nil
}
