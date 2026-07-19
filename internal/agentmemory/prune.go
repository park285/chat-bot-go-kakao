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

		tag, err := s.pool.Exec(ctx, queryPruneExpiredMemories, cutoff, batchSize)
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

//nolint:wsl_v5 // bounded delete loop의 종료 조건을 기존 memory prune과 동일하게 유지한다.
func (s *Store) PruneCaptureRuns(ctx context.Context, cutoff time.Time, batchSize int) (int, error) {
	if s == nil || s.pool == nil {
		return 0, errors.New("agentmemory store unavailable")
	}
	if batchSize <= 0 {
		batchSize = DefaultPruneBatchSize
	}

	total := 0
	for {
		if err := ctx.Err(); err != nil {
			return total, fmt.Errorf("prune memory capture runs canceled: %w", err)
		}

		tag, err := s.pool.Exec(ctx, queryPruneCaptureRuns, cutoff, batchSize)
		if err != nil {
			return total, fmt.Errorf("prune memory capture runs: %w", err)
		}

		affected := int(tag.RowsAffected())
		total += affected
		if affected < batchSize {
			return total, nil
		}

		select {
		case <-ctx.Done():
			return total, fmt.Errorf("prune memory capture runs canceled: %w", ctx.Err())
		case <-time.After(pruneBatchPause):
		}
	}
}

type PruneMetrics interface {
	ObserveAgentMemoryPruned(count int)
	ObserveAgentMemoryPruneFailure()
}

type pruneStoreBackend interface {
	PruneExpired(ctx context.Context, cutoff time.Time, batchSize int) (int, error)
	PruneCaptureRuns(ctx context.Context, cutoff time.Time, batchSize int) (int, error)
}

type PruneLoop struct {
	Store               *Store
	Retention           time.Duration
	CaptureRunRetention time.Duration
	Interval            time.Duration
	BatchSize           int
	Metrics             PruneMetrics
	Logger              *slog.Logger
	backend             pruneStoreBackend
}

func (l PruneLoop) Run(ctx context.Context) {
	if l.Interval <= 0 || l.effectiveStore() == nil || (l.Retention <= 0 && l.CaptureRunRetention <= 0) {
		return
	}

	configuredMemoryRetention := l.Retention

	l.Retention = clampPruneRetention(configuredMemoryRetention)

	if l.Retention != configuredMemoryRetention {
		l.logger().Warn("agent_memory_prune_retention_clamped",
			slog.Duration("configured", configuredMemoryRetention),
			slog.Duration("effective", l.Retention),
			slog.Duration("minimum", MinPruneRetention),
		)
	}

	configuredCaptureRunRetention := l.CaptureRunRetention

	l.CaptureRunRetention = clampPruneRetention(configuredCaptureRunRetention)

	if l.CaptureRunRetention != configuredCaptureRunRetention {
		l.logger().Warn("memory_capture_run_prune_retention_clamped",
			slog.Duration("configured", configuredCaptureRunRetention),
			slog.Duration("effective", l.CaptureRunRetention),
			slog.Duration("minimum", MinPruneRetention),
		)
	}

	l.logger().Info("agent_memory_prune_started",
		slog.Duration("retention", l.Retention),
		slog.Duration("capture_run_retention", l.CaptureRunRetention),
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
	now := time.Now().UTC()
	pruned := 0
	store := l.effectiveStore()

	if store == nil {
		return
	}

	if l.Retention > 0 {
		memoryPruned, err := store.PruneExpired(ctx, now.Add(-l.Retention), l.BatchSize)
		if err != nil {
			l.observePruneFailure()
			l.logger().Warn("agent_memory_prune_failed", slog.Any("error", err))
		} else {
			pruned += memoryPruned
		}
	}

	if l.CaptureRunRetention > 0 {
		capturePruned, captureErr := store.PruneCaptureRuns(ctx, now.Add(-l.CaptureRunRetention), l.BatchSize)
		if captureErr != nil {
			l.observePruneFailure()
			l.logger().Warn("memory_capture_run_prune_failed", slog.Any("error", captureErr))
		} else {
			pruned += capturePruned
		}
	}

	if pruned > 0 {
		l.observePruned(pruned)

		l.logger().Info("agent_memory_prune_finished", slog.Int("pruned", pruned))
	}
}

func (l PruneLoop) effectiveStore() pruneStoreBackend {
	if l.backend != nil {
		return l.backend
	}

	if l.Store == nil {
		return nil
	}

	return l.Store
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
