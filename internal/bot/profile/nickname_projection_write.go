package profile

import (
	"context"
	"database/sql"
	"fmt"
	"math"
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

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

	// sync_state 행 락은 tx 첫 문장이어야 AdvanceHead와 락 순서가 일치한다.
	// 이미 커밋된 as_of가 이번 응답 head보다 크면 stale Iris 응답이므로 통째로 skip한다.
	currentAsOf, lockErr := s.lockProjectionSyncState(ctx, tx, roomID)
	if lockErr != nil {
		return fmt.Errorf("projection write-through lock: %w", lockErr)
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

	if err = tx.Commit(); err != nil {
		return fmt.Errorf("commit projection write-through: %w", err)
	}

	committed = true

	return nil
}

func (s *PostgresNicknameProjectionStore) lockProjectionSyncState(ctx context.Context, tx *sql.Tx, roomID string) (int64, error) {
	var asOf int64

	if err := tx.QueryRowContext(ctx, queryLockProjectionSyncState, roomID).Scan(&asOf); err != nil {
		return 0, fmt.Errorf("lock projection sync state: %w", err)
	}

	return asOf, nil
}

func (s *PostgresNicknameProjectionStore) clearProjectionScope(ctx context.Context, tx *sql.Tx, roomID, query string, matches []NicknameLookupResult) error {
	if target := strings.TrimSpace(query); target != "" {
		if _, err := tx.ExecContext(ctx, queryClearProjectionQueryScope, roomID, target); err != nil {
			return fmt.Errorf("clear projection query scope: %w", err)
		}
	}

	userIDs := projectionMatchUserIDs(matches)
	if len(userIDs) > 0 {
		if _, err := tx.ExecContext(ctx, queryClearProjectionUserScope, roomID, userIDs); err != nil {
			return fmt.Errorf("clear projection user scope: %w", err)
		}
	}

	return nil
}

func (s *PostgresNicknameProjectionStore) rewriteProjectionEvents(ctx context.Context, tx *sql.Tx, roomID, query string, matches []NicknameLookupResult) error {
	if err := s.clearProjectionScope(ctx, tx, roomID, query, matches); err != nil {
		return fmt.Errorf("clear projection scope: %w", err)
	}

	rows := collectProjectionEventRows(roomID, matches)
	if len(rows.roomIDs) == 0 {
		return nil
	}

	if _, err := tx.ExecContext(ctx,
		queryInsertProjectionEvents,
		rows.roomIDs, rows.sourceLogIDs, rows.userIDs, rows.previousNames, rows.currentNames, rows.createdAtMS,
	); err != nil {
		return fmt.Errorf("insert projection events: %w", err)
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

// 한 배치에 동일 PK (room_id, user_id, source_log_id)가 두 번 들어가면 ON CONFLICT DO UPDATE가
// "cannot affect row a second time"로 txn 전체를 실패시키므로, PK 기준으로 dedupe한다(마지막 값 우선).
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

func (s *PostgresNicknameProjectionStore) upsertProjectionSyncState(ctx context.Context, tx *sql.Tx, roomID string, durableHeadSourceLogID int64) error {
	if _, err := tx.ExecContext(ctx,
		queryUpsertProjectionSyncState,
		roomID,
		durableHeadSourceLogID,
		nicknameProjectionTTL.String(),
		nicknameProjectionStatusFresh,
	); err != nil {
		return fmt.Errorf("upsert projection sync state: %w", err)
	}

	return nil
}

func (s *PostgresNicknameProjectionStore) applyNegativeQueryMarker(ctx context.Context, tx *sql.Tx, roomID, query string, observedHead int64, matchCount int) error {
	target := strings.TrimSpace(query)
	if target == "" {
		return nil
	}

	if matchCount > 0 {
		if _, err := tx.ExecContext(ctx, queryDeleteNegativeQuery, roomID, target); err != nil {
			return fmt.Errorf("clear negative query marker: %w", err)
		}

		return nil
	}

	if utf8.RuneCountInString(target) > nicknameNegativeQueryMaxLen {
		return nil
	}

	if _, err := tx.ExecContext(ctx, queryUpsertNegativeQuery, roomID, target, observedHead, nicknameProjectionTTL.String()); err != nil {
		return fmt.Errorf("write negative query marker: %w", err)
	}

	if err := s.boundNegativeQueries(ctx, tx, roomID); err != nil {
		return fmt.Errorf("bound negative query markers: %w", err)
	}

	return nil
}

func (s *PostgresNicknameProjectionStore) boundNegativeQueries(ctx context.Context, tx *sql.Tx, roomID string) error {
	if _, err := tx.ExecContext(ctx, queryPurgeExpiredNegative, roomID); err != nil {
		return fmt.Errorf("purge expired negative markers: %w", err)
	}

	if _, err := tx.ExecContext(ctx, queryCapNegativeQueries, roomID, nicknameNegativeQueryRoomCap); err != nil {
		return fmt.Errorf("cap negative markers per room: %w", err)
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

	tx, err := s.db.BeginTx(ctx, nil)
	if err != nil {
		return fmt.Errorf("begin advance projection head: %w", err)
	}

	committed := false

	defer func() {
		if !committed {
			_ = tx.Rollback()
		}
	}()

	if _, err = tx.ExecContext(ctx, queryAdvanceProjectionHead, roomID, sourceLogID); err != nil {
		return fmt.Errorf("advance projection head: %w", err)
	}

	if _, err = tx.ExecContext(ctx, queryDeleteNegativeQueriesByRoom, roomID); err != nil {
		return fmt.Errorf("clear projection negatives on advance: %w", err)
	}

	if err = tx.Commit(); err != nil {
		return fmt.Errorf("commit advance projection head: %w", err)
	}

	committed = true

	return nil
}

func projectionEventSourceLogID(roomID, userID string, idx int, entry chatstats.NicknameHistoryEntry) int64 {
	h := int64(idx + 1)

	for _, r := range roomID + ":" + userID {
		h = h*31 + int64(r)
	}

	h = h*31 + entry.Timestamp

	// -h는 h == math.MinInt64에서 여전히 음수다.
	return h & math.MaxInt64
}
