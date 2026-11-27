package usage

import (
	"context"
	"database/sql"
	"errors"
	"fmt"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func (r *Repository) CheckSessionReplyAllowed(ctx context.Context, sessionID string) error {
	if sessionID == "" {
		return nil
	}

	if r == nil || r.db == nil {
		return errors.New("usage repository unavailable")
	}

	var deletionState string

	err := r.db.Reader().QueryRowContext(ctx, loadSessionDeletionStateSQL, sessionID).Scan(&deletionState)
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

func guardSessionReplyStage(ctx context.Context, tx *statedb.Tx, sessionID string) error {
	if sessionID == "" {
		return nil
	}

	var deletionState string

	err := tx.QueryRowContext(ctx, loadSessionDeletionStateSQL, sessionID).Scan(&deletionState)
	if err != nil && !errors.Is(err, sql.ErrNoRows) {
		return fmt.Errorf("read staged question reply session deletion: %w", err)
	}

	if deletionState == "deleting" {
		return ErrSessionDeletionInProgress
	}

	return nil
}
