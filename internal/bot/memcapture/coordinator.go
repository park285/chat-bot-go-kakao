package memcapture

import (
	"context"
	"fmt"
	"log/slog"
	"time"

	"github.com/google/uuid"
	"golang.org/x/time/rate"
)

type Publisher interface {
	Publish(ctx context.Context, input *CaptureRequest) error
}

type Metrics interface {
	ObserveBotMemoryCaptureEnqueueFailure()
}

type TaskQueue interface {
	TrySubmit(task func()) bool
	StopAndWait()
}

type noopMetrics struct{}

func (noopMetrics) ObserveBotMemoryCaptureEnqueueFailure() {}

func newMetrics(m Metrics) Metrics {
	if m == nil {
		return noopMetrics{}
	}

	return m
}

type Coordinator struct {
	publisher      Publisher
	captureTimeout time.Duration
	indexPool      TaskQueue
	indexLimiter   *rate.Limiter
	logger         *slog.Logger
	metrics        Metrics
}

func NewCoordinator(
	publisher Publisher,
	captureTimeout time.Duration,
	indexPool TaskQueue,
	indexLimiter *rate.Limiter,
	logger *slog.Logger,
	metrics Metrics,
) *Coordinator {
	return &Coordinator{
		publisher:      publisher,
		captureTimeout: captureTimeout,
		indexPool:      indexPool,
		indexLimiter:   indexLimiter,
		logger:         logger,
		metrics:        newMetrics(metrics),
	}
}

func (c *Coordinator) publish(ctx context.Context, roomID, userID, threadID, promptText, answer, modelAnswer, model string) {
	if c == nil || c.publisher == nil {
		return
	}

	ctx, cancel := context.WithTimeout(context.WithoutCancel(ctx), c.captureTimeout)
	defer cancel()

	if err := c.waitForPublishAllowance(ctx, roomID); err != nil {
		return
	}

	req := CaptureRequest{
		CaptureID:   uuid.NewString(),
		RoomID:      roomID,
		UserID:      userID,
		ThreadID:    threadID,
		Prompt:      promptText,
		Answer:      answer,
		ModelAnswer: modelAnswer,
		Model:       model,
		When:        time.Now().UTC(),
	}
	if err := c.publisher.Publish(ctx, &req); err != nil {
		c.observePublishFailure("memory_capture_publish_failed", roomID, err)

		return
	}

	if c.logger != nil {
		c.logger.Info("memory_capture_published", slog.String("room", roomID), slog.String("user_id", userID), slog.String("thread_id", threadID))
	}
}

func (c *Coordinator) Enqueue(ctx context.Context, roomID, userID, threadID, promptText, answer, modelAnswer, model string) {
	if c == nil {
		return
	}

	if c.indexPool == nil {
		c.publish(ctx, roomID, userID, threadID, promptText, answer, modelAnswer, model)

		return
	}

	if ok := c.indexPool.TrySubmit(func() {
		c.publish(ctx, roomID, userID, threadID, promptText, answer, modelAnswer, model)
	}); ok {
		return
	}

	if c.logger != nil {
		c.logger.Warn("memory_capture_queue_full", slog.String("room", roomID))
	}

	c.metrics.ObserveBotMemoryCaptureEnqueueFailure()
}

func (c *Coordinator) waitForPublishAllowance(ctx context.Context, roomID string) error {
	if c.indexLimiter == nil {
		return nil
	}

	if err := c.indexLimiter.Wait(ctx); err != nil {
		c.observePublishFailure("memory_capture_rate_limited", roomID, err)

		return fmt.Errorf("wait for memory capture publish allowance: %w", err)
	}

	return nil
}

func (c *Coordinator) observePublishFailure(event, roomID string, err error) {
	if c.logger != nil {
		c.logger.Warn(event, slog.Any("error", err), slog.String("room", roomID))
	}

	c.metrics.ObserveBotMemoryCaptureEnqueueFailure()
}
