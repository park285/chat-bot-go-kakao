package bot

import (
	"context"
	"fmt"
	"log/slog"
	"time"

	"github.com/alitto/pond/v2"
	"golang.org/x/time/rate"
)

type MemoryCaptureCoordinator struct {
	publisher      capturePublisher
	captureTimeout time.Duration
	indexPool      pond.Pool
	indexLimiter   *rate.Limiter
	logger         *slog.Logger
	metrics        metricsObserverSet
}

func NewMemoryCaptureCoordinator(
	publisher capturePublisher,
	captureTimeout time.Duration,
	indexPool pond.Pool,
	indexLimiter *rate.Limiter,
	logger *slog.Logger,
	metrics any,
) *MemoryCaptureCoordinator {
	return &MemoryCaptureCoordinator{
		publisher:      publisher,
		captureTimeout: captureTimeout,
		indexPool:      indexPool,
		indexLimiter:   indexLimiter,
		logger:         logger,
		metrics:        newMetricsObserverSet(metrics),
	}
}

func (c *MemoryCaptureCoordinator) publish(ctx context.Context, roomID, userID, threadID, promptText, answer string) {
	if c == nil || c.publisher == nil {
		return
	}

	ctx, cancel := context.WithTimeout(context.WithoutCancel(ctx), c.captureTimeout)
	defer cancel()

	if err := c.waitForPublishAllowance(ctx, roomID); err != nil {
		return
	}

	req := MemoryCaptureRequest{
		RoomID:   roomID,
		UserID:   userID,
		ThreadID: threadID,
		Prompt:   promptText,
		Answer:   answer,
		When:     time.Now().UTC(),
	}
	if err := c.publisher.Publish(ctx, &req); err != nil {
		c.observePublishFailure("memory_capture_publish_failed", roomID, err)
		return
	}

	if c.logger != nil {
		c.logger.Info("memory_capture_published", slog.String("room", roomID), slog.String("user_id", userID), slog.String("thread_id", threadID))
	}
}

func (c *MemoryCaptureCoordinator) Enqueue(ctx context.Context, roomID, userID, threadID, promptText, answer string) {
	if c == nil {
		return
	}

	if c.indexPool == nil {
		c.publish(ctx, roomID, userID, threadID, promptText, answer)
		return
	}

	if _, ok := c.indexPool.TrySubmit(func() {
		c.publish(ctx, roomID, userID, threadID, promptText, answer)
	}); ok {
		return
	}

	if c.logger != nil {
		c.logger.Warn("memory_capture_queue_full", slog.String("room", roomID))
	}

	c.metrics.ObserveBotMemoryCaptureEnqueueFailure()
}

func (c *MemoryCaptureCoordinator) waitForPublishAllowance(ctx context.Context, roomID string) error {
	if c.indexLimiter == nil {
		return nil
	}

	if err := c.indexLimiter.Wait(ctx); err != nil {
		c.observePublishFailure("memory_capture_rate_limited", roomID, err)

		return fmt.Errorf("wait for memory capture publish allowance: %w", err)
	}

	return nil
}

func (c *MemoryCaptureCoordinator) observePublishFailure(event, roomID string, err error) {
	if c.logger != nil {
		c.logger.Warn(event, slog.Any("error", err), slog.String("room", roomID))
	}

	c.metrics.ObserveBotMemoryCaptureEnqueueFailure()
}
