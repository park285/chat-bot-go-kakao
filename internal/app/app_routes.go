package app

import (
	"context"
	"database/sql"
	"net/http"
	"strings"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	iris "github.com/park285/iris-client-go/iris"
	"github.com/park285/iris-client-go/webhook"
	"github.com/valkey-io/valkey-go"
	"go.opentelemetry.io/contrib/instrumentation/net/http/otelhttp"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

const (
	readyStatusText       = "ready"
	readyCacheProblemName = "ready-cache"
)

func (a *App) routes() http.Handler {
	// crosscutting:allow webhook 경로는 requireH3Webhook(H3+mTLS)로, admin 경로는 admin.Authorizer로 보호되며, otelhttp는 tracing만 감싼다
	mux := http.NewServeMux()
	mux.Handle(webhook.PathWebhook, a.requireH3Webhook(a.webhook))

	if a.metrics != nil && a.metricsRouteEnabled() {
		token := ""

		if a.cfg != nil {
			token = a.cfg.MetricsAuthToken
		}

		mux.Handle("/metrics", authenticatedMetricsHandler(a.metrics.Handler(), token))
	}

	a.registerReadyRuntimeRoute(mux)

	if a.cfg != nil && a.cfg.AdminEnabled && a.sessionStore != nil {
		adminLimiter := newAdminRateLimiter(a.cfg.AdminRateLimit, a.cfg.AdminRateWindow)

		adminAuthorizer := admin.NewAuthorizer(a.cfg.AdminToken, a.cfg.AdminUserIDs, a.cfg.AdminUserRoles, adminLimiter)
		if a.metrics != nil && a.cfg.MetricsEnabled {
			mux.Handle("/admin/metrics", adminAuthorizer.Wrap(admin.RoleViewer, a.metrics.Handler()))
		}

		mux.Handle("/admin/", admin.NewHandlerWithAuthorizer(adminAuthorizer, a.startedAt, func(ctx context.Context) admin.StatusResponse {
			status := a.dependencyStatus(ctx)
			return admin.BuildStatusResponseWithWebhookReceive(a.cfg, a.metrics, status.Deps, status.Problems, a.webhookReceiveSummary())
		}, a.sessionStore, audit.NewValkeyAuditLog(a.valkeyClient, a.cfg.AdminAuditMaxEntries, a.cfg.AdminAuditRetention), a.logger))
	}

	runtimekit.RegisterHealthRoutes(mux, runtimekit.HealthRoutesOptions{
		DependencyStatus: func(ctx context.Context) (admin.DependencyStatus, []string) {
			status := a.publicReadyStatus(ctx)
			return status.Deps, status.Problems
		},
		ReadyTimeout:           a.readyTimeout(),
		ReadyIncludeDependency: false,
	})

	return otelhttp.NewHandler(mux, "http.server",
		otelhttp.WithFilter(func(r *http.Request) bool {
			switch r.URL.Path {
			case iris.PathHealth, iris.PathReady, "/ready/runtime", "/metrics":
				return false
			default:
				return true
			}
		}),
	)
}

func (a *App) metricsRouteEnabled() bool {
	if a == nil || a.cfg == nil {
		return true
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
	payload := admin.BuildStatusResponseWithWebhookReceive(a.cfg, a.metrics, status.Deps, status.Problems, a.webhookReceiveSummary())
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

func (a *App) webhookReceiveSummary() *admin.WebhookReceiveSummary {
	if a == nil || a.webhook == nil {
		return nil
	}

	diagnostics := a.webhook.Diagnostics()

	return &admin.WebhookReceiveSummary{
		WorkersConfigured: diagnostics.WorkersConfigured,
		QueueSize:         diagnostics.QueueSize,
		Pending:           diagnostics.Pending,
		InFlight:          diagnostics.InFlight,
		EnqueueRejected:   diagnostics.EnqueueRejected,
		QueueFullCount:    diagnostics.QueueFullCount,
		HandlerTimeouts:   diagnostics.HandlerTimeouts,
	}
}

func (a *App) requireH3Webhook(next http.Handler) http.Handler {
	return http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if a.cfg != nil && a.cfg.H3RequireWebhook && r.ProtoMajor != 3 {
			http.Error(w, "HTTP/3 webhook is required", http.StatusUpgradeRequired)

			return
		}

		next.ServeHTTP(w, r)
	})
}

func (a *App) dependencyStatus(ctx context.Context) runtimekit.DependencyStatusSnapshot {
	memoryEnabled := a.cfg != nil && a.cfg.LongTermMemoryEnabled

	status := evaluateBotDependencyStatusWithIrisReady(ctx, memoryEnabled, a.valkeyClient, a.metadataPool, a.irisDependencyReady, a.quotaDB)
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

func evaluateBotDependencyStatusWithIrisReady(ctx context.Context, memoryEnabled bool, valkeyClient valkey.Client, metadataPool *pgxpool.Pool, irisReady func(context.Context) bool, quotaDB *sql.DB) runtimekit.DependencyStatusSnapshot {
	checks := []runtimekit.DependencyCheck{
		runtimekit.NewValkeyDependencyCheck(valkeyClient),
		runtimekit.NewDependencyCheck("iris", irisReady, func(report *admin.DependencyStatus) { report.Iris = true }),
	}

	if memoryEnabled {
		checks = append(checks,
			runtimekit.NewErrorPingDependencyCheck("postgres", metadataPool, func(report *admin.DependencyStatus) { report.Postgres = true }),
			newPGTrgmDependencyCheck(metadataPool),
		)
	}

	if quotaDB != nil {
		checks = append(checks, runtimekit.NewDependencyCheck("quota-db", func(checkCtx context.Context) bool {
			return quotaDB.PingContext(checkCtx) == nil
		}, func(report *admin.DependencyStatus) {
			report.QuotaDB = true
		}))
	}

	return runtimekit.EvaluateDependencyStatus(ctx, checks...)
}

func newPGTrgmDependencyCheck(pool *pgxpool.Pool) runtimekit.DependencyCheck {
	return runtimekit.NewDependencyCheck("pg_trgm", func(ctx context.Context) bool {
		if pool == nil {
			return false
		}

		var present int

		return pool.QueryRow(ctx, queryPGTrgmPresent).Scan(&present) == nil
	}, nil)
}
