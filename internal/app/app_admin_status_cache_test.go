package app

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func newAdminStatusTestApp(t *testing.T, irisReady *httptest.Server, readyTimeout time.Duration) http.Handler {
	t.Helper()

	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	cfg := adminRoutesTestConfig()

	cfg.ReadyTimeout = readyTimeout

	app := withAdminAccess(&App{
		cfg:          cfg,
		webhook:      newTestWebhook(t.Context()),
		metrics:      observability.NewMetrics(),
		readyCache:   newReadyStatusCache(),
		sessionStore: session.NewStore(valkeyEnv.client, time.Hour),
		valkeyClient: valkeyEnv.client,
		irisClient:   testutil.NewIrisClient(t, irisReady, "ready-token"),
	})

	return app.routes()
}

func TestAdminStatusSharesReadyCache(t *testing.T) {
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

	handler := newAdminStatusTestApp(t, irisReady, time.Second)

	for range 2 {
		rec := httptest.NewRecorder()
		handler.ServeHTTP(rec, adminRequest(t, http.MethodGet, "/admin/status", http.NoBody))

		if rec.Code != http.StatusOK {
			t.Fatalf("admin status = %d body=%s", rec.Code, rec.Body.String())
		}
	}

	if got := irisHits.Load(); got != 1 {
		t.Fatalf("iris ready hits = %d, want 1 for two status reads inside the cache TTL", got)
	}
}

func TestAdminStatusAnswersDegradedWithinReadyTimeout(t *testing.T) {
	t.Parallel()

	release := make(chan struct{})
	irisReady := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		select {
		case <-release:
		case <-r.Context().Done():
		}

		w.WriteHeader(http.StatusOK)
	}))

	defer irisReady.Close()
	defer close(release)

	handler := newAdminStatusTestApp(t, irisReady, 200*time.Millisecond)

	started := time.Now()
	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, adminRequest(t, http.MethodGet, "/admin/status", http.NoBody))

	if elapsed := time.Since(started); elapsed > 2*time.Second {
		t.Fatalf("admin status took %v, want bounded by ready timeout", elapsed)
	}

	if rec.Code != http.StatusOK || strings.Contains(rec.Body.String(), `"status":"ready"`) {
		t.Fatalf("admin status = %d body=%s, want degraded snapshot", rec.Code, rec.Body.String())
	}
}
