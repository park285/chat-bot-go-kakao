package types

import (
	"context"
	"time"
)

type DetachedRequestDeadlineContextKey struct{}

func WithoutCancelWithRequestDeadlineValue(ctx context.Context) context.Context {
	base := context.WithoutCancel(ctx)

	deadline, ok := ctx.Deadline()
	if !ok {
		return base
	}

	return context.WithValue(base, DetachedRequestDeadlineContextKey{}, deadline)
}

func DetachedRequestDeadline(ctx context.Context) (time.Time, bool) {
	if ctx == nil {
		return time.Time{}, false
	}

	deadline, ok := ctx.Value(DetachedRequestDeadlineContextKey{}).(time.Time)

	return deadline, ok
}

// RequestTimeoutRemaining은 ctx의 남은 deadline을 반환하며, deadline이 없으면
// detached request deadline으로 fallback한다.
func RequestTimeoutRemaining(ctx context.Context) (time.Duration, bool) {
	if ctx == nil {
		return 0, false
	}

	deadline, ok := ctx.Deadline()
	if ok {
		return time.Until(deadline), true
	}

	deadline, ok = DetachedRequestDeadline(ctx)
	if ok {
		return time.Until(deadline), true
	}

	return 0, false
}
