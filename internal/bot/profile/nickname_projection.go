package profile

import (
	"context"
	"fmt"
	"strings"
	"time"

	"github.com/jackc/pgx/v5/pgtype"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

const (
	nicknameProjectionStatusFresh  = "fresh"
	nicknameProjectionTTL          = 5 * time.Minute
	nicknameNegativeQueryMaxLen    = 100
	nicknameNegativeQueryRoomCap   = 256
	nicknameProjectionHistoryLimit = 50
)

type NicknameProjectionStore interface {
	Lookup(ctx context.Context, roomID, name string) (results []NicknameLookupResult, hit bool, err error)
	NegativeLookup(ctx context.Context, roomID, query string) (bool, error)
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
	db *pgxpool.Pool
}

func NewPostgresNicknameProjectionStore(db *pgxpool.Pool) *PostgresNicknameProjectionStore {
	if db == nil {
		return nil
	}

	return &PostgresNicknameProjectionStore{db: db}
}

type nicknameProjectionLookupRow struct {
	ProjectionValid bool
	UserID          pgtype.Text
	Previous        pgtype.Text
	Current         pgtype.Text
	CreatedAtMS     pgtype.Int8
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
		return nil, false, fmt.Errorf("nickname projection lookup: %w", err)
	}

	if len(rows) == 0 || !rows[0].ProjectionValid {
		return nil, false, nil
	}

	return projectionLookupRowsToResults(rows), true, nil
}

func (s *PostgresNicknameProjectionStore) NegativeLookup(ctx context.Context, roomID, query string) (bool, error) {
	if s == nil || s.db == nil {
		return false, nil
	}

	roomID = strings.TrimSpace(roomID)

	target := strings.TrimSpace(query)

	if roomID == "" || target == "" {
		return false, nil
	}

	var hit bool

	if err := s.db.QueryRow(ctx, queryNegativeLookup, roomID, target).Scan(&hit); err != nil {
		return false, fmt.Errorf("nickname projection negative lookup: %w", err)
	}

	return hit, nil
}

func (s *PostgresNicknameProjectionStore) lookupProjectionRows(ctx context.Context, roomID, target string) ([]nicknameProjectionLookupRow, error) {
	rows, err := s.db.Query(ctx, queryLookupProjection, roomID, target, nicknameProjectionStatusFresh, nicknameProjectionHistoryLimit)
	if err != nil {
		return nil, fmt.Errorf("query projection lookup: %w", err)
	}

	defer rows.Close()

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
	byUser := make(map[string][]chatstats.NicknameHistoryEntry)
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

		byUser[userID] = append(byUser[userID], chatstats.NicknameHistoryEntry{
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
