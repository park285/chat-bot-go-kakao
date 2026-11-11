package app

import (
	"net/http"
	"net/http/httptest"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

func TestRoutesMetricsAuthDoesNotGateHealth(t *testing.T) {
	t.Parallel()

	token := "0123456789abcdef0123456789abcdef"
	app := &App{
		readyCache: newReadyStatusCache(),
		cfg: &config.Config{
			MetricsEnabled:       true,
			MetricsPublicEnabled: true,
			MetricsAuthToken:     token,
		},
		webhook: newTestWebhook(t.Context()),
		metrics: observability.NewMetrics(),
	}
	handler := app.routes()

	healthRec := httptest.NewRecorder()
	handler.ServeHTTP(healthRec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, iris.PathHealth, http.NoBody))

	if healthRec.Code != http.StatusOK {
		t.Fatalf("health status = %d, want %d", healthRec.Code, http.StatusOK)
	}

	metricsRec := httptest.NewRecorder()
	handler.ServeHTTP(metricsRec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody))

	if metricsRec.Code != http.StatusUnauthorized {
		t.Fatalf("unauthenticated metrics status = %d, want %d", metricsRec.Code, http.StatusUnauthorized)
	}

	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)
	req.Header.Set("Authorization", "Bearer "+token)

	metricsRec = httptest.NewRecorder()
	handler.ServeHTTP(metricsRec, req)

	if metricsRec.Code != http.StatusOK {
		t.Fatalf("authenticated metrics status = %d, want %d", metricsRec.Code, http.StatusOK)
	}
}

func TestRoutesWithoutConfigDoNotPublishMetrics(t *testing.T) {
	t.Parallel()

	app := &App{cfg: &config.Config{}, readyCache: newReadyStatusCache(), webhook: newTestWebhook(t.Context()), metrics: observability.NewMetrics()}

	rec := httptest.NewRecorder()
	app.routes().ServeHTTP(rec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody))

	if rec.Code != http.StatusNotFound {
		t.Fatalf("metrics status without config = %d, want %d; an unconfigured App must not publish an unauthenticated /metrics", rec.Code, http.StatusNotFound)
	}
}
