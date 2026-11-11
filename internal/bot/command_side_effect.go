package bot

import (
	"context"
	"sync/atomic"
)

type commandSideEffectStartedKey struct{}

// 전송을 시작한 뒤 timeout되면 결과를 알 수 없으므로 실패 안내를 보내지 않는다.
func withCommandSideEffectObserver(ctx context.Context, started *atomic.Bool) context.Context {
	return context.WithValue(ctx, commandSideEffectStartedKey{}, started)
}

// 외부 전송 직전에 호출한다.
func markCommandSideEffectStarted(ctx context.Context) {
	if started, ok := ctx.Value(commandSideEffectStartedKey{}).(*atomic.Bool); ok && started != nil {
		started.Store(true)
	}
}
