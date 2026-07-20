package memcapture

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"time"

	"github.com/google/uuid"
	"github.com/park285/shared-go/pkg/workerpool"
	"golang.org/x/time/rate"
)

type Publisher interface {
	Publish(ctx context.Context, input *CaptureRequest) error
}

// ErrCaptureUnavailable은 durable capture 결과를 보장할 publisher가 없음을 나타낸다.
var ErrCaptureUnavailable = errors.New("memory capture unavailable")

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

func (c *Coordinator) request(captureID, roomID, userID, threadID, promptText, answer, model string) CaptureRequest {
	return CaptureRequest{
		CaptureID: captureID, RoomID: roomID, UserID: userID, ThreadID: threadID,
		Prompt: promptText, Answer: answer, Model: model, When: time.Now().UTC(),
		CommitReserve: c.dbCommitReserve,
	}
}

func (c *Coordinator) publish(ctx context.Context, req CaptureRequest) error {
	if c == nil || c.publisher == nil {
		return ErrCaptureUnavailable
	}

	ctx, cancel := context.WithTimeout(ctx, c.captureTimeout)
	defer cancel()

	if err := c.waitForPublishAllowance(ctx, req.RoomID); err != nil {
		return fmt.Errorf("wait for memory capture allowance: %w", err)
	}

	if err := c.publisher.Publish(ctx, &req); err != nil {
		c.observePublishFailure("memory_capture_publish_failed", req.RoomID, err)

		return fmt.Errorf("publish memory capture: %w", err)
	}

	if c.logger != nil {
		c.logger.Info("memory_capture_published", slog.String("room", req.RoomID), slog.String("user_id", req.UserID), slog.String("thread_id", req.ThreadID))
	}

	return nil
}

func (c *Coordinator) Enqueue(ctx context.Context, roomID, userID, threadID, promptText, answer, model string) {
	if c == nil {
		return
	}

	req := c.request(uuid.NewString(), roomID, userID, threadID, promptText, answer, model)

	if c.indexPool == nil {
		_ = c.publish(ctx, req)

		return
	}

	job := workerpool.JobSpec{
		Context:     ctx,
		Kind:        "capture",
		Timeout:     c.captureTimeout,
		MaxQueueAge: c.maxQueueAge,
		Run: func(jobCtx context.Context) {
			_ = c.publish(jobCtx, req)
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

// Capture는 durable caller가 결과를 확인한 뒤 원본 outbox를 정리할 수 있도록
// managed queue의 publish 완료까지 기다린다.
func (c *Coordinator) Capture(ctx context.Context, captureID, roomID, userID, threadID, promptText, answer, model string) error {
	if c == nil || c.publisher == nil {
		return ErrCaptureUnavailable
	}

	if captureID = strings.TrimSpace(captureID); captureID == "" {
		return errors.New("memory capture id is required")
	}

	req := c.request(captureID, roomID, userID, threadID, promptText, answer, model)
	if c.indexPool == nil {
		if err := c.publish(ctx, req); err != nil {
			return fmt.Errorf("capture memory inline: %w", err)
		}

		return nil
	}

	var (
		result = make(chan error, 1)
		once   sync.Once
	)

	complete := func(err error) { once.Do(func() { result <- err }) }
	job := workerpool.JobSpec{
		Context: ctx, Kind: "capture", Timeout: c.captureTimeout, MaxQueueAge: c.maxQueueAge,
		Run: func(jobCtx context.Context) { complete(c.publish(jobCtx, req)) },
		Finalize: func(_ context.Context, outcome workerpool.JobOutcome) {
			if outcome == workerpool.JobOutcomeSuccess {
				return
			}

			if outcome == workerpool.JobOutcomeStale {
				c.metrics.ObserveBotMemoryCaptureStaleDrop()
			}

			complete(fmt.Errorf("memory capture job ended with %s", outcome))
		},
	}

	if !c.indexPool.TrySubmit(job) {
		c.observePublishFailure("memory_capture_queue_full", roomID, errors.New("managed queue rejected capture"))

		return errors.New("enqueue memory capture: managed queue full")
	}

	select {
	case err := <-result:
		return err
	case <-ctx.Done():
		return fmt.Errorf("wait for memory capture: %w", context.Cause(ctx))
	}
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
