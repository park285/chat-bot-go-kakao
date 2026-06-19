package profile

import (
	"context"
	"database/sql"
	"fmt"
	"strings"
	"time"
)

const nicknameProjectionDDL = `
CREATE TABLE IF NOT EXISTS nickname_projection_sync_state (
    room_id                 TEXT        PRIMARY KEY,
    as_of_source_log_id     BIGINT      NOT NULL DEFAULT 0,
    iris_head_source_log_id BIGINT      NOT NULL DEFAULT 0,
    complete                BOOLEAN     NOT NULL DEFAULT false,
    built_at                TIMESTAMPTZ NOT NULL DEFAULT now(),
    expires_at              TIMESTAMPTZ NOT NULL DEFAULT now(),
    status                  TEXT        NOT NULL DEFAULT '',
    last_error              TEXT        NOT NULL DEFAULT ''
);

CREATE TABLE IF NOT EXISTS nickname_projection_events (
    room_id               TEXT   NOT NULL,
    source_log_id         BIGINT NOT NULL,
    user_id               TEXT   NOT NULL,
    previous_display_name TEXT   NOT NULL DEFAULT '',
    current_display_name  TEXT   NOT NULL DEFAULT '',
    created_at_ms         BIGINT NOT NULL DEFAULT 0,
    PRIMARY KEY (room_id, source_log_id)
);

CREATE INDEX IF NOT EXISTS idx_nickname_projection_previous
    ON nickname_projection_events (room_id, previous_display_name, source_log_id DESC);

CREATE INDEX IF NOT EXISTS idx_nickname_projection_current
    ON nickname_projection_events (room_id, current_display_name, source_log_id DESC);
`

const (
	nicknameProjectionStatusFresh = "fresh"
	nicknameProjectionTTL         = 5 * time.Minute
)

type NicknameProjectionStore interface {
	Lookup(ctx context.Context, roomID, name string) (results []NicknameLookupResult, hit bool, err error)
	WriteThrough(ctx context.Context, roomID string, resp irisNicknameSearchResult) error
	AdvanceHead(ctx context.Context, roomID string, sourceLogID int64) error
}

type irisNicknameSearchResult struct {
	complete               bool
	durableHeadSourceLogID int64
	matches                []NicknameLookupResult
}

type PostgresNicknameProjectionStore struct {
	db *sql.DB
}

func NewPostgresNicknameProjectionStore(db *sql.DB) *PostgresNicknameProjectionStore {
	if db == nil {
		return nil
	}

	return &PostgresNicknameProjectionStore{db: db}
}

func MigrateNicknameProjectionSchema(ctx context.Context, db *sql.DB) error {
	if _, err := db.ExecContext(ctx, nicknameProjectionDDL); err != nil {
		return fmt.Errorf("migrate nickname_projection: %w", err)
	}

	return nil
}

func (s *PostgresNicknameProjectionStore) Lookup(ctx context.Context, roomID, name string) ([]NicknameLookupResult, bool, error) {
	if s == nil || s.db == nil {
		return nil, false, nil
	}

	roomID = strings.TrimSpace(roomID)

	target := strings.TrimSpace(name)

	if roomID == "" || target == "" {
		return nil, false, nil
	}

	valid, err := s.syncStateValid(ctx, roomID)
	if err != nil {
		return nil, false, fmt.Errorf("nickname projection sync state: %w", err)
	}

	if !valid {
		return nil, false, nil
	}

	results, err := s.matchedResults(ctx, roomID, target)
	if err != nil {
		return nil, false, fmt.Errorf("nickname projection matches: %w", err)
	}

	return results, true, nil
}

func (s *PostgresNicknameProjectionStore) syncStateValid(ctx context.Context, roomID string) (bool, error) {
	const q = `
SELECT complete
       AND expires_at > now()
       AND as_of_source_log_id >= iris_head_source_log_id
       AND status = $2
FROM nickname_projection_sync_state
WHERE room_id = $1`

	var valid bool

	err := s.db.QueryRowContext(ctx, q, roomID, nicknameProjectionStatusFresh).Scan(&valid)
	if err != nil {
		if err == sql.ErrNoRows {
			return false, nil
		}

		return false, fmt.Errorf("query sync state: %w", err)
	}

	return valid, nil
}

func (s *PostgresNicknameProjectionStore) matchedResults(ctx context.Context, roomID, target string) ([]NicknameLookupResult, error) {
	const q = `
SELECT user_id
FROM nickname_projection_events
WHERE room_id = $1
  AND (previous_display_name = $2 OR current_display_name = $2)`

	matchedUsers, err := s.distinctMatchedUsers(ctx, q, roomID, target)
	if err != nil {
		return nil, fmt.Errorf("matched users: %w", err)
	}

	if len(matchedUsers) == 0 {
		return []NicknameLookupResult{}, nil
	}

	results := make([]NicknameLookupResult, 0, len(matchedUsers))
	for _, userID := range matchedUsers {
		history, histErr := s.userHistory(ctx, roomID, userID)
		if histErr != nil {
			return nil, fmt.Errorf("user history: %w", histErr)
		}

		sortNicknameHistory(history)

		results = append(results, NicknameLookupResult{
			UserID:   userID,
			Nickname: latestNicknameFromHistory(history),
			History:  history,
		})
	}

	sortNicknameLookupResults(results)

	return results, nil
}

func (s *PostgresNicknameProjectionStore) distinctMatchedUsers(ctx context.Context, q, roomID, target string) ([]string, error) {
	rows, err := s.db.QueryContext(ctx, q, roomID, target)
	if err != nil {
		return nil, fmt.Errorf("query matched events: %w", err)
	}

	defer func() { _ = rows.Close() }()

	seen := make(map[string]struct{})

	var ordered []string

	for rows.Next() {
		var userID string

		if scanErr := rows.Scan(&userID); scanErr != nil {
			return nil, fmt.Errorf("scan matched event: %w", scanErr)
		}

		if _, ok := seen[userID]; ok {
			continue
		}

		seen[userID] = struct{}{}
		ordered = append(ordered, userID)
	}

	if rows.Err() != nil {
		return nil, fmt.Errorf("iterate matched events: %w", rows.Err())
	}

	return ordered, nil
}

func (s *PostgresNicknameProjectionStore) userHistory(ctx context.Context, roomID, userID string) ([]NicknameHistoryEntry, error) {
	const q = `
SELECT previous_display_name, current_display_name, created_at_ms
FROM nickname_projection_events
WHERE room_id = $1 AND user_id = $2`

	rows, err := s.db.QueryContext(ctx, q, roomID, userID)
	if err != nil {
		return nil, fmt.Errorf("query user history: %w", err)
	}

	defer func() { _ = rows.Close() }()

	var history []NicknameHistoryEntry

	for rows.Next() {
		var (
			previous       string
			current        string
			createdAtMsRaw int64
		)

		if scanErr := rows.Scan(&previous, &current, &createdAtMsRaw); scanErr != nil {
			return nil, fmt.Errorf("scan user history: %w", scanErr)
		}

		previous = strings.TrimSpace(previous)
		current = strings.TrimSpace(current)

		if previous == "" && current == "" {
			continue
		}

		history = append(history, NicknameHistoryEntry{
			OldNickname: previous,
			NewNickname: current,
			Timestamp:   NormalizeEventTimestamp(createdAtMsRaw),
		})
	}

	if rows.Err() != nil {
		return nil, fmt.Errorf("iterate user history: %w", rows.Err())
	}

	return history, nil
}

func (s *PostgresNicknameProjectionStore) WriteThrough(ctx context.Context, roomID string, resp irisNicknameSearchResult) error {
	if s == nil || s.db == nil {
		return nil
	}

	roomID = strings.TrimSpace(roomID)
	if roomID == "" || !resp.complete {
		return nil
	}

	tx, err := s.db.BeginTx(ctx, nil)
	if err != nil {
		return fmt.Errorf("begin projection write-through: %w", err)
	}

	committed := false

	defer func() {
		if !committed {
			_ = tx.Rollback()
		}
	}()

	if writeErr := s.rewriteProjectionEvents(ctx, tx, roomID, resp.matches); writeErr != nil {
		return fmt.Errorf("projection write-through events: %w", writeErr)
	}

	if stateErr := s.upsertProjectionSyncState(ctx, tx, roomID, resp.durableHeadSourceLogID); stateErr != nil {
		return fmt.Errorf("projection write-through sync state: %w", stateErr)
	}

	if err = tx.Commit(); err != nil {
		return fmt.Errorf("commit projection write-through: %w", err)
	}

	committed = true

	return nil
}

func (s *PostgresNicknameProjectionStore) rewriteProjectionEvents(ctx context.Context, tx *sql.Tx, roomID string, matches []NicknameLookupResult) error {
	if _, err := tx.ExecContext(ctx,
		`DELETE FROM nickname_projection_events WHERE room_id = $1`, roomID,
	); err != nil {
		return fmt.Errorf("clear projection events: %w", err)
	}

	for i := range matches {
		match := matches[i]
		for j := range match.History {
			entry := match.History[j]

			if _, err := tx.ExecContext(ctx,
				`INSERT INTO nickname_projection_events
                     (room_id, source_log_id, user_id, previous_display_name, current_display_name, created_at_ms)
                 VALUES ($1, $2, $3, $4, $5, $6)
                 ON CONFLICT (room_id, source_log_id) DO UPDATE SET
                     user_id = EXCLUDED.user_id,
                     previous_display_name = EXCLUDED.previous_display_name,
                     current_display_name = EXCLUDED.current_display_name,
                     created_at_ms = EXCLUDED.created_at_ms`,
				roomID,
				projectionEventSourceLogID(roomID, match.UserID, j, entry),
				match.UserID,
				strings.TrimSpace(entry.OldNickname),
				strings.TrimSpace(entry.NewNickname),
				entry.Timestamp,
			); err != nil {
				return fmt.Errorf("insert projection event: %w", err)
			}
		}
	}

	return nil
}

func (s *PostgresNicknameProjectionStore) upsertProjectionSyncState(ctx context.Context, tx *sql.Tx, roomID string, durableHeadSourceLogID int64) error {
	if _, err := tx.ExecContext(ctx,
		`INSERT INTO nickname_projection_sync_state
             (room_id, as_of_source_log_id, iris_head_source_log_id, complete, built_at, expires_at, status, last_error)
         VALUES ($1, $2, $2, true, now(), now() + $3::interval, $4, '')
         ON CONFLICT (room_id) DO UPDATE SET
             as_of_source_log_id = EXCLUDED.as_of_source_log_id,
             iris_head_source_log_id = GREATEST(nickname_projection_sync_state.iris_head_source_log_id, EXCLUDED.iris_head_source_log_id),
             complete = true,
             built_at = now(),
             expires_at = EXCLUDED.expires_at,
             status = EXCLUDED.status,
             last_error = ''`,
		roomID,
		durableHeadSourceLogID,
		nicknameProjectionTTL.String(),
		nicknameProjectionStatusFresh,
	); err != nil {
		return fmt.Errorf("upsert projection sync state: %w", err)
	}

	return nil
}

func (s *PostgresNicknameProjectionStore) AdvanceHead(ctx context.Context, roomID string, sourceLogID int64) error {
	if s == nil || s.db == nil {
		return nil
	}

	roomID = strings.TrimSpace(roomID)
	if roomID == "" || sourceLogID <= 0 {
		return nil
	}

	if _, err := s.db.ExecContext(ctx,
		`INSERT INTO nickname_projection_sync_state
             (room_id, as_of_source_log_id, iris_head_source_log_id, complete, built_at, expires_at, status, last_error)
         VALUES ($1, 0, $2, false, now(), now(), 'stale', '')
         ON CONFLICT (room_id) DO UPDATE SET
             iris_head_source_log_id = GREATEST(nickname_projection_sync_state.iris_head_source_log_id, EXCLUDED.iris_head_source_log_id)`,
		roomID,
		sourceLogID,
	); err != nil {
		return fmt.Errorf("advance projection head: %w", err)
	}

	return nil
}

func projectionEventSourceLogID(roomID, userID string, idx int, entry NicknameHistoryEntry) int64 {
	h := int64(idx + 1)

	for _, r := range roomID + ":" + userID {
		h = h*31 + int64(r)
	}

	h = h*31 + entry.Timestamp

	if h < 0 {
		h = -h
	}

	return h
}
