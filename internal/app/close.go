package app

import (
	"context"
	"io"
	"log/slog"
)

func CollectRuntimeTailCloseErrors(ctx context.Context, traceShutdown func(context.Context) error, logCloser io.Closer, closeValkey func()) []string {
	var errs []string

	if traceShutdown != nil {
		if err := traceShutdown(ctx); err != nil {
			errs = append(errs, err.Error())
		}
	}

	if logCloser != nil {
		if err := logCloser.Close(); err != nil {
			errs = append(errs, err.Error())
		}
	}

	if closeValkey != nil {
		closeValkey()
	}

	return errs
}

func CloseRuntimeOnInitError(ctx context.Context, runtime *RuntimeBootstrap, logger *slog.Logger) {
	if runtime == nil {
		return
	}

	activeLogger := logger
	if activeLogger == nil {
		activeLogger = runtime.Logger
	}

	closeCtx := context.WithoutCancel(ctx)

	if err := runtime.Close(closeCtx); err != nil && activeLogger != nil {
		activeLogger.Warn("close runtime bootstrap after init failure failed", "error", err)
	}
}
