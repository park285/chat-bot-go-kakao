package memoryapp

import (
	"context"
	"fmt"
	"net/http"

	"go.opentelemetry.io/contrib/instrumentation/net/http/otelhttp"
	"golang.org/x/net/http2"
	"golang.org/x/net/http2/h2c"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	memoryhttp "github.com/kapu/chat-bot-go-kakao/internal/memory/http"
	"github.com/kapu/chat-bot-go-kakao/internal/memory/queue"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

func newMemoryHTTPServer(cfg *config.Config, app *App, services memoryAppServices, consumer *queue.Consumer, metrics *observability.Metrics) *http.Server {
	loader := &contextLoader{personal: services.personal, store: app.store}
	memoryHandler := memoryhttp.NewHandler(cfg.MemoryServiceToken, loader)
	adminHandler := newAdminHandler(app, services.guard, consumer)
	mux := http.NewServeMux()
	mux.Handle("/internal/memory/", memoryHandler)
	mux.Handle("/admin/", adminHandler)

	if metrics != nil && (cfg == nil || cfg.MetricsPublicEnabled) {
		mux.Handle("/metrics", metrics.Handler())
	}

	runtimekit.RegisterHealthRoutes(mux, runtimekit.HealthRoutesOptions{
		DependencyStatus: func(ctx context.Context) (admin.DependencyStatus, []string) {
			status := app.cachedDependencyStatus(ctx)
			return status.deps, status.problems
		},
		ReadyIncludeDependency: true,
		DependencyPayload:      memoryReadyDependencyPayload,
	})

	return &http.Server{
		Addr:              fmt.Sprintf(":%d", cfg.ServerPort),
		Handler:           h2c.NewHandler(otelhttp.NewHandler(mux, "http.server"), &http2.Server{}),
		ReadHeaderTimeout: cfg.HTTPReadHeaderTimeout,
		ReadTimeout:       cfg.HTTPReadTimeout,
		WriteTimeout:      cfg.HTTPWriteTimeout,
		IdleTimeout:       cfg.HTTPIdleTimeout,
	}
}
