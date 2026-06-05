package profile

import (
	"context"
	"database/sql"
	"fmt"
	"strings"
)

const nicknameHistoryDDL = `
CREATE TABLE IF NOT EXISTS nickname_history (
    room_id      TEXT        NOT NULL,
    user_id      TEXT        NOT NULL,
    old_nickname TEXT        NOT NULL DEFAULT '',
    new_nickname TEXT        NOT NULL DEFAULT '',
    event_ts     BIGINT      NOT NULL,
    changed_at   TIMESTAMPTZ NOT NULL,
    created_at   TIMESTAMPTZ NOT NULL DEFAULT now(),
    PRIMARY KEY (room_id, user_id, event_ts, old_nickname, new_nickname)
);

ALTER TABLE nickname_history
    ADD COLUMN IF NOT EXISTS previous_display_name TEXT NOT NULL DEFAULT '';

ALTER TABLE nickname_history
    ADD COLUMN IF NOT EXISTS current_display_name TEXT NOT NULL DEFAULT '';

ALTER TABLE nickname_history
    ADD COLUMN IF NOT EXISTS source_log_id BIGINT;

ALTER TABLE nickname_history
    ADD COLUMN IF NOT EXISTS created_at_ms BIGINT NOT NULL DEFAULT 0;

CREATE INDEX IF NOT EXISTS idx_nickname_history_user_changed
    ON nickname_history (room_id, user_id, changed_at DESC);

CREATE INDEX IF NOT EXISTS idx_nickname_history_old_nickname
    ON nickname_history (room_id, old_nickname);

CREATE INDEX IF NOT EXISTS idx_nickname_history_new_nickname
    ON nickname_history (room_id, new_nickname);

CREATE UNIQUE INDEX IF NOT EXISTS idx_nickname_history_room_source_log
    ON nickname_history (room_id, source_log_id)
    WHERE source_log_id IS NOT NULL;

CREATE TABLE IF NOT EXISTS chatbotgo_observed_rooms (
    room_id       TEXT        PRIMARY KEY,
    first_seen_at TIMESTAMPTZ NOT NULL DEFAULT now()
);
`

type PostgresNicknameHistoryStore struct {
	db *sql.DB
}

func NewPostgresNicknameHistoryStore(db *sql.DB) *PostgresNicknameHistoryStore {
	if db == nil {
		return nil
	}

	return &PostgresNicknameHistoryStore{db: db}
}

func MigrateNicknameHistorySchema(ctx context.Context, db *sql.DB) error {
	if _, err := db.ExecContext(ctx, nicknameHistoryDDL); err != nil {
		return fmt.Errorf("migrate nickname_history: %w", err)
	}

	return nil
}

func (s *PostgresNicknameHistoryStore) ObserveRoom(ctx context.Context, roomID string) error {
	if s == nil || s.db == nil {
		return nil
	}

	roomID = strings.TrimSpace(roomID)
	if roomID == "" {
		return nil
	}

	if _, err := s.db.ExecContext(ctx,
		`INSERT INTO chatbotgo_observed_rooms (room_id)
         VALUES ($1)
         ON CONFLICT DO NOTHING`,
		roomID,
	); err != nil {
		return fmt.Errorf("observe chatbotgo room: %w", err)
	}

	return nil
}
