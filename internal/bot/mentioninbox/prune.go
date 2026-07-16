package mentioninbox

import (
	"context"
	"log/slog"
	"time"
)

type PruneLoop struct {
	Repository *PostgresRepository
	Retention  time.Duration
	Interval   time.Duration
	BatchSize  int
	Logger     *slog.Logger
}

func (loop PruneLoop) Run(ctx context.Context) {
	if loop.Repository == nil || loop.Retention <= 0 || loop.Interval <= 0 {
		return
	}

	logger := loop.logger()
	logger.Info(
		"mention_inbox_prune_started",
		slog.Duration("retention", loop.Retention),
		slog.Duration("interval", loop.Interval),
		slog.Int("batch_size", loop.effectiveBatchSize()),
	)

	ticker := time.NewTicker(loop.Interval)
	defer ticker.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-ticker.C:
			loop.pruneOnce(ctx)
		}
	}
}

func (loop PruneLoop) pruneOnce(ctx context.Context) {
	result, err := loop.Repository.Prune(ctx, time.Now().UTC().Add(-loop.Retention), loop.effectiveBatchSize())
	if err != nil {
		loop.logger().Warn("mention_inbox_prune_failed", slog.Any("error", err))

		return
	}

	if result.ExpiredPending == 0 && result.DeletedItems == 0 && result.DeletedClaims == 0 {
		return
	}

	loop.logger().Info(
		"mention_inbox_prune_finished",
		slog.Int64("expired_pending", result.ExpiredPending),
		slog.Int64("deleted_items", result.DeletedItems),
		slog.Int64("deleted_claims", result.DeletedClaims),
	)
}

func (loop PruneLoop) effectiveBatchSize() int {
	if loop.BatchSize <= 0 {
		return DefaultPruneBatch
	}

	return loop.BatchSize
}

func (loop PruneLoop) logger() *slog.Logger {
	if loop.Logger != nil {
		return loop.Logger
	}

	return slog.Default()
}
