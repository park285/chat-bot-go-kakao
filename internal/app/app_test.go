package app

import (
	"context"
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
	"github.com/kapu/chat-bot-go-kakao/internal/memory"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/valkey-io/valkey-go"
)

func TestWriteJSON(t *testing.T) {
	t.Parallel()

	recorder := httptest.NewRecorder()
	writeJSON(recorder, http.StatusCreated, map[string]any{
		"status": "ok",
		"count":  3,
	})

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
	if got := payload["count"]; got != float64(3) {
		t.Fatalf("writeJSON() payload count = %#v, want %v", got, float64(3))
	}
}

func TestNewValkeyClientRejectsInvalidURL(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		rawURL  string
		wantErr string
	}{
		{
			name:    "parse failure",
			rawURL:  "://bad",
			wantErr: "parse valkey url",
		},
		{
			name:    "missing host",
			rawURL:  "redis:///0",
			wantErr: "valkey url missing host",
		},
		{
			name:    "invalid db",
			rawURL:  "redis://127.0.0.1/not-a-db",
			wantErr: "parse valkey db",
		},
	}

	for _, tt := range tests {
		tt := tt
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			client, err := newValkeyClient(tt.rawURL, true)
			if err == nil {
				t.Fatalf("newValkeyClient() error = nil, want substring %q", tt.wantErr)
			}
			if client != nil {
				t.Fatalf("newValkeyClient() client = %#v, want nil", client)
			}
			if got := err.Error(); got == "" || !strings.Contains(got, tt.wantErr) {
				t.Fatalf("newValkeyClient() error = %q, want substring %q", got, tt.wantErr)
			}
		})
	}
}

func TestNewValkeyClientAcceptsValidURL(t *testing.T) {
	t.Parallel()

	client, err := newValkeyClient("redis://127.0.0.1:6379/2", true)
	if err != nil {
		t.Fatalf("newValkeyClient() error = %v", err)
	}
	if client == nil {
		t.Fatal("newValkeyClient() client = nil")
	}
	client.Close()
}

func TestNewLoggerAndClose(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	logger, closer, err := newLogger(slog.LevelWarn, "text", dir, "test.log")
	if err != nil {
		t.Fatalf("newLogger() error = %v", err)
	}
	if logger == nil {
		t.Fatal("newLogger() = nil")
	}
	if closer == nil {
		t.Fatal("newLogger() closer = nil")
	}
	if _, err := os.Stat(filepath.Join(dir, "test.log")); err != nil {
		t.Fatalf("log file stat error = %v", err)
	}
	if err := closer.Close(); err != nil {
		t.Fatalf("closer.Close() error = %v", err)
	}

	app := &App{}
	if err := app.Close(context.Background()); err != nil {
		t.Fatalf("Close() error = %v", err)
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

	app := &App{
		cfg:     &config.Config{MetricsEnabled: true, MetricsPublicEnabled: true},
		webhook: &iris.WebhookHandler{},
		metrics: observability.NewMetrics(),
	}
	handler := app.routes(&iris.Client{})

	healthReq := httptest.NewRequest(http.MethodGet, iris.PathHealth, nil)
	healthRec := httptest.NewRecorder()
	handler.ServeHTTP(healthRec, healthReq)
	if healthRec.Code != http.StatusOK {
		t.Fatalf("health status = %d, want %d", healthRec.Code, http.StatusOK)
	}

	metricsReq := httptest.NewRequest(http.MethodGet, "/metrics", nil)
	metricsRec := httptest.NewRecorder()
	handler.ServeHTTP(metricsRec, metricsReq)
	if metricsRec.Code != http.StatusOK {
		t.Fatalf("metrics status = %d, want %d", metricsRec.Code, http.StatusOK)
	}
	if !strings.Contains(metricsRec.Body.String(), "chat_bot_webhook_requests_total") {
		t.Fatalf("metrics body = %q", metricsRec.Body.String())
	}
}

func TestRoutesMetricsDisabledWhenConfigured(t *testing.T) {
	t.Parallel()

	app := &App{
		cfg:     &config.Config{MetricsEnabled: true, MetricsPublicEnabled: false},
		webhook: &iris.WebhookHandler{},
		metrics: observability.NewMetrics(),
	}
	handler := app.routes(&iris.Client{})

	metricsReq := httptest.NewRequest(http.MethodGet, "/metrics", nil)
	metricsRec := httptest.NewRecorder()
	handler.ServeHTTP(metricsRec, metricsReq)
	if metricsRec.Code != http.StatusNotFound {
		t.Fatalf("metrics status = %d, want %d", metricsRec.Code, http.StatusNotFound)
	}
}

func TestRoutesAdminMetricsProtected(t *testing.T) {
	t.Parallel()

	app := &App{
		cfg: &config.Config{
			AdminEnabled:         true,
			AdminToken:           "secret",
			AdminUserIDs:         []string{"admin-1"},
			AdminUserRoles:       map[string]string{"admin-1": "viewer"},
			AdminRateLimit:       10,
			AdminRateWindow:      time.Minute,
			AdminAuditMaxEntries: 100,
			AdminAuditRetention:  24 * time.Hour,
			MetricsEnabled:       true,
			MetricsPublicEnabled: false,
		},
		webhook:      &iris.WebhookHandler{},
		metrics:      observability.NewMetrics(),
		sessionStore: session.NewStore(nil, time.Minute, 2),
		guard:        allowGuard{},
	}
	handler := app.routes(&iris.Client{})

	req := httptest.NewRequest(http.MethodGet, "/admin/metrics", nil)
	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)
	if rec.Code != http.StatusUnauthorized {
		t.Fatalf("admin metrics unauthorized status = %d, want %d", rec.Code, http.StatusUnauthorized)
	}

	req = httptest.NewRequest(http.MethodGet, "/admin/metrics", nil)
	req.Header.Set(admin.HeaderAdminToken, "secret")
	req.Header.Set(admin.HeaderAdminUserID, "admin-1")
	rec = httptest.NewRecorder()
	handler.ServeHTTP(rec, req)
	if rec.Code != http.StatusOK {
		t.Fatalf("admin metrics authorized status = %d, want %d", rec.Code, http.StatusOK)
	}
	if !strings.Contains(rec.Body.String(), "chat_bot_webhook_requests_total") {
		t.Fatalf("admin metrics body = %q", rec.Body.String())
	}
}

func TestRoutesAdminViewerForbiddenForReset(t *testing.T) {
	t.Parallel()

	valkeyClient, cleanup := newTestValkeyClient(t)
	defer cleanup()

	app := &App{
		cfg: &config.Config{
			AdminEnabled:         true,
			AdminToken:           "secret",
			AdminUserIDs:         []string{"viewer-1"},
			AdminUserRoles:       map[string]string{"viewer-1": "viewer"},
			AdminRateLimit:       10,
			AdminRateWindow:      time.Minute,
			AdminAuditMaxEntries: 100,
			AdminAuditRetention:  24 * time.Hour,
		},
		webhook:      &iris.WebhookHandler{},
		metrics:      observability.NewMetrics(),
		sessionStore: session.NewStore(valkeyClient, time.Minute, 2),
		guard:        allowGuard{},
		valkeyClient: valkeyClient,
		memoryStore:  &fakeMemoryStore{},
	}
	handler := app.routes(&iris.Client{})

	req := httptest.NewRequest(http.MethodPost, "/admin/sessions/reset", strings.NewReader(`{"roomId":"room-1"}`))
	req.Header.Set(admin.HeaderAdminToken, "secret")
	req.Header.Set(admin.HeaderAdminUserID, "viewer-1")
	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusForbidden {
		t.Fatalf("viewer reset status = %d, want %d", rec.Code, http.StatusForbidden)
	}
}

type fakeMemoryStore struct {
	pingErr error
	closed  int
}

func (f *fakeMemoryStore) Ping(context.Context) error { return f.pingErr }
func (f *fakeMemoryStore) Close()                     { f.closed++ }
func (f *fakeMemoryStore) ListByScope(context.Context, string, int) ([]memory.Record, error) {
	return nil, nil
}
func (f *fakeMemoryStore) DeleteByID(context.Context, string) error { return nil }
func (f *fakeMemoryStore) MigrateScope(context.Context, string, string) (memory.MigrationResult, error) {
	return memory.MigrationResult{}, nil
}

type stubMessageHandler struct{}

func (stubMessageHandler) HandleMessage(context.Context, *iris.Message) {}

func newTestValkeyClient(t *testing.T) (valkey.Client, func()) {
	t.Helper()

	server := miniredis.RunT(t)
	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}
	return client, func() {
		client.Close()
		server.Close()
	}
}

func TestRoutesReady(t *testing.T) {
	t.Parallel()

	valkeyClient, cleanup := newTestValkeyClient(t)
	defer cleanup()

	irisReady := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != iris.PathReady {
			http.NotFound(w, r)
			return
		}
		w.WriteHeader(http.StatusOK)
	}))
	defer irisReady.Close()

	app := &App{
		cfg:          &config.Config{MetricsEnabled: true},
		webhook:      &iris.WebhookHandler{},
		metrics:      observability.NewMetrics(),
		valkeyClient: valkeyClient,
		memoryStore:  &fakeMemoryStore{},
	}
	handler := app.routes(iris.NewClient(irisReady.URL, "", nil, iris.ClientOptions{Transport: "http1"}))

	req := httptest.NewRequest(http.MethodGet, iris.PathReady, nil)
	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)
	if rec.Code != http.StatusOK {
		t.Fatalf("ready status = %d, want %d", rec.Code, http.StatusOK)
	}
}

func TestRoutesReadyDegraded(t *testing.T) {
	t.Parallel()

	valkeyClient, cleanup := newTestValkeyClient(t)
	defer cleanup()

	irisDegraded := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusServiceUnavailable)
	}))
	defer irisDegraded.Close()

	app := &App{
		cfg:          &config.Config{MetricsEnabled: true},
		webhook:      &iris.WebhookHandler{},
		metrics:      observability.NewMetrics(),
		valkeyClient: valkeyClient,
		memoryStore:  &fakeMemoryStore{pingErr: context.DeadlineExceeded},
	}
	handler := app.routes(iris.NewClient(irisDegraded.URL, "", nil, iris.ClientOptions{Transport: "http1"}))

	req := httptest.NewRequest(http.MethodGet, iris.PathReady, nil)
	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)
	if rec.Code != http.StatusServiceUnavailable {
		t.Fatalf("ready degraded status = %d, want %d", rec.Code, http.StatusServiceUnavailable)
	}
	if strings.Contains(rec.Body.String(), "postgres") || strings.Contains(rec.Body.String(), "iris") {
		t.Fatalf("ready degraded body should not expose problems: %q", rec.Body.String())
	}
}

func TestRoutesReadyUsesCache(t *testing.T) {
	t.Parallel()

	valkeyClient, cleanup := newTestValkeyClient(t)
	defer cleanup()

	var hits int32
	irisDegraded := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		atomic.AddInt32(&hits, 1)
		w.WriteHeader(http.StatusServiceUnavailable)
	}))
	defer irisDegraded.Close()

	app := &App{
		cfg:          &config.Config{MetricsEnabled: true, ReadyCacheTTL: time.Second},
		webhook:      &iris.WebhookHandler{},
		metrics:      observability.NewMetrics(),
		readyCache:   newReadyStatusCache(time.Second),
		valkeyClient: valkeyClient,
		memoryStore:  &fakeMemoryStore{},
	}
	handler := app.routes(iris.NewClient(irisDegraded.URL, "", nil, iris.ClientOptions{Transport: "http1"}))

	req := httptest.NewRequest(http.MethodGet, iris.PathReady, nil)
	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)
	if rec.Code != http.StatusServiceUnavailable {
		t.Fatalf("first ready status = %d, want %d", rec.Code, http.StatusServiceUnavailable)
	}

	req = httptest.NewRequest(http.MethodGet, iris.PathReady, nil)
	rec = httptest.NewRecorder()
	handler.ServeHTTP(rec, req)
	if rec.Code != http.StatusServiceUnavailable {
		t.Fatalf("second ready status = %d, want %d", rec.Code, http.StatusServiceUnavailable)
	}
	if got := atomic.LoadInt32(&hits); got != 3 {
		t.Fatalf("iris ready hits = %d, want %d", got, 3)
	}
}

type allowGuard struct{}

func (allowGuard) EnsureSafe(string) error { return nil }

func TestRoutesAdminStatusAndCrossRoomManagement(t *testing.T) {
	t.Parallel()

	valkeyClient, cleanup := newTestValkeyClient(t)
	defer cleanup()

	irisReady := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != iris.PathReady {
			http.NotFound(w, r)
			return
		}
		w.WriteHeader(http.StatusOK)
	}))
	defer irisReady.Close()

	app := &App{
		cfg: &config.Config{
			AdminEnabled:          true,
			AdminToken:            "secret",
			AdminUserIDs:          []string{"admin-1"},
			OTelExporterEndpoint:  "otel-collector:4317",
			GuardEnabled:          true,
			MetricsEnabled:        true,
			WebhookWorkerCount:    16,
			WebhookQueueSize:      1000,
			SessionMaxTurns:       12,
			MemoryTopK:            5,
			MemoryContextLimit:    3,
			WebhookHandlerTimeout: 30 * time.Second,
			HTTPShutdownTimeout:   10 * time.Second,
			IndexingTimeout:       20 * time.Second,
			IrisTransport:         "h2c",
		},
		webhook:      &iris.WebhookHandler{},
		metrics:      observability.NewMetrics(),
		startedAt:    time.Date(2026, time.March, 13, 0, 0, 0, 0, time.UTC),
		sessionStore: session.NewStore(valkeyClient, 24*time.Hour, 12),
		guard:        allowGuard{},
		valkeyClient: valkeyClient,
		memoryStore:  &fakeMemoryStore{},
	}
	handler := app.routes(iris.NewClient(irisReady.URL, "", nil, iris.ClientOptions{Transport: "http1"}))

	req := httptest.NewRequest(http.MethodGet, "/admin/status", nil)
	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)
	if rec.Code != http.StatusUnauthorized {
		t.Fatalf("unauthorized admin status = %d, want %d", rec.Code, http.StatusUnauthorized)
	}

	req = httptest.NewRequest(http.MethodGet, "/admin/status", nil)
	req.Header.Set(admin.HeaderAdminToken, "secret")
	req.Header.Set(admin.HeaderAdminUserID, "admin-1")
	rec = httptest.NewRecorder()
	handler.ServeHTTP(rec, req)
	if rec.Code != http.StatusOK {
		t.Fatalf("authorized admin status = %d, want %d", rec.Code, http.StatusOK)
	}
	if body := rec.Body.String(); !strings.Contains(body, `"status":"ready"`) || !strings.Contains(body, `"adminUserId":"admin-1"`) || !strings.Contains(body, `"adminRole":"admin"`) || strings.Contains(body, "secret") {
		t.Fatalf("admin status body = %q", body)
	}

	putReq := httptest.NewRequest(http.MethodPut, "/admin/custom-prompt", strings.NewReader(`{"roomId":"room-b","userId":"user-b","customPrompt":"짧게 답해줘"}`))
	putReq.Header.Set(admin.HeaderAdminToken, "secret")
	putReq.Header.Set(admin.HeaderAdminUserID, "admin-1")
	putRec := httptest.NewRecorder()
	handler.ServeHTTP(putRec, putReq)
	if putRec.Code != http.StatusOK {
		t.Fatalf("admin custom put = %d, want %d body=%q", putRec.Code, http.StatusOK, putRec.Body.String())
	}

	getReq := httptest.NewRequest(http.MethodGet, "/admin/custom-prompt?roomId=room-b&userId=user-b", nil)
	getReq.Header.Set(admin.HeaderAdminToken, "secret")
	getReq.Header.Set(admin.HeaderAdminUserID, "admin-1")
	getRec := httptest.NewRecorder()
	handler.ServeHTTP(getRec, getReq)
	if getRec.Code != http.StatusOK || !strings.Contains(getRec.Body.String(), `"customPrompt":"짧게 답해줘"`) {
		t.Fatalf("admin custom get = %d body=%q", getRec.Code, getRec.Body.String())
	}

	resetReq := httptest.NewRequest(http.MethodPost, "/admin/sessions/reset", strings.NewReader(`{"roomId":"room-b","threadId":"thread-1","userId":"user-b"}`))
	resetReq.Header.Set(admin.HeaderAdminToken, "secret")
	resetReq.Header.Set(admin.HeaderAdminUserID, "admin-1")
	resetRec := httptest.NewRecorder()
	handler.ServeHTTP(resetRec, resetReq)
	if resetRec.Code != http.StatusOK {
		t.Fatalf("admin reset = %d body=%q", resetRec.Code, resetRec.Body.String())
	}

	store, ok := app.sessionStore.(*session.Store)
	if !ok {
		t.Fatalf("sessionStore type = %T", app.sessionStore)
	}
	if err := store.AppendTurnPair(context.Background(), "room-b", "thread-1", "user-b", strings.Repeat("x", 140), "reply"); err != nil {
		t.Fatalf("AppendTurnPair() error = %v", err)
	}
	sessionsReq := httptest.NewRequest(http.MethodGet, "/admin/sessions?roomId=room-b&threadId=thread-1&userId=user-b&limit=1", nil)
	sessionsReq.Header.Set(admin.HeaderAdminToken, "secret")
	sessionsReq.Header.Set(admin.HeaderAdminUserID, "admin-1")
	sessionsRec := httptest.NewRecorder()
	handler.ServeHTTP(sessionsRec, sessionsReq)
	if sessionsRec.Code != http.StatusOK {
		t.Fatalf("admin sessions = %d body=%q", sessionsRec.Code, sessionsRec.Body.String())
	}
	if body := sessionsRec.Body.String(); !strings.Contains(body, `"turnCount":2`) || !strings.Contains(body, `"truncated":true`) {
		t.Fatalf("admin sessions body = %q", body)
	}

	sessionsReq = httptest.NewRequest(http.MethodGet, "/admin/sessions?roomId=room-b&threadId=thread-1&userId=user-b&offset=1&limit=1", nil)
	sessionsReq.Header.Set(admin.HeaderAdminToken, "secret")
	sessionsReq.Header.Set(admin.HeaderAdminUserID, "admin-1")
	sessionsRec = httptest.NewRecorder()
	handler.ServeHTTP(sessionsRec, sessionsReq)
	if sessionsRec.Code != http.StatusOK {
		t.Fatalf("admin sessions paged = %d body=%q", sessionsRec.Code, sessionsRec.Body.String())
	}
	if body := sessionsRec.Body.String(); !strings.Contains(body, `"returnedCount":1`) || !strings.Contains(body, `"offset":1`) {
		t.Fatalf("admin sessions paged body = %q", body)
	}

	auditReq := httptest.NewRequest(http.MethodGet, "/admin/audit?limit=1&since=2026-03-13T00:00:00Z", nil)
	auditReq.Header.Set(admin.HeaderAdminToken, "secret")
	auditReq.Header.Set(admin.HeaderAdminUserID, "admin-1")
	auditRec := httptest.NewRecorder()
	handler.ServeHTTP(auditRec, auditReq)
	if auditRec.Code != http.StatusOK {
		t.Fatalf("admin audit = %d body=%q", auditRec.Code, auditRec.Body.String())
	}
	if body := auditRec.Body.String(); !strings.Contains(body, `"adminUserId":"admin-1"`) || !strings.Contains(body, `"adminRole":"admin"`) || !strings.Contains(body, `"hasMore":true`) || !strings.Contains(body, `"since":"2026-03-13T00:00:00Z"`) || !strings.Contains(body, `"action":"session_reset"`) {
		t.Fatalf("admin audit body = %q", body)
	}
}

func TestNew(t *testing.T) {
	writeRepoFiles := func(t *testing.T, dir string) (string, string) {
		t.Helper()

		messagesPath := filepath.Join(dir, "messages.yml")
		promptsPath := filepath.Join(dir, "prompts.yml")
		if err := os.WriteFile(messagesPath, []byte(`
bot:
  usage: "usage"
  reset:
    done: "reset_done"
  custom:
    usage: "custom_usage"
    requires_user: "requires_user"
    saved: "custom_saved"
    cleared: "custom_cleared"
    empty: "custom_empty"
    current: "custom_current:{instruction}"
    too_long: "custom_too_long:{max}"
    restricted: "custom_restricted"
  errors:
    generation_failed: "generation_failed"
    safety_blocked: "safety_blocked"
    template_failed: "template_failed"
    session_reset_failed: "session_reset_failed"
    custom_failed: "custom_failed"
    answer_blocked: "answer_blocked"
`), 0o644); err != nil {
			t.Fatalf("WriteFile(messages) error = %v", err)
		}
		if err := os.WriteFile(promptsPath, []byte(`
bot:
  system: "system"
  custom:
    system: "custom system: {instruction}"
  memory:
    header: "header"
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
		store := &fakeMemoryStore{}

		oldNewValkeyClient := createValkeyClient
		oldNewMemoryStore := newMemoryStore
		oldBuildBotService := buildBotService
		oldNewMetrics := newMetrics
		defer func() {
			createValkeyClient = oldNewValkeyClient
			newMemoryStore = oldNewMemoryStore
			buildBotService = oldBuildBotService
			newMetrics = oldNewMetrics
		}()

		newMetrics = func() *observability.Metrics { return observability.NewMetrics() }
		createValkeyClient = func(string, bool) (valkey.Client, error) { return valkeyClient, nil }
		newMemoryStore = func(context.Context, string, int, memory.StoreOptions, *slog.Logger) (appMemoryStore, error) {
			return store, nil
		}
		buildBotService = func(context.Context, *config.Config, *slog.Logger, *observability.Metrics, valkey.Client, appMemoryStore, *messageprovider.Provider, *prompt.Store) (iris.MessageHandler, *iris.Client, error) {
			return stubMessageHandler{}, iris.NewClient("http://127.0.0.1:1", "", nil, iris.ClientOptions{Transport: "http1"}), nil
		}

		app, err := New(context.Background(), &config.Config{
			ServerPort:            30001,
			LogLevel:              slog.LevelInfo,
			LogDir:                dir,
			LogFile:               "bot.log",
			MetricsEnabled:        true,
			ValkeyURL:             "redis://127.0.0.1:6379/0",
			GeminiEmbeddingDim:    1536,
			DatabaseURL:           "postgres://example/db",
			MessagesPath:          messagesPath,
			PromptsPath:           promptsPath,
			IrisWebhookToken:      "webhook-token",
			IrisBaseURL:           "http://iris.example",
			IrisBotToken:          "bot-token",
			WebhookWorkerCount:    1,
			WebhookQueueSize:      1,
			WebhookEnqueueTimeout: time.Millisecond,
			WebhookHandlerTimeout: time.Millisecond,
			WebhookDedupTTL:       time.Second,
			WebhookDedupTimeout:   time.Millisecond,
			HTTPReadHeaderTimeout: time.Second,
			HTTPIdleTimeout:       time.Second,
			MemoryTopK:            5,
			MemoryMinScore:        0.25,
			MemoryContextLimit:    3,
			IndexingTimeout:       time.Second,
		})
		if err != nil {
			t.Fatalf("New() error = %v", err)
		}
		defer func() { _ = app.Close(context.Background()) }()

		if app == nil || app.server == nil || app.webhook == nil || app.metrics == nil {
			t.Fatalf("app = %#v", app)
		}
	})

	t.Run("closes memory store on bot service failure", func(t *testing.T) {
		valkeyClient, cleanup := newTestValkeyClient(t)
		defer cleanup()

		dir := t.TempDir()
		messagesPath, promptsPath := writeRepoFiles(t, dir)
		store := &fakeMemoryStore{}

		oldNewValkeyClient := createValkeyClient
		oldNewMemoryStore := newMemoryStore
		oldBuildBotService := buildBotService
		defer func() {
			createValkeyClient = oldNewValkeyClient
			newMemoryStore = oldNewMemoryStore
			buildBotService = oldBuildBotService
		}()

		createValkeyClient = func(string, bool) (valkey.Client, error) { return valkeyClient, nil }
		newMemoryStore = func(context.Context, string, int, memory.StoreOptions, *slog.Logger) (appMemoryStore, error) {
			return store, nil
		}
		buildBotService = func(context.Context, *config.Config, *slog.Logger, *observability.Metrics, valkey.Client, appMemoryStore, *messageprovider.Provider, *prompt.Store) (iris.MessageHandler, *iris.Client, error) {
			return nil, nil, context.Canceled
		}

		_, err := New(context.Background(), &config.Config{
			ServerPort:         30001,
			LogLevel:           slog.LevelInfo,
			LogDir:             dir,
			LogFile:            "bot.log",
			ValkeyURL:          "redis://127.0.0.1:6379/0",
			GeminiEmbeddingDim: 1536,
			DatabaseURL:        "postgres://example/db",
			MessagesPath:       messagesPath,
			PromptsPath:        promptsPath,
			IrisWebhookToken:   "webhook-token",
		})
		if err == nil {
			t.Fatal("New() error = nil, want error")
		}
		if store.closed != 1 {
			t.Fatalf("memory store closed = %d, want 1", store.closed)
		}
	})
}
