package usage

import (
	"context"
	"errors"
	"fmt"
	"time"
)

func (r *Repository) PruneBefore(ctx context.Context, before time.Time, limit int) (int64, error) {
	if before.IsZero() {
		return 0, errors.New("prune boundary is required")
	}

	if limit < 1 || limit > MaxPruneBatch {
		return 0, fmt.Errorf("prune limit must be between 1 and %d", MaxPruneBatch)
	}

	if r == nil || r.db == nil {
		return 0, errors.New("usage repository unavailable")
	}

	outboxResult, err := r.db.ExecContext(ctx, queryPruneRepliesBefore, before.UTC(), limit)
	if err != nil {
		return 0, fmt.Errorf("prune staged question replies: %w", err)
	}

	outboxDeleted, err := outboxResult.RowsAffected()
	if err != nil {
		return 0, fmt.Errorf("read pruned question reply count: %w", err)
	}

	turnResult, err := r.db.ExecContext(ctx, queryPruneSessionTurnsBefore, before.UTC(), limit)
	if err != nil {
		return 0, fmt.Errorf("prune session turn applications: %w", err)
	}

	turnsDeleted, err := turnResult.RowsAffected()
	if err != nil {
		return 0, fmt.Errorf("read pruned session turn application count: %w", err)
	}

	tombstoneResult, err := r.db.ExecContext(ctx, queryPruneSessionDeletionsBefore, before.UTC(), limit)
	if err != nil {
		return 0, fmt.Errorf("prune session deletion tombstones: %w", err)
	}

	tombstonesDeleted, err := tombstoneResult.RowsAffected()
	if err != nil {
		return 0, fmt.Errorf("read pruned session deletion tombstone count: %w", err)
	}

	result, err := r.db.ExecContext(ctx, queryPruneBefore, kstDate(before), limit)
	if err != nil {
		return 0, fmt.Errorf("prune AI usage: %w", err)
	}

	deleted, err := result.RowsAffected()
	if err != nil {
		return 0, fmt.Errorf("read pruned AI usage count: %w", err)
	}

	return max(deleted, outboxDeleted, turnsDeleted, tombstonesDeleted), nil
}
