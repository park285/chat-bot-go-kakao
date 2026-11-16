package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"
)

type PruneLoop struct {
	repository *PostgresRepository
	retention  time.Duration
	interval   time.Duration
	batchSize  int
	log        *slog.Logger
}

func NewPruneLoop(
	repository *PostgresRepository,
	retention, interval time.Duration,
	batchSize int,
	logger *slog.Logger,
) (PruneLoop, error) {
	switch {
	case repository == nil || repository.pool == nil:
		return PruneLoop{}, errors.New("mention inbox prune repository requires a postgres pool")
	case retention <= 0:
		return PruneLoop{}, fmt.Errorf("mention inbox prune retention must be > 0, got %s", retention)
	case interval <= 0:
		return PruneLoop{}, fmt.Errorf("mention inbox prune interval must be > 0, got %s", interval)
	case batchSize < 1:
		return PruneLoop{}, fmt.Errorf("mention inbox prune batch size must be > 0, got %d", batchSize)
	}

	return PruneLoop{
		repository: repository,
		retention:  retention,
		interval:   interval,
		batchSize:  batchSize,
		log:        logger,
	}, nil
}

func (loop PruneLoop) Run(ctx context.Context) {
	logger := loop.logger()
	logger.Info(
		"mention_inbox_prune_started",
		slog.Duration("retention", loop.retention),
		slog.Duration("interval", loop.interval),
		slog.Int("batch_size", loop.batchSize),
	)

	// 재기동 주기가 interval보다 짧아도 보존 기간이 지난 행이 남지 않게 기동 직후 한 번 정리한다.
	loop.pruneOnce(ctx)

	ticker := time.NewTicker(loop.interval)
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
	result, err := loop.repository.Prune(ctx, time.Now().UTC().Add(-loop.retention), loop.batchSize)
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

func (loop PruneLoop) logger() *slog.Logger {
	if loop.log != nil {
		return loop.log
	}

	return slog.Default()
}
