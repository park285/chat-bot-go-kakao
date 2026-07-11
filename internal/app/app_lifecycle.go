package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net/http"
	"strings"

	"github.com/park285/shared-go/pkg/runtime/lifecycle"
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
		// crosscutting:allow ListenAndServe 에러는 errCh로 전달되며, goroutine 내부에 panic 표면이 없다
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

	// crosscutting:allow select만 사용하는 writer-guard 모니터로, 손실을 errCh로 전달하며 panic 경로가 없다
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

	// crosscutting:allow ListenAndServe 에러는 errCh로 전달되며, goroutine 내부에 panic 표면이 없다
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
	a.stopMemoryPruneLoop(ctx)
	a.stopReadyCacheWarmer(ctx)

	steps := append(a.closeSteps(), a.runtimeTailCloseStep())

	if err := lifecycle.RunCloseSteps(ctx, a.logger, steps); err != nil {
		return fmt.Errorf("close app: %w", err)
	}

	return nil
}

func (a *App) runtimeTailCloseStep() lifecycle.CloseStep {
	return lifecycle.CloseStep{
		Name: "runtime tail",
		Close: func(ctx context.Context) error {
			tailErrs := CollectRuntimeTailCloseErrors(ctx, a.traceShutdown, a.logCloser, func() {
				if a.valkeyClient != nil {
					a.valkeyClient.Close()
				}
			})

			if len(tailErrs) > 0 {
				return errors.New(strings.Join(tailErrs, "; "))
			}

			return nil
		},
	}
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

//nolint:funlen,maintidx // close 순서를 의도적으로 한곳에 모아 shutdown 시퀀싱이 드러나도록 유지한다. CloseStep 래핑으로 길이만 늘 뿐 분기 복잡도는 없다.
func (a *App) closeSteps() []lifecycle.CloseStep {
	steps := make([]lifecycle.CloseStep, 0, 10)

	if a.webhook != nil {
		steps = append(steps, lifecycle.CloseStep{
			Name:  "webhook",
			Close: func(context.Context) error { return a.webhook.Close() },
		})
	}

	if a.webhookTaskPool != nil {
		steps = append(steps, lifecycle.CloseStep{
			Name: "webhook task pool",
			Close: func(ctx context.Context) error {
				if ctxPool, ok := a.webhookTaskPool.(interface {
					StopAndWaitContext(context.Context) error
				}); ok {
					return ctxPool.StopAndWaitContext(ctx)
				}

				a.webhookTaskPool.StopAndWait()

				return nil
			},
		})
	}

	if a.botCloser != nil {
		steps = append(steps, lifecycle.CloseStep{
			Name: "bot",
			Close: func(ctx context.Context) error {
				if ctxCloser, ok := a.botCloser.(interface {
					CloseContext(context.Context) error
				}); ok {
					return ctxCloser.CloseContext(ctx)
				}

				return a.botCloser.Close()
			},
		})
	}

	if a.irisClient != nil {
		steps = append(steps, lifecycle.CloseStep{
			Name:  "iris client",
			Close: func(context.Context) error { return a.irisClient.Close() },
		})
	}

	if a.writerGuard != nil {
		steps = append(steps, lifecycle.CloseStep{
			Name: "writer guard",
			Close: func(ctx context.Context) error {
				err := a.writerGuard.CloseContext(ctx)

				a.writerGuard = nil

				if err != nil {
					return fmt.Errorf("close writer guard: %w", err)
				}

				return nil
			},
		})
	}

	if a.h3Server != nil {
		steps = append(steps, lifecycle.CloseStep{
			Name:  "h3 server",
			Close: func(ctx context.Context) error { return a.shutdownHTTP3Server(ctx) },
		})
	}

	if a.metricsServer != nil {
		steps = append(steps, lifecycle.CloseStep{
			Name:  "metrics server",
			Close: func(ctx context.Context) error { return a.shutdownMetricsServer(ctx) },
		})
	}

	if a.pprofServer != nil {
		steps = append(steps, lifecycle.CloseStep{
			Name:  "pprof server",
			Close: func(ctx context.Context) error { return a.shutdownPprofServer(ctx) },
		})
	}

	if a.quotaDB != nil {
		steps = append(steps, lifecycle.CloseStep{
			Name:  "quota db",
			Close: func(context.Context) error { return a.quotaDB.Close() },
		})
	}

	if a.metadataPool != nil {
		steps = append(steps, lifecycle.CloseStep{
			Name: "metadata pool",
			Close: func(context.Context) error {
				a.metadataPool.Close()

				return nil
			},
		})
	}

	return steps
}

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
