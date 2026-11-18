package bot

import (
	"context"
	"sync/atomic"
)

type commandSideEffectStartedKey struct{}

func withCommandSideEffectObserver(ctx context.Context, started *atomic.Bool) context.Context {
	return context.WithValue(ctx, commandSideEffectStartedKey{}, started)
}

func markCommandSideEffectStarted(ctx context.Context) {
	if started, ok := ctx.Value(commandSideEffectStartedKey{}).(*atomic.Bool); ok && started != nil {
		started.Store(true)
	}
}
