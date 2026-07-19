package usage

import (
	"context"
	"errors"
	"fmt"
	"strings"
)

// ClearReply는 delivered reply를 body가 제거된 durable finalized tombstone으로 전이한다.
//
//nolint:wsl_v5,nlreturn // 입력 검증 뒤 terminal 전이 결과를 확인한다.
func (r *Repository) ClearReply(ctx context.Context, canonicalMessageID string) error {
	canonicalMessageID = strings.TrimSpace(canonicalMessageID)
	if canonicalMessageID == "" || r == nil || r.db == nil {
		return errors.New("canonical identity and repository are required")
	}
	result, err := r.db.ExecContext(ctx, queryClearReply, canonicalMessageID)
	if err != nil {
		return fmt.Errorf("finalize delivered question reply: %w", err)
	}
	updated, err := result.RowsAffected()
	if err != nil {
		return fmt.Errorf("read finalized question reply count: %w", err)
	}
	if updated != 1 {
		return errors.New("finalize question reply: delivered reply is missing")
	}
	return nil
}

// PrepareSessionDeletion은 outbox를 변경하지 않고 managed session의 삭제 차단 상태만 준비한다.
func (r *Repository) PrepareSessionDeletion(ctx context.Context, sessionID string) error {
	updated, err := r.mutateSessionDeletion(ctx, sessionID, queryPrepareSessionDeletion, "prepare session deletion")
	if err != nil {
		return fmt.Errorf("prepare session deletion: %w", err)
	}

	if updated != 1 {
		return errors.New("prepare session deletion: tombstone was not persisted")
	}

	return nil
}

// CommitSessionDeletion은 Catalog 삭제가 확인된 뒤 outbox scrub과 deleted 전이를 원자적으로 확정한다.
//
//nolint:wsl_v5 // session별 advisory lock과 삭제 commit을 같은 transaction에 둔다.
func (r *Repository) CommitSessionDeletion(ctx context.Context, sessionID string) error {
	sessionID = strings.TrimSpace(sessionID)
	if sessionID == "" {
		return errors.New("session id is required")
	}
	if r == nil || r.db == nil {
		return errors.New("usage repository unavailable")
	}

	tx, err := r.db.BeginTx(ctx, nil)
	if err != nil {
		return fmt.Errorf("begin commit session deletion: %w", err)
	}
	defer func() { _ = tx.Rollback() }()

	if _, err = tx.ExecContext(ctx, queryLockSession, sessionID); err != nil {
		return fmt.Errorf("lock commit session deletion: %w", err)
	}

	var committed int

	if err = tx.QueryRowContext(ctx, queryCommitSessionDeletion, sessionID).Scan(&committed); err != nil {
		return fmt.Errorf("commit session replies: %w", err)
	}
	if committed != 1 {
		return errors.New("commit session deletion: deletion tombstone is missing")
	}
	if err = tx.Commit(); err != nil {
		return fmt.Errorf("commit session deletion transaction: %w", err)
	}

	return nil
}

// AbortSessionDeletion은 Catalog에 대상이 남아 있음이 확인된 삭제의 pending tombstone만 제거한다.
func (r *Repository) AbortSessionDeletion(ctx context.Context, sessionID string) error {
	_, err := r.mutateSessionDeletion(ctx, sessionID, queryAbortSessionDeletion, "abort session deletion")
	if err != nil {
		return fmt.Errorf("abort session deletion: %w", err)
	}

	return nil
}

//nolint:wsl_v5 // session별 advisory lock과 mutation commit을 같은 transaction에 둔다.
func (r *Repository) mutateSessionDeletion(ctx context.Context, sessionID, query, operation string) (int64, error) {
	sessionID = strings.TrimSpace(sessionID)
	if sessionID == "" {
		return 0, errors.New("session id is required")
	}
	if r == nil || r.db == nil {
		return 0, errors.New("usage repository unavailable")
	}
	tx, err := r.db.BeginTx(ctx, nil)
	if err != nil {
		return 0, fmt.Errorf("begin %s: %w", operation, err)
	}
	defer func() { _ = tx.Rollback() }()
	if _, err = tx.ExecContext(ctx, queryLockSession, sessionID); err != nil {
		return 0, fmt.Errorf("lock %s: %w", operation, err)
	}
	result, err := tx.ExecContext(ctx, query, sessionID)
	if err != nil {
		return 0, fmt.Errorf("%s: %w", operation, err)
	}
	updated, err := result.RowsAffected()
	if err != nil {
		return 0, fmt.Errorf("read %s count: %w", operation, err)
	}
	if err := tx.Commit(); err != nil {
		return 0, fmt.Errorf("commit %s: %w", operation, err)
	}

	return updated, nil
}
