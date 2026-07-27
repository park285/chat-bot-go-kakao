package app

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

func TestNewMetricsListenerServesOnlyMetrics(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{}

	cfg.MetricsListenAddr = testLocalhostAddr
	cfg.MetricsAuthToken = "0123456789abcdef0123456789abcdef"
	cfg.HTTPReadHeaderTimeout = 5 * time.Second
	cfg.HTTPReadTimeout = 10 * time.Second
	cfg.HTTPWriteTimeout = 10 * time.Second
	cfg.HTTPIdleTimeout = 30 * time.Second

	server := newMetricsListener(cfg, observability.NewMetrics())

	if server.Addr != testLocalhostAddr {
		t.Fatalf("Addr = %q, want %q", server.Addr, testLocalhostAddr)
	}

	metricsReq := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)
	metricsRec := httptest.NewRecorder()
	server.Handler.ServeHTTP(metricsRec, metricsReq)

	if metricsRec.Code != http.StatusUnauthorized {
		t.Fatalf("unauthenticated /metrics status = %d, want %d", metricsRec.Code, http.StatusUnauthorized)
	}

	metricsReq = httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)
	metricsReq.Header.Set("Authorization", "Bearer wrong-token")

	metricsRec = httptest.NewRecorder()
	server.Handler.ServeHTTP(metricsRec, metricsReq)

	if metricsRec.Code != http.StatusUnauthorized {
		t.Fatalf("wrong-token /metrics status = %d, want %d", metricsRec.Code, http.StatusUnauthorized)
	}

	metricsReq = httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)
	metricsReq.Header.Set("Authorization", "Bearer "+cfg.MetricsAuthToken)

	metricsRec = httptest.NewRecorder()
	server.Handler.ServeHTTP(metricsRec, metricsReq)

	if metricsRec.Code != http.StatusOK {
		t.Fatalf("authenticated /metrics status = %d, want %d", metricsRec.Code, http.StatusOK)
	}

	if body := metricsRec.Body.String(); !strings.Contains(body, "go_goroutines") {
		t.Fatalf("/metrics body missing go_goroutines:\n%.300s", body)
	}

	otherReq := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/webhook/iris", http.NoBody)
	otherRec := httptest.NewRecorder()
	server.Handler.ServeHTTP(otherRec, otherReq)

	if otherRec.Code != http.StatusNotFound {
		t.Fatalf("/webhook/iris status = %d, want %d", otherRec.Code, http.StatusNotFound)
	}
}

func TestMetricsListenerEnabled(t *testing.T) {
	t.Parallel()

	enabledCfg := &config.Config{}

	enabledCfg.MetricsListenAddr = testLocalhostAddr
	enabledCfg.MetricsEnabled = true

	disabledByFlag := &config.Config{}

	disabledByFlag.MetricsListenAddr = testLocalhostAddr

	noAddr := &config.Config{}

	noAddr.MetricsEnabled = true

	type listenerCase struct {
		name string
		app  *App
		want bool
	}

	cases := make([]listenerCase, 0, 5)

	cases = append(cases,
		listenerCase{"enabled", &App{cfg: enabledCfg, metrics: observability.NewMetrics()}, true},
		listenerCase{"no metrics", &App{cfg: enabledCfg}, false},
		listenerCase{"nil config", &App{metrics: observability.NewMetrics()}, false},
		listenerCase{"metrics disabled", &App{cfg: disabledByFlag, metrics: observability.NewMetrics()}, false},
		listenerCase{"no addr", &App{cfg: noAddr, metrics: observability.NewMetrics()}, false},
	)

	for _, tc := range cases {
		if got := tc.app.metricsListenerEnabled(); got != tc.want {
			t.Fatalf("%s: metricsListenerEnabled() = %v, want %v", tc.name, got, tc.want)
		}
	}
}
