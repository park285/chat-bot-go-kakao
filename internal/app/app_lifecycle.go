package app

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net/http"
	"time"

	"github.com/park285/shared-go/v2/pkg/panicguard"
	"github.com/park285/shared-go/v2/pkg/runtime/lifecycle"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
)

func (a *App) Run(ctx context.Context) error {
	h3Server, err := newBotHTTP3Server(a.cfg, a.routes(), a.logger)
	if err != nil {
		return errors.Join(fmt.Errorf("create h3 server: %w", err), a.Close(context.WithoutCancel(ctx)))
	}

	a.h3Server = h3Server

	if a.metricsListenerEnabled() {
		a.metricsServer = newMetricsListener(a.cfg, a.metrics, a.workerRegistry)
	}

	if a.pprofListenerEnabled() {
		a.pprofServer = newPprofListener(a.cfg, a.adminAuthorizer)
	}

	monitorCtx, cancelMonitor := context.WithCancel(ctx)
	defer cancelMonitor()

	errCh := a.runtimeErrors
	if errCh == nil {
		errCh = make(chan error, 5)
		a.startWriterGuardMonitor(errCh)
	}

	// crosscutting:allow ListenAndServe 에러는 errCh로 전달되며, goroutine 내부에 panic 표면이 없다
	go func() {
		a.logger.Info("bot_h3_server_started", slog.String("addr", a.h3Server.Addr))

		if err := a.h3Server.ListenAndServe(); err != nil && !errors.Is(err, http.ErrServerClosed) {
			errCh <- err
			return
		}

		errCh <- nil
	}()

	a.startHTTPListener("bot_metrics_server_started", a.metricsServer, errCh)
	a.startHTTPListener("bot_pprof_server_started", a.pprofServer, errCh)
	a.startInboxMonitor(monitorCtx, errCh)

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

	writerGuard := a.writerGuard

	// crosscutting:allow select만 사용하는 writer-guard 모니터로, 손실을 errCh로 전달하며 panic 경로가 없다
	go func() {
		select {
		case <-writerGuard.Lost():
			if err := writerGuard.Err(); err != nil {
				a.cancelRuntimeWork()

				errCh <- fmt.Errorf("valkey writer guard lost: %w", err)
			}
		case <-writerGuard.Done():
			if err := writerGuard.Err(); err != nil {
				a.cancelRuntimeWork()

				errCh <- fmt.Errorf("valkey writer guard lost: %w", err)
			}
		}
	}()
}

func (a *App) cancelRuntimeWork() {
	if a != nil && a.runtimeCancel != nil {
		a.runtimeCancel()
	}
}

func (a *App) startInboxMonitor(ctx context.Context, errCh chan<- error) {
	if a == nil || a.webhookInbox == nil {
		return
	}

	inbox := a.webhookInbox

	go panicguard.Run(a.logger, goroutinelog.Contract, "webhook_inbox_monitor", func() {
		select {
		case <-inbox.Failed():
			a.cancelRuntimeWork()

			errCh <- fmt.Errorf("durable inbox failed: %w", inbox.Err())
		case <-ctx.Done():
		}
	})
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

	httpTimeout, workerTimeout := a.cfg.HTTPShutdownTimeout, a.cfg.WorkerShutdownTimeout

	var closeErrs []error

	if err := runCloseStage(ctx, httpTimeout, a.h3IngressCloseSteps(), a.logger); err != nil {
		closeErrs = append(closeErrs, fmt.Errorf("stop ingress: %w", err))
	}

	if err := runCloseStage(ctx, workerTimeout, a.webhookAdmissionCloseSteps(), a.logger); err != nil {
		closeErrs = append(closeErrs, fmt.Errorf("stop webhook admission: %w", err))
	}

	maintenanceCtx, maintenanceCancel := boundedShutdownContext(ctx, workerTimeout)

	if err := a.workerProfileLoop.stop(maintenanceCtx); err != nil {
		closeErrs = append(closeErrs, err)
	}

	loopsStopped := true

	for _, loop := range []*backgroundLoop{a.ghostPrune, a.readyWarmer, a.valkeySampler, a.mentionPrune, a.analyticsPrune} {
		if err := loop.stop(maintenanceCtx); err != nil {
			loopsStopped = false

			closeErrs = append(closeErrs, err)
		}
	}

	maintenanceCancel()

	workersDrained := true

	if err := runCloseStage(ctx, workerTimeout, a.workerCloseSteps(), a.logger); err != nil {
		workersDrained = false

		closeErrs = append(closeErrs, fmt.Errorf("stop workers: %w", err))
	}

	if workersDrained && loopsStopped {
		resourceSteps := append(a.resourceCloseSteps(), a.runtimeTailCloseStep())
		if err := runCloseStage(ctx, httpTimeout, resourceSteps, a.logger); err != nil {
			closeErrs = append(closeErrs, fmt.Errorf("close runtime resources: %w", err))
		}
	}

	a.cancelRuntimeWork()

	if len(closeErrs) > 0 {
		return fmt.Errorf("close app: %w", errors.Join(closeErrs...))
	}

	return nil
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
			return lifecycle.RunCloseSteps(ctx, a.logger, []lifecycle.CloseStep{
				{Name: "log closer", Close: func(context.Context) error {
					if a.logCloser == nil {
						return nil
					}

					return a.logCloser.Close()
				}},
				{Name: "valkey client", Close: func(context.Context) error {
					if a.valkeyClient != nil {
						a.valkeyClient.Close()
					}

					return nil
				}},
			})
		},
	}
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

	if a.webhookInbox != nil {
		steps = append(steps, lifecycle.CloseStep{
			Name:  "webhook inbox",
			Close: a.webhookInbox.CloseContext,
		})
	}

	if a.botCloser != nil {
		steps = append(steps, lifecycle.CloseStep{
			Name:  "bot",
			Close: a.botCloser.CloseContext,
		})
	}

	if a.sessionStore != nil {
		steps = append(steps, lifecycle.CloseStep{
			Name:  "session compaction pool",
			Close: a.sessionStore.CloseContext,
		})
	}

	if a.analytics != nil {
		steps = append(steps, lifecycle.CloseStep{Name: "analytics writer", Close: a.analytics.CloseContext})
	}

	return steps
}

func (a *App) resourceCloseSteps() []lifecycle.CloseStep {
	steps := make([]lifecycle.CloseStep, 0, 8)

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

	if a.quotaPool != nil {
		steps = append(steps, poolCloseStep("quota pool", a.quotaPool))
	}

	if a.metadataPool != nil {
		steps = append(steps, poolCloseStep("metadata pool", a.metadataPool))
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
