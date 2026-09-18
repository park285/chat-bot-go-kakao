package question

import (
	"context"
	"sync/atomic"
)

type replyStageStartedContextKey struct{}

// WithReplyStageObserver는 StageReply 시작을 관측할 non-nil flag를 context에 묶는다.
// 시작은 commit 성공을 뜻하지 않으며 timeout finalizer가 중복 안내를 만들지 않도록 한다.
func WithReplyStageObserver(ctx context.Context, started *atomic.Bool) context.Context {
	return context.WithValue(ctx, replyStageStartedContextKey{}, started)
}
