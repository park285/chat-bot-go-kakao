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
	query                  string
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

const nicknameProjectionLookupSQL = `
WITH valid_state AS (
    SELECT EXISTS (
        SELECT 1
          FROM nickname_projection_sync_state
         WHERE room_id = $1
           AND complete = true
           AND expires_at > now()
           AND as_of_source_log_id >= iris_head_source_log_id
           AND status = $3
    ) AS valid
), matched_users AS (
    SELECT DISTINCT e.user_id
      FROM nickname_projection_events AS e
     WHERE (SELECT valid FROM valid_state)
       AND e.room_id = $1
       AND (e.previous_display_name = $2 OR e.current_display_name = $2)
), history AS (
    SELECT
        e.user_id,
        e.previous_display_name,
        e.current_display_name,
        e.created_at_ms,
        e.source_log_id
      FROM nickname_projection_events AS e
      JOIN matched_users AS m
        ON m.user_id = e.user_id
     WHERE e.room_id = $1
)
SELECT
    (SELECT valid FROM valid_state) AS projection_valid,
    h.user_id,
    h.previous_display_name,
    h.current_display_name,
    h.created_at_ms
  FROM valid_state
  LEFT JOIN history AS h ON true
 ORDER BY h.user_id ASC NULLS LAST,
          h.created_at_ms DESC NULLS LAST,
          h.source_log_id DESC NULLS LAST`

type nicknameProjectionLookupRow struct {
	ProjectionValid bool
	UserID          sql.NullString
	Previous        sql.NullString
	Current         sql.NullString
	CreatedAtMS     sql.NullInt64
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

	rows, err := s.lookupProjectionRows(ctx, roomID, target)
	if err != nil {
		return nil, false, err
	}
	if len(rows) == 0 || !rows[0].ProjectionValid {
		return nil, false, nil
	}

	return projectionLookupRowsToResults(rows), true, nil
}

func (s *PostgresNicknameProjectionStore) lookupProjectionRows(ctx context.Context, roomID, target string) ([]nicknameProjectionLookupRow, error) {
	rows, err := s.db.QueryContext(ctx, nicknameProjectionLookupSQL, roomID, target, nicknameProjectionStatusFresh)
	if err != nil {
		return nil, fmt.Errorf("query projection lookup: %w", err)
	}
	defer func() { _ = rows.Close() }()

	var out []nicknameProjectionLookupRow
	for rows.Next() {
		var row nicknameProjectionLookupRow
		if scanErr := rows.Scan(&row.ProjectionValid, &row.UserID, &row.Previous, &row.Current, &row.CreatedAtMS); scanErr != nil {
			return nil, fmt.Errorf("scan projection lookup: %w", scanErr)
		}
		out = append(out, row)
	}
	if rows.Err() != nil {
		return nil, fmt.Errorf("iterate projection lookup: %w", rows.Err())
	}
	return out, nil
}

func projectionLookupRowsToResults(rows []nicknameProjectionLookupRow) []NicknameLookupResult {
	byUser := make(map[string][]NicknameHistoryEntry)
	order := make([]string, 0)
	for _, row := range rows {
		if !row.UserID.Valid || strings.TrimSpace(row.UserID.String) == "" {
			continue
		}
		userID := strings.TrimSpace(row.UserID.String)
		if _, ok := byUser[userID]; !ok {
			order = append(order, userID)
		}

		previous := ""
		if row.Previous.Valid {
			previous = strings.TrimSpace(row.Previous.String)
		}
		current := ""
		if row.Current.Valid {
			current = strings.TrimSpace(row.Current.String)
		}
		if previous == "" && current == "" {
			continue
		}

		var createdAtMs int64
		if row.CreatedAtMS.Valid {
			createdAtMs = row.CreatedAtMS.Int64
		}
		byUser[userID] = append(byUser[userID], NicknameHistoryEntry{
			OldNickname: previous,
			NewNickname: current,
			Timestamp:   NormalizeEventTimestamp(createdAtMs),
		})
	}

	results := make([]NicknameLookupResult, 0, len(order))
	for _, userID := range order {
		history := byUser[userID]
		sortNicknameHistory(history)
		results = append(results, NicknameLookupResult{
			UserID:   userID,
			Nickname: latestNicknameFromHistory(history),
			History:  history,
		})
	}
	sortNicknameLookupResults(results)
	return results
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
