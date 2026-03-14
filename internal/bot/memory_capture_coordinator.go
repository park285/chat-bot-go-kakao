package bot

import (
	"context"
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
	baseContext    context.Context
	logger         *slog.Logger
	metrics        metricsRecorder
}

func NewMemoryCaptureCoordinator(
	publisher capturePublisher,
	captureTimeout time.Duration,
	indexPool pond.Pool,
	indexLimiter *rate.Limiter,
	baseContext context.Context,
	logger *slog.Logger,
	metrics metricsRecorder,
) *MemoryCaptureCoordinator {
	return &MemoryCaptureCoordinator{
		publisher:      publisher,
		captureTimeout: captureTimeout,
		indexPool:      indexPool,
		indexLimiter:   indexLimiter,
		baseContext:    baseContext,
		logger:         logger,
		metrics:        metrics,
	}
}

func (c *MemoryCaptureCoordinator) publish(ctx context.Context, roomID, userID, threadID, promptText, answer string) {
	if c == nil || c.publisher == nil {
		return
	}

	baseCtx := c.baseContext
	if baseCtx == nil {
		if ctx == nil {
			baseCtx = context.Background()
		} else {
			baseCtx = context.WithoutCancel(ctx)
		}
	}

	ctx, cancel := context.WithTimeout(baseCtx, c.captureTimeout)
	defer cancel()

	if c.indexLimiter != nil {
		if err := c.indexLimiter.Wait(ctx); err != nil {
			if c.logger != nil {
				c.logger.Warn("memory capture publisher rate limiter aborted", slog.Any("error", err), slog.String("room", roomID))
			}
			if c.metrics != nil {
				c.metrics.ObserveBotMemoryCaptureEnqueueFailure()
			}
			return
		}
	}

	if err := c.publisher.Publish(ctx, MemoryCaptureRequest{
		RoomID:   roomID,
		UserID:   userID,
		ThreadID: threadID,
		Prompt:   promptText,
		Answer:   answer,
		When:     time.Now().UTC(),
	}); err != nil {
		if c.logger != nil {
			c.logger.Warn("publish memory capture failed", slog.Any("error", err), slog.String("room", roomID))
		}
		if c.metrics != nil {
			c.metrics.ObserveBotMemoryCaptureEnqueueFailure()
		}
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
		c.logger.Warn("memory capture publish queue full; dropping task", slog.String("room", roomID))
	}
	if c.metrics != nil {
		c.metrics.ObserveBotMemoryCaptureEnqueueFailure()
	}
}
