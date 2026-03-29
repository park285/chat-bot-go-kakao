package app

import (
	"context"
	"database/sql"
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"reflect"
	"strings"
	"sync/atomic"
	"testing"
	"time"
	"unsafe"

	"github.com/alicebob/miniredis/v2"
	iris "github.com/park285/iris-client-go/iris"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryhttp"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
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

	logger.Warn("test_init")

	if _, err := os.Stat(filepath.Join(dir, "test.log")); err != nil {
		t.Fatalf("log file stat error = %v", err)
	}

	if err := closer.Close(); err != nil {
		t.Fatalf("closer.Close() error = %v", err)
	}
}

func TestNewLoggerUsesKSTTimestamp(t *testing.T) {
	prevLocal := time.Local

	time.Local = time.UTC

	t.Cleanup(func() {
		time.Local = prevLocal
	})

	dir := t.TempDir()

	logger, closer, err := newLogger(slog.LevelInfo, "text", dir, "kst.log")
	if err != nil {
		t.Fatalf("newLogger() error = %v", err)
	}

	logger.Info("kst_check")

	closeErr := closer.Close()
	if closeErr != nil {
		t.Fatalf("closer.Close() error = %v", closeErr)
	}

	logPath := filepath.Join(dir, "kst.log")

	// #nosec G304 -- test reads a temp file created by this test.
	data, err := os.ReadFile(logPath)
	if err != nil {
		t.Fatalf("os.ReadFile() error = %v", err)
	}

	got := string(data)
	if !strings.Contains(got, "+09:00") {
		t.Fatalf("log timestamp = %q, want KST offset +09:00", got)
	}
}

func TestRunReturnsNilOnCanceledContext(t *testing.T) {
	t.Parallel()

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	app := &App{
		cfg:    &config.Config{ServerPort: 0, HTTPShutdownTimeout: 20 * time.Millisecond},
		logger: slog.New(slog.NewTextHandler(io.Discard, nil)),
		server: &http.Server{Addr: "127.0.0.1:0", Handler: http.NewServeMux(), ReadHeaderTimeout: time.Second},
	}
	if err := app.Run(ctx); err != nil {
		t.Fatalf("Run() error = %v", err)
	}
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
		irisHits   int32
		memoryHits int32
	)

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
		webhook:      newTestWebhook(t.Context()),
		metrics:      observability.NewMetrics(),
		readyCache:   newReadyStatusCache(time.Second),
		valkeyClient: valkeyEnv.client,
		irisClient:   iris.NewH2CClient(irisReady.URL, "ready-token", iris.WithTransport("http1")),
		memoryClient: memoryhttp.NewClient(memoryReady.URL, "", memoryhttp.ClientOptions{}),
	}
	handler := app.routes()

	assertReadyRequestsStayCached(t, handler)

	if got := atomic.LoadInt32(&irisHits); got != 1 {
		t.Fatalf("iris ready hits = %d, want 1", got)
	}

	if got := atomic.LoadInt32(&memoryHits); got != 1 {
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

	if err := store.AppendTurnPair(t.Context(), "room-b", "thread-1", "user-b", strings.Repeat("x", 140), "reply"); err != nil {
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

type testValkeyClientEnv struct {
	client  valkey.Client
	cleanup func()
}

type repoFilePaths struct {
	messagesPath string
	promptsPath  string
}

func newTestValkeyClient(t *testing.T) testValkeyClientEnv {
	t.Helper()

	server := miniredis.RunT(t)

	vc, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	return testValkeyClientEnv{
		client:  vc,
		cleanup: func() { vc.Close(); server.Close() },
	}
}

type noopMsgHandler struct{}

func (noopMsgHandler) HandleMessage(context.Context, *iris.Message) {}

type stubMessageHandler struct{}

func (stubMessageHandler) HandleMessage(context.Context, *iris.Message) {}

const testMessagesYAML = `
bot:
  usage: "usage"
  image:
    usage: "image_usage"
    waiting: "image_waiting"
    download_failed: "image_download_failed"
    download_success: "image_download_success"
    vision_unavailable: "vision_unavailable"
  draw:
    usage: "draw_usage"
    unavailable: "draw_unavailable"
    failed: "draw_failed"
    no_image: "draw_no_image"
    image_send_failed: "draw_image_send_failed"
    quota_exceeded: "draw_quota_exceeded"
    quota_remaining: "draw_quota_remaining"
  hangang:
    error: "hangang_error"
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
    memory_done: "reset_memory_done"
  sim:
    help:
      idle: "sim_help_idle"
      active: "sim_help_active"
    start:
      exists: "sim_start_exists"
      guide_no_active: "sim_no_active_start_guide"
    resume:
      done: "sim_resume_done {summary}"
      empty: "sim_resume_empty"
    compacting:
      wait: "sim_compacting_wait"
      failed: "sim_compaction_failed"
    reset:
      done: "sim_reset_done"
    terminal:
      done: "sim_terminal_done"
    save:
      empty: "sim_save_empty"
      done: "sim_save_done"
      recommended: "sim_save_recommended"
    load:
      done: "sim_load_done {summary}"
      empty: "sim_load_empty"
      invalid: "sim_load_invalid"
    errors:
      compacting: "sim_compacting_error"
      state_update_failed: "sim_state_update_failed"
  errors:
    generation_failed: "generation_failed"
    safety_blocked: "safety_blocked"
    template_failed: "template_failed"
    session_reset_failed: "session_reset_failed"
    memory_reset_failed: "memory_reset_failed"
    answer_blocked: "answer_blocked"
    already_processing: "already_processing"
`

const testPromptsYAML = `
bot:
  system: "system"
  final_output_rules: "final output rules"
  time_context: "time context {currentTime}"
  memory:
    header: "header"
    item: "- [{id}] {title} | {summary}"
    item_with_body: "- [{id}] {title} | {summary} | {body}"
sim:
  system: "sim system"
  final_output_rules: "sim final output rules"
  time_context: "sim time context {currentTime}"
  state:
    header: "sim state header"
    item: "- {label}: {value}"
  save:
    system: "sim save system"
    user: "sim save user"
  state_update:
    system: "sim state update system"
    user: "sim state update user\nstate={state}\nprompt={prompt}\nnarrative={narrative}"
memory:
  extract:
    system: "extract system"
    user: "roomId: {roomId}"
`

func writeTestFile(t *testing.T, path, content string) {
	t.Helper()

	if err := os.WriteFile(path, []byte(content), 0o600); err != nil {
		t.Fatalf("WriteFile(%s) error = %v", filepath.Base(path), err)
	}
}

func newTestWebhook(ctx context.Context) *iris.WebhookHandler {
	handler, err := iris.NewWebhookHandler(
		noopMsgHandler{},
		iris.WithContext(ctx),
		iris.WithWebhookToken("test-token"),
		iris.WithWebhookLogger(slog.Default()),
	)
	if err != nil {
		panic(err)
	}

	return handler
}

func writeRepoFiles(t *testing.T, dir string) repoFilePaths {
	t.Helper()

	messagesPath := filepath.Join(dir, "messages.yml")
	promptsPath := filepath.Join(dir, "prompts.yml")

	writeTestFile(t, messagesPath, testMessagesYAML)
	writeTestFile(t, promptsPath, testPromptsYAML)

	return repoFilePaths{messagesPath: messagesPath, promptsPath: promptsPath}
}

func TestBuildBotServiceUsesMemoryHTTPTransportConfig(t *testing.T) {
	_, memoryClient := buildBotServiceForTest(t)

	httpClient := extractMemoryHTTPClient(t, memoryClient)
	assertMemoryHTTPTransportConfig(t, httpClient)
}

func TestBuildBotServiceWiresSimulationStores(t *testing.T) {
	handler, _ := buildBotServiceForTest(t)

	service := extractBotService(t, handler)
	assertBotServiceHasSimulationStores(t, service)
}

func TestRepoSimulationStateUpdatePromptIncludesTurnDataPlaceholders(t *testing.T) {
	store, err := prompt.NewStoreFromPath(filepath.Join("..", "..", "configs", "prompts.ko.yml"))
	if err != nil {
		t.Fatalf("NewStoreFromPath() error = %v", err)
	}

	value, err := store.Static("sim.state_update.user")
	if err != nil {
		t.Fatalf("Static() error = %v", err)
	}

	for _, token := range []string{"{state}", "{prompt}", "{narrative}"} {
		if !strings.Contains(value, token) {
			t.Fatalf("sim.state_update.user = %q, want token %q", value, token)
		}
	}
}

func TestLoadBotStoresRequiresSimulationKeys(t *testing.T) {
	dir := t.TempDir()
	messagesPath := filepath.Join(dir, "messages.yml")
	promptsPath := filepath.Join(dir, "prompts.yml")

	writeTestFile(t, messagesPath, testMessagesYAML)
	writeTestFile(t, promptsPath, `
bot:
  system: "system"
  final_output_rules: "final output rules"
  time_context: "time context {currentTime}"
  memory:
    header: "header"
    item: "- [{id}] {title} | {summary}"
    item_with_body: "- [{id}] {title} | {summary} | {body}"
memory:
  extract:
    system: "extract system"
    user: "roomId: {roomId}"
`)

	cfg := newMemoryHTTPTransportConfig(repoFilePaths{messagesPath: messagesPath, promptsPath: promptsPath})

	_, _, err := loadBotStores(cfg)
	if err == nil {
		t.Fatal("loadBotStores() error = nil, want missing sim key error")
	}

	if !strings.Contains(err.Error(), "sim.system") {
		t.Fatalf("loadBotStores() error = %v, want sim.system", err)
	}
}

func TestIrisNewClientPreservesConfig(t *testing.T) {
	t.Setenv("IRIS_BASE_URL", "http://iris.example")
	t.Setenv("IRIS_BOT_TOKEN", "bot-token")
	t.Setenv("IRIS_WEBHOOK_TOKEN", "webhook-token")

	cfg := &config.Config{
		IrisTransport:             "http1",
		IrisWebhookToken:          "webhook-token",
		IrisClientTimeout:         3 * time.Second,
		IrisDialTimeout:           time.Second,
		IrisResponseHeaderTimeout: 2 * time.Second,
		IrisIdleConnTimeout:       90 * time.Second,
		IrisMaxIdleConns:          11,
		IrisMaxIdleConnsPerHost:   7,
	}

	logger := slog.New(slog.NewTextHandler(io.Discard, nil))
	client := newConfiguredIrisClientForTest(t, cfg, logger)

	assertIrisClientOptions(t, client, cfg)
}

func TestIrisNewWebhookHandlerPreservesConfig(t *testing.T) {
	t.Setenv("IRIS_WEBHOOK_TOKEN", "token")

	valkeyEnv := newTestValkeyClient(t)
	defer valkeyEnv.cleanup()

	cfg := &config.Config{
		WebhookWorkerCount:    2,
		WebhookQueueSize:      3,
		WebhookEnqueueTimeout: 4 * time.Millisecond,
		WebhookHandlerTimeout: 5 * time.Second,
		IrisRequireHTTP2:      true,
		WebhookDedupTTL:       6 * time.Second,
		WebhookDedupTimeout:   7 * time.Millisecond,
		WebhookMaxBodyBytes:   8,
	}

	handler := newConfiguredWebhookHandlerForTest(t, cfg, valkeyEnv.client)
	defer closeWebhookHandlerForTest(t, handler)

	assertWebhookHandlerOptions(t, handler, cfg)
	assertWebhookHandlerUsesValkeyDedup(t, handler)
}

func newConfiguredIrisClientForTest(t *testing.T, cfg *config.Config, logger *slog.Logger) *iris.H2CClient {
	t.Helper()

	client, err := iris.NewClient(
		iris.WithLogger(logger),
		iris.WithTransport(cfg.IrisTransport),
		iris.WithTimeout(cfg.IrisClientTimeout),
		iris.WithDialTimeout(cfg.IrisDialTimeout),
		iris.WithResponseHeaderTimeout(cfg.IrisResponseHeaderTimeout),
		iris.WithIdleConnTimeout(cfg.IrisIdleConnTimeout),
		iris.WithMaxIdleConns(cfg.IrisMaxIdleConns),
		iris.WithMaxIdleConnsPerHost(cfg.IrisMaxIdleConnsPerHost),
		iris.WithHMACSecret(cfg.IrisWebhookToken),
	)
	if err != nil {
		t.Fatalf("iris.NewClient() error = %v", err)
	}

	return client
}

func assertIrisClientOptions(t *testing.T, client *iris.H2CClient, cfg *config.Config) {
	t.Helper()

	value := reflect.ValueOf(client).Elem()
	opts := reflect.ValueOf(client).Elem().FieldByName("opts")

	assertReflectFieldString(t, opts, "Transport", cfg.IrisTransport)
	assertReflectFieldDuration(t, opts, "Timeout", cfg.IrisClientTimeout)
	assertReflectFieldDuration(t, opts, "DialTimeout", cfg.IrisDialTimeout)
	assertReflectFieldDuration(t, opts, "ResponseHeaderTimeout", cfg.IrisResponseHeaderTimeout)
	assertReflectFieldDuration(t, opts, "IdleConnTimeout", cfg.IrisIdleConnTimeout)
	assertReflectFieldInt(t, opts, "MaxIdleConns", cfg.IrisMaxIdleConns)
	assertReflectFieldInt(t, opts, "MaxIdleConnsPerHost", cfg.IrisMaxIdleConnsPerHost)
	assertReflectFieldString(t, value, "botToken", "bot-token")
	assertReflectFieldString(t, value, "hmacSecret", "webhook-token")
}

func newConfiguredWebhookHandlerForTest(t *testing.T, cfg *config.Config, valkeyClient valkey.Client) *iris.WebhookHandler {
	t.Helper()

	handler, err := iris.NewWebhookHandler(
		noopMsgHandler{},
		iris.WithContext(t.Context()),
		iris.WithWebhookLogger(slog.New(slog.NewTextHandler(io.Discard, nil))),
		iris.WithValkeyDedup(valkeyClient),
		iris.WithMetrics(observability.NewMetrics()),
		iris.WithWorkerCount(cfg.WebhookWorkerCount),
		iris.WithQueueSize(cfg.WebhookQueueSize),
		iris.WithEnqueueTimeout(cfg.WebhookEnqueueTimeout),
		iris.WithHandlerTimeout(cfg.WebhookHandlerTimeout),
		iris.WithRequireHTTP2(cfg.IrisRequireHTTP2),
		iris.WithDedupTTL(cfg.WebhookDedupTTL),
		iris.WithDedupTimeout(cfg.WebhookDedupTimeout),
		iris.WithMaxBodyBytes(cfg.WebhookMaxBodyBytes),
	)
	if err != nil {
		t.Fatalf("iris.NewWebhookHandler() error = %v", err)
	}

	return handler
}

func closeWebhookHandlerForTest(t *testing.T, handler *iris.WebhookHandler) {
	t.Helper()

	if err := handler.Close(); err != nil {
		t.Fatalf("handler.Close() error = %v", err)
	}
}

func assertWebhookHandlerOptions(t *testing.T, handler *iris.WebhookHandler, cfg *config.Config) {
	t.Helper()

	options := reflect.ValueOf(handler).Elem().FieldByName("options")

	assertReflectFieldInt(t, options, "WorkerCount", cfg.WebhookWorkerCount)
	assertReflectFieldInt(t, options, "QueueSize", cfg.WebhookQueueSize)
	assertReflectFieldDuration(t, options, "EnqueueTimeout", cfg.WebhookEnqueueTimeout)
	assertReflectFieldDuration(t, options, "HandlerTimeout", cfg.WebhookHandlerTimeout)
	assertReflectFieldBool(t, options, "RequireHTTP2", cfg.IrisRequireHTTP2)
	assertReflectFieldDuration(t, options, "DedupTTL", cfg.WebhookDedupTTL)
	assertReflectFieldDuration(t, options, "DedupTimeout", cfg.WebhookDedupTimeout)

	if got := options.FieldByName("MaxBodyBytes").Int(); got != cfg.WebhookMaxBodyBytes {
		t.Fatalf("max body bytes = %d, want %d", got, cfg.WebhookMaxBodyBytes)
	}
}

func assertWebhookHandlerUsesValkeyDedup(t *testing.T, handler *iris.WebhookHandler) {
	t.Helper()

	dedupType := reflect.ValueOf(handler).Elem().FieldByName("dedup").Elem().Type().String()
	if !strings.Contains(dedupType, "ValkeyDeduplicator") {
		t.Fatalf("dedup type = %s, want ValkeyDeduplicator", dedupType)
	}
}

func assertReflectFieldString(t *testing.T, value reflect.Value, fieldName, want string) {
	t.Helper()

	if got := value.FieldByName(fieldName).String(); got != want {
		t.Fatalf("%s = %q, want %q", fieldName, got, want)
	}
}

func assertReflectFieldDuration(t *testing.T, value reflect.Value, fieldName string, want time.Duration) {
	t.Helper()

	if got := time.Duration(value.FieldByName(fieldName).Int()); got != want {
		t.Fatalf("%s = %v, want %v", fieldName, got, want)
	}
}

func assertReflectFieldInt(t *testing.T, value reflect.Value, fieldName string, want int) {
	t.Helper()

	if got := int(value.FieldByName(fieldName).Int()); got != want {
		t.Fatalf("%s = %d, want %d", fieldName, got, want)
	}
}

func assertReflectFieldBool(t *testing.T, value reflect.Value, fieldName string, want bool) {
	t.Helper()

	if got := value.FieldByName(fieldName).Bool(); got != want {
		t.Fatalf("%s = %t, want %t", fieldName, got, want)
	}
}

func newMemoryHTTPTransportConfig(paths repoFilePaths) *config.Config {
	return &config.Config{
		GuardEnabled:                       false,
		MessagesPath:                       paths.messagesPath,
		PromptsPath:                        paths.promptsPath,
		CLIProxyBaseURL:                    "http://proxy.example/v1",
		CLIProxyAPIKey:                     "proxy-key",
		CLIProxyModel:                      "gpt-test",
		CLIProxyTimeout:                    5 * time.Second,
		CLIProxyDialTimeout:                time.Second,
		CLIProxyResponseHeaderTimeout:      2 * time.Second,
		CLIProxyIdleConnTimeout:            90 * time.Second,
		CLIProxyMaxIdleConns:               10,
		CLIProxyMaxIdleConnsPerHost:        10,
		CLIProxyBreakerEnabled:             false,
		IrisTransport:                      "http1",
		IrisClientTimeout:                  3 * time.Second,
		IrisDialTimeout:                    time.Second,
		IrisResponseHeaderTimeout:          2 * time.Second,
		IrisIdleConnTimeout:                90 * time.Second,
		IrisMaxIdleConns:                   10,
		IrisMaxIdleConnsPerHost:            10,
		MemoryServiceBaseURL:               "http://memory-service",
		MemoryServiceToken:                 "memory-token",
		MemoryServiceTimeout:               7 * time.Second,
		MemoryServiceDialTimeout:           2 * time.Second,
		MemoryServiceResponseHeaderTimeout: 4 * time.Second,
		MemoryServiceIdleConnTimeout:       95 * time.Second,
		MemoryServiceMaxIdleConns:          48,
		MemoryServiceMaxIdleConnsPerHost:   24,
		MemoryCaptureStreamKey:             "chatbot:memory:capture",
		MemoryIndexWorkers:                 1,
		MemoryIndexQueueSize:               8,
		MemoryIndexRateBurst:               1,
		IndexingTimeout:                    5 * time.Second,
		AdminAuditMaxEntries:               100,
		AdminAuditRetention:                24 * time.Hour,
	}
}

func assertMemoryHTTPTransportConfig(t *testing.T, httpClient *http.Client) {
	t.Helper()

	transport, ok := httpClient.Transport.(*http.Transport)
	if !ok {
		t.Fatalf("memory transport type = %T, want *http.Transport", httpClient.Transport)
	}

	if httpClient.Timeout != 7*time.Second {
		t.Fatalf("memory timeout = %v, want %v", httpClient.Timeout, 7*time.Second)
	}

	if transport.ResponseHeaderTimeout != 4*time.Second {
		t.Fatalf("memory ResponseHeaderTimeout = %v, want %v", transport.ResponseHeaderTimeout, 4*time.Second)
	}

	if transport.IdleConnTimeout != 95*time.Second {
		t.Fatalf("memory IdleConnTimeout = %v, want %v", transport.IdleConnTimeout, 95*time.Second)
	}

	if transport.MaxIdleConns != 48 || transport.MaxIdleConnsPerHost != 24 {
		t.Fatalf("memory pool = (%d,%d), want (48,24)", transport.MaxIdleConns, transport.MaxIdleConnsPerHost)
	}
}

func extractMemoryHTTPClient(t *testing.T, mc *memoryhttp.Client) *http.Client {
	t.Helper()

	field := reflect.ValueOf(mc).Elem().FieldByName("httpClient")
	if !field.IsValid() {
		t.Fatal("memoryhttp.Client.httpClient field not found")
	}

	//nolint:gosec // Tests need access to another package's private field to assert buildBotService wires transport options through unchanged.
	return *(**http.Client)(unsafe.Pointer(field.UnsafeAddr()))
}

func extractBotService(t *testing.T, handler iris.MessageHandler) *bot.Service {
	t.Helper()

	field := reflect.ValueOf(handler).Elem().FieldByName("service")
	if !field.IsValid() {
		t.Fatal("bot iris handler service field not found")
	}

	//nolint:gosec // Tests need access to another package's private field to assert runtime wiring.
	return *(**bot.Service)(unsafe.Pointer(field.UnsafeAddr()))
}

func assertBotServiceHasSimulationStores(t *testing.T, service *bot.Service) {
	t.Helper()

	value := reflect.ValueOf(service).Elem()

	for _, fieldName := range []string{"simStates", "simSessions", "simCheckpoints", "simHistory"} {
		field := value.FieldByName(fieldName)
		if !field.IsValid() {
			t.Fatalf("bot.Service.%s field not found", fieldName)
		}

		//nolint:gosec // Tests need access to another package's private field to assert runtime wiring.
		copied := reflect.NewAt(field.Type(), unsafe.Pointer(field.UnsafeAddr())).Elem()
		if copied.IsNil() {
			t.Fatalf("bot.Service.%s = nil, want non-nil", fieldName)
		}
	}
}

type buildBotServiceTestSetup struct {
	cfg          *config.Config
	msgProvider  *messageprovider.Provider
	promptStore  *prompt.Store
	sessionStore *session.Store
	valkeyClient valkey.Client
}

func newBuildBotServiceTestSetup(t *testing.T) buildBotServiceTestSetup {
	t.Helper()

	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)

	t.Setenv("IRIS_BASE_URL", "http://iris.example")
	t.Setenv("IRIS_BOT_TOKEN", "bot-token")

	cfg := newMemoryHTTPTransportConfig(paths)

	msgProvider, promptStore, err := loadBotStores(cfg)
	if err != nil {
		t.Fatalf("loadBotStores() error = %v", err)
	}

	return buildBotServiceTestSetup{
		cfg:          cfg,
		msgProvider:  msgProvider,
		promptStore:  promptStore,
		sessionStore: session.NewStore(valkeyEnv.client, time.Hour, 12),
		valkeyClient: valkeyEnv.client,
	}
}

func buildBotServiceForTest(t *testing.T) (iris.MessageHandler, *memoryhttp.Client) {
	t.Helper()

	setup := newBuildBotServiceTestSetup(t)

	handler, _, memoryClient, err := buildBotService(
		t.Context(),
		setup.cfg,
		slog.New(slog.NewTextHandler(io.Discard, nil)),
		observability.NewMetrics(),
		setup.valkeyClient,
		setup.sessionStore,
		setup.msgProvider,
		setup.promptStore,
		nil,
	)
	if err != nil {
		t.Fatalf("buildBotService() error = %v", err)
	}

	return handler, memoryClient
}

func TestNew(t *testing.T) {
	t.Run("success with injected seams", func(t *testing.T) {
		valkeyEnv := newTestValkeyClient(t)
		defer valkeyEnv.cleanup()

		dir := t.TempDir()
		paths := writeRepoFiles(t, dir)
		oldCreateValkeyClient := createValkeyClient
		oldBuildBotService := buildBotService
		oldNewMetrics := newMetrics

		defer func() {
			createValkeyClient = oldCreateValkeyClient
			buildBotService = oldBuildBotService
			newMetrics = oldNewMetrics
		}()

		newMetrics = observability.NewMetrics
		createValkeyClient = func(string, bool) (valkey.Client, error) { return valkeyEnv.client, nil }
		buildBotService = func(context.Context, *config.Config, *slog.Logger, *observability.Metrics, valkey.Client, *session.Store, *messageprovider.Provider, *prompt.Store, *sql.DB) (iris.MessageHandler, *iris.H2CClient, *memoryhttp.Client, error) {
			return stubMessageHandler{}, iris.NewH2CClient("http://127.0.0.1:1", "stub-token", iris.WithTransport("http1")), memoryhttp.NewClient("http://127.0.0.1:2", "", memoryhttp.ClientOptions{}), nil
		}

		t.Setenv("IRIS_WEBHOOK_TOKEN", "webhook-token")

		app, err := New(t.Context(), &config.Config{ServerPort: 30001, LogLevel: slog.LevelInfo, LogDir: dir, LogFile: "bot.log", MetricsEnabled: true, ValkeyURL: "redis://127.0.0.1:6379/0", MessagesPath: paths.messagesPath, PromptsPath: paths.promptsPath, MemoryServiceBaseURL: "http://memory-service", MemoryServiceToken: "token", WebhookWorkerCount: 1, WebhookQueueSize: 1, WebhookEnqueueTimeout: time.Millisecond, WebhookHandlerTimeout: time.Millisecond, WebhookDedupTTL: time.Second, WebhookDedupTimeout: time.Millisecond, HTTPReadHeaderTimeout: time.Second, HTTPIdleTimeout: time.Second, MemoryTopK: 5, MemoryMinScore: 0.25, MemoryContextLimit: 3, IndexingTimeout: time.Second})
		if err != nil {
			t.Fatalf("New() error = %v", err)
		}

		defer func() {
			if closeErr := app.Close(t.Context()); closeErr != nil {
				t.Fatalf("app.Close() error = %v", closeErr)
			}
		}()

		if app == nil || app.server == nil || app.webhook == nil || app.metrics == nil {
			t.Fatalf("app = %#v", app)
		}
	})
}
