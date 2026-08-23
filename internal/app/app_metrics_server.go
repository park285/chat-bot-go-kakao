package app

import (
	"crypto/sha256"
	"crypto/subtle"
	"net/http"
	"strings"

	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

// 운영 표면이 H3+mTLS 전용이라 Prometheus가 직접 scrape하지 못해,
// /metrics만 노출하는 평문 HTTP/1.1 리스너를 분리한다(PR-P1-05).
func newMetricsListener(cfg *config.Config, metrics *observability.Metrics, registries ...*workercontract.Registry) *http.Server {
	// crosscutting:allow 내부 전용 평문 metrics 리스너(외부 미노출), 단일 Prometheus 핸들러
	mux := http.NewServeMux()
	mux.Handle("/metrics", authenticatedMetricsHandler(metrics.Handler(), cfg.MetricsAuthToken))

	if len(registries) > 0 && registries[0] != nil {
		mux.Handle("/diagnostics/workers", authenticatedMetricsHandler(registries[0].Handler(), cfg.MetricsAuthToken))
	}

	return &http.Server{
		Addr:              cfg.MetricsListenAddr,
		Handler:           mux,
		ReadHeaderTimeout: cfg.HTTPReadHeaderTimeout,
		ReadTimeout:       cfg.HTTPReadTimeout,
		WriteTimeout:      cfg.HTTPWriteTimeout,
		IdleTimeout:       cfg.HTTPIdleTimeout,
	}
}

// 토큰이 비면 sha256("")끼리 일치해 `Authorization: Bearer ` 하나로 통과하므로,
// 비교 이전에 토큰 설정 여부를 별도 항으로 확인해야 한다.
func authenticatedMetricsHandler(next http.Handler, token string) http.Handler {
	configured := strings.TrimSpace(token) != ""
	expected := sha256.Sum256([]byte(token))

	return http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		scheme, candidate, ok := strings.Cut(r.Header.Get("Authorization"), " ")
		candidateHash := sha256.Sum256([]byte(candidate))

		if !configured || !ok || !strings.EqualFold(scheme, "Bearer") || subtle.ConstantTimeCompare(expected[:], candidateHash[:]) != 1 {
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
