package usage

import (
	"context"
	"errors"
	"fmt"

	"github.com/jackc/pgx/v5"
)

func (r *Repository) CheckSessionReplyAllowed(ctx context.Context, sessionID string) error {
	if sessionID == "" {
		return nil
	}

	if r == nil || r.db == nil {
		return errors.New("usage repository unavailable")
	}

	var deletionState string

	err := r.db.QueryRow(ctx, loadSessionDeletionStateSQL, sessionID).Scan(&deletionState)
	if err != nil && !errors.Is(err, pgx.ErrNoRows) {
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

func guardSessionReplyStage(ctx context.Context, tx pgx.Tx, sessionID string) error {
	if sessionID == "" {
		return nil
	}

	if _, err := tx.Exec(ctx, lockSessionSQL, sessionID); err != nil {
		return fmt.Errorf("lock staged question reply session: %w", err)
	}

	var deletionState string

	err := tx.QueryRow(ctx, loadSessionDeletionStateSQL, sessionID).Scan(&deletionState)
	if err != nil && !errors.Is(err, pgx.ErrNoRows) {
		return fmt.Errorf("read staged question reply session deletion: %w", err)
	}

	if deletionState == "deleting" {
		return ErrSessionDeletionInProgress
	}

	return nil
}
