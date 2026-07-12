package bot

import (
	"log/slog"

	"github.com/park285/shared-go/pkg/workerpool"
	"golang.org/x/time/rate"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
)

func newCaptureLimiter(opts *Options) *rate.Limiter {
	if opts.CaptureRateLimit <= 0 {
		return nil
	}

	return rate.NewLimiter(rate.Limit(opts.CaptureRateLimit), opts.CaptureRateBurst)
}

func newCapturePool(opts *Options) managedTaskQueue {
	return workerpool.NewManaged(workerpool.ManagedConfig{
		Workers:         opts.CaptureWorkers,
		QueueSize:       opts.CaptureQueueSize,
		FinalizeTimeout: opts.CaptureCleanupTimeout,
	})
}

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

func newMemoryCaptureCoordinatorIfEnabled(enabled bool, publisher capturePublisher, opts *Options, pool managedTaskQueue, limiter *rate.Limiter, logger *slog.Logger, metrics botMetrics) *memcapture.Coordinator {
	if !enabled {
		return nil
	}

	return memcapture.NewManagedCoordinator(publisher, memcapture.Config{
		JobTimeout:      opts.CaptureTimeout,
		MaxQueueAge:     opts.CaptureMaxQueueAge,
		DBCommitReserve: opts.CaptureDBCommitReserve,
	}, pool, limiter, logger, metrics)
}
