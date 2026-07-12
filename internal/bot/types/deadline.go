package types

import (
	"context"
	"time"
)

// RequestTimeoutRemaining은 실제 context deadline의 남은 시간을 반환한다.
func RequestTimeoutRemaining(ctx context.Context) (time.Duration, bool) {
	if ctx == nil {
		return 0, false
	}

	deadline, ok := ctx.Deadline()
	if !ok {
		return 0, false
	}

	return time.Until(deadline), true
}
