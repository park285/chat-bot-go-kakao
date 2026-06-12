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
	if a.cfg.HTTPTransportEnabled("h3") {
		h3Server, err := newBotHTTP3Server(a.cfg, a.routes(), a.logger)
		if err != nil {
			return fmt.Errorf("create h3 server: %w", err)
		}

		a.h3Server = h3Server
	}

	if a.h3Server == nil {
		return errors.New("no inbound HTTP transport configured; CHATBOTGO_HTTP_TRANSPORTS must include h3")
	}

	if a.metricsListenerEnabled() {
		a.metricsServer = newMetricsListener(a.cfg, a.metrics)
	}

	if a.pprofListenerEnabled() {
		a.pprofServer = newPprofListener(a.cfg)
	}

	errCh := make(chan error, 3)

	if a.h3Server != nil {
		go func() {
			a.logger.Info("bot_h3_server_started", slog.String("addr", a.h3Server.Addr))

			if err := a.h3Server.ListenAndServe(); err != nil && !errors.Is(err, http.ErrServerClosed) {
				errCh <- err
				return
			}

			errCh <- nil
		}()
	}

	if a.metricsServer != nil {
		go func() {
			a.logger.Info("bot_metrics_server_started", slog.String("addr", a.metricsServer.Addr))

			if err := a.metricsServer.ListenAndServe(); err != nil && !errors.Is(err, http.ErrServerClosed) {
				errCh <- err
				return
			}

			errCh <- nil
		}()
	}

	if a.pprofServer != nil {
		go func() {
			a.logger.Info("bot_pprof_server_started", slog.String("addr", a.pprofServer.Addr))

			if err := a.pprofServer.ListenAndServe(); err != nil && !errors.Is(err, http.ErrServerClosed) {
				errCh <- err
				return
			}

			errCh <- nil
		}()
	}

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
	// 백그라운드 goroutine을 먼저 중지하고 종료를 대기하여 닫힌 리소스 접근을 방지한다.
	a.stopGhostPruneLoop(ctx)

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

func (a *App) stopGhostPruneLoop(ctx context.Context) {
	if a.stopGhostPrune != nil {
		a.stopGhostPrune()
	}

	if a.ghostPruneDone == nil {
		return
	}

	select {
	case <-a.ghostPruneDone:
	case <-ctx.Done():
		if a.logger != nil {
			a.logger.Warn("ghost_prune_stop_timeout", slog.Any("error", ctx.Err()))
		}
	}
}

func (a *App) closeSteps(ctx context.Context) []func() error {
	steps := make([]func() error, 0, 6)

	if a.webhook != nil {
		steps = append(steps, a.webhook.Close)
	}

	if a.webhookTaskPool != nil {
		steps = append(steps, func() error {
			if ctxPool, ok := a.webhookTaskPool.(interface {
				StopAndWaitContext(context.Context) error
			}); ok {
				return ctxPool.StopAndWaitContext(ctx)
			}

			a.webhookTaskPool.StopAndWait()

			return nil
		})
	}

	if a.botCloser != nil {
		steps = append(steps, func() error {
			if ctxCloser, ok := a.botCloser.(interface {
				CloseContext(context.Context) error
			}); ok {
				return ctxCloser.CloseContext(ctx)
			}

			return a.botCloser.Close()
		})
	}

	if a.irisClient != nil {
		steps = append(steps, a.irisClient.Close)
	}

	if a.h3Server != nil {
		steps = append(steps, func() error { return a.shutdownHTTP3Server(ctx) })
	}

	if a.metricsServer != nil {
		steps = append(steps, func() error { return a.shutdownMetricsServer(ctx) })
	}

	if a.pprofServer != nil {
		steps = append(steps, func() error { return a.shutdownPprofServer(ctx) })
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

func (a *App) shutdownHTTP3Server(ctx context.Context) error {
	if err := a.h3Server.Shutdown(ctx); err != nil && !errors.Is(err, http.ErrServerClosed) {
		return fmt.Errorf("shutdown h3 server: %w", err)
	}

	return nil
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
