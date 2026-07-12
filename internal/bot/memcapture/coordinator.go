package memcapture

import (
	"context"
	"fmt"
	"log/slog"
	"time"

	"github.com/google/uuid"
	"github.com/park285/shared-go/pkg/workerpool"
	"golang.org/x/time/rate"
)

type Publisher interface {
	Publish(ctx context.Context, input *CaptureRequest) error
}

type Metrics interface {
	ObserveBotMemoryCaptureEnqueueFailure()
	ObserveBotMemoryCaptureStaleDrop()
}

type TaskQueue interface {
	TrySubmit(workerpool.JobSpec) bool
}

type noopMetrics struct{}

func (noopMetrics) ObserveBotMemoryCaptureEnqueueFailure() {}

func (noopMetrics) ObserveBotMemoryCaptureStaleDrop() {}

type Config struct {
	JobTimeout      time.Duration
	MaxQueueAge     time.Duration
	DBCommitReserve time.Duration
}

func newMetrics(m Metrics) Metrics {
	if m == nil {
		return noopMetrics{}
	}

	return m
}

type Coordinator struct {
	publisher       Publisher
	captureTimeout  time.Duration
	indexPool       TaskQueue
	indexLimiter    *rate.Limiter
	logger          *slog.Logger
	metrics         Metrics
	maxQueueAge     time.Duration
	dbCommitReserve time.Duration
}

func NewCoordinator(
	publisher Publisher,
	captureTimeout time.Duration,
	indexPool TaskQueue,
	indexLimiter *rate.Limiter,
	logger *slog.Logger,
	metrics Metrics,
) *Coordinator {
	return NewManagedCoordinator(publisher, Config{JobTimeout: captureTimeout}, indexPool, indexLimiter, logger, metrics)
}

func NewManagedCoordinator(
	publisher Publisher,
	config Config,
	indexPool TaskQueue,
	indexLimiter *rate.Limiter,
	logger *slog.Logger,
	metrics Metrics,
) *Coordinator {
	return &Coordinator{
		publisher:       publisher,
		captureTimeout:  config.JobTimeout,
		indexPool:       indexPool,
		indexLimiter:    indexLimiter,
		logger:          logger,
		metrics:         newMetrics(metrics),
		maxQueueAge:     config.MaxQueueAge,
		dbCommitReserve: config.DBCommitReserve,
	}
}

func (c *Coordinator) publish(ctx context.Context, roomID, userID, threadID, promptText, answer, model string) {
	if c == nil || c.publisher == nil {
		return
	}

	ctx, cancel := context.WithTimeout(ctx, c.captureTimeout)
	defer cancel()

	if err := c.waitForPublishAllowance(ctx, roomID); err != nil {
		return
	}

	req := CaptureRequest{
		CaptureID:     uuid.NewString(),
		RoomID:        roomID,
		UserID:        userID,
		ThreadID:      threadID,
		Prompt:        promptText,
		Answer:        answer,
		Model:         model,
		When:          time.Now().UTC(),
		CommitReserve: c.dbCommitReserve,
	}
	if err := c.publisher.Publish(ctx, &req); err != nil {
		c.observePublishFailure("memory_capture_publish_failed", roomID, err)

		return
	}

	if c.logger != nil {
		c.logger.Info("memory_capture_published", slog.String("room", roomID), slog.String("user_id", userID), slog.String("thread_id", threadID))
	}
}

func (c *Coordinator) Enqueue(ctx context.Context, roomID, userID, threadID, promptText, answer, model string) {
	if c == nil {
		return
	}

	if c.indexPool == nil {
		c.publish(ctx, roomID, userID, threadID, promptText, answer, model)

		return
	}

	job := workerpool.JobSpec{
		Context:     ctx,
		Kind:        "capture",
		Timeout:     c.captureTimeout,
		MaxQueueAge: c.maxQueueAge,
		Run: func(jobCtx context.Context) {
			c.publish(jobCtx, roomID, userID, threadID, promptText, answer, model)
		},
		Finalize: func(_ context.Context, outcome workerpool.JobOutcome) {
			if outcome == workerpool.JobOutcomeStale {
				if c.logger != nil {
					c.logger.Warn("memory_capture_stale_dropped", slog.String("room", roomID))
				}

				c.metrics.ObserveBotMemoryCaptureStaleDrop()
			}
		},
	}
	if ok := c.indexPool.TrySubmit(job); ok {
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
