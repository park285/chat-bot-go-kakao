package memoryqueue

import (
	"context"
	"fmt"
	"log/slog"
	"math/rand/v2"
	"time"
)

type failureTarget struct {
	streamKey string
	action    string
}

const (
	consumerRetryBaseDelay = 500 * time.Millisecond
	consumerRetryMaxDelay  = 30 * time.Second
)

func consumerRetryDelay(consecutiveErrors int) time.Duration {
	if consecutiveErrors < 0 {
		consecutiveErrors = 0
	}

	base := min(consumerRetryBaseDelay<<uint(consecutiveErrors), consumerRetryMaxDelay)
	jitter := time.Duration(rand.Int64N(int64(base / 2))) //nolint:gosec // jitter에 암호학적 난수 불필요.

	return base/2 + jitter
}

func (c *Consumer) handleConsumeError(ctx context.Context, consecutiveErrors *int, consumeErr error) error {
	if ctx.Err() != nil {
		return fmt.Errorf("memory queue consumer context done: %w", ctx.Err())
	}

	*consecutiveErrors++

	wait := consumerRetryDelay(*consecutiveErrors)

	if c.logger != nil {
		c.logger.Warn("memory_capture_consumer_transient_error", slog.Int("consecutive_errors", *consecutiveErrors), slog.Duration("retry_delay", wait), slog.Any("error", consumeErr))
	}

	select {
	case <-ctx.Done():
		return fmt.Errorf("memory queue consumer context done: %w", ctx.Err())
	case <-time.After(wait):
		return nil
	}
}

func (c *Consumer) handleFailedEntry(ctx context.Context, entryID string, task *CaptureTask, processErr error) error {
	failedTask(task, processErr)

	if c.logger != nil {
		c.logger.Warn("memory_capture_task_failed", slog.String("entry_id", entryID), slog.String("room", task.RoomID), slog.String("user_id", task.UserID), slog.Int("attempt", task.Attempts), slog.Int("max_retries", c.maxRetries), slog.Any("error", processErr))
	}

	if err := c.publishRetryTask(ctx, task, processErr); err != nil {
		return fmt.Errorf("publish failed capture task %s: %w", entryID, err)
	}

	if err := c.ack(ctx, entryID); err != nil {
		return fmt.Errorf("ack failed capture task %s: %w", entryID, err)
	}

	return nil
}

func (c *Consumer) publishRetryTask(ctx context.Context, task *CaptureTask, processErr error) error {
	target := c.failureTarget(task.Attempts)
	if err := NewPublisher(c.client, target.streamKey).Publish(ctx, *task); err != nil {
		return fmt.Errorf("%s after %w: %w", target.action, processErr, err)
	}

	if c.logger != nil {
		if target.streamKey == c.dlqKey {
			c.logger.Warn("memory_capture_task_dlq", slog.String("room", task.RoomID), slog.String("user_id", task.UserID), slog.Int("attempt", task.Attempts))
		} else {
			c.logger.Info("memory_capture_task_requeued", slog.String("room", task.RoomID), slog.String("user_id", task.UserID), slog.Int("attempt", task.Attempts))
		}
	}

	return nil
}

func failedTask(task *CaptureTask, processErr error) {
	if task == nil {
		return
	}

	task.Attempts++

	task.LastError = processErr.Error()
	task.FailedAt = time.Now().UTC()
}

func (c *Consumer) failureTarget(attempts int) failureTarget {
	if attempts >= c.maxRetries {
		return failureTarget{streamKey: c.dlqKey, action: "publish capture task to dlq"}
	}

	return failureTarget{streamKey: c.streamKey, action: "requeue capture task"}
}
