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
