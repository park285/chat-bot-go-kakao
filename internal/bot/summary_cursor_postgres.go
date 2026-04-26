package bot

import (
	"context"
	"database/sql"
	"fmt"
)

const chatSummaryCursorDDL = `
CREATE TABLE IF NOT EXISTS chat_summary_cursors (
    room_id         TEXT        NOT NULL,
    user_id         TEXT        NOT NULL DEFAULT '',
    thread_id       TEXT        NOT NULL DEFAULT '',
    last_message_id BIGINT      NOT NULL,
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    PRIMARY KEY (room_id, user_id, thread_id)
)`

const chatSummaryCursorUserScopeMigrationDDL = `
ALTER TABLE chat_summary_cursors
ADD COLUMN IF NOT EXISTS user_id TEXT NOT NULL DEFAULT '';

DO $$
DECLARE
    pk_name    TEXT;
    pk_columns TEXT[];
BEGIN
    SELECT c.conname, array_agg(a.attname ORDER BY u.ordinality)
      INTO pk_name, pk_columns
      FROM pg_constraint c
      JOIN unnest(c.conkey) WITH ORDINALITY AS u(attnum, ordinality) ON TRUE
      JOIN pg_attribute a ON a.attrelid = c.conrelid AND a.attnum = u.attnum
     WHERE c.conrelid = 'chat_summary_cursors'::regclass
       AND c.contype = 'p'
     GROUP BY c.conname;

    IF pk_name IS NOT NULL AND pk_columns IS DISTINCT FROM ARRAY['room_id', 'user_id', 'thread_id'] THEN
        EXECUTE format('ALTER TABLE chat_summary_cursors DROP CONSTRAINT %I', pk_name);
    END IF;

    IF NOT EXISTS (
        SELECT 1
          FROM pg_constraint c
         WHERE c.conrelid = 'chat_summary_cursors'::regclass
           AND c.contype = 'p'
    ) THEN
        ALTER TABLE chat_summary_cursors
        ADD PRIMARY KEY (room_id, user_id, thread_id);
    END IF;
END $$;`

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

	if _, err := db.ExecContext(ctx, chatSummaryCursorUserScopeMigrationDDL); err != nil {
		return fmt.Errorf("migrate chat_summary_cursors user scope: %w", err)
	}

	return nil
}

//nolint:gocritic // 커서 조회는 map lookup처럼 값, 존재 여부, 오류를 함께 반환한다.
func (s *PostgresChatSummaryCursorStore) Load(ctx context.Context, scope chatSummaryScope) (int64, bool, error) {
	if s == nil || s.db == nil {
		return 0, false, nil
	}

	scope = normalizeChatSummaryScope(scope)
	if scope.RoomID == "" || scope.UserID == "" {
		return 0, false, nil
	}

	var cursor int64

	err := s.db.QueryRowContext(ctx,
		`SELECT last_message_id
           FROM chat_summary_cursors
          WHERE room_id = $1 AND user_id = $2 AND thread_id = $3`,
		scope.RoomID,
		scope.UserID,
		scope.ThreadID,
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

	scope = normalizeChatSummaryScope(scope)
	if scope.RoomID == "" || scope.UserID == "" || cursor <= 0 {
		return nil
	}

	_, err := s.db.ExecContext(ctx,
		`INSERT INTO chat_summary_cursors (room_id, user_id, thread_id, last_message_id, updated_at)
         VALUES ($1, $2, $3, $4, now())
         ON CONFLICT (room_id, user_id, thread_id)
         DO UPDATE
            SET last_message_id = EXCLUDED.last_message_id,
                updated_at = now()`,
		scope.RoomID,
		scope.UserID,
		scope.ThreadID,
		cursor,
	)
	if err != nil {
		return fmt.Errorf("upsert chat_summary_cursors: %w", err)
	}

	return nil
}
