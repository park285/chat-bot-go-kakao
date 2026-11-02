package app

import (
	"context"
	"log/slog"
	"net/http"
	"strings"
	"sync"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	iris "github.com/park285/iris-client-go/v4/iris"
	"github.com/park285/iris-client-go/v4/webhook"
	"github.com/park285/shared-go/v2/pkg/telemetry"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

const (
	readyStatusText       = "ready"
	readyCacheProblemName = "ready-cache"
)

func (a *App) routes() http.Handler {
	// crosscutting:allow webhook 경로는 webhook handler의 HMAC 검증으로, admin 경로는 admin.Authorizer로 보호되며, telemetry는 tracing만 감싼다
	mux := http.NewServeMux()
	mux.Handle(webhook.PathWebhook, a.webhook)

	if a.metrics != nil && a.metricsRouteEnabled() {
		mux.Handle("/metrics", authenticatedMetricsHandler(a.metrics.Handler(), a.cfg.MetricsAuthToken))
	}

	a.registerReadyRuntimeRoute(mux)

	if a.cfg != nil && a.cfg.AdminEnabled && a.sessionStore != nil {
		adminLimiter := newAdminRateLimiter(a.cfg.AdminRateLimit, a.cfg.AdminRateWindow)

		adminAuthorizer := admin.NewAuthorizer(a.cfg.AdminToken, a.cfg.AdminUserIDs, a.cfg.AdminUserRoles, adminLimiter)
		mux.Handle("/admin/analytics", admin.NewAnalyticsHandler(adminAuthorizer, a.analytics))

		if a.metrics != nil && a.cfg.MetricsEnabled {
			mux.Handle("/admin/metrics", adminAuthorizer.Wrap(admin.RoleViewer, a.metrics.Handler()))
		}

		mux.Handle("/admin/", admin.NewHandlerWithAuthorizer(adminAuthorizer, a.startedAt, func(ctx context.Context) admin.StatusResponse {
			// /ready/runtime과 같은 cache·시간 예산을 써서 console 관측 주기마다 의존성을 직접 호출하지 않고,
			// 멈춘 의존성 하나가 응답을 console GET 예산 밖으로 밀어내지 않게 한다.
			checkCtx, cancel := context.WithTimeout(ctx, a.readyTimeout())
			defer cancel()

			status := a.cachedDependencyStatus(checkCtx)

			return admin.BuildStatusResponse(a.cfg, a.metrics, status.Deps, status.Problems)
		}, a.sessionTargets, audit.NewValkeyAuditLog(a.valkeyClient, a.cfg.AdminAuditMaxEntries, a.cfg.AdminAuditRetention), a.logger))
	}

	runtimekit.RegisterHealthRoutes(mux, runtimekit.HealthRoutesOptions{
		DependencyStatus: func(ctx context.Context) (admin.DependencyStatus, []string) {
			status := a.publicReadyStatus(ctx)
			return status.Deps, status.Problems
		},
		ReadyTimeout:           a.readyTimeout(),
		ReadyIncludeDependency: false,
	})

	return telemetry.NewPublicHTTPHandler(mux, "http.server", telemetry.HTTPHandlerOptions{
		Filter: func(r *http.Request) bool {
			switch r.URL.Path {
			case iris.PathHealth, iris.PathReady, "/ready/runtime", "/metrics":
				return false
			default:
				return true
			}
		},
		SpanRoutePattern: true,
	})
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
		adminLimiter := newAdminRateLimiter(a.cfg.AdminRateLimit, a.cfg.AdminRateWindow)
		adminAuthorizer := admin.NewAuthorizer(a.cfg.AdminToken, a.cfg.AdminUserIDs, a.cfg.AdminUserRoles, adminLimiter)
		mux.Handle("/ready/runtime", adminAuthorizer.Wrap(admin.RoleViewer, http.HandlerFunc(a.readyRuntime)))

		return
	}

	if a.cfg.ReadyRuntimePublic {
		mux.HandleFunc("/ready/runtime", a.readyRuntimePublic)
	}
}

func (a *App) readyRuntime(w http.ResponseWriter, r *http.Request) {
	checkCtx, cancel := context.WithTimeout(r.Context(), a.readyTimeout())
	defer cancel()

	status := a.cachedDependencyStatus(checkCtx)
	payload := admin.BuildStatusResponse(a.cfg, a.metrics, status.Deps, status.Problems)
	statusCode := http.StatusOK

	if payload.Status != readyStatusText {
		statusCode = http.StatusServiceUnavailable
	}

	writeJSON(w, statusCode, payload)
}

func (a *App) readyRuntimePublic(w http.ResponseWriter, r *http.Request) {
	checkCtx, cancel := context.WithTimeout(r.Context(), a.readyTimeout())
	defer cancel()

	status := a.cachedDependencyStatus(checkCtx)
	statusText := admin.ReadyStatusText(status.Problems)
	statusCode := http.StatusOK

	if statusText != readyStatusText {
		statusCode = http.StatusServiceUnavailable
	}

	writeJSON(w, statusCode, map[string]string{"status": statusText})
}

func (a *App) dependencyStatus(ctx context.Context) runtimekit.DependencyStatusSnapshot {
	status := evaluateBotDependencyStatusWithIrisReady(ctx, a.valkeyClient, a.metadataPool, irisReadyProbe(a.irisClient, a.logger, &a.irisReady), a.quotaPool)

	if a.writerGuard != nil && a.writerGuard.Err() != nil {
		status.Problems = append(status.Problems, "writer-guard")
	}

	return status
}

func (a *App) cachedDependencyStatus(ctx context.Context) runtimekit.DependencyStatusSnapshot {
	return runtimekit.CachedDependencyStatus(ctx, a.readyCache, a.dependencyStatus)
}

func (a *App) publicReadyStatus(_ context.Context) runtimekit.DependencyStatusSnapshot {
	if a == nil || a.readyCache == nil {
		return runtimekit.DependencyStatusSnapshot{Problems: []string{readyCacheProblemName}}
	}

	deps, problems, ok := a.readyCache.Load(time.Now().UTC())
	if !ok {
		return runtimekit.DependencyStatusSnapshot{Problems: []string{readyCacheProblemName}}
	}

	return runtimekit.DependencyStatusSnapshot{Deps: deps, Problems: problems}
}

func (a *App) readyTimeout() time.Duration {
	if a == nil || a.cfg == nil || a.cfg.ReadyTimeout <= 0 {
		return 4 * time.Second
	}

	return a.cfg.ReadyTimeout
}

func evaluateBotDependencyStatusWithIrisReady(ctx context.Context, valkeyClient valkey.Client, metadataPool *pgxpool.Pool, irisReady func(context.Context) bool, quotaPool *pgxpool.Pool) runtimekit.DependencyStatusSnapshot {
	checks := []runtimekit.DependencyCheck{
		runtimekit.NewValkeyDependencyCheck(valkeyClient),
		runtimekit.NewDependencyCheck("iris", irisReady, func(report *admin.DependencyStatus) { report.Iris = true }),
	}

	if metadataPool != nil {
		checks = append(checks, runtimekit.NewErrorPingDependencyCheck("postgres", metadataPool, func(report *admin.DependencyStatus) { report.Postgres = true }))
	}

	if quotaPool != nil {
		checks = append(checks, runtimekit.NewErrorPingDependencyCheck("quota-db", quotaPool, func(report *admin.DependencyStatus) {
			report.QuotaDB = true
		}))
	}

	return runtimekit.EvaluateDependencyStatus(ctx, checks...)
}

type irisPinger interface {
	Ping(context.Context) error
}

// irisReadyState는 readiness 갱신 주기마다 반복되는 같은 실패를 한 번만 남기려고 직전 결과를 기억한다.
// 2026-11-02 Iris 재시작 구간에 warmer가 시간당 최대 191건의 같은 실패를 남겼다. 갱신 주기 확인과 HTTP
// read-through가 동시에 확인할 수 있으므로 전환 판단과 로그를 한 잠금 안에서 해, 마지막 로그가 실제 상태와 어긋나지 않게 한다.
type irisReadyState struct {
	mu       sync.Mutex
	failing  bool
	failures int64
}

// recordFailure는 성공→실패 전환만 남긴다. 상태를 넘기지 않은 수동 상태 조회는 매 실패를 남긴다.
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

// irisReadyProbe는 Iris /ready를 한 번만 확인한다. SDK Ping은 재시도·로그를 하지 않으므로 실패 원인은 여기서
// 남기고, 재시도 없이 다음 readiness 갱신 주기가 다시 확인한다.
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
