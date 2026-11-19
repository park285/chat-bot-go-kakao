package app

import (
	"net/http"
	"strings"

	"github.com/park285/shared-go/v2/pkg/httputil"
	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

func newMetricsListener(cfg *config.Config, metrics *observability.Metrics, registry *workercontract.Registry) *http.Server {
	mux := http.NewServeMux()
	mux.Handle("/metrics", authenticatedMetricsHandler(metrics.Handler(), cfg.MetricsAuthToken))
	mux.Handle("/diagnostics/workers", authenticatedMetricsHandler(registry.Handler(), cfg.MetricsAuthToken))

	return &http.Server{
		Addr:              cfg.MetricsListenAddr,
		Handler:           mux,
		ReadHeaderTimeout: cfg.HTTPReadHeaderTimeout,
		ReadTimeout:       cfg.HTTPReadTimeout,
		WriteTimeout:      cfg.HTTPWriteTimeout,
		IdleTimeout:       cfg.HTTPIdleTimeout,
	}
}

func authenticatedMetricsHandler(next http.Handler, token string) http.Handler {
	configured := strings.TrimSpace(token) != ""

	return http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		scheme, candidate, ok := strings.Cut(r.Header.Get("Authorization"), " ")

		if !configured || !ok || !strings.EqualFold(scheme, "Bearer") || !httputil.ConstantTimeStringEqual(candidate, token) {
			w.Header().Set("WWW-Authenticate", "Bearer")
			http.Error(w, http.StatusText(http.StatusUnauthorized), http.StatusUnauthorized)

			return
		}

		next.ServeHTTP(w, r)
	})
}

func (a *App) metricsListenerEnabled() bool {
	return a != nil && a.cfg != nil && a.cfg.MetricsListenAddr != "" && a.cfg.MetricsEnabled && a.metrics != nil
}
