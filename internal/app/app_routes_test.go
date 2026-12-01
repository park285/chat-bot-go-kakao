package app

import (
	"context"
	jsonv2 "encoding/json/v2"
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v6/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestRunReturnsNilOnCanceledContext(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	certFile, keyFile, _ := testutil.WriteLocalhostTestCert(t)
	app := &App{
		readyCache: newReadyStatusCache(),
		cfg: &config.Config{
			HTTPShutdownTimeout: 20 * time.Millisecond,
			H3Addr:              testLocalhostAddr, H3CertFile: certFile, H3KeyFile: keyFile,
		},
		logger: slog.New(slog.DiscardHandler),
	}

	if err := app.Run(ctx); err != nil {
		t.Fatalf("Run() error = %v", err)
	}
}

func TestAppShutdownClosesIrisClient(t *testing.T) {
	t.Parallel()

	irisClient := &trackingAppIrisClient{}
	app := &App{
		readyCache: newReadyStatusCache(),
		cfg:        &config.Config{HTTPShutdownTimeout: 20 * time.Millisecond},
		logger:     slog.New(slog.DiscardHandler),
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

func (c *trackingAppIrisClient) Ping(context.Context) error {
	return nil
}

func (c *trackingAppIrisClient) Close() error {
	c.closed.Store(true)

	return nil
}

func TestRoutesHealthAndMetrics(t *testing.T) {
	t.Parallel()

	app := &App{readyCache: newReadyStatusCache(), cfg: &config.Config{MetricsEnabled: true, MetricsPublicEnabled: true, MetricsAuthToken: testMetricsAuthToken}, webhook: newTestWebhook(t.Context()), metrics: observability.NewMetrics()}
	handler := app.routes()

	healthRec := httptest.NewRecorder()
	handler.ServeHTTP(healthRec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, iris.PathHealth, http.NoBody))

	if healthRec.Code != http.StatusOK {
		t.Fatalf("health status = %d", healthRec.Code)
	}

	metricsReq := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)
	metricsReq.Header.Set("Authorization", "Bearer "+testMetricsAuthToken)

	metricsRec := httptest.NewRecorder()
	handler.ServeHTTP(metricsRec, metricsReq)

	if metricsRec.Code != http.StatusOK || !strings.Contains(metricsRec.Body.String(), "chat_bot_webhook_requests_total") {
		t.Fatalf("metrics status/body = %d %q", metricsRec.Code, metricsRec.Body.String())
	}
}

func TestRoutesMetricsDisabledWhenConfigured(t *testing.T) {
	t.Parallel()

	app := &App{readyCache: newReadyStatusCache(), cfg: &config.Config{MetricsEnabled: true, MetricsPublicEnabled: false}, webhook: newTestWebhook(t.Context()), metrics: observability.NewMetrics()}
	handler := app.routes()

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody))

	if rec.Code != http.StatusNotFound {
		t.Fatalf("metrics status = %d, want %d", rec.Code, http.StatusNotFound)
	}
}

func TestRoutesAdminViewerForbiddenForReset(t *testing.T) {
	t.Parallel()

	app := withAdminAccess(&App{
		readyCache: newReadyStatusCache(),
		cfg:        &config.Config{AdminEnabled: true, AdminToken: "secret", AdminUserIDs: []string{testViewerUserID}, AdminUserRoles: map[string]string{testViewerUserID: "viewer"}, AdminRateLimit: 10, AdminRateWindow: time.Minute, AdminAuditMaxEntries: 100, AdminAuditRetention: 24 * time.Hour},
		webhook:    newTestWebhook(t.Context()),
		metrics:    observability.NewMetrics(),
	})
	handler := app.routes()

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/admin/sessions/reset", strings.NewReader(`{"roomId":"room-1"}`))
	req.Header.Set(admin.HeaderAdminToken, "secret")
	req.Header.Set(admin.HeaderAdminUserID, testViewerUserID)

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
		cfg:          &config.Config{MetricsEnabled: true, ReadyCacheTTL: time.Second},
		webhook:      newTestWebhook(t.Context()),
		metrics:      observability.NewMetrics(),
		readyCache:   newReadyStatusCache(),
		valkeyClient: valkeyEnv.client,
		irisClient:   testutil.NewIrisClient(t, irisReady, "ready-token"),
	}
	app.readyCache.Store(time.Now().UTC(), runtimekit.DependencyStatus{Valkey: true, Iris: true}, nil)

	handler := app.routes()

	assertReadyRequestsStayCached(t, handler)

	if got := irisHits.Load(); got != 0 {
		t.Fatalf("iris ready hits = %d, want 0 for public /ready", got)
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

	cache := newReadyStatusCache()
	cache.Store(time.Now().UTC(), runtimekit.DependencyStatus{Valkey: true, Iris: false, StateDB: false}, []string{"iris", "state-db"})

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

	if err := jsonv2.Unmarshal(healthRec.Body.Bytes(), &healthBody); err != nil {
		t.Fatalf("jsonv2.Unmarshal(health) error = %v", err)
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

	if err := jsonv2.Unmarshal(readyRec.Body.Bytes(), &readyBody); err != nil {
		t.Fatalf("jsonv2.Unmarshal(ready) error = %v", err)
	}

	if readyBody["status"] != "degraded" {
		t.Fatalf("ready body status = %v, want degraded", readyBody["status"])
	}

	if _, ok := readyBody["dependencies"]; ok {
		t.Fatalf("bot /ready must stay status-only, got dependencies=%#v", readyBody["dependencies"])
	}
}

func TestRoutesAdminStatusAndCrossRoomManagement(t *testing.T) {
	irisReady := newReadyServer(t, iris.PathReady)
	defer irisReady.Close()

	cfg := newLiveStorageAppConfig(t)

	cfg.IrisBaseURL = irisReady.URL
	cfg.AdminEnabled = true
	cfg.AdminToken = "secret"
	cfg.AdminUserIDs = []string{"admin-1"}
	cfg.AdminRateLimit = 10
	cfg.AdminRateWindow = time.Minute

	app, err := New(t.Context(), cfg)
	if err != nil {
		t.Fatal(err)
	}
	defer testutil.CloseNow(t, "app.Close", func() error { return app.Close(t.Context()) })

	handler := app.routes()

	assertAdminStatusUnauthorized(t, handler)
	assertAdminStatusReady(t, handler)

	id := seedRouteSession(t, app, "room-b", "thread-1", "user-b")
	assertAdminSessionFlow(t, handler, app.sessionStore, id)
}

func newReadyServer(t *testing.T, path string) *httptest.Server {
	t.Helper()

	return httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path == path {
			w.WriteHeader(http.StatusOK)

			return
		}

		http.NotFound(w, r)
	})))
}

func adminRoutesTestConfig() *config.Config {
	return &config.Config{
		Session: config.SessionConfig{
			TTL:         24 * time.Hour,
			MaxCount:    50,
			MaxPinned:   10,
			MaxListSize: 20,
		},

		MetricsEnabled: true,
		ReadyTimeout:   4 * time.Second,
		AdminEnabled:   true,
		AdminToken:     "secret",
		AdminUserIDs:   []string{"admin-1"},

		AdminRateLimit:       10,
		AdminRateWindow:      time.Minute,
		AdminAuditMaxEntries: 100,
		AdminAuditRetention:  24 * time.Hour,
		IrisTransport:        "h3",
		InboxWorkers:         16,
		InboxQueueSize:       1000,
		InboxJobTimeout:      30 * time.Second,
		HTTPShutdownTimeout:  10 * time.Second,
		GuardEnabled:         true,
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

	if rec.Code != http.StatusOK || !strings.Contains(rec.Body.String(), `"status":"ready"`) || !strings.Contains(rec.Body.String(), `"adminUserId":"admin-1"`) {
		t.Fatalf("admin status = %d body=%q", rec.Code, rec.Body.String())
	}
}

func assertAdminSessionFlow(t *testing.T, handler http.Handler, store *session.Store, id string) {
	t.Helper()

	if err := store.AppendTurnPairIdempotent(t.Context(), id, "room-b", "user-b", strings.Repeat("x", 140), "reply", ai.TokenUsage{}, "", "message:admin-session-flow"); err != nil {
		t.Fatalf("AppendTurnPairIdempotent() error = %v", err)
	}

	sessionsReq := adminRequest(t, http.MethodGet, "/admin/sessions?roomId=room-b&threadId=thread-1&userId=user-b&limit=1", http.NoBody)
	sessionsRec := httptest.NewRecorder()
	handler.ServeHTTP(sessionsRec, sessionsReq)

	if sessionsRec.Code != http.StatusOK || !strings.Contains(sessionsRec.Body.String(), `"turnCount":2`) || !strings.Contains(sessionsRec.Body.String(), `"totalCount":2`) || !strings.Contains(sessionsRec.Body.String(), `"truncated":true`) {
		t.Fatalf("admin sessions = %d body=%q", sessionsRec.Code, sessionsRec.Body.String())
	}

	resetReq := adminRequest(t, http.MethodPost, "/admin/sessions/reset", strings.NewReader(`{"roomId":"room-b","threadId":"thread-1","userId":"user-b"}`))
	resetRec := httptest.NewRecorder()
	handler.ServeHTTP(resetRec, resetReq)

	if resetRec.Code != http.StatusOK {
		t.Fatalf("admin reset = %d body=%q", resetRec.Code, resetRec.Body.String())
	}

	loaded, err := store.Load(t.Context(), id)
	if err != nil || len(loaded.Turns) != 0 {
		t.Fatalf("persisted turns after admin reset = %d, error = %v", len(loaded.Turns), err)
	}

	auditRec := httptest.NewRecorder()
	handler.ServeHTTP(auditRec, adminRequest(t, http.MethodGet, "/admin/audit?limit=1", http.NoBody))

	if auditRec.Code != http.StatusOK {
		t.Fatalf("admin audit after reset = %d", auditRec.Code)
	}

	for _, field := range []string{`"action":"session_reset"`, `"roomId":"room-b"`, `"threadId":"thread-1"`, `"userId":"user-b"`} {
		if !strings.Contains(auditRec.Body.String(), field) {
			t.Fatalf("admin audit after reset is missing %s", field)
		}
	}
}

func adminRequest(t *testing.T, method, target string, body io.Reader) *http.Request {
	t.Helper()

	req := httptest.NewRequestWithContext(t.Context(), method, target, body)
	req.Header.Set(admin.HeaderAdminToken, "secret")
	req.Header.Set(admin.HeaderAdminUserID, "admin-1")
	req.Header.Set("Content-Type", "application/json")

	return req
}

func seedRouteSession(t *testing.T, app *App, room, thread, user string) string {
	t.Helper()

	id := newTestSessionID(t)

	meta := &session.SessionMetadata{SessionID: id, RoomID: room, UserID: user, ThreadID: thread, Seq: 1}
	if err := session.NewStateMetadataRepo(app.stateDB).Upsert(t.Context(), meta); err != nil {
		t.Fatalf("seed managed session metadata: %v", err)
	}

	if _, err := session.NewStateSessionCatalog(app.stateDB, app.cfg.Session.TTL).CreateSession(t.Context(), room, user, id); err != nil {
		t.Fatalf("publish managed session: %v", err)
	}

	return id
}
