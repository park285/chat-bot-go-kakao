package app

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestRoutesPublicReadyDoesNotProbeDependenciesOnCacheMiss_84d30029(t *testing.T) {
	t.Parallel()

	var irisHits atomic.Int32

	irisReady := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path == iris.PathReady {
			irisHits.Add(1)
			w.WriteHeader(http.StatusOK)

			return
		}

		http.NotFound(w, r)
	}))
	defer irisReady.Close()

	app := &App{
		cfg: &config.Config{
			ObservabilityConfig: config.ObservabilityConfig{ReadyCacheTTL: time.Second},
			IrisConfig: config.IrisConfig{
				IrisBaseURL:               irisReady.URL,
				IrisTransport:             "http1",
				IrisBotToken:              "ready-token",
				IrisClientTimeout:         time.Second,
				IrisDialTimeout:           time.Second,
				IrisResponseHeaderTimeout: time.Second,
				IrisIdleConnTimeout:       time.Second,
			},
		},
		webhook: newTestWebhook(t.Context()),
	}
	handler := app.routes()

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, iris.PathReady, http.NoBody))

	if rec.Code != http.StatusServiceUnavailable {
		t.Fatalf("ready status = %d, want %d", rec.Code, http.StatusServiceUnavailable)
	}

	if !strings.Contains(rec.Body.String(), `"status":"degraded"`) {
		t.Fatalf("ready body = %s, want degraded", rec.Body.String())
	}

	if got := irisHits.Load(); got != 0 {
		t.Fatalf("public /ready dependency probes = %d, want 0", got)
	}
}
