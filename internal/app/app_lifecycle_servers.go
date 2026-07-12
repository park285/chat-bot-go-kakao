package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net/http"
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
	if err := a.metricsServer.Shutdown(ctx); err != nil && !errors.Is(err, http.ErrServerClosed) {
		return fmt.Errorf("shutdown metrics server: %w", err)
	}

	return nil
}

func (a *App) shutdownPprofServer(ctx context.Context) error {
	if err := a.pprofServer.Shutdown(ctx); err != nil && !errors.Is(err, http.ErrServerClosed) {
		return fmt.Errorf("shutdown pprof server: %w", err)
	}

	return nil
}
