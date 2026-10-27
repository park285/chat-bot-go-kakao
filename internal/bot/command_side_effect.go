package bot

import (
	"context"
	"sync/atomic"
)

type commandSideEffectStartedKey struct{}

// withCommandSideEffectObserver는 outbox 없이 사용자에게 직접 보내는 명령(stock 등)의 전송 시작을 관측할
// flag를 context에 묶는다. 전송을 시작한 뒤 timeout되면 결과를 알 수 없으므로 실패 안내를 보내지 않는다.
func withCommandSideEffectObserver(ctx context.Context, started *atomic.Bool) context.Context {
	return context.WithValue(ctx, commandSideEffectStartedKey{}, started)
}

// markCommandSideEffectStarted는 외부 전송 직전에 호출한다. 관측자가 없는 경로에서는 아무것도 하지 않는다.
func markCommandSideEffectStarted(ctx context.Context) {
	if started, ok := ctx.Value(commandSideEffectStartedKey{}).(*atomic.Bool); ok && started != nil {
		started.Store(true)
	}
}
