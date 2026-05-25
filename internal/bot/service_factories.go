package bot

import (
	"log/slog"
	"time"

	"github.com/park285/shared-go/pkg/workerpool"
	"golang.org/x/time/rate"
)

func newCaptureLimiter(opts *Options) *rate.Limiter {
	if opts.CaptureRateLimit <= 0 {
		return nil
	}

	return rate.NewLimiter(rate.Limit(opts.CaptureRateLimit), opts.CaptureRateBurst)
}

func newCapturePool(opts *Options) captureTaskQueue {
	return workerpool.NewQueued(workerpool.QueuedConfig{
		Workers:   opts.CaptureWorkers,
		QueueSize: opts.CaptureQueueSize,
	})
}

func newCommandPool(opts *Options) captureTaskQueue {
	return workerpool.NewQueued(workerpool.QueuedConfig{
		Workers:   opts.CommandWorkers,
		QueueSize: opts.CommandQueueSize,
	})
}

func newDrawPool(opts *Options) captureTaskQueue {
	return workerpool.NewQueued(workerpool.QueuedConfig{
		Workers:   opts.DrawWorkers,
		QueueSize: opts.DrawQueueSize,
	})
}

func newChatSummaryPool(opts *Options) captureTaskQueue {
	return workerpool.NewQueued(workerpool.QueuedConfig{
		Workers:   opts.ChatSummaryWorkers,
		QueueSize: opts.ChatSummaryQueueSize,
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

func defaultSessionMaxPinned(n int) int {
	if n <= 0 {
		return 10
	}

	return n
}

func newMemoryCaptureCoordinatorIfEnabled(enabled bool, publisher capturePublisher, captureTimeout time.Duration, pool captureTaskQueue, limiter *rate.Limiter, logger *slog.Logger, metrics botMetrics) *MemoryCaptureCoordinator {
	if !enabled {
		return nil
	}

	return NewMemoryCaptureCoordinator(publisher, captureTimeout, pool, limiter, logger, metrics)
}
