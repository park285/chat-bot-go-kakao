package types

import (
	"context"
	"time"
)

type DetachedRequestDeadlineContextKey struct{}

func DetachedRequestDeadline(ctx context.Context) (time.Time, bool) {
	if ctx == nil {
		return time.Time{}, false
	}

	deadline, ok := ctx.Value(DetachedRequestDeadlineContextKey{}).(time.Time)

	return deadline, ok
}

// RequestTimeoutRemaining은 ctx의 남은 deadline을 반환한다.
// context deadline이 없으면 detached request deadline을 확인한다.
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
