package profile

import (
	"context"
	"database/sql"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"math"
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func (s *StateNicknameProjectionStore) WriteThrough(ctx context.Context, roomID string, resp irisNicknameSearchResult) error {
	if s == nil || s.db == nil {
		return nil
	}

	roomID = strings.TrimSpace(roomID)
	if roomID == "" || !resp.complete {
		return nil
	}

	err := statedb.Write(ctx, s.db, func(tx *statedb.Tx) error {
		currentAsOf, readErr := readProjectionAsOf(ctx, tx, roomID)
		if readErr != nil {
			return fmt.Errorf("projection write-through as-of: %w", readErr)
		}

		if currentAsOf > resp.durableHeadSourceLogID {
			return nil
		}

		if writeErr := s.rewriteProjectionEvents(ctx, tx, roomID, resp.query, resp.matches); writeErr != nil {
			return fmt.Errorf("projection write-through events: %w", writeErr)
		}

		if stateErr := s.upsertProjectionSyncState(ctx, tx, roomID, resp.durableHeadSourceLogID); stateErr != nil {
			return fmt.Errorf("projection write-through sync state: %w", stateErr)
		}

		if negErr := s.applyNegativeQueryMarker(ctx, tx, roomID, resp.query, resp.durableHeadSourceLogID, len(resp.matches)); negErr != nil {
			return fmt.Errorf("projection write-through negative marker: %w", negErr)
		}

		return nil
	})
	if err != nil {
		return fmt.Errorf("projection write-through: %w", err)
	}

	return nil
}

func readProjectionAsOf(ctx context.Context, tx *statedb.Tx, roomID string) (int64, error) {
	var asOf int64

	err := tx.QueryRowContext(ctx, readProjectionAsOfSQL, roomID).Scan(&asOf)
	if errors.Is(err, sql.ErrNoRows) {
		return 0, nil
	}

	if err != nil {
		return 0, fmt.Errorf("read projection sync state: %w", err)
	}

	return asOf, nil
}

func (s *StateNicknameProjectionStore) clearProjectionScope(ctx context.Context, tx *statedb.Tx, roomID, query string, matches []NicknameLookupResult) error {
	if target := strings.TrimSpace(query); target != "" {
		if _, err := tx.ExecContext(ctx, clearProjectionQueryScopeSQL, roomID, target); err != nil {
			return fmt.Errorf("clear projection query scope: %w", err)
		}
	}

	userIDs := projectionMatchUserIDs(matches)
	if len(userIDs) > 0 {
		encoded, err := jsonv2.Marshal(userIDs)
		if err != nil {
			return fmt.Errorf("encode projection user scope: %w", err)
		}

		if _, err := tx.ExecContext(ctx, clearProjectionUserScopeSQL, roomID, string(encoded)); err != nil {
			return fmt.Errorf("clear projection user scope: %w", err)
		}
	}

	return nil
}

func (s *StateNicknameProjectionStore) rewriteProjectionEvents(ctx context.Context, tx *statedb.Tx, roomID, query string, matches []NicknameLookupResult) error {
	if err := s.clearProjectionScope(ctx, tx, roomID, query, matches); err != nil {
		return fmt.Errorf("clear projection scope: %w", err)
	}

	rows := collectProjectionEventRows(roomID, matches)
	if len(rows.roomIDs) == 0 {
		return nil
	}

	for i := range rows.roomIDs {
		if _, err := tx.ExecContext(ctx, insertProjectionEventSQL,
			rows.roomIDs[i], rows.sourceLogIDs[i], rows.userIDs[i], rows.previousNames[i], rows.currentNames[i], rows.createdAtMS[i],
		); err != nil {
			return fmt.Errorf("insert projection events: %w", err)
		}
	}

	return nil
}

type projectionEventRows struct {
	roomIDs       []string
	sourceLogIDs  []int64
	userIDs       []string
	previousNames []string
	currentNames  []string
	createdAtMS   []int64
}

type projectionEventKey struct {
	userID      string
	sourceLogID int64
}

func collectProjectionEventRows(roomID string, matches []NicknameLookupResult) projectionEventRows {
	rows := projectionEventRows{
		roomIDs:       make([]string, 0),
		sourceLogIDs:  make([]int64, 0),
		userIDs:       make([]string, 0),
		previousNames: make([]string, 0),
		currentNames:  make([]string, 0),
		createdAtMS:   make([]int64, 0),
	}
	seen := make(map[projectionEventKey]int)

	for i := range matches {
		userID := strings.TrimSpace(matches[i].UserID)
		if userID == "" {
			continue
		}

		history := matches[i].History
		for j := range history {
			entry := history[j]
			sourceLogID := projectionEventSourceLogID(roomID, userID, j, entry)
			previous := strings.TrimSpace(entry.OldNickname)
			current := strings.TrimSpace(entry.NewNickname)

			key := projectionEventKey{userID: userID, sourceLogID: sourceLogID}

			if idx, ok := seen[key]; ok {
				rows.previousNames[idx] = previous
				rows.currentNames[idx] = current
				rows.createdAtMS[idx] = entry.Timestamp

				continue
			}

			seen[key] = len(rows.sourceLogIDs)
			rows.roomIDs = append(rows.roomIDs, roomID)
			rows.sourceLogIDs = append(rows.sourceLogIDs, sourceLogID)
			rows.userIDs = append(rows.userIDs, userID)
			rows.previousNames = append(rows.previousNames, previous)
			rows.currentNames = append(rows.currentNames, current)
			rows.createdAtMS = append(rows.createdAtMS, entry.Timestamp)
		}
	}

	return rows
}

func projectionMatchUserIDs(matches []NicknameLookupResult) []string {
	seen := make(map[string]struct{}, len(matches))
	out := make([]string, 0, len(matches))

	for i := range matches {
		rawUserID := matches[i].UserID
		trimmedUserID := strings.TrimSpace(rawUserID)

		if trimmedUserID == "" {
			continue
		}

		for _, userID := range []string{rawUserID, trimmedUserID} {
			if strings.TrimSpace(userID) == "" {
				continue
			}

			if _, ok := seen[userID]; ok {
				continue
			}

			seen[userID] = struct{}{}
			out = append(out, userID)
		}
	}

	return out
}

func (s *StateNicknameProjectionStore) upsertProjectionSyncState(ctx context.Context, tx *statedb.Tx, roomID string, durableHeadSourceLogID int64) error {
	if _, err := tx.ExecContext(ctx,
		upsertProjectionSyncStateSQL,
		roomID,
		durableHeadSourceLogID,
		nicknameProjectionTTL.Milliseconds(),
		nicknameProjectionStatusFresh,
		tx.NowMS(),
	); err != nil {
		return fmt.Errorf("upsert projection sync state: %w", err)
	}

	return nil
}

func (s *StateNicknameProjectionStore) applyNegativeQueryMarker(ctx context.Context, tx *statedb.Tx, roomID, query string, observedHead int64, matchCount int) error {
	target := strings.TrimSpace(query)
	if target == "" {
		return nil
	}

	if matchCount > 0 {
		if _, err := tx.ExecContext(ctx, deleteNegativeQuerySQL, roomID, target); err != nil {
			return fmt.Errorf("clear negative query marker: %w", err)
		}

		return nil
	}

	if utf8.RuneCountInString(target) > nicknameNegativeQueryMaxLen {
		return nil
	}

	if _, err := tx.ExecContext(ctx, upsertNegativeQuerySQL, roomID, target, observedHead, nicknameProjectionTTL.Milliseconds(), tx.NowMS()); err != nil {
		return fmt.Errorf("write negative query marker: %w", err)
	}

	if err := s.boundNegativeQueries(ctx, tx, roomID); err != nil {
		return fmt.Errorf("bound negative query markers: %w", err)
	}

	return nil
}

func (s *StateNicknameProjectionStore) boundNegativeQueries(ctx context.Context, tx *statedb.Tx, roomID string) error {
	if _, err := tx.ExecContext(ctx, purgeExpiredNegativeQueriesSQL, roomID, tx.NowMS()); err != nil {
		return fmt.Errorf("purge expired negative markers: %w", err)
	}

	if _, err := tx.ExecContext(ctx, capNegativeQueriesSQL, roomID, nicknameNegativeQueryRoomCap); err != nil {
		return fmt.Errorf("cap negative markers per room: %w", err)
	}

	return nil
}

func (s *StateNicknameProjectionStore) AdvanceHead(ctx context.Context, roomID string, sourceLogID int64) error {
	if s == nil || s.db == nil {
		return nil
	}

	roomID = strings.TrimSpace(roomID)
	if roomID == "" || sourceLogID <= 0 {
		return nil
	}

	err := statedb.Write(ctx, s.db, func(tx *statedb.Tx) error {
		if _, err := tx.ExecContext(ctx, advanceProjectionHeadSQL, roomID, sourceLogID, tx.NowMS()); err != nil {
			return fmt.Errorf("advance projection head: %w", err)
		}

		if _, err := tx.ExecContext(ctx, deleteNegativeQueriesByRoomSQL, roomID); err != nil {
			return fmt.Errorf("clear projection negatives on advance: %w", err)
		}

		return nil
	})
	if err != nil {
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

	return h & math.MaxInt64
}
