package app

import (
	"net/http"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
)

// 운영 표면이 H3+mTLS 전용이라 Prometheus가 직접 scrape하지 못해,
// /metrics만 노출하는 평문 HTTP/1.1 리스너를 분리한다(PR-P1-05).
func newMetricsListener(cfg *config.Config, metrics *observability.Metrics) *http.Server {
	// crosscutting:allow 내부 전용 평문 metrics 리스너(외부 미노출), 단일 Prometheus 핸들러
	mux := http.NewServeMux()
	mux.Handle("/metrics", metrics.Handler())

	return &http.Server{
		Addr:              cfg.MetricsListenAddr,
		Handler:           mux,
		ReadHeaderTimeout: cfg.HTTPReadHeaderTimeout,
		ReadTimeout:       cfg.HTTPReadTimeout,
		WriteTimeout:      cfg.HTTPWriteTimeout,
		IdleTimeout:       cfg.HTTPIdleTimeout,
	}
}

func (a *App) metricsListenerEnabled() bool {
	return a != nil && a.cfg != nil && a.cfg.MetricsListenAddr != "" && a.cfg.MetricsEnabled && a.metrics != nil
}
