package bot

import (
	"context"
	"database/sql"
	"fmt"
	"strings"
)

const chatSummaryCursorDDL = `
CREATE TABLE IF NOT EXISTS chat_summary_cursors (
    room_id         TEXT        NOT NULL,
    thread_id       TEXT        NOT NULL DEFAULT '',
    last_message_id BIGINT      NOT NULL,
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    PRIMARY KEY (room_id, thread_id)
)`

type PostgresChatSummaryCursorStore struct {
	db *sql.DB
}

func NewPostgresChatSummaryCursorStore(db *sql.DB) *PostgresChatSummaryCursorStore {
	if db == nil {
		return nil
	}

	return &PostgresChatSummaryCursorStore{db: db}
}

// MigrateChatSummaryCursorSchema는 !요약 afterId 커서 테이블 DDL을 실행한다.
func MigrateChatSummaryCursorSchema(ctx context.Context, db *sql.DB) error {
	if db == nil {
		return nil
	}

	if _, err := db.ExecContext(ctx, chatSummaryCursorDDL); err != nil {
		return fmt.Errorf("migrate chat_summary_cursors: %w", err)
	}

	return nil
}

//nolint:gocritic // 커서 조회는 map lookup처럼 값, 존재 여부, 오류를 함께 반환한다.
func (s *PostgresChatSummaryCursorStore) Load(ctx context.Context, scope chatSummaryScope) (int64, bool, error) {
	if s == nil || s.db == nil {
		return 0, false, nil
	}

	roomID := strings.TrimSpace(scope.RoomID)
	if roomID == "" {
		return 0, false, nil
	}

	var cursor int64

	err := s.db.QueryRowContext(ctx,
		`SELECT last_message_id
           FROM chat_summary_cursors
          WHERE room_id = $1 AND thread_id = $2`,
		roomID,
		strings.TrimSpace(scope.ThreadID),
	).Scan(&cursor)
	if err == sql.ErrNoRows {
		return 0, false, nil
	}

	if err != nil {
		return 0, false, fmt.Errorf("select chat_summary_cursors: %w", err)
	}

	return cursor, true, nil
}

func (s *PostgresChatSummaryCursorStore) Store(ctx context.Context, scope chatSummaryScope, cursor int64) error {
	if s == nil || s.db == nil {
		return nil
	}

	roomID := strings.TrimSpace(scope.RoomID)
	if roomID == "" || cursor <= 0 {
		return nil
	}

	_, err := s.db.ExecContext(ctx,
		`INSERT INTO chat_summary_cursors (room_id, thread_id, last_message_id, updated_at)
         VALUES ($1, $2, $3, now())
         ON CONFLICT (room_id, thread_id)
         DO UPDATE
            SET last_message_id = EXCLUDED.last_message_id,
                updated_at = now()`,
		roomID,
		strings.TrimSpace(scope.ThreadID),
		cursor,
	)
	if err != nil {
		return fmt.Errorf("upsert chat_summary_cursors: %w", err)
	}

	return nil
}
