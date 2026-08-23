package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net/http"

	"github.com/park285/shared-go/v2/pkg/runtime/httpserver"
)

func (a *App) shutdownHTTP3Server(ctx context.Context) error {
	err := a.h3Server.Shutdown(ctx)
	if err == nil || errors.Is(err, http.ErrServerClosed) {
		return nil
	}

	if errors.Is(err, context.DeadlineExceeded) || errors.Is(err, context.Canceled) {
		if closeErr := a.h3Server.Close(); closeErr != nil && !errors.Is(closeErr, http.ErrServerClosed) {
			return fmt.Errorf("force close h3 server after graceful shutdown deadline: %w", closeErr)
		}

		if a.logger != nil {
			a.logger.Info("h3_graceful_shutdown_forced_close", slog.Any("reason", err))
		}

		return nil
	}

	return fmt.Errorf("shutdown h3 server: %w", err)
}

func (a *App) shutdownMetricsServer(ctx context.Context) error {
	//nolint:wrapcheck // httpserver.Shutdown이 errorText로 이미 wrap한다.
	return httpserver.Shutdown(ctx, a.metricsServer, "shutdown metrics server")
}

func (a *App) shutdownPprofServer(ctx context.Context) error {
	//nolint:wrapcheck // httpserver.Shutdown이 errorText로 이미 wrap한다.
	return httpserver.Shutdown(ctx, a.pprofServer, "shutdown pprof server")
}
