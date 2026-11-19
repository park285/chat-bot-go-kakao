package app

import (
	"context"
	"log/slog"
	"net/http"
	"slices"
	"strings"
	"sync"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

const (
	readyStatusText       = "ready"
	readyCacheProblemName = "ready-cache"
)

func (a *App) routes() http.Handler {
	mux := http.NewServeMux()
	mux.Handle(webhook.PathWebhook, a.webhook)

	if a.metrics != nil && a.metricsRouteEnabled() {
		mux.Handle("/metrics", authenticatedMetricsHandler(a.metrics.Handler(), a.cfg.MetricsAuthToken))
	}

	a.registerReadyRuntimeRoute(mux)

	if a.cfg != nil && a.cfg.AdminEnabled && a.sessionStore != nil {
		mux.Handle("/admin/analytics", admin.NewAnalyticsHandler(a.adminAuthorizer, a.analytics))

		if a.metrics != nil && a.cfg.MetricsEnabled {
			mux.Handle("/admin/metrics", a.adminAuthorizer.Wrap(admin.RoleViewer, a.metrics.Handler()))
		}

		mux.Handle("/admin/", admin.NewHandlerWithAuthorizer(a.adminAuthorizer, a.startedAt, func(ctx context.Context) admin.StatusResponse {
			checkCtx, cancel := context.WithTimeout(ctx, a.cfg.ReadyTimeout)
			defer cancel()

			status := a.cachedDependencyStatus(checkCtx)

			return admin.BuildStatusResponse(a.cfg, a.metrics, status.Deps, status.Problems)
		}, a.sessionTargets, a.adminAudit, a.logger))
	}

	runtimekit.RegisterHealthRoutes(mux, runtimekit.HealthRoutesOptions{
		DependencyStatus: func(ctx context.Context) (runtimekit.DependencyStatus, []string) {
			status := a.publicReadyStatus(ctx)
			return status.Deps, status.Problems
		},
		ReadyTimeout: a.cfg.ReadyTimeout,
	})

	return mux
}

func (a *App) metricsRouteEnabled() bool {
	if a == nil || a.cfg == nil {
		return false
	}

	return a.cfg.MetricsEnabled && a.cfg.MetricsPublicEnabled
}

func (a *App) registerReadyRuntimeRoute(mux *http.ServeMux) {
	if a == nil || a.cfg == nil {
		return
	}

	if a.cfg.AdminEnabled && strings.TrimSpace(a.cfg.AdminToken) != "" {
		mux.Handle("/ready/runtime", a.adminAuthorizer.Wrap(admin.RoleViewer, http.HandlerFunc(a.readyRuntime)))

		return
	}

	if a.cfg.ReadyRuntimePublic {
		mux.HandleFunc("/ready/runtime", a.readyRuntimePublic)
	}
}

func (a *App) readyRuntime(w http.ResponseWriter, r *http.Request) {
	checkCtx, cancel := context.WithTimeout(r.Context(), a.cfg.ReadyTimeout)
	defer cancel()

	status := a.cachedDependencyStatus(checkCtx)
	payload := admin.BuildStatusResponse(a.cfg, a.metrics, status.Deps, status.Problems)
	statusCode := http.StatusOK

	if payload.Status != readyStatusText {
		statusCode = http.StatusServiceUnavailable
	}

	runtimekit.WriteJSON(w, statusCode, payload)
}

func (a *App) readyRuntimePublic(w http.ResponseWriter, r *http.Request) {
	checkCtx, cancel := context.WithTimeout(r.Context(), a.cfg.ReadyTimeout)
	defer cancel()

	status := a.cachedDependencyStatus(checkCtx)
	statusText := runtimekit.ReadyStatusText(status.Problems)
	statusCode := http.StatusOK

	if statusText != readyStatusText {
		statusCode = http.StatusServiceUnavailable
	}

	runtimekit.WriteJSON(w, statusCode, map[string]string{"status": statusText})
}

func (a *App) dependencyStatus(ctx context.Context) runtimekit.DependencyStatusSnapshot {
	status := evaluateBotDependencyStatusWithIrisReady(ctx, a.valkeyClient, a.metadataPool, irisReadyProbe(a.irisClient, a.logger, &a.irisReady), a.quotaPool)

	return a.withRuntimeProblems(status)
}

func (a *App) cachedDependencyStatus(ctx context.Context) runtimekit.DependencyStatusSnapshot {
	return a.withRuntimeProblems(runtimekit.CachedDependencyStatus(ctx, a.readyCache, a.dependencyStatus))
}

func (a *App) publicReadyStatus(_ context.Context) runtimekit.DependencyStatusSnapshot {
	deps, problems, ok := a.readyCache.Load(time.Now().UTC())
	if !ok {
		return runtimekit.DependencyStatusSnapshot{Problems: []string{readyCacheProblemName}}
	}

	return a.withRuntimeProblems(runtimekit.DependencyStatusSnapshot{Deps: deps, Problems: problems})
}

func (a *App) withRuntimeProblems(status runtimekit.DependencyStatusSnapshot) runtimekit.DependencyStatusSnapshot {
	if a.writerGuard != nil && a.writerGuard.Err() != nil && !slices.Contains(status.Problems, "writer-guard") {
		status.Problems = append(slices.Clone(status.Problems), "writer-guard")
	}

	if a.webhookInbox != nil && a.webhookInbox.Err() != nil && !slices.Contains(status.Problems, "webhook-inbox") {
		status.Problems = append(slices.Clone(status.Problems), "webhook-inbox")
	}

	return status
}

func evaluateBotDependencyStatusWithIrisReady(ctx context.Context, valkeyClient valkey.Client, metadataPool *pgxpool.Pool, irisReady func(context.Context) bool, quotaPool *pgxpool.Pool) runtimekit.DependencyStatusSnapshot {
	checks := []runtimekit.DependencyCheck{
		runtimekit.NewValkeyDependencyCheck(valkeyClient),
		runtimekit.NewDependencyCheck("iris", irisReady, func(report *runtimekit.DependencyStatus) { report.Iris = true }),
	}

	if metadataPool != nil {
		checks = append(checks, runtimekit.NewErrorPingDependencyCheck("postgres", metadataPool, func(report *runtimekit.DependencyStatus) { report.Postgres = true }))
	}

	if quotaPool != nil {
		checks = append(checks, runtimekit.NewErrorPingDependencyCheck("quota-db", quotaPool, func(report *runtimekit.DependencyStatus) {
			report.QuotaDB = true
		}))
	}

	return runtimekit.EvaluateDependencyStatus(ctx, checks...)
}

type irisPinger interface {
	Ping(context.Context) error
}

type irisReadyState struct {
	mu       sync.Mutex
	failing  bool
	failures int64
}

func (s *irisReadyState) recordFailure(logger *slog.Logger, err error) {
	if s == nil {
		logIrisReadyFailure(logger, err)

		return
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	s.failures++

	if s.failing {
		return
	}

	s.failing = true

	logIrisReadyFailure(logger, err)
}

func (s *irisReadyState) recordSuccess(logger *slog.Logger) {
	if s == nil {
		return
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	if !s.failing {
		return
	}

	failed := s.failures

	s.failing, s.failures = false, 0

	if logger != nil {
		logger.Info("iris_ready_probe_recovered", slog.Int64("failed_probes", failed))
	}
}

func logIrisReadyFailure(logger *slog.Logger, err error) {
	if logger != nil {
		logger.Warn("iris_ready_probe_failed", slog.Any("error", err))
	}
}

func irisReadyProbe(client irisPinger, logger *slog.Logger, state *irisReadyState) func(context.Context) bool {
	return func(ctx context.Context) bool {
		if client == nil {
			return false
		}

		if err := client.Ping(ctx); err != nil {
			state.recordFailure(logger, err)

			return false
		}

		state.recordSuccess(logger)

		return true
	}
}
