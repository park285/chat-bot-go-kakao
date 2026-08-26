package irisreply

import (
	"context"
	"errors"
	"fmt"
	"net/http"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/park285/shared-go/v2/pkg/retry"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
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

// RetryTransient는 callback이 수행하는 delivery 확인까지 하나의 Iris reply 단위로 재시도한다.
func RetryTransient(ctx context.Context, send func(context.Context) error) error {
	if err := retryTransient(ctx, defaultRetryPolicy(), send); err != nil {
		return fmt.Errorf("retry transient Iris reply operation: %w", err)
	}

	return nil
}

func retryTransient(ctx context.Context, configured retryPolicy, send func(context.Context) error) error {
	policy := configured.normalized()

	attempts := 0

	var lastErr error

	err := retry.WithRetry(ctx, retry.RetryOptions{
		MaxAttempts:   policy.maxAttempts,
		BaseDelay:     policy.baseDelay,
		MaxDelay:      policy.maxDelay,
		ShouldRetry:   isRetryableReplyError,
		DelayOverride: replyRetryAfterDelay,
		Sleep:         policy.sleep,
	}, func(attemptCtx context.Context) error {
		attempts++

		sendErr := send(attemptCtx)
		if sendErr != nil {
			lastErr = sendErr
		}

		return sendErr //nolint:wrapcheck // 재시도 콜백은 원본 오류를 그대로 넘기고 종료 후 lastErr로 최종 래핑한다.
	})
	if err == nil {
		return nil
	}

	if ctxErr := ctx.Err(); ctxErr != nil {
		return fmt.Errorf("wait iris reply retry delay: %w", ctxErr)
	}

	return fmt.Errorf("send iris reply attempt %d: %w", attempts, lastErr)
}

func isRetryableReplyError(err error) bool {
	if errors.Is(err, iris.ErrRetryable) {
		return true
	}

	// terminal CLIENT_REQUEST_ID_FAILED conflict는 재전송해도 영구히 같은 409를 받는다 —
	// reissue ladder가 이미 세대를 소진한 뒤이므로 재시도 없이 즉시 반환한다.
	if image.IsUnrecoverableClientRequestIDConflict(err) {
		return false
	}

	httpErr, ok := errors.AsType[*iris.HTTPError](err)

	return ok && httpErr != nil && httpErr.StatusCode == http.StatusConflict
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
