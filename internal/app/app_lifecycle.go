package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net/http"
	"strings"
)

func (a *App) Run(ctx context.Context) error {
	errCh := make(chan error, 1)

	go func() {
		a.logger.Info("bot_server_started", slog.Int("port", a.cfg.ServerPort))

		if err := a.server.ListenAndServe(); err != nil && !errors.Is(err, http.ErrServerClosed) {
			errCh <- err
			return
		}

		errCh <- nil
	}()

	select {
	case <-ctx.Done():
		shutdownCtx, cancel := context.WithTimeout(context.WithoutCancel(ctx), a.cfg.HTTPShutdownTimeout)
		defer cancel()

		if err := a.Close(shutdownCtx); err != nil {
			return fmt.Errorf("close app after run context cancellation: %w", err)
		}

		return nil
	case err := <-errCh:
		return err
	}
}

func (a *App) Close(ctx context.Context) error {
	// ghost prune goroutine을 먼저 중지하고 종료를 대기하여 닫힌 리소스 접근을 방지한다.
	a.stopGhostPruneLoop()

	var errs []string

	for _, cleanup := range a.closeSteps(ctx) {
		if err := cleanup(); err != nil {
			errs = append(errs, err.Error())
		}
	}

	errs = append(errs, CollectRuntimeTailCloseErrors(ctx, a.traceShutdown, a.logCloser, func() {
		if a.valkeyClient != nil {
			a.valkeyClient.Close()
		}
	})...)

	if len(errs) > 0 {
		return fmt.Errorf("close app: %s", strings.Join(errs, "; "))
	}

	return nil
}

func (a *App) stopGhostPruneLoop() {
	if a.stopGhostPrune != nil {
		a.stopGhostPrune()
	}

	if a.ghostPruneDone != nil {
		<-a.ghostPruneDone
	}
}

func (a *App) closeSteps(ctx context.Context) []func() error {
	steps := make([]func() error, 0, 5)

	if a.webhook != nil {
		steps = append(steps, a.webhook.Close)
	}

	if a.botCloser != nil {
		steps = append(steps, a.botCloser.Close)
	}

	if a.server != nil {
		steps = append(steps, func() error { return a.shutdownHTTPServer(ctx) })
	}

	if a.quotaDB != nil {
		steps = append(steps, a.quotaDB.Close)
	}

	if a.metadataPool != nil {
		steps = append(steps, func() error {
			a.metadataPool.Close()
			return nil
		})
	}

	return steps
}

func (a *App) shutdownHTTPServer(ctx context.Context) error {
	if err := a.server.Shutdown(ctx); err != nil && !errors.Is(err, http.ErrServerClosed) {
		return fmt.Errorf("shutdown http server: %w", err)
	}

	return nil
}
