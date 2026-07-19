package agentmemory

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/jackc/pgx/v5"
)

func (s *Store) CaptureCompleted(ctx context.Context, captureID string) (bool, error) {
	captureID = strings.TrimSpace(captureID)

	if s == nil || s.pool == nil {
		return false, errors.New("agentmemory store unavailable")
	}

	if captureID == "" {
		return false, errors.New("memory capture id is required")
	}

	var completed bool

	if err := s.pool.QueryRow(ctx, queryCaptureCompleted, captureID).Scan(&completed); err != nil {
		return false, fmt.Errorf("check memory capture completion: %w", err)
	}

	return completed, nil
}

// ApplyCapture는 capture 완료 marker와 모든 memory row를 한 transaction에서 적용한다.
// 반환값이 false이면 같은 capture가 이미 완료되어 입력 records를 적용하지 않은 것이다.
//
//nolint:wsl_v5 // transaction claim, row 적용, commit 순서를 인접하게 유지한다.
func (s *Store) ApplyCapture(ctx context.Context, captureID string, scope Scope, records []Record) (bool, error) {
	if s == nil || s.pool == nil {
		return false, errors.New("agentmemory store unavailable")
	}

	captureID = strings.TrimSpace(captureID)
	scope = Scope{RoomID: strings.TrimSpace(scope.RoomID), UserID: strings.TrimSpace(scope.UserID), ThreadID: strings.TrimSpace(scope.ThreadID)}
	if captureID == "" || scope.Key() == "" || scope.RoomID == "" {
		return false, errors.New("capture id and owner scope are required")
	}

	normalized, tags, err := normalizeCaptureRecords(records, scope, time.Now().UTC())
	if err != nil {
		return false, fmt.Errorf("normalize memory capture records: %w", err)
	}

	tx, err := s.pool.Begin(ctx)
	if err != nil {
		return false, fmt.Errorf("begin memory capture application: %w", err)
	}
	defer func() { _ = tx.Rollback(ctx) }()

	var insertedID string
	err = tx.QueryRow(ctx, queryInsertCaptureRun,
		captureID, scope.Key(), scope.RoomID, scope.UserID, scope.ThreadID, len(normalized),
	).Scan(&insertedID)
	if errors.Is(err, pgx.ErrNoRows) {
		return false, nil
	}
	if err != nil {
		return false, fmt.Errorf("insert memory capture run: %w", err)
	}

	for i := range normalized {
		var returnedID string
		if err := tx.QueryRow(ctx, queryUpsertMemory, upsertArgs(normalized[i], tags[i])...).Scan(&returnedID); err != nil {
			if errors.Is(err, pgx.ErrNoRows) {
				return false, fmt.Errorf("apply memory capture record %d: %w", i, ErrMemoryOwnershipConflict)
			}

			return false, fmt.Errorf("apply memory capture record %d: %w", i, err)
		}
		if returnedID != normalized[i].ID {
			return false, fmt.Errorf("apply memory capture record %d returned id %q, want %q", i, returnedID, normalized[i].ID)
		}
	}

	if err := tx.Commit(ctx); err != nil {
		return false, fmt.Errorf("commit memory capture application: %w", err)
	}

	return true, nil
}

//nolint:wsl_v5 // record 정규화와 owner 검증을 한 loop에서 수행한다.
func normalizeCaptureRecords(records []Record, scope Scope, now time.Time) ([]Record, [][]byte, error) {
	normalized := make([]Record, 0, len(records))
	tags := make([][]byte, 0, len(records))

	for i := range records {
		record, encodedTags, err := normalizeRecord(records[i], now)
		if err != nil {
			return nil, nil, fmt.Errorf("normalize memory capture record %d: %w", i, err)
		}
		if record.ScopeKey != scope.Key() || record.RoomID != scope.RoomID || record.UserID != scope.UserID || record.ThreadID != scope.ThreadID {
			return nil, nil, fmt.Errorf("memory capture record %d owner does not match capture scope", i)
		}

		normalized = append(normalized, record)
		tags = append(tags, encodedTags)
	}

	return normalized, tags, nil
}
