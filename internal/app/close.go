package app

import (
	"context"
	"io"
	"log/slog"
)

// CollectRuntimeTailCloseErrors는 공유 앱 런타임 tail 리소스를 순서대로 닫고 발생한 에러를 반환한다.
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

// CloseRuntimeOnInitError는 초기화 실패 시 부트스트랩 리소스를 정리하고 정리 실패를 로깅한다.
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
