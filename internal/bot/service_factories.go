package bot

import (
	"context"
	"fmt"
	"log/slog"

	"github.com/park285/shared-go/v2/pkg/workerpool"
)

func newCommandPool(opts *Options) (managedTaskQueue, error) {
	pool, err := workerpool.NewManagedPool(workerpool.ManagedConfig{
		Workers:             opts.CommandWorkers,
		QueueSize:           opts.CommandQueueSize,
		FinalizeTimeout:     opts.CommandCleanupTimeout,
		FinalizeConcurrency: opts.CommandFinalizeConcurrency,
		FinalizeQueueSize:   opts.CommandFinalizeCapacity,
	})
	if err != nil {
		return nil, fmt.Errorf("create command managed pool: %w", err)
	}

	return pool, nil
}

func newDrawPool(opts *Options) (managedTaskQueue, error) {
	if !opts.DrawEnabled {
		return nil, nil //nolint:nilnil // 비활성 draw는 executor와 admission 큐를 만들지 않는다.
	}

	pool, err := workerpool.NewManagedPool(workerpool.ManagedConfig{
		Workers:             opts.DrawWorkers,
		QueueSize:           opts.DrawQueueSize,
		FinalizeTimeout:     opts.DrawCleanupTimeout,
		FinalizeConcurrency: opts.DrawFinalizeConcurrency,
		FinalizeQueueSize:   opts.DrawFinalizeCapacity,
	})
	if err != nil {
		return nil, fmt.Errorf("create draw managed pool: %w", err)
	}

	return pool, nil
}

func newChatSummaryPool(opts *Options) (managedTaskQueue, error) {
	pool, err := workerpool.NewManagedPool(workerpool.ManagedConfig{
		Workers:             opts.ChatSummaryWorkers,
		QueueSize:           opts.ChatSummaryQueueSize,
		FinalizeTimeout:     opts.ChatSummaryCleanupTimeout,
		FinalizeConcurrency: opts.ChatSummaryFinalizeConcurrency,
		FinalizeQueueSize:   opts.ChatSummaryFinalizeCapacity,
	})
	if err != nil {
		return nil, fmt.Errorf("create chat summary managed pool: %w", err)
	}

	return pool, nil
}

func closeManagedTaskQueue(pool managedTaskQueue, name string, logger *slog.Logger) {
	if pool == nil {
		return
	}

	if err := pool.CloseContext(context.Background()); err != nil && logger != nil {
		logger.Warn("worker_pool_close_failed", slog.String("pool", name), slog.Any("error", err))
	}
}

func resolveStreamGenerator(g generator) streamGenerator {
	if impl, ok := g.(streamGenerator); ok {
		return impl
	}

	return nil
}

func defaultSessionMaxListSize(n int) int {
	if n <= 0 {
		return 20
	}

	return n
}

func defaultSessionMaxCount(n int) int {
	if n <= 0 {
		return 50
	}

	return n
}

func defaultSessionMaxPinned(n int) int {
	if n <= 0 {
		return 10
	}

	return n
}
