package bot

import (
	"context"
	"database/sql"
	"fmt"
	"strings"
	"time"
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

CREATE INDEX IF NOT EXISTS idx_nickname_history_user_changed
    ON nickname_history (room_id, user_id, changed_at DESC);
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

func (s *PostgresNicknameHistoryStore) SaveNicknameHistory(ctx context.Context, roomID, userID string, entry NicknameHistoryEntry) error {
	if s == nil || s.db == nil {
		return nil
	}

	roomID = strings.TrimSpace(roomID)
	userID = strings.TrimSpace(userID)

	oldNickname := strings.TrimSpace(entry.OldNickname)

	newNickname := strings.TrimSpace(entry.NewNickname)
	if roomID == "" || userID == "" || newNickname == "" {
		return nil
	}

	eventTS := normalizeEventTimestamp(entry.Timestamp)
	changedAt := time.Unix(eventTS, 0).UTC()

	_, err := s.db.ExecContext(ctx,
		`INSERT INTO nickname_history (room_id, user_id, old_nickname, new_nickname, event_ts, changed_at)
         VALUES ($1, $2, $3, $4, $5, $6)
         ON CONFLICT (room_id, user_id, event_ts, old_nickname, new_nickname) DO NOTHING`,
		roomID, userID, oldNickname, newNickname, eventTS, changedAt,
	)
	if err != nil {
		return fmt.Errorf("insert nickname_history: %w", err)
	}

	return nil
}

func (s *PostgresNicknameHistoryStore) ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]NicknameHistoryEntry, error) {
	if s == nil || s.db == nil {
		return nil, nil
	}

	roomID = strings.TrimSpace(roomID)

	userID = strings.TrimSpace(userID)
	if roomID == "" || userID == "" {
		return nil, nil
	}

	query := `SELECT old_nickname, new_nickname, event_ts
              FROM nickname_history
             WHERE room_id = $1 AND user_id = $2
             ORDER BY changed_at DESC, event_ts DESC`
	args := []any{roomID, userID}

	if limit > 0 {
		query += ` LIMIT $3`

		args = append(args, limit)
	}

	rows, err := s.db.QueryContext(ctx, query, args...)
	if err != nil {
		return nil, fmt.Errorf("select nickname_history: %w", err)
	}

	defer func() {
		//nolint:errcheck,gosec // rows.Err is checked below; close errors are not actionable for this read-only query.
		rows.Close()
	}()

	history := make([]NicknameHistoryEntry, 0)

	for rows.Next() {
		var entry NicknameHistoryEntry
		if scanErr := rows.Scan(&entry.OldNickname, &entry.NewNickname, &entry.Timestamp); scanErr != nil {
			return nil, fmt.Errorf("scan nickname_history: %w", scanErr)
		}

		history = append(history, entry)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate nickname_history: %w", err)
	}

	return history, nil
}
