package app

import (
	"context"
	"io"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func CollectRuntimeTailCloseErrors(ctx context.Context, traceShutdown func(context.Context) error, logCloser io.Closer, closeValkey func()) []string {
	return runtimekit.CollectRuntimeTailCloseErrors(ctx, traceShutdown, logCloser, closeValkey)
}

func CloseRuntimeOnInitError(ctx context.Context, runtime *RuntimeBootstrap, logger *slog.Logger) {
	runtimekit.CloseRuntimeOnInitError(ctx, runtime, logger)
}
