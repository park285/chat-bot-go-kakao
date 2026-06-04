package profile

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

	eventTS := NormalizeEventTimestamp(entry.Timestamp)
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

func (s *PostgresNicknameHistoryStore) SaveNicknameUpdate(ctx context.Context, event *NicknameUpdateRecord) (bool, error) {
	if s == nil || s.db == nil {
		return true, nil
	}

	if event == nil {
		return false, nil
	}

	roomID := strings.TrimSpace(event.ChatID)
	userID := strings.TrimSpace(event.UserID)
	previousDisplayName := strings.TrimSpace(event.PreviousDisplayName)

	currentDisplayName := strings.TrimSpace(event.CurrentDisplayName)
	if roomID == "" || userID == "" || event.SourceLogID <= 0 || currentDisplayName == "" {
		return false, nil
	}

	eventTS := NormalizeEventTimestamp(event.CreatedAtMs)
	changedAt := time.Unix(eventTS, 0).UTC()

	result, err := s.db.ExecContext(ctx,
		`INSERT INTO nickname_history (
             room_id, user_id, old_nickname, new_nickname, event_ts, changed_at,
             previous_display_name, current_display_name, source_log_id, created_at_ms
         )
         VALUES ($1, $2, $3, $4, $5, $6, $3, $4, $7, $8)
         ON CONFLICT DO NOTHING`,
		roomID, userID, previousDisplayName, currentDisplayName, eventTS, changedAt, event.SourceLogID, event.CreatedAtMs,
	)
	if err != nil {
		return false, fmt.Errorf("insert nickname_history update: %w", err)
	}

	rowsAffected, err := result.RowsAffected()
	if err != nil {
		return true, fmt.Errorf("read nickname_history rows affected: %w", err)
	}

	return rowsAffected > 0, nil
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

func (s *PostgresNicknameHistoryStore) ListReconcileRooms(ctx context.Context) ([]string, error) {
	if s == nil || s.db == nil {
		return nil, nil
	}

	rows, err := s.db.QueryContext(ctx,
		`SELECT room_id FROM chatbotgo_observed_rooms
         UNION
         SELECT DISTINCT room_id FROM nickname_history
         ORDER BY room_id`,
	)
	if err != nil {
		return nil, fmt.Errorf("select nickname reconcile rooms: %w", err)
	}

	defer func() {
		//nolint:gosec // rows.Err is checked below; close errors are not actionable for this read-only query.
		rows.Close()
	}()

	rooms := make([]string, 0)

	for rows.Next() {
		var roomID string

		if scanErr := rows.Scan(&roomID); scanErr != nil {
			return nil, fmt.Errorf("scan nickname reconcile room: %w", scanErr)
		}

		if trimmed := strings.TrimSpace(roomID); trimmed != "" {
			rooms = append(rooms, trimmed)
		}
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate nickname reconcile rooms: %w", err)
	}

	return rooms, nil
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

	query := `SELECT COALESCE(NULLIF(previous_display_name, ''), old_nickname),
                     COALESCE(NULLIF(current_display_name, ''), new_nickname),
                     event_ts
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
		//nolint:gosec // rows.Err is checked below; close errors are not actionable for this read-only query.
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

func (s *PostgresNicknameHistoryStore) listNicknameHistoriesByNickname(ctx context.Context, roomID, nickname string, limit int) ([]NicknameLookupResult, error) {
	if s == nil || s.db == nil {
		return nil, nil
	}

	roomID = strings.TrimSpace(roomID)

	nickname = strings.TrimSpace(nickname)
	if roomID == "" || nickname == "" {
		return nil, nil
	}

	query := `WITH latest_user_nicknames AS (
                  SELECT DISTINCT ON (user_id)
                         user_id,
                         COALESCE(NULLIF(current_display_name, ''), new_nickname) AS current_nickname
                    FROM nickname_history
                   WHERE room_id = $1
                   ORDER BY user_id, changed_at DESC, event_ts DESC
              ),
              matched_users AS (
                  SELECT user_id
                    FROM latest_user_nicknames
                   WHERE current_nickname = $2
              )
              SELECT h.user_id,
                     COALESCE(NULLIF(h.previous_display_name, ''), h.old_nickname),
                     COALESCE(NULLIF(h.current_display_name, ''), h.new_nickname),
                     h.event_ts
                FROM nickname_history h
                JOIN matched_users mu ON mu.user_id = h.user_id
               WHERE h.room_id = $1
               ORDER BY h.user_id, h.changed_at DESC, h.event_ts DESC`

	rows, err := s.db.QueryContext(ctx, query, roomID, nickname)
	if err != nil {
		return nil, fmt.Errorf("select nickname_history by nickname: %w", err)
	}

	defer func() {
		//nolint:gosec // rows.Err is checked below; close errors are not actionable for this read-only query.
		rows.Close()
	}()

	results, err := scanNicknameHistoryLookupRows(rows, limit)
	if err != nil {
		return nil, fmt.Errorf("scan nickname_history lookup rows: %w", err)
	}

	return mergeNicknameLookupResults(results), nil
}

func scanNicknameHistoryLookupRows(rows *sql.Rows, limit int) ([]NicknameLookupResult, error) {
	historiesByUserID := make(map[string][]NicknameHistoryEntry)

	for rows.Next() {
		var userID string

		var entry NicknameHistoryEntry

		if scanErr := rows.Scan(&userID, &entry.OldNickname, &entry.NewNickname, &entry.Timestamp); scanErr != nil {
			return nil, fmt.Errorf("scan nickname_history by nickname: %w", scanErr)
		}

		userID = strings.TrimSpace(userID)
		if userID == "" {
			continue
		}

		historiesByUserID[userID] = append(historiesByUserID[userID], entry)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate nickname_history by nickname: %w", err)
	}

	results := make([]NicknameLookupResult, 0, len(historiesByUserID))
	for userID, history := range historiesByUserID {
		history = mergeNicknameHistories(history)
		if limit > 0 && len(history) > limit {
			history = history[:limit]
		}

		results = append(results, NicknameLookupResult{
			UserID:   userID,
			Nickname: latestNicknameFromHistory(history),
			History:  history,
		})
	}

	return results, nil
}
