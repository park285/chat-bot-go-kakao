package irisreply

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"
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

// RetryingImageReplier는 전달 확인까지 포함한 이미지 전송 전체를 하나의 재시도 단위로 다시 보낸다.
// 여러 장 묶음도 묶음 전체를 다시 보내며, 같은 clientRequestId로 Iris admission dedup에 기댄다.
type RetryingImageReplier struct {
	delegate *ConfirmedIrisImageReplySender
}

var _ bottypes.OrderedImageReplySender = RetryingImageReplier{}

func NewRetryingImageReplier(sender iris.Sender, logger *slog.Logger) RetryingImageReplier {
	return RetryingImageReplier{delegate: NewConfirmedIrisImageReplySender(sender, logger)}
}

func (r RetryingImageReplier) SendImageReply(ctx context.Context, command bottypes.ImageReplyCommand) error {
	err := retryTransientOperation(ctx, func(attemptCtx context.Context) error {
		if err := r.delegate.SendImageReply(attemptCtx, command); err != nil {
			return fmt.Errorf("send confirmed image reply attempt: %w", err)
		}

		return nil
	})
	if err != nil {
		return fmt.Errorf("send confirmed image reply with transient retry: %w", err)
	}

	return nil
}

func (r RetryingImageReplier) SendImageReplies(ctx context.Context, commands []bottypes.ImageReplyCommand) error {
	err := retryTransientOperation(ctx, func(attemptCtx context.Context) error {
		if err := r.delegate.SendImageReplies(attemptCtx, commands); err != nil {
			return fmt.Errorf("send confirmed image replies attempt: %w", err)
		}

		return nil
	})
	if err != nil {
		return fmt.Errorf("send confirmed image replies with transient retry: %w", err)
	}

	return nil
}

// retryTransientOperation은 callback이 수행하는 delivery 확인까지 하나의 Iris reply 단위로 재시도한다.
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

// Iris reply의 409는 모두 CLIENT_REQUEST_ID_* code를 가지므로, code 없는 409는 SDK가 본문 64KiB 초과·절단· 읽기 오류로 code를 잃은 경우뿐이다.
// SDK(iris-client-go) 계약대로 재전송 없이 종결해 결과 불명(DeliveryUnknown)으로 넘긴다.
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
