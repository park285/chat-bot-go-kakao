package mentioninbox

import (
	"context"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func (repository *StateRepository) Prune(ctx context.Context, before time.Time, batchSize int) (PruneResult, error) {
	if repository == nil || repository.db == nil {
		return PruneResult{}, nil
	}

	if batchSize <= 0 {
		return PruneResult{}, fmt.Errorf("mention inbox prune batch size must be > 0, got %d", batchSize)
	}

	now := time.Now().UTC()

	before = before.UTC()

	result := PruneResult{}

	expired, err := drainPruneBatches(ctx, batchSize, func() (int64, error) {
		expired, execErr := repository.pruneBatch(ctx, expirePendingSQL, before.UnixMilli(), batchSize, now.UnixMilli())
		if execErr != nil {
			return 0, fmt.Errorf("expire pending mention inbox items: %w", execErr)
		}

		return expired, nil
	})

	result.ExpiredPending = expired

	if err != nil {
		return result, fmt.Errorf("drain expired pending batches: %w", err)
	}

	deletedItems, err := drainPruneBatches(ctx, batchSize, func() (int64, error) {
		deleted, execErr := repository.pruneBatch(ctx, deleteTerminalItemsSQL, before.UnixMilli(), batchSize)
		if execErr != nil {
			return 0, fmt.Errorf("delete terminal mention inbox items: %w", execErr)
		}

		return deleted, nil
	})

	result.DeletedItems = deletedItems

	if err != nil {
		return result, fmt.Errorf("drain terminal item batches: %w", err)
	}

	deletedClaims, err := drainPruneBatches(ctx, batchSize, func() (int64, error) {
		deleted, execErr := repository.pruneBatch(ctx, deleteDeliveredClaimsSQL, before.UnixMilli(), batchSize)
		if execErr != nil {
			return 0, fmt.Errorf("delete delivered mention digest claims: %w", execErr)
		}

		return deleted, nil
	})

	result.DeletedClaims = deletedClaims

	if err != nil {
		return result, fmt.Errorf("drain terminal claim batches: %w", err)
	}

	if result.ExpiredPending > 0 {
		repository.metrics.ObserveMentionInboxResolve(ResolutionExpired, int(result.ExpiredPending))
	}

	pending, err := repository.CountPending(ctx)
	if err != nil {
		return result, fmt.Errorf("refresh pending item count: %w", err)
	}

	result.Pending = pending
	repository.metrics.SetMentionDigestPending(pending)

	return result, nil
}

func drainPruneBatches(ctx context.Context, batchSize int, execute func() (int64, error)) (int64, error) {
	const batchPause = 50 * time.Millisecond

	var total int64

	for {
		if err := ctx.Err(); err != nil {
			return total, fmt.Errorf("mention inbox prune canceled: %w", err)
		}

		affected, err := execute()
		if err != nil {
			return total, fmt.Errorf("execute prune batch: %w", err)
		}

		total += affected
		if affected < int64(batchSize) {
			return total, nil
		}

		select {
		case <-ctx.Done():
			return total, fmt.Errorf("mention inbox prune canceled: %w", ctx.Err())
		case <-time.After(batchPause):
		}
	}
}

func (repository *StateRepository) CountPending(ctx context.Context) (int, error) {
	if repository == nil || repository.db == nil {
		return 0, nil
	}

	var count int

	if err := repository.db.Reader().QueryRowContext(ctx, countPendingSQL).Scan(&count); err != nil {
		return 0, fmt.Errorf("count pending mention inbox items: %w", err)
	}

	return count, nil
}

func (repository *StateRepository) pruneBatch(ctx context.Context, statement string, args ...any) (int64, error) {
	var affected int64

	err := statedb.Write(ctx, repository.db, func(tx *statedb.Tx) error {
		var execErr error

		affected, execErr = execCount(ctx, tx, statement, args...)

		return execErr
	})
	if err != nil {
		return 0, fmt.Errorf("prune batch: %w", err)
	}

	return affected, nil
}
