package agentmemory

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"
)

const DefaultPruneBatchSize = 500

const MinPruneRetention = 24 * time.Hour

const pruneBatchPause = 50 * time.Millisecond

const pruneExpiredSQL = `
	DELETE FROM memories
	WHERE id IN (
		SELECT id FROM memories
		WHERE updated_at < $1
		ORDER BY updated_at
		LIMIT $2
	)
`

func (s *Store) PruneExpired(ctx context.Context, cutoff time.Time, batchSize int) (int, error) {
	if s == nil || s.pool == nil {
		return 0, errors.New("agentmemory store unavailable")
	}

	if batchSize <= 0 {
		batchSize = DefaultPruneBatchSize
	}

	total := 0

	for {
		if err := ctx.Err(); err != nil {
			return total, fmt.Errorf("prune expired memories canceled: %w", err)
		}

		tag, err := s.pool.Exec(ctx, pruneExpiredSQL, cutoff, batchSize)
		if err != nil {
			return total, fmt.Errorf("prune expired memories: %w", err)
		}

		affected := int(tag.RowsAffected())

		total += affected

		if affected < batchSize {
			break
		}

		select {
		case <-ctx.Done():
			return total, fmt.Errorf("prune expired memories canceled: %w", ctx.Err())
		case <-time.After(pruneBatchPause):
		}
	}

	return total, nil
}

type PruneMetrics interface {
	ObserveAgentMemoryPruned(count int)
	ObserveAgentMemoryPruneFailure()
}

type PruneLoop struct {
	Store     *Store
	Retention time.Duration
	Interval  time.Duration
	BatchSize int
	Metrics   PruneMetrics
	Logger    *slog.Logger
}

func (l PruneLoop) Run(ctx context.Context) {
	if l.Interval <= 0 || l.Retention <= 0 || l.Store == nil {
		return
	}

	configured := l.Retention

	l.Retention = clampPruneRetention(configured)

	if l.Retention != configured {
		l.logger().Warn("agent_memory_prune_retention_clamped",
			slog.Duration("configured", configured),
			slog.Duration("effective", l.Retention),
			slog.Duration("minimum", MinPruneRetention),
		)
	}

	l.logger().Info("agent_memory_prune_started",
		slog.Duration("retention", l.Retention),
		slog.Duration("interval", l.Interval),
		slog.Int("batch_size", l.effectiveBatchSize()),
	)

	ticker := time.NewTicker(l.Interval)
	defer ticker.Stop()

	for {
		select {
		case <-ctx.Done():
			return
		case <-ticker.C:
			l.pruneOnce(ctx)
		}
	}
}

func (l PruneLoop) pruneOnce(ctx context.Context) {
	cutoff := time.Now().UTC().Add(-l.Retention)

	pruned, err := l.Store.PruneExpired(ctx, cutoff, l.BatchSize)
	if err != nil {
		l.observePruneFailure()

		l.logger().Warn("agent_memory_prune_failed", slog.Any("error", err))

		return
	}

	if pruned > 0 {
		l.observePruned(pruned)

		l.logger().Info("agent_memory_prune_finished", slog.Int("pruned", pruned))
	}
}

func (l PruneLoop) observePruned(count int) {
	if l.Metrics != nil {
		l.Metrics.ObserveAgentMemoryPruned(count)
	}
}

func (l PruneLoop) observePruneFailure() {
	if l.Metrics != nil {
		l.Metrics.ObserveAgentMemoryPruneFailure()
	}
}

func (l PruneLoop) logger() *slog.Logger {
	if l.Logger != nil {
		return l.Logger
	}

	return slog.Default()
}

func (l PruneLoop) effectiveBatchSize() int {
	if l.BatchSize <= 0 {
		return DefaultPruneBatchSize
	}

	return l.BatchSize
}

func clampPruneRetention(retention time.Duration) time.Duration {
	if retention > 0 && retention < MinPruneRetention {
		return MinPruneRetention
	}

	return retention
}
