package irisreply

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	iris "github.com/park285/iris-client-go/v6/iris"
	"github.com/park285/shared-go/v2/pkg/retry"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func defaultRetryPolicy() retryPolicy {
	return retryPolicy{
		maxAttempts: 7,
		baseDelay:   200 * time.Millisecond,
		maxDelay:    5 * time.Second,
	}
}

func (a *Sender) withTransientReplyRetry(ctx context.Context, send func(context.Context) error) error {
	if err := retryTransient(ctx, a.retry, send); err != nil {
		return fmt.Errorf("retry transient Iris reply: %w", err)
	}

	return nil
}

type RetryingImageReplier struct {
	delegate *ConfirmedIrisImageReplySender
}

var _ bottypes.OrderedImageReplySender = RetryingImageReplier{}

func NewRetryingImageReplier(sender iris.Sender, logger *slog.Logger) RetryingImageReplier {
	return RetryingImageReplier{delegate: NewConfirmedIrisImageReplySender(sender, logger)}
}

func (r RetryingImageReplier) SendImageReply(ctx context.Context, command bottypes.ImageReplyCommand) error {
	if err := retryTransientOperation(ctx, r.delegate.imageReplyAttempt(command)); err != nil {
		return fmt.Errorf("send confirmed image reply with transient retry: %w", err)
	}

	return nil
}

func (r RetryingImageReplier) SendImageReplies(ctx context.Context, commands []bottypes.ImageReplyCommand) error {
	if err := retryTransientOperation(ctx, r.delegate.imageRepliesAttempt(commands)); err != nil {
		return fmt.Errorf("send confirmed image replies with transient retry: %w", err)
	}

	return nil
}

func retryTransientOperation(ctx context.Context, send func(context.Context) error) error {
	if err := retryTransient(ctx, defaultRetryPolicy(), send); err != nil {
		return fmt.Errorf("retry transient Iris reply operation: %w", err)
	}

	return nil
}

func retryTransient(ctx context.Context, configured retryPolicy, send func(context.Context) error) error {
	policy := configured.normalized()

	attempts := 0

	err := retry.WithRetry(ctx, retry.RetryOptions{
		MaxAttempts:   policy.maxAttempts,
		BaseDelay:     policy.baseDelay,
		MaxDelay:      policy.maxDelay,
		ShouldRetry:   isRetryableReplyError,
		DelayOverride: replyRetryAfterDelay,
		Sleep:         policy.sleep,
	}, func(attemptCtx context.Context) error {
		attempts++

		return send(attemptCtx)
	})
	if err == nil {
		return nil
	}

	return fmt.Errorf("send iris reply attempt %d: %w", attempts, err)
}

func isRetryableReplyError(err error) bool {
	return errors.Is(err, iris.ErrRetryable)
}

func replyRetryAfterDelay(err error, computed time.Duration) (time.Duration, bool) {
	if httpErr, ok := errors.AsType[*iris.HTTPError](err); ok && httpErr != nil && httpErr.RetryAfter > computed {
		return httpErr.RetryAfter, true
	}

	return 0, false
}

func (p retryPolicy) normalized() retryPolicy {
	if p.maxAttempts < 1 {
		p.maxAttempts = 1
	}

	if p.maxDelay < p.baseDelay {
		p.maxDelay = p.baseDelay
	}

	return p
}
