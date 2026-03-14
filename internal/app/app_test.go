package app

import (
	"context"
	"encoding/json"
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/iris"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryhttp"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/valkey-io/valkey-go"
)

func TestWriteJSON(t *testing.T) {
	t.Parallel()

	recorder := httptest.NewRecorder()
	writeJSON(recorder, http.StatusCreated, map[string]any{"status": "ok", "count": 3})

	if got := recorder.Code; got != http.StatusCreated {
		t.Fatalf("writeJSON() status = %d, want %d", got, http.StatusCreated)
	}
	if got := recorder.Header().Get("Content-Type"); got != "application/json" {
		t.Fatalf("writeJSON() content-type = %q, want %q", got, "application/json")
	}

	var payload map[string]any
	if err := jsonx.Unmarshal(recorder.Body.Bytes(), &payload); err != nil {
		t.Fatalf("json.Unmarshal() error = %v", err)
	}
	if got := payload["status"]; got != "ok" {
		t.Fatalf("writeJSON() payload status = %#v, want %q", got, "ok")
	}
}

func TestNewValkeyClientRejectsInvalidURL(t *testing.T) {
	t.Parallel()

	_, err := newValkeyClient("://bad", true)
	if err == nil || !strings.Contains(err.Error(), "parse valkey url") {
		t.Fatalf("newValkeyClient() error = %v", err)
	}
}

func TestNewLoggerAndClose(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	logger, closer, err := newLogger(slog.LevelWarn, "text", dir, "test.log")
	if err != nil {
		t.Fatalf("newLogger() error = %v", err)
	}
	if logger == nil || closer == nil {
		t.Fatalf("logger=%v closer=%v", logger, closer)
	}
	if _, err := os.Stat(filepath.Join(dir, "test.log")); err != nil {
		t.Fatalf("log file stat error = %v", err)
	}
	if err := closer.Close(); err != nil {
		t.Fatalf("closer.Close() error = %v", err)
	}
}

func TestRunReturnsNilOnCanceledContext(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(context.Background())
	cancel()
	app := &App{
		cfg:    &config.Config{ServerPort: 0, HTTPShutdownTimeout: 20 * time.Millisecond},
		logger: slog.New(slog.NewTextHandler(io.Discard, nil)),
		server: &http.Server{Addr: "127.0.0.1:0", Handler: http.NewServeMux()},
	}
	if err := app.Run(ctx); err != nil {
		t.Fatalf("Run() error = %v", err)
	}
}

func TestRoutesHealthAndMetrics(t *testing.T) {
	t.Parallel()

	app := &App{cfg: &config.Config{MetricsEnabled: true, MetricsPublicEnabled: true}, webhook: &iris.WebhookHandler{}, metrics: observability.NewMetrics()}
	handler := app.routes()

	healthRec := httptest.NewRecorder()
	handler.ServeHTTP(healthRec, httptest.NewRequest(http.MethodGet, iris.PathHealth, nil))
	if healthRec.Code != http.StatusOK {
		t.Fatalf("health status = %d", healthRec.Code)
	}

	metricsRec := httptest.NewRecorder()
	handler.ServeHTTP(metricsRec, httptest.NewRequest(http.MethodGet, "/metrics", nil))
	if metricsRec.Code != http.StatusOK || !strings.Contains(metricsRec.Body.String(), "chat_bot_webhook_requests_total") {
		t.Fatalf("metrics status/body = %d %q", metricsRec.Code, metricsRec.Body.String())
	}
}

func TestRoutesMetricsDisabledWhenConfigured(t *testing.T) {
	t.Parallel()

	app := &App{cfg: &config.Config{MetricsEnabled: true, MetricsPublicEnabled: false}, webhook: &iris.WebhookHandler{}, metrics: observability.NewMetrics()}
	handler := app.routes()

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, httptest.NewRequest(http.MethodGet, "/metrics", nil))
	if rec.Code != http.StatusNotFound {
		t.Fatalf("metrics status = %d, want %d", rec.Code, http.StatusNotFound)
	}
}

func TestRoutesAdminViewerForbiddenForReset(t *testing.T) {
	t.Parallel()

	valkeyClient, cleanup := newTestValkeyClient(t)
	defer cleanup()
	app := &App{
		cfg:          &config.Config{AdminEnabled: true, AdminToken: "secret", AdminUserIDs: []string{"viewer-1"}, AdminUserRoles: map[string]string{"viewer-1": "viewer"}, AdminRateLimit: 10, AdminRateWindow: time.Minute, AdminAuditMaxEntries: 100, AdminAuditRetention: 24 * time.Hour},
		webhook:      &iris.WebhookHandler{},
		metrics:      observability.NewMetrics(),
		sessionStore: session.NewStore(valkeyClient, time.Minute, 2),
		valkeyClient: valkeyClient,
	}
	handler := app.routes()

	req := httptest.NewRequest(http.MethodPost, "/admin/sessions/reset", strings.NewReader(`{"roomId":"room-1"}`))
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

	valkeyClient, cleanup := newTestValkeyClient(t)
	defer cleanup()
	var irisHits int32
	var memoryHits int32
	irisReady := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path == iris.PathReady {
			atomic.AddInt32(&irisHits, 1)
			w.WriteHeader(http.StatusOK)
			return
		}
		http.NotFound(w, r)
	}))
	defer irisReady.Close()
	memoryReady := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path == "/ready" {
			atomic.AddInt32(&memoryHits, 1)
			w.WriteHeader(http.StatusOK)
			return
		}
		http.NotFound(w, r)
	}))
	defer memoryReady.Close()

	app := &App{
		cfg:          &config.Config{MetricsEnabled: true, ReadyCacheTTL: time.Second},
		webhook:      &iris.WebhookHandler{},
		metrics:      observability.NewMetrics(),
		readyCache:   newReadyStatusCache(time.Second),
		valkeyClient: valkeyClient,
		irisClient:   iris.NewClient(irisReady.URL, "", nil, iris.ClientOptions{Transport: "http1"}),
		memoryClient: memoryhttp.NewClient(memoryReady.URL, "", memoryhttp.ClientOptions{}),
	}
	handler := app.routes()

	for i := 0; i < 2; i++ {
		rec := httptest.NewRecorder()
		handler.ServeHTTP(rec, httptest.NewRequest(http.MethodGet, iris.PathReady, nil))
		if rec.Code != http.StatusOK {
			t.Fatalf("ready status = %d", rec.Code)
		}
		if strings.Contains(rec.Body.String(), `"dependencies"`) {
			t.Fatalf("ready body should not include dependencies: %s", rec.Body.String())
		}
	}
	if got := atomic.LoadInt32(&irisHits); got != 1 {
		t.Fatalf("iris ready hits = %d, want 1", got)
	}
	if got := atomic.LoadInt32(&memoryHits); got != 1 {
		t.Fatalf("memory ready hits = %d, want 1", got)
	}
}

func TestRoutesHealthAndReadyShape(t *testing.T) {
	t.Parallel()

	cache := newReadyStatusCache(time.Second)
	cache.Store(time.Now().UTC(), admin.DependencyStatus{Valkey: true, Iris: false, MemoryService: false}, []string{"iris", "memory-service"})
	app := &App{
		cfg:        &config.Config{},
		webhook:    &iris.WebhookHandler{},
		readyCache: cache,
	}
	handler := app.routes()

	healthRec := httptest.NewRecorder()
	handler.ServeHTTP(healthRec, httptest.NewRequest(http.MethodGet, iris.PathHealth, nil))
	if healthRec.Code != http.StatusOK {
		t.Fatalf("health status = %d", healthRec.Code)
	}
	var healthBody map[string]any
	if err := json.Unmarshal(healthRec.Body.Bytes(), &healthBody); err != nil {
		t.Fatalf("json.Unmarshal(health) error = %v", err)
	}
	if healthBody["status"] != "ok" {
		t.Fatalf("health body status = %v, want ok", healthBody["status"])
	}

	readyRec := httptest.NewRecorder()
	handler.ServeHTTP(readyRec, httptest.NewRequest(http.MethodGet, iris.PathReady, nil))
	if readyRec.Code != http.StatusServiceUnavailable {
		t.Fatalf("ready status = %d, want %d", readyRec.Code, http.StatusServiceUnavailable)
	}
	var readyBody map[string]any
	if err := json.Unmarshal(readyRec.Body.Bytes(), &readyBody); err != nil {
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

	valkeyClient, cleanup := newTestValkeyClient(t)
	defer cleanup()
	irisReady := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path == iris.PathReady {
			w.WriteHeader(http.StatusOK)
			return
		}
		http.NotFound(w, r)
	}))
	defer irisReady.Close()
	memoryReady := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path == "/ready" {
			w.WriteHeader(http.StatusOK)
			return
		}
		http.NotFound(w, r)
	}))
	defer memoryReady.Close()

	app := &App{
		cfg:          &config.Config{AdminEnabled: true, AdminToken: "secret", AdminUserIDs: []string{"admin-1"}, OTelExporterEndpoint: "otel-collector:4317", GuardEnabled: true, MetricsEnabled: true, WebhookWorkerCount: 16, WebhookQueueSize: 1000, SessionMaxTurns: 12, MemoryTopK: 5, MemoryContextLimit: 3, WebhookHandlerTimeout: 30 * time.Second, HTTPShutdownTimeout: 10 * time.Second, IndexingTimeout: 20 * time.Second, IrisTransport: "h2c", AdminRateLimit: 10, AdminRateWindow: time.Minute, AdminAuditMaxEntries: 100, AdminAuditRetention: 24 * time.Hour},
		webhook:      &iris.WebhookHandler{},
		metrics:      observability.NewMetrics(),
		startedAt:    time.Date(2026, time.March, 13, 0, 0, 0, 0, time.UTC),
		sessionStore: session.NewStore(valkeyClient, 24*time.Hour, 12),
		valkeyClient: valkeyClient,
		irisClient:   iris.NewClient(irisReady.URL, "", nil, iris.ClientOptions{Transport: "http1"}),
		memoryClient: memoryhttp.NewClient(memoryReady.URL, "", memoryhttp.ClientOptions{}),
	}
	handler := app.routes()

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, httptest.NewRequest(http.MethodGet, "/admin/status", nil))
	if rec.Code != http.StatusUnauthorized {
		t.Fatalf("unauthorized admin status = %d", rec.Code)
	}

	req := httptest.NewRequest(http.MethodGet, "/admin/status", nil)
	req.Header.Set(admin.HeaderAdminToken, "secret")
	req.Header.Set(admin.HeaderAdminUserID, "admin-1")
	rec = httptest.NewRecorder()
	handler.ServeHTTP(rec, req)
	if rec.Code != http.StatusOK || !strings.Contains(rec.Body.String(), `"status":"ready"`) || !strings.Contains(rec.Body.String(), `"adminUserId":"admin-1"`) {
		t.Fatalf("admin status = %d body=%q", rec.Code, rec.Body.String())
	}

	resetReq := httptest.NewRequest(http.MethodPost, "/admin/sessions/reset", strings.NewReader(`{"roomId":"room-b","threadId":"thread-1","userId":"user-b"}`))
	resetReq.Header.Set(admin.HeaderAdminToken, "secret")
	resetReq.Header.Set(admin.HeaderAdminUserID, "admin-1")
	resetRec := httptest.NewRecorder()
	handler.ServeHTTP(resetRec, resetReq)
	if resetRec.Code != http.StatusOK {
		t.Fatalf("admin reset = %d body=%q", resetRec.Code, resetRec.Body.String())
	}

	store := app.sessionStore.(*session.Store)
	if err := store.AppendTurnPair(context.Background(), "room-b", "thread-1", "user-b", strings.Repeat("x", 140), "reply"); err != nil {
		t.Fatalf("AppendTurnPair() error = %v", err)
	}
	sessionsReq := httptest.NewRequest(http.MethodGet, "/admin/sessions?roomId=room-b&threadId=thread-1&userId=user-b&limit=1", nil)
	sessionsReq.Header.Set(admin.HeaderAdminToken, "secret")
	sessionsReq.Header.Set(admin.HeaderAdminUserID, "admin-1")
	sessionsRec := httptest.NewRecorder()
	handler.ServeHTTP(sessionsRec, sessionsReq)
	if sessionsRec.Code != http.StatusOK || !strings.Contains(sessionsRec.Body.String(), `"turnCount":2`) || !strings.Contains(sessionsRec.Body.String(), `"totalCount":2`) || !strings.Contains(sessionsRec.Body.String(), `"truncated":true`) {
		t.Fatalf("admin sessions = %d body=%q", sessionsRec.Code, sessionsRec.Body.String())
	}
}

func newTestValkeyClient(t *testing.T) (valkey.Client, func()) {
	t.Helper()
	server := miniredis.RunT(t)
	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}
	return client, func() { client.Close(); server.Close() }
}

type stubMessageHandler struct{}

func (stubMessageHandler) HandleMessage(context.Context, *iris.Message) {}

func TestNew(t *testing.T) {
	writeRepoFiles := func(t *testing.T, dir string) (string, string) {
		t.Helper()
		messagesPath := filepath.Join(dir, "messages.yml")
		promptsPath := filepath.Join(dir, "prompts.yml")
		if err := os.WriteFile(messagesPath, []byte(`
bot:
  usage: "usage"
  admin:
    usage: "admin_usage"
    errors:
      disabled: "admin_disabled"
      room_only: "admin_room_only"
      forbidden: "admin_forbidden"
      invalid: "admin_invalid {usage}"
      rate_limited: "admin_rate_limited"
      unavailable: "admin_unavailable"
  reset:
    done: "reset_done"
  errors:
    generation_failed: "generation_failed"
    safety_blocked: "safety_blocked"
    template_failed: "template_failed"
    session_reset_failed: "session_reset_failed"
    answer_blocked: "answer_blocked"
`), 0o644); err != nil {
			t.Fatalf("WriteFile(messages) error = %v", err)
		}
		if err := os.WriteFile(promptsPath, []byte(`
bot:
  system: "system"
  final_output_rules: "final output rules"
  memory:
    header: "header"
    item: "- [{id}] {title} | {summary}"
    item_with_body: "- [{id}] {title} | {summary} | {body}"
  knowledge:
    header: "knowledge header"
    item: "- [{id}] {title} | {summary}"
    item_with_body: "- [{id}] {title} | {summary} | {body}"
memory:
  extract:
    system: "extract system"
    user: "roomId: {roomId}"
`), 0o644); err != nil {
			t.Fatalf("WriteFile(prompts) error = %v", err)
		}
		return messagesPath, promptsPath
	}

	t.Run("success with injected seams", func(t *testing.T) {
		valkeyClient, cleanup := newTestValkeyClient(t)
		defer cleanup()
		dir := t.TempDir()
		messagesPath, promptsPath := writeRepoFiles(t, dir)
		oldCreateValkeyClient := createValkeyClient
		oldBuildBotService := buildBotService
		oldNewMetrics := newMetrics
		defer func() {
			createValkeyClient = oldCreateValkeyClient
			buildBotService = oldBuildBotService
			newMetrics = oldNewMetrics
		}()
		newMetrics = func() *observability.Metrics { return observability.NewMetrics() }
		createValkeyClient = func(string, bool) (valkey.Client, error) { return valkeyClient, nil }
		buildBotService = func(context.Context, *config.Config, *slog.Logger, *observability.Metrics, valkey.Client, *messageprovider.Provider, *prompt.Store) (iris.MessageHandler, *iris.Client, *memoryhttp.Client, error) {
			return stubMessageHandler{}, iris.NewClient("http://127.0.0.1:1", "", nil, iris.ClientOptions{Transport: "http1"}), memoryhttp.NewClient("http://127.0.0.1:2", "", memoryhttp.ClientOptions{}), nil
		}
		app, err := New(context.Background(), &config.Config{ServerPort: 30001, LogLevel: slog.LevelInfo, LogDir: dir, LogFile: "bot.log", MetricsEnabled: true, ValkeyURL: "redis://127.0.0.1:6379/0", MessagesPath: messagesPath, PromptsPath: promptsPath, IrisWebhookToken: "webhook-token", IrisBaseURL: "http://iris.example", IrisBotToken: "bot-token", MemoryServiceBaseURL: "http://memory-service", MemoryServiceToken: "token", WebhookWorkerCount: 1, WebhookQueueSize: 1, WebhookEnqueueTimeout: time.Millisecond, WebhookHandlerTimeout: time.Millisecond, WebhookDedupTTL: time.Second, WebhookDedupTimeout: time.Millisecond, HTTPReadHeaderTimeout: time.Second, HTTPIdleTimeout: time.Second, MemoryTopK: 5, MemoryMinScore: 0.25, MemoryContextLimit: 3, IndexingTimeout: time.Second})
		if err != nil {
			t.Fatalf("New() error = %v", err)
		}
		defer func() { _ = app.Close(context.Background()) }()
		if app == nil || app.server == nil || app.webhook == nil || app.metrics == nil {
			t.Fatalf("app = %#v", app)
		}
	})
}
