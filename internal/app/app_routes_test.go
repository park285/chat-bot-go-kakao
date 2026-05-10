package app

import (
	"context"
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryhttp"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestRunReturnsNilOnCanceledContext(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	app := &App{
		cfg:    &config.Config{ServerPort: 0, HTTPTransports: []string{"h2c"}, HTTPShutdownTimeout: 20 * time.Millisecond},
		logger: slog.New(slog.NewTextHandler(io.Discard, nil)),
		server: &http.Server{Addr: "127.0.0.1:0", Handler: http.NewServeMux(), ReadHeaderTimeout: time.Second},
	}
	if err := app.Run(ctx); err != nil {
		t.Fatalf("Run() error = %v", err)
	}
}

func TestAppShutdownClosesIrisClient(t *testing.T) {
	t.Parallel()

	irisClient := &trackingAppIrisClient{}
	app := &App{
		cfg:        &config.Config{HTTPShutdownTimeout: 20 * time.Millisecond},
		logger:     slog.New(slog.NewTextHandler(io.Discard, nil)),
		irisClient: irisClient,
	}

	if err := app.Close(t.Context()); err != nil {
		t.Fatalf("Close() error = %v", err)
	}

	if !irisClient.closed.Load() {
		t.Fatal("iris client was not closed")
	}
}

type trackingAppIrisClient struct {
	closed atomic.Bool
}

func (c *trackingAppIrisClient) Ping(context.Context) bool {
	return true
}

func (c *trackingAppIrisClient) Close() error {
	c.closed.Store(true)
	return nil
}

func TestRoutesHealthAndMetrics(t *testing.T) {
	t.Parallel()

	app := &App{cfg: &config.Config{MetricsEnabled: true, MetricsPublicEnabled: true}, webhook: newTestWebhook(t.Context()), metrics: observability.NewMetrics()}
	handler := app.routes()

	healthRec := httptest.NewRecorder()
	handler.ServeHTTP(healthRec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, iris.PathHealth, http.NoBody))

	if healthRec.Code != http.StatusOK {
		t.Fatalf("health status = %d", healthRec.Code)
	}

	metricsRec := httptest.NewRecorder()
	handler.ServeHTTP(metricsRec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody))

	if metricsRec.Code != http.StatusOK || !strings.Contains(metricsRec.Body.String(), "chat_bot_webhook_requests_total") {
		t.Fatalf("metrics status/body = %d %q", metricsRec.Code, metricsRec.Body.String())
	}
}

func TestRoutesMetricsDisabledWhenConfigured(t *testing.T) {
	t.Parallel()

	app := &App{cfg: &config.Config{MetricsEnabled: true, MetricsPublicEnabled: false}, webhook: newTestWebhook(t.Context()), metrics: observability.NewMetrics()}
	handler := app.routes()

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody))

	if rec.Code != http.StatusNotFound {
		t.Fatalf("metrics status = %d, want %d", rec.Code, http.StatusNotFound)
	}
}

func TestNewBotHTTPServerAppliesReadAndWriteTimeouts(t *testing.T) {
	t.Parallel()

	server := newBotHTTPServer(&config.Config{
		ServerPort:            31001,
		HTTPReadHeaderTimeout: 5 * time.Second,
		HTTPReadTimeout:       30 * time.Second,
		HTTPWriteTimeout:      30 * time.Second,
		HTTPIdleTimeout:       2 * time.Minute,
	}, http.NewServeMux())

	if server.ReadHeaderTimeout != 5*time.Second {
		t.Fatalf("ReadHeaderTimeout = %v, want %v", server.ReadHeaderTimeout, 5*time.Second)
	}

	if server.ReadTimeout != 30*time.Second {
		t.Fatalf("ReadTimeout = %v, want %v", server.ReadTimeout, 30*time.Second)
	}

	if server.WriteTimeout != 30*time.Second {
		t.Fatalf("WriteTimeout = %v, want %v", server.WriteTimeout, 30*time.Second)
	}

	if server.IdleTimeout != 2*time.Minute {
		t.Fatalf("IdleTimeout = %v, want %v", server.IdleTimeout, 2*time.Minute)
	}
}

func TestRoutesAdminViewerForbiddenForReset(t *testing.T) {
	t.Parallel()

	valkeyEnv := newTestValkeyClient(t)
	defer valkeyEnv.cleanup()

	app := &App{
		cfg:          &config.Config{AdminEnabled: true, AdminToken: "secret", AdminUserIDs: []string{"viewer-1"}, AdminUserRoles: map[string]string{"viewer-1": "viewer"}, AdminRateLimit: 10, AdminRateWindow: time.Minute, AdminAuditMaxEntries: 100, AdminAuditRetention: 24 * time.Hour},
		webhook:      newTestWebhook(t.Context()),
		metrics:      observability.NewMetrics(),
		sessionStore: session.NewStore(valkeyEnv.client, time.Minute, 2),
		valkeyClient: valkeyEnv.client,
	}
	handler := app.routes()

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/admin/sessions/reset", strings.NewReader(`{"roomId":"room-1"}`))
	req.Header.Set(admin.HeaderAdminToken, "secret")
	req.Header.Set(admin.HeaderAdminUserID, "viewer-1")

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusForbidden {
		t.Fatalf("viewer reset status = %d, want %d", rec.Code, http.StatusForbidden)
	}
}

func TestRoutesReadyAndCache(t *testing.T) {
	t.Parallel()

	valkeyEnv := newTestValkeyClient(t)
	defer valkeyEnv.cleanup()

	var (
		irisHits   atomic.Int32
		memoryHits atomic.Int32
	)

	irisReady := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path == iris.PathReady {
			irisHits.Add(1)
			w.WriteHeader(http.StatusOK)

			return
		}

		http.NotFound(w, r)
	}))
	defer irisReady.Close()

	memoryReady := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path == "/ready" {
			memoryHits.Add(1)
			w.WriteHeader(http.StatusOK)

			return
		}

		http.NotFound(w, r)
	}))
	defer memoryReady.Close()

	app := &App{
		cfg:          &config.Config{MetricsEnabled: true, ReadyCacheTTL: time.Second, LongTermMemoryEnabled: true},
		webhook:      newTestWebhook(t.Context()),
		metrics:      observability.NewMetrics(),
		readyCache:   newReadyStatusCache(time.Second),
		valkeyClient: valkeyEnv.client,
		irisClient:   iris.NewH2CClient(irisReady.URL, "ready-token", iris.WithTransport("http1")),
		memoryClient: memoryhttp.NewClient(memoryReady.URL, "", memoryhttp.ClientOptions{}),
	}
	handler := app.routes()

	assertReadyRequestsStayCached(t, handler)

	if got := irisHits.Load(); got != 1 {
		t.Fatalf("iris ready hits = %d, want 1", got)
	}

	if got := memoryHits.Load(); got != 1 {
		t.Fatalf("memory ready hits = %d, want 1", got)
	}
}

func assertReadyRequestsStayCached(t *testing.T, handler http.Handler) {
	t.Helper()

	for range 2 {
		rec := httptest.NewRecorder()
		handler.ServeHTTP(rec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, iris.PathReady, http.NoBody))

		if rec.Code != http.StatusOK {
			t.Fatalf("ready status = %d", rec.Code)
		}

		if strings.Contains(rec.Body.String(), `"dependencies"`) {
			t.Fatalf("ready body should not include dependencies: %s", rec.Body.String())
		}
	}
}

func TestRoutesHealthAndReadyShape(t *testing.T) {
	t.Parallel()

	cache := newReadyStatusCache(time.Second)
	cache.Store(time.Now().UTC(), admin.DependencyStatus{Valkey: true, Iris: false, MemoryService: false}, []string{"iris", "memory-service"})

	app := &App{
		cfg:        &config.Config{},
		webhook:    newTestWebhook(t.Context()),
		readyCache: cache,
	}
	handler := app.routes()

	healthRec := httptest.NewRecorder()
	handler.ServeHTTP(healthRec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, iris.PathHealth, http.NoBody))

	if healthRec.Code != http.StatusOK {
		t.Fatalf("health status = %d", healthRec.Code)
	}

	var healthBody map[string]any
	if err := jsonx.Unmarshal(healthRec.Body.Bytes(), &healthBody); err != nil {
		t.Fatalf("json.Unmarshal(health) error = %v", err)
	}

	if healthBody["status"] != "ok" {
		t.Fatalf("health body status = %v, want ok", healthBody["status"])
	}

	readyRec := httptest.NewRecorder()
	handler.ServeHTTP(readyRec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, iris.PathReady, http.NoBody))

	if readyRec.Code != http.StatusServiceUnavailable {
		t.Fatalf("ready status = %d, want %d", readyRec.Code, http.StatusServiceUnavailable)
	}

	var readyBody map[string]any
	if err := jsonx.Unmarshal(readyRec.Body.Bytes(), &readyBody); err != nil {
		t.Fatalf("json.Unmarshal(ready) error = %v", err)
	}

	if readyBody["status"] != "degraded" {
		t.Fatalf("ready body status = %v, want degraded", readyBody["status"])
	}

	if _, ok := readyBody["dependencies"]; ok {
		t.Fatalf("bot /ready must stay status-only, got dependencies=%#v", readyBody["dependencies"])
	}
}

func TestRoutesAdminStatusAndCrossRoomManagement(t *testing.T) {
	t.Parallel()

	valkeyEnv := newTestValkeyClient(t)
	defer valkeyEnv.cleanup()

	irisReady := newReadyServer(iris.PathReady)
	defer irisReady.Close()

	memoryReady := newReadyServer("/ready")
	defer memoryReady.Close()

	app := &App{
		cfg:          adminRoutesTestConfig(),
		webhook:      newTestWebhook(t.Context()),
		metrics:      observability.NewMetrics(),
		startedAt:    time.Date(2026, time.March, 13, 0, 0, 0, 0, time.UTC),
		sessionStore: session.NewStore(valkeyEnv.client, 24*time.Hour, 12),
		valkeyClient: valkeyEnv.client,
		irisClient:   iris.NewH2CClient(irisReady.URL, "ready-token", iris.WithTransport("http1")),
		memoryClient: memoryhttp.NewClient(memoryReady.URL, "", memoryhttp.ClientOptions{}),
	}
	handler := app.routes()

	assertAdminStatusUnauthorized(t, handler)
	assertAdminStatusReady(t, handler)

	store := requireSessionStore(t, app.sessionStore)
	assertAdminSessionFlow(t, handler, store)
}

func newReadyServer(path string) *httptest.Server {
	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path == path {
			w.WriteHeader(http.StatusOK)
			return
		}

		http.NotFound(w, r)
	}))
}

func adminRoutesTestConfig() *config.Config {
	return &config.Config{
		AdminEnabled:         true,
		AdminToken:           "secret",
		AdminUserIDs:         []string{"admin-1"},
		OTelExporterEndpoint: "otel-collector:4317",
		GuardEnabled:         true,
		MetricsEnabled:       true,
		WebhookWorkerCount:   16,
		WebhookQueueSize:     1000,
		Session: config.SessionConfig{
			TTL:                24 * time.Hour,
			MaxTurns:           12,
			MaxCount:           50,
			MaxPinned:          10,
			MaxListSize:        20,
			IndexPruneInterval: time.Hour,
			TemperatureMax:     1.5,
		},
		MemoryTopK:            5,
		MemoryContextLimit:    3,
		WebhookHandlerTimeout: 30 * time.Second,
		HTTPShutdownTimeout:   10 * time.Second,
		IndexingTimeout:       20 * time.Second,
		IrisTransport:         "h2c",
		AdminRateLimit:        10,
		AdminRateWindow:       time.Minute,
		AdminAuditMaxEntries:  100,
		AdminAuditRetention:   24 * time.Hour,
	}
}

func assertAdminStatusUnauthorized(t *testing.T, handler http.Handler) {
	t.Helper()

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/admin/status", http.NoBody))

	if rec.Code != http.StatusUnauthorized {
		t.Fatalf("unauthorized admin status = %d", rec.Code)
	}
}

func assertAdminStatusReady(t *testing.T, handler http.Handler) {
	t.Helper()

	req := adminRequest(t, http.MethodGet, "/admin/status", http.NoBody)
	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK || !strings.Contains(rec.Body.String(), `"status":"ready"`) || !strings.Contains(rec.Body.String(), `"adminUserId":"admin-1"`) || !strings.Contains(rec.Body.String(), `"sessionMaxTurns":12`) || !strings.Contains(rec.Body.String(), `"memoryTopK":5`) {
		t.Fatalf("admin status = %d body=%q", rec.Code, rec.Body.String())
	}
}

func requireSessionStore(t *testing.T, store appSessionManager) *session.Store {
	t.Helper()

	typed, ok := store.(*session.Store)
	if !ok {
		t.Fatalf("sessionStore type = %T, want *session.Store", store)
	}

	return typed
}

func assertAdminSessionFlow(t *testing.T, handler http.Handler, store *session.Store) {
	t.Helper()

	resetReq := adminRequest(t, http.MethodPost, "/admin/sessions/reset", strings.NewReader(`{"roomId":"room-b","threadId":"thread-1","userId":"user-b"}`))
	resetRec := httptest.NewRecorder()
	handler.ServeHTTP(resetRec, resetReq)

	if resetRec.Code != http.StatusOK {
		t.Fatalf("admin reset = %d body=%q", resetRec.Code, resetRec.Body.String())
	}

	if err := store.AppendTurnPair(t.Context(), "room-b", "thread-1", "user-b", strings.Repeat("x", 140), "reply", cliproxy.TokenUsage{}, ""); err != nil {
		t.Fatalf("AppendTurnPair() error = %v", err)
	}

	sessionsReq := adminRequest(t, http.MethodGet, "/admin/sessions?roomId=room-b&threadId=thread-1&userId=user-b&limit=1", http.NoBody)
	sessionsRec := httptest.NewRecorder()
	handler.ServeHTTP(sessionsRec, sessionsReq)

	if sessionsRec.Code != http.StatusOK || !strings.Contains(sessionsRec.Body.String(), `"turnCount":2`) || !strings.Contains(sessionsRec.Body.String(), `"totalCount":2`) || !strings.Contains(sessionsRec.Body.String(), `"truncated":true`) {
		t.Fatalf("admin sessions = %d body=%q", sessionsRec.Code, sessionsRec.Body.String())
	}
}

func adminRequest(t *testing.T, method, target string, body io.Reader) *http.Request {
	t.Helper()

	req := httptest.NewRequestWithContext(t.Context(), method, target, body)
	req.Header.Set(admin.HeaderAdminToken, "secret")
	req.Header.Set(admin.HeaderAdminUserID, "admin-1")

	return req
}
