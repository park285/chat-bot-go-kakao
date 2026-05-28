package bot

import (
	"testing"

	"github.com/park285/shared-go/pkg/workerpool"
)

func TestPoolFactoriesUseQueuedPool(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name      string
		factory   func(*Options) captureTaskQueue
		opts      *Options
		workers   int
		queueSize int
	}{
		{
			name:      "capture",
			factory:   newCapturePool,
			opts:      &Options{AsyncOptions: AsyncOptions{CaptureWorkers: 2, CaptureQueueSize: 3}},
			workers:   2,
			queueSize: 3,
		},
		{
			name:      "command",
			factory:   newCommandPool,
			opts:      &Options{AsyncOptions: AsyncOptions{CommandWorkers: 4, CommandQueueSize: 5}},
			workers:   4,
			queueSize: 5,
		},
		{
			name:      "draw",
			factory:   newDrawPool,
			opts:      &Options{AsyncOptions: AsyncOptions{DrawWorkers: 6, DrawQueueSize: 7}},
			workers:   6,
			queueSize: 7,
		},
		{
			name:      "chat_summary",
			factory:   newChatSummaryPool,
			opts:      &Options{AsyncOptions: AsyncOptions{ChatSummaryWorkers: 8, ChatSummaryQueueSize: 9}},
			workers:   8,
			queueSize: 9,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			queue := tt.factory(tt.opts)
			t.Cleanup(queue.StopAndWait)

			pool, ok := queue.(*workerpool.QueuedPool)
			if !ok {
				t.Fatalf("factory returned %T, want *workerpool.QueuedPool", queue)
			}

			if got := pool.Workers(); got != tt.workers {
				t.Fatalf("Workers() = %d, want %d", got, tt.workers)
			}

			if got := pool.QueueSize(); got != tt.queueSize {
				t.Fatalf("QueueSize() = %d, want %d", got, tt.queueSize)
			}
		})
	}
}

func TestQueuedPoolSatisfiesCaptureTaskQueue(t *testing.T) {
	t.Parallel()

	var _ captureTaskQueue = (*workerpool.QueuedPool)(nil)
}
