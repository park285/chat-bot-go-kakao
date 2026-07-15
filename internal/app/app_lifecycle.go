package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net/http"
	"strings"
	"time"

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
	a.startWorkerProfileDriftLoop(ctx)

	select {
	case <-ctx.Done():
		if err := a.Close(context.WithoutCancel(ctx)); err != nil {
			return fmt.Errorf("close app after run context cancellation: %w", err)
		}

		return nil
	case err := <-errCh:
		closeErr := a.Close(context.WithoutCancel(ctx))

		if err == nil {
			if closeErr != nil {
				return fmt.Errorf("close app after runtime exit: %w", closeErr)
			}

			return nil
		}

		if closeErr != nil {
			return errors.Join(err, fmt.Errorf("close app after runtime failure: %w", closeErr))
		}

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
	if a == nil {
		return nil
	}

	if ctx == nil {
		ctx = context.Background()
	}

	httpTimeout, workerTimeout := a.shutdownTimeouts()

	var closeErrs []error

	if err := runCloseStage(ctx, httpTimeout, a.h3IngressCloseSteps(), a.logger); err != nil {
		closeErrs = append(closeErrs, fmt.Errorf("stop ingress: %w", err))
	}

	if err := runCloseStage(ctx, workerTimeout, a.webhookAdmissionCloseSteps(), a.logger); err != nil {
		closeErrs = append(closeErrs, fmt.Errorf("stop webhook admission: %w", err))
	}

	maintenanceCtx, maintenanceCancel := boundedShutdownContext(ctx, workerTimeout)
	a.stopGhostPruneLoop(maintenanceCtx)
	a.stopMemoryPruneLoop(maintenanceCtx)
	a.stopReadyCacheWarmer(maintenanceCtx)
	a.stopWorkerProfileDriftLoop(maintenanceCtx)
	maintenanceCancel()

	workersDrained := true

	if err := runCloseStage(ctx, workerTimeout, a.workerCloseSteps(), a.logger); err != nil {
		workersDrained = false

		closeErrs = append(closeErrs, fmt.Errorf("stop workers: %w", err))
	}

	if workersDrained {
		resourceSteps := append(a.resourceCloseSteps(), a.runtimeTailCloseStep())
		if err := runCloseStage(ctx, httpTimeout, resourceSteps, a.logger); err != nil {
			closeErrs = append(closeErrs, fmt.Errorf("close runtime resources: %w", err))
		}
	}

	if len(closeErrs) > 0 {
		return fmt.Errorf("close app: %w", errors.Join(closeErrs...))
	}

	return nil
}

func (a *App) shutdownTimeouts() (time.Duration, time.Duration) {
	httpTimeout := 10 * time.Second
	workerTimeout := 30 * time.Second

	if a != nil && a.cfg != nil {
		if a.cfg.HTTPShutdownTimeout > 0 {
			httpTimeout = a.cfg.HTTPShutdownTimeout
		}

		if a.cfg.WorkerShutdownTimeout > 0 {
			workerTimeout = a.cfg.WorkerShutdownTimeout
		}
	}

	return httpTimeout, workerTimeout
}

func runCloseStage(parent context.Context, timeout time.Duration, steps []lifecycle.CloseStep, logger *slog.Logger) error {
	if len(steps) == 0 {
		return nil
	}

	ctx, cancel := boundedShutdownContext(parent, timeout)

	defer cancel()

	if err := lifecycle.RunCloseSteps(ctx, logger, steps); err != nil {
		return fmt.Errorf("run close stage: %w", err)
	}

	return nil
}

func boundedShutdownContext(parent context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	if timeout <= 0 {
		return context.WithCancel(parent)
	}

	return context.WithTimeout(parent, timeout)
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

func (a *App) closeSteps() []lifecycle.CloseStep {
	steps := append(a.h3IngressCloseSteps(), a.webhookAdmissionCloseSteps()...)

	steps = append(steps, a.workerCloseSteps()...)
	steps = append(steps, a.resourceCloseSteps()...)

	return steps
}

func (a *App) h3IngressCloseSteps() []lifecycle.CloseStep {
	if a == nil || a.h3Server == nil {
		return nil
	}

	return []lifecycle.CloseStep{{
		Name:  "h3 ingress",
		Close: func(ctx context.Context) error { return a.shutdownHTTP3Server(ctx) },
	}}
}

func (a *App) webhookAdmissionCloseSteps() []lifecycle.CloseStep {
	if a == nil || a.webhook == nil {
		return nil
	}

	return []lifecycle.CloseStep{{
		Name: "webhook admission",
		Close: func(ctx context.Context) error {
			return a.webhook.CloseContext(ctx)
		},
	}}
}

func (a *App) workerCloseSteps() []lifecycle.CloseStep {
	steps := make([]lifecycle.CloseStep, 0, 4)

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

	if a.webhookInbox != nil {
		steps = append(steps, lifecycle.CloseStep{
			Name:  "webhook inbox",
			Close: a.webhookInbox.CloseContext,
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

	if a.sessionStore != nil {
		if closer, ok := a.sessionStore.(interface {
			CloseContext(context.Context) error
		}); ok {
			steps = append(steps, lifecycle.CloseStep{
				Name:  "session compaction pool",
				Close: closer.CloseContext,
			})
		}
	}

	return steps
}

func (a *App) resourceCloseSteps() []lifecycle.CloseStep {
	steps := make([]lifecycle.CloseStep, 0, 7)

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

	return steps
}
