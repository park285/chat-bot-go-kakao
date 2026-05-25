package bot

import (
	"context"
	"time"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type detachedRequestDeadlineContextKey = bottypes.DetachedRequestDeadlineContextKey

func withDetachedTimeout(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	base := context.WithoutCancel(ctx)

	if timeout <= 0 {
		return base, func() {}
	}

	return context.WithTimeout(base, timeout)
}

func withoutCancelWithRequestDeadlineValue(ctx context.Context) context.Context {
	base := context.WithoutCancel(ctx)
	deadline, ok := ctx.Deadline()

	if !ok {
		return base
	}

	return context.WithValue(base, detachedRequestDeadlineContextKey{}, deadline)
}
