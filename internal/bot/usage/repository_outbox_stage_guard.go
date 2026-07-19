package usage

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
)

// CheckSessionReplyAllowed는 generation 전에 pending/완료된 deletion을 fail-closed로 차단한다.
// 일반 ask 경로는 managed session ask lock을 보유하고, StageReply도 advisory lock 아래 다시 확인한다.
func (r *Repository) CheckSessionReplyAllowed(ctx context.Context, sessionID string) error {
	if sessionID == "" {
		return nil
	}

	if r == nil || r.db == nil {
		return errors.New("usage repository unavailable")
	}

	var deletionState string

	err := r.db.QueryRowContext(ctx, queryLoadSessionDeletionState, sessionID).Scan(&deletionState)
	if err != nil && !errors.Is(err, sql.ErrNoRows) {
		return fmt.Errorf("read question reply session deletion: %w", err)
	}

	switch deletionState {
	case "deleting":
		return ErrSessionDeletionInProgress
	case "deleted":
		return ErrSessionDeleted
	}

	return nil
}

func guardSessionReplyStage(ctx context.Context, tx *sql.Tx, sessionID string) error {
	if sessionID == "" {
		return nil
	}

	if _, err := tx.ExecContext(ctx, queryLockSession, sessionID); err != nil {
		return fmt.Errorf("lock staged question reply session: %w", err)
	}

	var deletionState string

	err := tx.QueryRowContext(ctx, queryLoadSessionDeletionState, sessionID).Scan(&deletionState)
	if err != nil && !errors.Is(err, sql.ErrNoRows) {
		return fmt.Errorf("read staged question reply session deletion: %w", err)
	}

	if deletionState == "deleting" {
		return ErrSessionDeletionInProgress
	}

	return nil
}
