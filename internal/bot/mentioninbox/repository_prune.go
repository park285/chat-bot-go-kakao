package mentioninbox

import (
	"context"
	"fmt"
	"time"

	"github.com/park285/shared-go/postgres/pgxdb"
)

func (repository *PostgresRepository) Prune(ctx context.Context, before time.Time, batchSize int) (PruneResult, error) {
	if repository == nil || repository.pool == nil {
		return PruneResult{}, nil
	}

	if batchSize <= 0 {
		return PruneResult{}, fmt.Errorf("mention inbox prune batch size must be > 0, got %d", batchSize)
	}

	now := time.Now().UTC()

	before = before.UTC()

	result := PruneResult{}

	expired, err := drainPruneBatches(ctx, batchSize, func() (int64, error) {
		tag, execErr := pgxdb.Exec(ctx, repository.pool, expirePendingSQL, before, batchSize, now)
		if execErr != nil {
			return 0, fmt.Errorf("expire pending mention inbox items: %w", execErr)
		}

		return tag.RowsAffected(), nil
	})

	result.ExpiredPending = expired

	if err != nil {
		return result, fmt.Errorf("drain expired pending batches: %w", err)
	}

	deletedItems, err := drainPruneBatches(ctx, batchSize, func() (int64, error) {
		tag, execErr := pgxdb.Exec(ctx, repository.pool, deleteTerminalItemsSQL, before, batchSize)
		if execErr != nil {
			return 0, fmt.Errorf("delete terminal mention inbox items: %w", execErr)
		}

		return tag.RowsAffected(), nil
	})

	result.DeletedItems = deletedItems

	if err != nil {
		return result, fmt.Errorf("drain terminal item batches: %w", err)
	}

	deletedClaims, err := drainPruneBatches(ctx, batchSize, func() (int64, error) {
		tag, execErr := pgxdb.Exec(ctx, repository.pool, deleteDeliveredClaimsSQL, before, batchSize)
		if execErr != nil {
			return 0, fmt.Errorf("delete delivered mention digest claims: %w", execErr)
		}

		return tag.RowsAffected(), nil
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

func (repository *PostgresRepository) CountPending(ctx context.Context) (int, error) {
	if repository == nil || repository.pool == nil {
		return 0, nil
	}

	var count int

	if err := pgxdb.QueryRow(ctx, repository.pool, countPendingSQL).Scan(&count); err != nil {
		return 0, fmt.Errorf("count pending mention inbox items: %w", err)
	}

	return count, nil
}
