package question

import (
	"context"
	"sync/atomic"
)

type replyStageStartedContextKey struct{}

func WithReplyStageObserver(ctx context.Context, started *atomic.Bool) context.Context {
	return context.WithValue(ctx, replyStageStartedContextKey{}, started)
}
