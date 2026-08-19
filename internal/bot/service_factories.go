package bot

import (
	"context"

	"github.com/park285/shared-go/pkg/workerpool"
)

func newCommandPool(opts *Options) (managedTaskQueue, error) {
	return workerpool.NewManagedPool(workerpool.ManagedConfig{
		Workers:             opts.CommandWorkers,
		QueueSize:           opts.CommandQueueSize,
		FinalizeTimeout:     opts.CommandCleanupTimeout,
		FinalizeConcurrency: opts.CommandFinalizeConcurrency,
		FinalizeQueueSize:   opts.CommandFinalizeCapacity,
	})
}

func newDrawPool(opts *Options) (managedTaskQueue, error) {
	return workerpool.NewManagedPool(workerpool.ManagedConfig{
		Workers:             opts.DrawWorkers,
		QueueSize:           opts.DrawQueueSize,
		FinalizeTimeout:     opts.DrawCleanupTimeout,
		FinalizeConcurrency: opts.DrawFinalizeConcurrency,
		FinalizeQueueSize:   opts.DrawFinalizeCapacity,
	})
}

func newChatSummaryPool(opts *Options) (managedTaskQueue, error) {
	return workerpool.NewManagedPool(workerpool.ManagedConfig{
		Workers:             opts.ChatSummaryWorkers,
		QueueSize:           opts.ChatSummaryQueueSize,
		FinalizeTimeout:     opts.ChatSummaryCleanupTimeout,
		FinalizeConcurrency: opts.ChatSummaryFinalizeConcurrency,
		FinalizeQueueSize:   opts.ChatSummaryFinalizeCapacity,
	})
}

func closeManagedTaskQueue(pool managedTaskQueue) {
	if pool != nil {
		_ = pool.CloseContext(context.Background())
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
