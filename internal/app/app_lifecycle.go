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

	errCh := make(chan error, 4)

	if a.h3Server != nil {
		// crosscutting:allow ListenAndServe error is delivered via errCh; no in-goroutine panic surface
		go func() {
			a.logger.Info("bot_h3_server_started", slog.String("addr", a.h3Server.Addr))

			if err := a.h3Server.ListenAndServe(); err != nil && !errors.Is(err, http.ErrServerClosed) {
				errCh <- err
				return
			}

			errCh <- nil
		}()
	}

	a.startHTTPListener("bot_metrics_server_started", a.metricsServer, errCh)
	a.startHTTPListener("bot_pprof_server_started", a.pprofServer, errCh)
	a.startWriterGuardMonitor(errCh)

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

func (a *App) startWriterGuardMonitor(errCh chan<- error) {
	if a == nil || a.writerGuard == nil {
		return
	}

	// crosscutting:allow select-only writer-guard monitor; forwards loss to errCh with no panic path
	go func() {
		select {
		case <-a.writerGuard.Lost():
			if err := a.writerGuard.Err(); err != nil {
				errCh <- fmt.Errorf("valkey writer guard lost: %w", err)
			}
		case <-a.writerGuard.Done():
			if err := a.writerGuard.Err(); err != nil {
				errCh <- fmt.Errorf("valkey writer guard lost: %w", err)
			}
		}
	}()
}

func (a *App) startHTTPListener(startedMsg string, server *http.Server, errCh chan<- error) {
	if server == nil {
		return
	}

	// crosscutting:allow ListenAndServe error is delivered via errCh; no in-goroutine panic surface
	go func() {
		a.logger.Info(startedMsg, slog.String("addr", server.Addr))

		if err := server.ListenAndServe(); err != nil && !errors.Is(err, http.ErrServerClosed) {
			errCh <- err
			return
		}

		errCh <- nil
	}()
}

func (a *App) Close(ctx context.Context) error {
	// 백그라운드 goroutine을 먼저 중지하고 종료를 대기하여 닫힌 리소스 접근을 방지한다.
	a.stopGhostPruneLoop(ctx)
	a.stopReadyCacheWarmer(ctx)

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

//nolint:maintidx // close order is intentionally centralized so shutdown sequencing stays visible.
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

	if a.writerGuard != nil {
		steps = append(steps, func() error {
			err := a.writerGuard.CloseContext(ctx)

			a.writerGuard = nil

			if err != nil {
				return fmt.Errorf("close writer guard: %w", err)
			}

			return nil
		})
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
