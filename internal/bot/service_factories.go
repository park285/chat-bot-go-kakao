package bot

import "github.com/park285/shared-go/pkg/workerpool"

func newCommandPool(opts *Options) managedTaskQueue {
	return workerpool.NewManaged(workerpool.ManagedConfig{
		Workers:         opts.CommandWorkers,
		QueueSize:       opts.CommandQueueSize,
		FinalizeTimeout: opts.CommandCleanupTimeout,
	})
}

func newDrawPool(opts *Options) managedTaskQueue {
	return workerpool.NewManaged(workerpool.ManagedConfig{
		Workers:         opts.DrawWorkers,
		QueueSize:       opts.DrawQueueSize,
		FinalizeTimeout: opts.DrawCleanupTimeout,
	})
}

func newChatSummaryPool(opts *Options) managedTaskQueue {
	return workerpool.NewManaged(workerpool.ManagedConfig{
		Workers:         opts.ChatSummaryWorkers,
		QueueSize:       opts.ChatSummaryQueueSize,
		FinalizeTimeout: opts.ChatSummaryCleanupTimeout,
	})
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
