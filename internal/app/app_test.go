package app

import (
	"bytes"
	"context"
	"encoding/base64"
	"errors"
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

	"github.com/alicebob/miniredis/v2"
	"github.com/jackc/pgx/v5/pgxpool"
	iris "github.com/park285/iris-client-go/iris"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/ima2"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryhttp"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
	"github.com/kapu/chat-bot-go-kakao/internal/testutil"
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

type testValkeyClientEnv struct {
	client  valkey.Client
	cleanup func()
}

type repoFilePaths struct {
	messagesPath     string
	promptsPath      string
	lawPromptsPath   string
	userTemplatesDir string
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

type signalMsgHandler struct {
	called chan *iris.Message
}

func (h signalMsgHandler) HandleMessage(_ context.Context, msg *iris.Message) {
	if h.called == nil {
		return
	}

	select {
	case h.called <- msg:
	default:
	}
}

type stubMessageHandler struct{}

func (stubMessageHandler) HandleMessage(context.Context, *iris.Message) {}

const testMessagesYAML = `
bot:
  usage: "usage"
  convert:
    usage: "convert_usage"
  image:
    usage: "image_usage"
    waiting: "image_waiting"
    download_failed: "image_download_failed"
    download_success: "image_download_success"
    vision_unavailable: "vision_unavailable"
  draw:
    usage: "draw_usage"
    accepted: "draw_accepted"
    edit_waiting: "draw_edit_waiting"
    edit_accepted: "draw_edit_accepted"
    queue_full: "draw_queue_full"
    unavailable: "draw_unavailable"
    failed: "draw_failed"
    no_image: "draw_no_image"
    image_send_failed: "draw_image_send_failed"
    quota_unavailable: "draw_quota_unavailable"
    quota_exceeded: "draw_quota_exceeded"
    quota_remaining: "draw_quota_remaining"
  hangang:
    error: "hangang_error"
  chat_summary:
    progress: "chat_summary_progress"
    empty: "chat_summary_empty"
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
    errors:
      compacting: "sim_compacting_error"
      state_update_failed: "sim_state_update_failed"
  notify:
    progress: "notify_progress"
    progress_extended: "notify_progress_extended"
  memory:
    disabled: "memory_disabled"
    enabled: "memory_enabled"
    already_disabled: "memory_already_disabled"
    already_enabled: "memory_already_enabled"
    toggle_failed: "memory_toggle_failed"
  session:
    list_empty: "session_list_empty"
    list_header: "session_list_header"
    list_footer: "session_list_footer"
    load_done: "session_load_done"
    new_done: "session_new_done"
    delete_done: "session_delete_done"
    pin_done: "session_pin_done"
    unpin_done: "session_unpin_done"
    model_current: "session_model_current"
    model_set: "session_model_set"
    model_reset: "session_model_reset"
    model_available: "session_model_available"
    model_disabled: "session_model_disabled"
    model_default_label: "session_model_default_label"
    model_system_default: "session_model_system_default"
    compressing: "session_compressing"
    errors:
      unavailable: "session_unavailable"
      not_found: "session_not_found"
      invalid_number: "session_invalid_number"
      already_current: "session_already_current"
      list_failed: "session_list_failed"
      load_failed: "session_load_failed"
      model_not_allowed: "session_model_not_allowed"
      pinned_limit: "session_pinned_limit"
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
chat_summary:
  system: "chat summary system"
  user: "chat summary user {roomId} {threadId} {messageCount} {messages}"
bot:
  system: "system"
  user:
    context: "user context"
    constraints: "user constraints"
    desired_output: "user desired output"
  structured:
    system: "structured system"
    time_context: "structured current time {currentTime}"
    user:
      context: "structured user context"
      constraints: "structured user constraints"
      desired_output: "structured user desired output"
  final_output_rules: "final output rules"
  time_context: "time context {currentTime}"
  memory:
    header: "header"
    item: "- [{id}] {title} | {summary}"
    item_with_body: "- [{id}] {title} | {summary} | {body}"
sim:
  system: "sim system"
  structured:
    system: "sim structured system"
    time_context: "sim structured time context {currentTime}"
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

const testLawPromptsYAML = `
law:
  system: "law system {law_text}"
  structured_system: "law structured system"
  no_results: "law no results"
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

func TestBuildIrisWebhookHandler_UsesConfiguredWebhookTokenWithoutEnvFallback(t *testing.T) {
	t.Setenv("IRIS_WEBHOOK_TOKEN", "")

	//nolint:gosec // 테스트용 webhook auth fixture다.
	webhookToken := "cfg-webhook-token"
	called := make(chan *iris.Message, 1)

	wh, err := buildIrisWebhookHandler(
		t.Context(),
		slog.New(slog.NewTextHandler(io.Discard, nil)),
		observability.NewMetrics(),
		nil,
		&config.Config{
			IrisWebhookToken:      webhookToken,
			WebhookWorkerCount:    1,
			WebhookQueueSize:      1,
			WebhookEnqueueTimeout: time.Second,
			WebhookHandlerTimeout: time.Second,
			WebhookDedupTTL:       time.Second,
			WebhookDedupTimeout:   time.Second,
			WebhookMaxBodyBytes:   1 << 20,
		},
		signalMsgHandler{called: called},
	)
	if err != nil {
		t.Fatalf("buildIrisWebhookHandler() error = %v", err)
	}

	t.Cleanup(func() {
		if closeErr := wh.Close(); closeErr != nil {
			t.Errorf("wh.Close() error = %v", closeErr)
		}
	})

	req := httptest.NewRequestWithContext(
		t.Context(),
		http.MethodPost,
		iris.PathWebhook,
		strings.NewReader(`{"text":"!질문 hello","room":"room-1","sender":"user","userId":"user-1","threadId":"thread-1"}`),
	)
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set(iris.HeaderIrisToken, webhookToken)
	req.Header.Set(iris.HeaderIrisMessageID, "mid-unit-1")

	rec := httptest.NewRecorder()
	wh.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("ServeHTTP() status = %d, want %d", rec.Code, http.StatusOK)
	}

	select {
	case msg := <-called:
		if msg == nil || msg.Room != "room-1" {
			t.Fatalf("handled msg = %#v", msg)
		}
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for webhook handler callback")
	}
}

func writeRepoFiles(t *testing.T, dir string) repoFilePaths {
	t.Helper()

	messagesPath := filepath.Join(dir, "messages.yml")
	promptsPath := filepath.Join(dir, "prompts.yml")
	lawPromptsPath := filepath.Join(dir, "prompts.law.yml")
	userTemplatesDir := filepath.Join(dir, "user_templates")

	writeTestFile(t, messagesPath, testMessagesYAML)
	writeTestFile(t, promptsPath, testPromptsYAML)
	writeTestFile(t, lawPromptsPath, testLawPromptsYAML)

	if err := os.MkdirAll(userTemplatesDir, 0o750); err != nil {
		t.Fatalf("MkdirAll(user_templates) error = %v", err)
	}

	writeTestFile(t, filepath.Join(userTemplatesDir, "standard.tmpl"), "{task}\n")
	writeTestFile(t, filepath.Join(userTemplatesDir, "long_context.tmpl"), "{documents}\n\n{task}\n")

	return repoFilePaths{messagesPath: messagesPath, promptsPath: promptsPath, lawPromptsPath: lawPromptsPath, userTemplatesDir: userTemplatesDir}
}

func TestBuildBotRuntime_ReturnsServiceAndClients(t *testing.T) {
	t.Parallel()

	runtime := buildBotRuntimeForTest(t)

	if runtime.Handler == nil || runtime.Service == nil || runtime.IrisClient == nil || runtime.MemoryClient == nil {
		t.Fatalf("runtime = %#v", runtime)
	}
}

func TestBuildLawProviderReturnsNilWithoutURL(t *testing.T) {
	t.Parallel()

	provider := buildLawProvider(&config.Config{}, slog.New(slog.NewTextHandler(io.Discard, nil)))
	if provider != nil {
		t.Fatalf("provider = %#v, want nil", provider)
	}
}

func TestBuildLawProviderReturnsNilWithEmptyURL(t *testing.T) {
	t.Parallel()

	provider := buildLawProvider(&config.Config{LawBotBeopmangURL: "   "}, slog.New(slog.NewTextHandler(io.Discard, nil)))
	if provider != nil {
		t.Fatalf("provider = %#v, want nil", provider)
	}
}

func TestBuildLawProviderReturnsProviderWithURL(t *testing.T) {
	t.Parallel()

	provider := buildLawProvider(&config.Config{LawBotBeopmangURL: "https://api.beopmang.example", LawBotMaxArticles: 5, LawBotMaxCases: 2}, slog.New(slog.NewTextHandler(io.Discard, nil)))
	if provider == nil {
		t.Fatal("provider = nil, want non-nil")
	}
}

func TestBuildLawProviderPropagatesMaxArticlesAndMaxCases(t *testing.T) {
	t.Parallel()

	provider := buildLawProvider(&config.Config{LawBotBeopmangURL: "https://api.beopmang.example", LawBotMaxArticles: 7, LawBotMaxCases: 4}, slog.New(slog.NewTextHandler(io.Discard, nil)))
	if provider == nil {
		t.Fatal("provider = nil, want non-nil")
	}

	value := reflect.ValueOf(provider).Elem()
	if got := int(value.FieldByName("maxArticles").Int()); got != 7 {
		t.Fatalf("maxArticles = %d, want 7", got)
	}

	if got := int(value.FieldByName("maxCases").Int()); got != 4 {
		t.Fatalf("maxCases = %d, want 4", got)
	}
}

func TestBuildLawProviderLoadsLawIndexResolverWhenConfigExists(t *testing.T) {
	dir := t.TempDir()
	t.Chdir(dir)

	lawIndexDir := filepath.Join(dir, "configs", "law-index")
	if err := os.MkdirAll(lawIndexDir, 0o750); err != nil {
		t.Fatalf("MkdirAll(%q) error = %v", lawIndexDir, err)
	}

	writeTestFile(t, filepath.Join(lawIndexDir, "01_MASTER_TEST.md"), "x:master|header\n# 국가공무원법\nm:인사혁신처\nd:L|국가공무원법|S|2026-03-12|2026-03-12\n")
	writeTestFile(t, filepath.Join(lawIndexDir, "02_ALIAS_TEST.md"), "x:alias|header\n# 국가공무원법\nq:공무원\n")
	writeTestFile(t, filepath.Join(lawIndexDir, "03_ROUTE_TEST.md"), "x:route|header\n# 공무원\ns:군무원\nq:국가공무원법\n")

	provider := buildLawProvider(&config.Config{LawBotBeopmangURL: "https://api.beopmang.example"}, slog.New(slog.NewTextHandler(io.Discard, nil)))
	if provider == nil {
		t.Fatal("provider = nil, want non-nil")
	}

	value := reflect.ValueOf(provider).Elem()
	if value.FieldByName("resolver").IsNil() {
		t.Fatal("resolver = nil, want loaded law index resolver")
	}
}

func TestLoadLawPromptsFromRepoConfig(t *testing.T) {
	t.Parallel()

	bundle := loadLawPrompts()
	if bundle.system == "" || bundle.noResults == "" {
		t.Fatalf("loadLawPrompts() = (%q, %q), want non-empty prompts", bundle.system, bundle.noResults)
	}
}

func TestLoadLawPromptsReturnsEmptyWhenFileMissing(t *testing.T) {
	dir := t.TempDir()
	t.Chdir(dir)

	bundle := loadLawPrompts()
	if bundle.system != "" || bundle.noResults != "" {
		t.Fatalf("loadLawPrompts() = (%q, %q), want empty strings", bundle.system, bundle.noResults)
	}
}

func TestLoadLawPromptsReturnsEmptyWhenYAMLInvalid(t *testing.T) {
	assertLoadLawPromptsEmpty(t, "law: [")
}

func TestLoadLawPromptsReturnsEmptyWhenValuesEmpty(t *testing.T) {
	assertLoadLawPromptsEmpty(t, "law:\n  system: \"\"\n  no_results: \"\"\n")
}

func assertLoadLawPromptsEmpty(t *testing.T, body string) {
	t.Helper()

	dir := t.TempDir()
	writeTestFile(t, filepath.Join(dir, "prompts.law.yml"), body)
	t.Chdir(dir)

	bundle := loadLawPrompts()
	if bundle.system != "" || bundle.noResults != "" {
		t.Fatalf("loadLawPrompts() = (%q, %q), want empty strings", bundle.system, bundle.noResults)
	}
}

func TestPrepareBotInitRequiresStructuredLawPromptWhenStructuredOutputsEnabled(t *testing.T) {
	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)
	stubMetadataRepoOpen(t)

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)

	configDir := filepath.Join(dir, "configs")
	if err := os.MkdirAll(configDir, 0o750); err != nil {
		t.Fatalf("MkdirAll() error = %v", err)
	}

	writeTestFile(t, filepath.Join(configDir, "prompts.law.yml"), "law:\n  system: \"law system {law_text}\"\n  no_results: \"law no results\"\n")
	t.Chdir(dir)

	cfg := newMemoryHTTPTransportConfig(paths)

	cfg.PromptsStructuredOutputs = true
	cfg.LawBotBeopmangURL = "https://api.beopmang.example"

	_, err := prepareBotInit(t.Context(), cfg, slog.New(slog.NewTextHandler(io.Discard, nil)), valkeyEnv.client)
	if err == nil {
		t.Fatal("prepareBotInit() error = nil, want structured law prompt validation failure")
	}

	if !strings.Contains(err.Error(), "law structured_system") {
		t.Fatalf("prepareBotInit() error = %v, want structured law prompt failure", err)
	}
}

func TestPrepareBotInitRequiresLawPromptBundleWhenLawProviderEnabled(t *testing.T) {
	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)
	stubMetadataRepoOpen(t)

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)

	configDir := filepath.Join(dir, "configs")
	if err := os.MkdirAll(configDir, 0o750); err != nil {
		t.Fatalf("MkdirAll() error = %v", err)
	}

	writeTestFile(t, filepath.Join(configDir, "prompts.law.yml"), "law:\n  system: \"\"\n  no_results: \"\"\n")
	t.Chdir(dir)

	cfg := newMemoryHTTPTransportConfig(paths)

	cfg.LawBotBeopmangURL = "https://api.beopmang.example"

	_, err := prepareBotInit(t.Context(), cfg, slog.New(slog.NewTextHandler(io.Discard, nil)), valkeyEnv.client)
	if err == nil {
		t.Fatal("prepareBotInit() error = nil, want law prompt validation failure")
	}

	if !strings.Contains(err.Error(), "law system is required") {
		t.Fatalf("prepareBotInit() error = %v, want law system validation failure", err)
	}
}

func TestPrepareBotInitRequiresSessionMetadataRepo(t *testing.T) {
	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)
	t.Chdir(dir)

	cfg := newMemoryHTTPTransportConfig(paths)

	_, err := prepareBotInit(t.Context(), cfg, slog.New(slog.NewTextHandler(io.Discard, nil)), valkeyEnv.client)
	if err == nil {
		t.Fatal("prepareBotInit() error = nil, want session metadata repo failure")
	}

	if !strings.Contains(err.Error(), "DATABASE_URL is required for bot session metadata") {
		t.Fatalf("prepareBotInit() error = %v, want missing DATABASE_URL guidance", err)
	}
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
chat_summary:
  system: "chat summary system"
  user: "chat summary user {roomId} {threadId} {messageCount} {messages}"
bot:
  system: "system"
  user:
    context: "user context"
    constraints: "user constraints"
    desired_output: "user desired output"
  structured:
    system: "structured system"
    time_context: "structured time {currentTime}"
    user:
      context: "structured user context"
      constraints: "structured user constraints"
      desired_output: "structured user desired output"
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

	_, _, _, err := loadBotStores(cfg)
	if err == nil {
		t.Fatal("loadBotStores() error = nil, want missing sim key error")
	}

	if !strings.Contains(err.Error(), "sim.system") {
		t.Fatalf("loadBotStores() error = %v, want sim.system", err)
	}
}

func TestLoadBotStores_DoesNotRequireRemovedSimLoadKeys(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)
	cfg := newMemoryHTTPTransportConfig(paths)

	if _, _, _, err := loadBotStores(cfg); err != nil {
		t.Fatalf("loadBotStores() error = %v", err)
	}
}

func TestRepoChatSummaryPromptUsesAffirmativeInstructions(t *testing.T) {
	t.Parallel()

	store, err := prompt.NewStoreFromPath(filepath.Join("..", "..", "configs", "prompts.ko.yml"))
	if err != nil {
		t.Fatalf("NewStoreFromPath() error = %v", err)
	}

	systemPrompt, err := store.Static("chat_summary.system")
	if err != nil {
		t.Fatalf("Static(chat_summary.system) error = %v", err)
	}

	negativeMarkers := []string{"Do not", "don't", "Don't", "never", "Never", "without", "Without", "금지", "하지 마", "하지말"}
	for _, marker := range negativeMarkers {
		if strings.Contains(systemPrompt, marker) {
			t.Fatalf("chat_summary.system contains negative instruction marker %q:\n%s", marker, systemPrompt)
		}
	}

	for _, marker := range []string{"2 to 5 topic sections", "one fitting emoji", "section title", "short Korean paragraph"} {
		if !strings.Contains(systemPrompt, marker) {
			t.Fatalf("chat_summary.system = %q, want fixed summary body marker %q", systemPrompt, marker)
		}
	}
}

func TestLoadBotStoresRejectsStandardTemplatePlaceholderDrift(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)
	cfg := newMemoryHTTPTransportConfig(paths)

	writeTestFile(t, filepath.Join(paths.userTemplatesDir, "standard.tmpl"), "{examples}\n<task>\n{task}\n</task>\n")

	_, _, _, err := loadBotStores(cfg)
	if err == nil {
		t.Fatal("loadBotStores() error = nil, want template drift error")
	}

	if !strings.Contains(err.Error(), `validate standard user template`) {
		t.Fatalf("loadBotStores() error = %v, want standard template validation error", err)
	}
}

func TestLoadBotStoresRequiresStructuredPromptKeysWhenStructuredOutputsEnabled(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	messagesPath := filepath.Join(dir, "messages.yml")
	promptsPath := filepath.Join(dir, "prompts.yml")

	writeTestFile(t, messagesPath, testMessagesYAML)
	writeTestFile(t, promptsPath, `
chat_summary:
  system: "chat summary system"
  user: "chat summary user {roomId} {threadId} {messageCount} {messages}"
bot:
  system: "system"
  user:
    context: "user context"
    constraints: "user constraints"
    desired_output: "user desired output"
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
    user: "sim state update user"
memory:
  extract:
    system: "extract system"
    user: "roomId: {roomId}"
`)

	cfg := newMemoryHTTPTransportConfig(repoFilePaths{messagesPath: messagesPath, promptsPath: promptsPath})

	cfg.PromptsStructuredOutputs = true

	_, _, _, err := loadBotStores(cfg)
	if err == nil {
		t.Fatal("loadBotStores() error = nil, want missing structured prompt key error")
	}

	if !strings.Contains(err.Error(), "bot.structured.system") {
		t.Fatalf("loadBotStores() error = %v, want bot.structured.system", err)
	}
}

func TestLoadBotStoresRejectsUnexpectedStandardUserTemplateVariable(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)
	writeTestFile(t, filepath.Join(paths.userTemplatesDir, "standard.tmpl"), "{examples}\n<task>\n{task}\n</task>\n\n<context>\n{context}\n</context>\n\n<constraints>\n{constraints}\n</constraints>\n\n<desired_output>\n{desired_output}\n</desired_output>\n")

	cfg := newMemoryHTTPTransportConfig(paths)

	_, _, _, err := loadBotStores(cfg)
	if err == nil {
		t.Fatal("loadBotStores() error = nil, want unexpected template variable error")
	}

	if !strings.Contains(err.Error(), `validate standard user template`) || !strings.Contains(err.Error(), "examples") {
		t.Fatalf("loadBotStores() error = %v, want standard template validation error mentioning examples", err)
	}
}

func TestBuildStructuredOutputRuntimeDisabledReturnsNil(t *testing.T) {
	t.Parallel()

	runtime, err := buildStructuredOutputRuntime(&config.Config{})
	if err != nil {
		t.Fatalf("buildStructuredOutputRuntime() error = %v", err)
	}

	if len(runtime.botSchema) != 0 || len(runtime.lawSchema) != 0 || len(runtime.simSchema) != 0 || runtime.renderer != nil {
		t.Fatalf("buildStructuredOutputRuntime() = %#v, want empty runtime", runtime)
	}
}

func TestBuildStructuredOutputRuntimeEnabledLoadsBotAssets(t *testing.T) {
	t.Parallel()

	runtime, err := buildStructuredOutputRuntime(&config.Config{
		PromptsStructuredOutputs: true,
		ResponseSchemaDir:        filepath.Join("..", "..", "configs", "schemas"),
		UILabelsPath:             filepath.Join("..", "..", "configs", "ui_labels.yml"),
		ResponseRendererPath:     filepath.Join("..", "..", "configs", "response_renderer.yml"),
	})
	if err != nil {
		t.Fatalf("buildStructuredOutputRuntime() error = %v", err)
	}

	if got := runtime.botSchema["type"]; got != "object" {
		t.Fatalf("botSchema[type] = %#v, want %#v", got, "object")
	}

	if got := runtime.lawSchema["type"]; got != "object" {
		t.Fatalf("lawSchema[type] = %#v, want %#v", got, "object")
	}

	if got := runtime.simSchema["type"]; got != "object" {
		t.Fatalf("simSchema[type] = %#v, want %#v", got, "object")
	}

	if runtime.renderer == nil {
		t.Fatal("renderer = nil, want loaded renderer")
	}
}

func TestBuildReplyRuntime_UsesIrisBaseURLWhenConfigured(t *testing.T) {
	t.Parallel()

	var called bool

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		called = true

		if r.URL.Path != iris.PathReply {
			t.Fatalf("path = %q, want %q", r.URL.Path, iris.PathReply)
		}

		w.WriteHeader(http.StatusNoContent)
	}))
	defer server.Close()

	cfg := newMemoryHTTPTransportConfig(repoFilePaths{})

	cfg.IrisBaseURL = server.URL
	cfg.IrisBotToken = "bot-token"
	cfg.IrisWebhookToken = "webhook-token"

	replys, err := buildReplyRuntime(&botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.NewTextHandler(io.Discard, nil)),
	}, iris.NewH2CClient("http://127.0.0.1:1", "stub-token", iris.WithTransport("http1")))
	if err != nil {
		t.Fatalf("buildReplyRuntime() error = %v", err)
	}

	if err := replys.ReplySender.SendReply(t.Context(), bot.ReplyCommand{RoomID: "room-1", Message: "hello"}); err != nil {
		t.Fatalf("SendReply() error = %v", err)
	}

	if !called {
		t.Fatal("reply sender did not use configured IRIS_BASE_URL")
	}
}

func TestBuildImageRuntime_FailsWhenQuotaDBMissingAndNotFailOpen(t *testing.T) {
	t.Parallel()

	cfg := newMemoryHTTPTransportConfig(repoFilePaths{})

	cfg.ImageQuotaDaily = 5
	cfg.ImageQuotaFailOpen = false

	var logs bytes.Buffer

	_, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.NewTextHandler(&logs, nil)),
	}, nil)
	if err == nil {
		t.Fatal("buildImageRuntime() error = nil, want error for missing DB with failOpen=false")
	}

	logOutput := logs.String()

	for _, want := range []string{
		"image_quota_database_missing",
		"image_quota_daily=5",
		"image_quota_fail_open=false",
	} {
		if !strings.Contains(logOutput, want) {
			t.Fatalf("buildImageRuntime() logs = %q, want substring %q", logOutput, want)
		}
	}
}

func TestBuildImageRuntime_UsesUnavailableQuotaEnforcerWhenQuotaDBMissingAndFailOpen(t *testing.T) {
	t.Parallel()

	cfg := newMemoryHTTPTransportConfig(repoFilePaths{})

	cfg.ImageQuotaDaily = 5
	cfg.ImageQuotaFailOpen = true

	var logs bytes.Buffer

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.NewTextHandler(&logs, nil)),
	}, nil)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v, want nil for failOpen=true", err)
	}

	if runtime.QuotaEnforcer == nil {
		t.Fatal("QuotaEnforcer = nil, want unavailable enforcer")
	}

	// failOpen=true이므로 unavailable enforcer가 생성 함수를 통과시킨다.
	result, _, execErr := runtime.QuotaEnforcer.Execute(t.Context(), "user-1", func() (*bot.DrawImageResult, error) {
		return &bot.DrawImageResult{Text: "ok"}, nil
	})
	if execErr != nil {
		t.Fatalf("Execute() error = %v, want nil for failOpen", execErr)
	}

	if result == nil || result.Text != "ok" {
		t.Fatalf("Execute() result = %v, want text=ok", result)
	}
}

func TestBuildImageRuntime_UsesCLIProxyImageCreator(t *testing.T) {
	t.Parallel()

	server := newCLIProxyImageTestServer(t)
	defer server.Close()

	cfg, client := newCLIProxyImageRuntimeTestSetup(server.URL)

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:         cfg,
		Logger:      slog.New(slog.NewTextHandler(io.Discard, nil)),
		PromptStore: newImagePromptStoreForTest(t),
	}, client)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	if runtime.ImageCreator == nil {
		t.Fatal("ImageCreator = nil, want CLIProxy-backed creator")
	}

	result, err := runtime.ImageCreator.GenerateImage(t.Context(), "blue cube", "draw safely")
	if err != nil {
		t.Fatalf("ImageCreator.GenerateImage() error = %v", err)
	}

	if result == nil {
		t.Fatal("ImageCreator.GenerateImage() result = nil")
	}

	if result.MIMEType != appTestPNGMediaType {
		t.Fatalf("ImageCreator.GenerateImage().MIMEType = %q, want %q", result.MIMEType, appTestPNGMediaType)
	}

	if string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("ImageCreator.GenerateImage().ImageData = %q, want %q", string(result.ImageData), appTestCLIProxyImageData)
	}
}

func TestBuildImageRuntime_UsesIMA2AheadOfCLIProxyWithoutPromptPreparation(t *testing.T) {
	t.Parallel()

	promptServer := newUnexpectedImagePromptPreparationServer(t)
	defer promptServer.Close()

	ima2Server := newIMA2ImageServerForAppTest(t, "blue cube", false)
	defer ima2Server.Close()

	cfg, client := newCLIProxyImageRuntimeTestSetup(promptServer.URL)

	cfg.ImageBackends = []string{config.ImageBackendIMA2, config.ImageBackendCLIProxy}
	cfg.IMA2ServerURL = ima2Server.URL

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:         cfg,
		Logger:      slog.New(slog.NewTextHandler(io.Discard, nil)),
		PromptStore: newImagePromptStoreForTest(t),
	}, client)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	if runtime.ImageCreator == nil {
		t.Fatal("ImageCreator = nil, want ima2-backed creator")
	}

	result, err := runtime.ImageCreator.GenerateImage(t.Context(), "blue cube", "draw safely")
	if err != nil {
		t.Fatalf("ImageCreator.GenerateImage() error = %v", err)
	}

	if result == nil {
		t.Fatal("ImageCreator.GenerateImage() result = nil")
	}

	if result.MIMEType != appTestPNGMediaType {
		t.Fatalf("ImageCreator.GenerateImage().MIMEType = %q, want %q", result.MIMEType, appTestPNGMediaType)
	}

	if string(result.ImageData) == appTestCLIProxyImageData {
		t.Fatalf("ImageCreator.GenerateImage().ImageData = %q, want non-CLIProxy image bytes", string(result.ImageData))
	}
}

func TestBuildImageRuntime_PassesConfiguredIMA2ImageSize(t *testing.T) {
	t.Parallel()

	promptServer := newUnexpectedImagePromptPreparationServer(t)
	defer promptServer.Close()

	ima2Server := newIMA2ImageServerWithRequestCheck(t, func(t *testing.T, body map[string]any) {
		t.Helper()

		if got := body["size"]; got != "1024x1536" {
			t.Fatalf("size = %#v, want 1024x1536", got)
		}
	}, false)
	defer ima2Server.Close()

	cfg, client := newCLIProxyImageRuntimeTestSetup(promptServer.URL)

	cfg.ImageBackends = []string{config.ImageBackendIMA2, config.ImageBackendCLIProxy}
	cfg.IMA2ServerURL = ima2Server.URL
	cfg.IMA2ImageSize = "1024x1536"

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:         cfg,
		Logger:      slog.New(slog.NewTextHandler(io.Discard, nil)),
		PromptStore: newImagePromptStoreForTest(t),
	}, client)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	result, err := runtime.ImageCreator.GenerateImage(t.Context(), "dense korean letter", "draw safely")
	if err != nil {
		t.Fatalf("ImageCreator.GenerateImage() error = %v", err)
	}

	if result == nil {
		t.Fatal("ImageCreator.GenerateImage() result = nil")
	}
}

func TestIMA2ImageCreatorAdapterSendsUserPromptWithVisibleTextContract(t *testing.T) {
	t.Parallel()

	ima2Server := newIMA2ImageServerForAppTest(t, "손오공 캐릭터 전신 일러스트", false)
	defer ima2Server.Close()

	adapter := &ima2ImageCreatorAdapter{client: ima2.NewClient(ima2.Config{ServerURL: ima2Server.URL})}

	result, err := adapter.GenerateImage(t.Context(), "손오공 캐릭터 전신 일러스트", "draw safely")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if result == nil || result.MIMEType != appTestPNGMediaType {
		t.Fatalf("GenerateImage() result = %#v, want png image", result)
	}
}

func TestIMA2ImageCreatorAdapterAddsVisibleTextContract(t *testing.T) {
	t.Parallel()

	server := newIMA2ImageServerWithPromptCheck(t, func(t *testing.T, promptText string) {
		t.Helper()

		assertAppPromptContainsAll(t, "ima2 prompt", promptText, []string{
			`스티커에 "카푸봇 최고"라고 적어줘`,
			"Visible text contract",
			"Allowed visible text: only exact visible text explicitly requested by the user in the prompt above",
			"protected literal",
			"Do not translate, paraphrase, correct, romanize, abbreviate, summarize, or replace",
			"Do not add any other visible text",
			"pseudo-text",
			"fake writing",
		})
		assertAppPromptContainsNone(t, "ima2 prompt", promptText, []string{
			"large enough to read",
			"high contrast",
			"front-facing",
			"simple clean typography",
		})
	}, false)
	defer server.Close()

	adapter := &ima2ImageCreatorAdapter{client: ima2.NewClient(ima2.Config{ServerURL: server.URL})}

	result, err := adapter.GenerateImage(t.Context(), `스티커에 "카푸봇 최고"라고 적어줘`, "draw safely")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if result == nil || result.MIMEType != appTestPNGMediaType {
		t.Fatalf("GenerateImage() result = %#v, want png image", result)
	}
}

func TestIMA2ImageCreatorAdapterAddsVisibleTextContractToEdits(t *testing.T) {
	t.Parallel()

	server := newIMA2ImageEditServerWithPromptCheck(t, func(t *testing.T, promptText string) {
		t.Helper()

		assertAppPromptContainsAll(t, "ima2 edit prompt", promptText, []string{
			`문구를 "다시 시작"으로 바꿔줘`,
			"Visible text contract",
			"Allowed visible text: only exact visible text explicitly requested by the user in the prompt above",
			"protected literal",
			"Do not translate, paraphrase, correct, romanize, abbreviate, summarize, or replace",
			"Do not add any other visible text",
			"pseudo-text",
			"fake writing",
		})
	}, []byte("previous-image"), appTestPNGMediaType, false)
	defer server.Close()

	adapter := &ima2ImageCreatorAdapter{client: ima2.NewClient(ima2.Config{ServerURL: server.URL})}

	result, err := adapter.GenerateImageEdit(t.Context(), &bot.DrawImageEditRequest{
		Prompt:    `문구를 "다시 시작"으로 바꿔줘`,
		BaseImage: bot.DrawImageBlob{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
	})
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if result == nil || result.MIMEType != appTestPNGMediaType {
		t.Fatalf("GenerateImageEdit() result = %#v, want png image", result)
	}
}

func TestIMA2ImageCreatorAdapterDoesNotTreatStyleQuotesAsVisibleText(t *testing.T) {
	t.Parallel()

	server := newIMA2ImageServerWithPromptCheck(t, func(t *testing.T, promptText string) {
		t.Helper()

		assertAppPromptContainsAll(t, "ima2 prompt", promptText, []string{
			`"cyberpunk" 스타일의 고양이`,
			"Visible text contract",
			"only exact visible text explicitly requested by the user in the prompt above",
		})
		assertAppPromptContainsNone(t, "ima2 prompt", promptText, []string{
			`Allowed visible text: ["cyberpunk"]`,
		})
	}, false)
	defer server.Close()

	adapter := &ima2ImageCreatorAdapter{client: ima2.NewClient(ima2.Config{ServerURL: server.URL})}

	result, err := adapter.GenerateImage(t.Context(), `"cyberpunk" 스타일의 고양이`, "draw safely")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if result == nil || result.MIMEType != appTestPNGMediaType {
		t.Fatalf("GenerateImage() result = %#v, want png image", result)
	}
}

func TestIMA2ImageCreatorAdapterDoesNotSkipContractWhenPromptMentionsContractPhrase(t *testing.T) {
	t.Parallel()

	server := newIMA2ImageServerWithPromptCheck(t, func(t *testing.T, promptText string) {
		t.Helper()

		assertAppPromptContainsAll(t, "ima2 prompt", promptText, []string{
			`간판에 "Visible text contract:"라고 적어줘`,
			"Visible text contract:",
			"Allowed visible text: only exact visible text explicitly requested by the user in the prompt above",
			"protected literal",
		})
	}, false)
	defer server.Close()

	adapter := &ima2ImageCreatorAdapter{client: ima2.NewClient(ima2.Config{ServerURL: server.URL})}

	result, err := adapter.GenerateImage(t.Context(), `간판에 "Visible text contract:"라고 적어줘`, "draw safely")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if result == nil || result.MIMEType != appTestPNGMediaType {
		t.Fatalf("GenerateImage() result = %#v, want png image", result)
	}
}

func TestIMA2ImageCreatorAdapterUsesGenericContractWithoutPromptParsing(t *testing.T) {
	t.Parallel()

	server := newIMA2ImageServerWithPromptCheck(t, func(t *testing.T, promptText string) {
		t.Helper()

		assertAppPromptContainsAll(t, "ima2 prompt", promptText, []string{
			`텍스트 "카푸봇" 풍선에 넣어줘`,
			"Visible text contract",
			"Allowed visible text: only exact visible text explicitly requested by the user in the prompt above",
		})
	}, false)
	defer server.Close()

	adapter := &ima2ImageCreatorAdapter{client: ima2.NewClient(ima2.Config{ServerURL: server.URL})}

	result, err := adapter.GenerateImage(t.Context(), `텍스트 "카푸봇" 풍선에 넣어줘`, "draw safely")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if result == nil || result.MIMEType != appTestPNGMediaType {
		t.Fatalf("GenerateImage() result = %#v, want png image", result)
	}
}

func TestIMA2ImageCreatorAdapterGenerateImageEdit(t *testing.T) {
	t.Parallel()

	server := newIMA2ImageEditServerForAppTest(t, "인형을 더 많이 추가해줘", []byte("previous-image"), appTestPNGMediaType, false)
	defer server.Close()

	adapter := &ima2ImageCreatorAdapter{client: ima2.NewClient(ima2.Config{ServerURL: server.URL})}

	result, err := adapter.GenerateImageEdit(t.Context(), &bot.DrawImageEditRequest{
		Prompt:    "인형을 더 많이 추가해줘",
		BaseImage: bot.DrawImageBlob{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
	})
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if result == nil || result.MIMEType != appTestPNGMediaType {
		t.Fatalf("GenerateImageEdit() result = %#v, want png image", result)
	}
}

func TestIMA2ImageCreatorAdapterGenerateImageEditMapsSafetyRefusal(t *testing.T) {
	t.Parallel()

	server := newIMA2ImageEditServerForAppTest(t, "인형을 더 많이 추가해줘", []byte("previous-image"), appTestPNGMediaType, true)
	defer server.Close()

	adapter := &ima2ImageCreatorAdapter{client: ima2.NewClient(ima2.Config{ServerURL: server.URL})}

	result, err := adapter.GenerateImageEdit(t.Context(), &bot.DrawImageEditRequest{
		Prompt:    "인형을 더 많이 추가해줘",
		BaseImage: bot.DrawImageBlob{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
	})
	if result != nil {
		t.Fatalf("GenerateImageEdit() result = %#v, want nil", result)
	}

	if !errors.Is(err, bot.ErrImageGenerationRefused) {
		t.Fatalf("GenerateImageEdit() error = %v, want ErrImageGenerationRefused", err)
	}
}

func TestCLIProxyImageCreatorEditOmitsInputFidelity(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != "/v1/responses" {
			t.Fatalf("path = %q, want /v1/responses", r.URL.Path)
		}

		var body map[string]any
		if err := jsonx.NewDecoder(r.Body).Decode(&body); err != nil {
			t.Fatalf("Decode(request body) error = %v", err)
		}

		assertCLIProxyImageEditPayloadOmitsInputFidelity(t, body)
		writeCLIProxyImageSSE(t, w, "gpt-test", "aGVsbG8=")
	}))
	defer server.Close()

	client := cliproxy.NewClient(server.URL, "proxy-key", "gpt-test", "low", 0.4, &cliproxy.ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})
	adapter := &cliproxyImageCreatorAdapter{client: client}

	result, err := adapter.GenerateImageEdit(t.Context(), &bot.DrawImageEditRequest{
		Prompt:            "인형을 더 많이 추가해줘",
		SystemInstruction: "draw safely",
		BaseImage:         bot.DrawImageBlob{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
	})
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if result == nil || string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("GenerateImageEdit() result = %#v, want edited image data", result)
	}
}

func TestBuildImageRuntime_UsesPreparedCLIProxyFallbackAfterIMA2Failure(t *testing.T) {
	t.Parallel()

	promptServer := newCLIProxyImageTestServer(t)
	defer promptServer.Close()

	ima2Server := newIMA2ImageServerForAppTest(t, "blue cube", true)
	defer ima2Server.Close()

	cfg, client := newCLIProxyImageRuntimeTestSetup(promptServer.URL)

	cfg.ImageBackends = []string{config.ImageBackendIMA2, config.ImageBackendCLIProxy}
	cfg.IMA2ServerURL = ima2Server.URL

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:         cfg,
		Logger:      slog.New(slog.NewTextHandler(io.Discard, nil)),
		PromptStore: newImagePromptStoreForTest(t),
	}, client)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	if runtime.ImageCreator == nil {
		t.Fatal("ImageCreator = nil, want chained image creator")
	}

	result, err := runtime.ImageCreator.GenerateImage(t.Context(), "blue cube", "draw safely")
	if err != nil {
		t.Fatalf("ImageCreator.GenerateImage() error = %v", err)
	}

	if result == nil {
		t.Fatal("ImageCreator.GenerateImage() result = nil")
	}

	if result.MIMEType != appTestPNGMediaType {
		t.Fatalf("ImageCreator.GenerateImage().MIMEType = %q, want %q", result.MIMEType, appTestPNGMediaType)
	}

	if string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("ImageCreator.GenerateImage().ImageData = %q, want %q", string(result.ImageData), appTestCLIProxyImageData)
	}
}

func TestBuildImageRuntime_PromptPreparationUsesDrawContextBeyondCLIProxyTimeout(t *testing.T) {
	t.Parallel()

	server := newSlowGroundingImageServer(t, 80*time.Millisecond)
	defer server.Close()

	cfg, _ := newCLIProxyImageRuntimeTestSetup(server.URL)

	cfg.CLIProxyTimeout = 10 * time.Millisecond

	client := newCLIProxyImageRuntimeTestClient(cfg)

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:         cfg,
		Logger:      slog.New(slog.NewTextHandler(io.Discard, nil)),
		PromptStore: newImagePromptStoreForTest(t),
	}, client)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	if runtime.ImageCreator == nil {
		t.Fatal("ImageCreator = nil, want prepared creator")
	}

	ctx, cancel := context.WithTimeout(t.Context(), time.Second)
	defer cancel()

	result, err := runtime.ImageCreator.GenerateImage(ctx, "손오공 캐릭터 전신 일러스트", "draw safely")
	if err != nil {
		t.Fatalf("ImageCreator.GenerateImage() error = %v", err)
	}

	if result == nil || string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("ImageCreator.GenerateImage() result = %#v, want image data", result)
	}
}

func TestBuildImageRuntime_UsesPreparedCLIProxyFallbackAfterIMA2SafetyRefusal(t *testing.T) {
	t.Parallel()

	promptServer := newCLIProxyImageTestServer(t)
	defer promptServer.Close()

	ima2Server := newIMA2SafetyRefusalServerForAppTest(t, "blue cube")
	defer ima2Server.Close()

	cfg, client := newCLIProxyImageRuntimeTestSetup(promptServer.URL)

	cfg.ImageBackends = []string{config.ImageBackendIMA2, config.ImageBackendCLIProxy}
	cfg.IMA2ServerURL = ima2Server.URL

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:         cfg,
		Logger:      slog.New(slog.NewTextHandler(io.Discard, nil)),
		PromptStore: newImagePromptStoreForTest(t),
	}, client)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	if runtime.ImageCreator == nil {
		t.Fatal("ImageCreator = nil, want chained image creator")
	}

	result, err := runtime.ImageCreator.GenerateImage(t.Context(), "blue cube", "draw safely")
	if err != nil {
		t.Fatalf("ImageCreator.GenerateImage() error = %v", err)
	}

	if result == nil {
		t.Fatal("ImageCreator.GenerateImage() result = nil")
	}

	if result.MIMEType != appTestPNGMediaType {
		t.Fatalf("ImageCreator.GenerateImage().MIMEType = %q, want %q", result.MIMEType, appTestPNGMediaType)
	}

	if string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("ImageCreator.GenerateImage().ImageData = %q, want %q", string(result.ImageData), appTestCLIProxyImageData)
	}
}

func TestWrapPreparedImageCreators_PreparesNonIMA2FallbackSegmentOnce(t *testing.T) {
	t.Parallel()

	promptServer := newCLIProxyImagePromptOnlyServer(t)
	defer promptServer.Close()

	_, client := newCLIProxyImageRuntimeTestSetup(promptServer.URL)

	primary := &capturingImageCreator{err: errors.New("primary failed")}
	fallback := &capturingImageCreator{}

	creators := wrapPreparedImageCreators(
		[]imageCreatorIface{primary, fallback},
		client,
		newImagePromptStoreForTest(t),
		slog.New(slog.NewTextHandler(io.Discard, nil)),
	)
	chained := chainImageCreators(creators, 0, 0, slog.New(slog.NewTextHandler(io.Discard, nil)))

	result, err := chained.GenerateImage(t.Context(), "blue cube", "draw safely")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if result == nil || string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("GenerateImage() result = %#v, want fallback image data", result)
	}

	if primary.calls != 1 {
		t.Fatalf("primary calls = %d, want 1", primary.calls)
	}

	if primary.prompt != "minimal blue cube product render" {
		t.Fatalf("primary prompt = %q, want prepared prompt", primary.prompt)
	}

	if fallback.calls != 1 {
		t.Fatalf("fallback calls = %d, want 1", fallback.calls)
	}

	if fallback.prompt != "minimal blue cube product render" {
		t.Fatalf("fallback prompt = %q, want prepared prompt shared by segment", fallback.prompt)
	}
}

func TestImageCreatorTimeouts_IMA2PrimaryUsesParentBudget(t *testing.T) {
	t.Parallel()

	primaryTimeout, minFallback := imageCreatorTimeouts([]imageCreatorIface{
		&ima2ImageCreatorAdapter{},
		&cliproxyImageCreatorAdapter{},
	})

	if primaryTimeout != 0 {
		t.Fatalf("primaryTimeout = %v, want 0 for ima2 primary", primaryTimeout)
	}

	if minFallback != cliproxyImageFallbackBudget {
		t.Fatalf("minFallback = %v, want %v", minFallback, cliproxyImageFallbackBudget)
	}
}

type capturingImageCreator struct {
	prompt            string
	systemInstruction string
	calls             int
	result            *bot.DrawImageResult
	err               error
}

func (c *capturingImageCreator) GenerateImage(_ context.Context, promptText, systemInstruction string) (*bot.DrawImageResult, error) {
	c.calls++

	c.prompt = promptText
	c.systemInstruction = systemInstruction

	if c.err != nil {
		return nil, c.err
	}

	if c.result != nil {
		return c.result, nil
	}

	return &bot.DrawImageResult{ImageData: []byte(appTestCLIProxyImageData), MIMEType: appTestPNGMediaType}, nil
}

type capturingImageEditor struct {
	capturingImageCreator

	editCalls   int
	editRequest *bot.DrawImageEditRequest
}

func (c *capturingImageEditor) GenerateImageEdit(_ context.Context, req *bot.DrawImageEditRequest) (*bot.DrawImageResult, error) {
	c.editCalls++

	if req != nil {
		copied := *req

		copied.BaseImage.Data = append([]byte(nil), req.BaseImage.Data...)
		c.editRequest = &copied
	}

	if c.err != nil {
		return nil, c.err
	}

	if c.result != nil {
		return c.result, nil
	}

	return &bot.DrawImageResult{ImageData: []byte(appTestCLIProxyImageData), MIMEType: appTestPNGMediaType}, nil
}

func TestImagePromptPreparingCreator_GroundsCharacterPromptBeforeImageGeneration(t *testing.T) {
	t.Parallel()

	buf, inner := runPromptPreparingCreatorAndCaptureLogs(t, newGroundedCharacterImageServer(t), "손오공 캐릭터 전신 일러스트")
	if inner.prompt != "grounded prompt" {
		t.Fatalf("inner prompt = %q, want grounded prompt", inner.prompt)
	}

	assertPromptPreparationResultLog(t, &buf, true, true, false, "grounded_prompt_generated")
}

func TestImagePromptPreparingCreator_RewritesGenericPromptBeforeImageGeneration(t *testing.T) {
	t.Parallel()

	buf, inner := runPromptPreparingCreatorAndCaptureLogs(t, newUngroundedImageServer(t), "푸른 유리 큐브")
	if inner.prompt != "translucent blue glass cube" {
		t.Fatalf("inner prompt = %q, want rewritten prompt", inner.prompt)
	}

	assertPromptPreparationResultLog(t, &buf, false, false, true, "rewritten_prompt_generated")
}

func TestImagePromptPreparingCreator_GenerateImageEditDoesNotMutateRequest(t *testing.T) {
	t.Parallel()

	server := newUngroundedImageServer(t)
	defer server.Close()

	inner := &capturingImageEditor{}
	creator := newImagePromptPreparingCreatorForTest(t, server.URL, inner)
	req := &bot.DrawImageEditRequest{
		Prompt:            "푸른 유리 큐브",
		SystemInstruction: "draw safely",
		BaseImage:         bot.DrawImageBlob{Data: []byte("base-image"), MIMEType: appTestPNGMediaType},
		PreviousPrompt:    "original user prompt",
	}

	result, err := creator.GenerateImageEdit(t.Context(), req)
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if result == nil || string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("GenerateImageEdit() result = %#v, want image data", result)
	}

	if req.Prompt != "푸른 유리 큐브" {
		t.Fatalf("request prompt = %q, want original user prompt unchanged", req.Prompt)
	}

	if inner.editCalls != 1 {
		t.Fatalf("editCalls = %d, want 1", inner.editCalls)
	}

	if inner.editRequest == nil || inner.editRequest.Prompt != "translucent blue glass cube" {
		t.Fatalf("inner edit request = %#v, want prepared prompt", inner.editRequest)
	}
}

func TestImagePromptPreparingCreator_GenerateImageEditUpdatesFallbackPromptAfterPreparation(t *testing.T) {
	t.Parallel()

	server := newUngroundedImageServer(t)
	defer server.Close()

	inner := &capturingImageEditor{}
	creator := newImagePromptPreparingCreatorForTest(t, server.URL, inner)
	req := &bot.DrawImageEditRequest{
		Prompt:            "푸른 유리 큐브",
		SystemInstruction: "draw safely",
		BaseImage:         bot.DrawImageBlob{Data: []byte("base-image"), MIMEType: appTestPNGMediaType},
		PreviousPrompt:    "original user prompt",
		FallbackPrompt:    "Previous image prompt:\noriginal user prompt\n\nApply this edit in the next image:\n푸른 유리 큐브",
	}

	if _, err := creator.GenerateImageEdit(t.Context(), req); err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if inner.editRequest == nil {
		t.Fatal("inner edit request = nil, want prepared request")
	}

	if strings.Contains(inner.editRequest.FallbackPrompt, "푸른 유리 큐브") {
		t.Fatalf("inner fallback prompt = %q, want stale raw prompt removed", inner.editRequest.FallbackPrompt)
	}

	if !strings.Contains(inner.editRequest.FallbackPrompt, "translucent blue glass cube") {
		t.Fatalf("inner fallback prompt = %q, want prepared prompt", inner.editRequest.FallbackPrompt)
	}
}

func TestImagePromptPreparingCreator_GenerateImageEditFallbackUsesPreparedFallbackPrompt(t *testing.T) {
	t.Parallel()

	server := newUngroundedImageServer(t)
	defer server.Close()

	inner := &capturingImageCreator{}
	creator := newImagePromptPreparingCreatorForTest(t, server.URL, inner)
	req := &bot.DrawImageEditRequest{
		Prompt:            "푸른 유리 큐브",
		SystemInstruction: "draw safely",
		BaseImage:         bot.DrawImageBlob{Data: []byte("base-image"), MIMEType: appTestPNGMediaType},
		PreviousPrompt:    "original user prompt",
		FallbackPrompt:    "stale raw fallback 푸른 유리 큐브",
	}

	if _, err := creator.GenerateImageEdit(t.Context(), req); err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if inner.calls != 1 {
		t.Fatalf("fallback calls = %d, want 1", inner.calls)
	}

	if strings.Contains(inner.prompt, "푸른 유리 큐브") {
		t.Fatalf("fallback prompt = %q, want stale raw prompt removed", inner.prompt)
	}

	if !strings.Contains(inner.prompt, "translucent blue glass cube") {
		t.Fatalf("fallback prompt = %q, want prepared prompt", inner.prompt)
	}
}

func TestBotDrawEditFallbackPromptPrefersRenderedFallbackPrompt(t *testing.T) {
	t.Parallel()

	got := botDrawEditFallbackPrompt(&bot.DrawImageEditRequest{
		Prompt:         "latest",
		PreviousPrompt: "previous",
		FallbackPrompt: "rendered fallback",
	})

	if got != "rendered fallback" {
		t.Fatalf("botDrawEditFallbackPrompt() = %q, want rendered fallback", got)
	}
}

func runPromptPreparingCreatorAndCaptureLogs(t *testing.T, server *httptest.Server, promptText string) (bytes.Buffer, *capturingImageCreator) {
	t.Helper()

	var buf bytes.Buffer

	defer server.Close()

	inner := &capturingImageCreator{}
	creator := newImagePromptPreparingCreatorForTest(t, server.URL, inner)

	creator.logger = slog.New(slog.NewJSONHandler(&buf, nil))

	result, err := creator.GenerateImage(t.Context(), promptText, "draw safely")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if result == nil || string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("GenerateImage() result = %#v, want image data", result)
	}

	return buf, inner
}

func newGroundedCharacterImageServer(t *testing.T) *httptest.Server {
	t.Helper()

	return newSequentialImageServer(t, preparedImageServerSteps(
		"손오공 캐릭터 전신 일러스트",
		"grounded prompt",
		true,
		assertGroundingRequestBody,
	))
}

func newSlowGroundingImageServer(t *testing.T, delay time.Duration) *httptest.Server {
	t.Helper()

	steps := preparedImageServerSteps(
		"손오공 캐릭터 전신 일러스트",
		"grounded prompt",
		true,
		assertGroundingRequestBody,
	)

	steps[1].respond = func(t *testing.T, w http.ResponseWriter) {
		t.Helper()
		w.Header().Set("Content-Type", "application/json")

		if flusher, ok := w.(http.Flusher); ok {
			flusher.Flush()
		}

		time.Sleep(delay)

		writeCLIProxyTextResponse(t, w, "grounded prompt")
	}

	return newSequentialImageServer(t, steps)
}

func newUngroundedImageServer(t *testing.T) *httptest.Server {
	t.Helper()

	return newSequentialImageServer(t, []imageServerStep{
		{
			check: func(t *testing.T, body map[string]any) {
				t.Helper()
				assertGroundingClassifierRequestBody(t, body, "푸른 유리 큐브")
			},
			respond: func(t *testing.T, w http.ResponseWriter) {
				t.Helper()
				writeCLIProxyTextResponse(t, w, `{"should_ground":false}`)
			},
		},
		{
			check: func(t *testing.T, body map[string]any) {
				t.Helper()
				assertRewriteRequestBody(t, body, "푸른 유리 큐브")
			},
			respond: func(t *testing.T, w http.ResponseWriter) {
				t.Helper()
				writeCLIProxyTextResponse(t, w, "translucent blue glass cube")
			},
		},
	})
}

func newCLIProxyImageTestServer(t *testing.T) *httptest.Server {
	t.Helper()

	return newSequentialImageServer(t, preparedImageServerSteps(
		"blue cube",
		"minimal blue cube product render",
		false,
		assertRewriteRequestBody,
	))
}

func newCLIProxyImagePromptOnlyServer(t *testing.T) *httptest.Server {
	t.Helper()

	steps := preparedImageServerSteps(
		"blue cube",
		"minimal blue cube product render",
		false,
		assertRewriteRequestBody,
	)

	return newSequentialImageServer(t, steps[:2])
}

func newUnexpectedImagePromptPreparationServer(t *testing.T) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(_ http.ResponseWriter, _ *http.Request) {
		t.Fatal("CLIProxy prompt preparation server was called, want no call for ima2 primary")
	}))
}

func newIMA2ImageServerForAppTest(t *testing.T, wantPrompt string, fail bool) *httptest.Server {
	t.Helper()

	return newIMA2ImageServerWithPromptCheck(t, func(t *testing.T, promptText string) {
		t.Helper()

		wantPrompt = withVisibleTextContract(wantPrompt)
		if promptText != wantPrompt {
			t.Fatalf("prompt = %#v, want %q", promptText, wantPrompt)
		}
	}, fail)
}

func newIMA2ImageServerWithPromptCheck(t *testing.T, checkPrompt func(*testing.T, string), fail bool) *httptest.Server {
	t.Helper()

	return newIMA2ImageServerWithRequestCheck(t, func(t *testing.T, body map[string]any) {
		t.Helper()

		promptText, ok := body["prompt"].(string)
		if !ok {
			t.Fatalf("prompt = %#v, want string", body["prompt"])
		}

		if checkPrompt != nil {
			checkPrompt(t, promptText)
		}
	}, fail)
}

func newIMA2ImageServerWithRequestCheck(t *testing.T, checkBody func(*testing.T, map[string]any), fail bool) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeJSONRequestBody(t, r)
		if r.URL.Path != "/api/generate" {
			t.Fatalf("path = %q, want /api/generate", r.URL.Path)
		}

		if checkBody != nil {
			checkBody(t, body)
		}

		if got := body["provider"]; got != "oauth" {
			t.Fatalf("provider = %#v, want oauth", got)
		}

		w.Header().Set("Content-Type", "application/json")

		if fail {
			http.Error(w, "ima2 failed", http.StatusInternalServerError)

			return
		}

		if _, err := w.Write([]byte(`{"image":"data:image/png;base64,` + appTestTinyPNGBase64 + `"}`)); err != nil {
			t.Fatalf("Write(response body) error = %v", err)
		}
	}))
}

func newIMA2SafetyRefusalServerForAppTest(t *testing.T, wantPrompt string) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeJSONRequestBody(t, r)
		if r.URL.Path != "/api/generate" {
			t.Fatalf("path = %q, want /api/generate", r.URL.Path)
		}

		wantPrompt = withVisibleTextContract(wantPrompt)
		if got := body["prompt"]; got != wantPrompt {
			t.Fatalf("prompt = %#v, want %q", got, wantPrompt)
		}

		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusUnprocessableEntity)

		if _, err := w.Write([]byte(`{"error":"Content generation refused after retries","code":"SAFETY_REFUSAL","status":422}`)); err != nil {
			t.Fatalf("Write(response body) error = %v", err)
		}
	}))
}

func newIMA2ImageEditServerForAppTest(t *testing.T, wantPrompt string, wantImage []byte, wantMIMEType string, fail bool) *httptest.Server {
	t.Helper()

	return newIMA2ImageEditServerWithPromptCheck(t, func(t *testing.T, promptText string) {
		t.Helper()

		wantPrompt = withVisibleTextContract(wantPrompt)
		if promptText != wantPrompt {
			t.Fatalf("prompt = %#v, want %q", promptText, wantPrompt)
		}
	}, wantImage, wantMIMEType, fail)
}

func newIMA2ImageEditServerWithPromptCheck(t *testing.T, checkPrompt func(*testing.T, string), wantImage []byte, wantMIMEType string, fail bool) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeJSONRequestBody(t, r)

		assertIMA2EditRequestBody(t, r, body, checkPrompt, wantImage, wantMIMEType)
		writeIMA2EditResponse(t, w, fail)
	}))
}

func assertIMA2EditRequestBody(t *testing.T, r *http.Request, body map[string]any, checkPrompt func(*testing.T, string), wantImage []byte, wantMIMEType string) {
	t.Helper()

	if r.URL.Path != "/api/edit" {
		t.Fatalf("path = %q, want /api/edit", r.URL.Path)
	}

	promptText, ok := body["prompt"].(string)
	if !ok {
		t.Fatalf("prompt = %#v, want string", body["prompt"])
	}

	if checkPrompt != nil {
		checkPrompt(t, promptText)
	}

	if _, exists := body["input_fidelity"]; exists {
		t.Fatalf("input_fidelity = %#v, want omitted for ima2 edit", body["input_fidelity"])
	}

	wantImageURL := "data:" + wantMIMEType + ";base64," + base64.StdEncoding.EncodeToString(wantImage)
	if got := body["image"]; got != wantImageURL {
		t.Fatalf("image = %#v, want %q", got, wantImageURL)
	}
}

func writeIMA2EditResponse(t *testing.T, w http.ResponseWriter, fail bool) {
	t.Helper()

	w.Header().Set("Content-Type", "application/json")

	if fail {
		w.WriteHeader(http.StatusUnprocessableEntity)

		if _, err := w.Write([]byte(`{"error":"Content generation refused after retries","code":"SAFETY_REFUSAL","status":422}`)); err != nil {
			t.Fatalf("Write(response body) error = %v", err)
		}

		return
	}

	if _, err := w.Write([]byte(`{"image":"data:image/png;base64,` + appTestTinyPNGBase64 + `"}`)); err != nil {
		t.Fatalf("Write(response body) error = %v", err)
	}
}

type imageServerStep struct {
	check   func(t *testing.T, body map[string]any)
	respond func(t *testing.T, w http.ResponseWriter)
}

func newSequentialImageServer(t *testing.T, steps []imageServerStep) *httptest.Server {
	t.Helper()

	var reqCount atomic.Int32

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeJSONRequestBody(t, r)

		index := int(reqCount.Add(1)) - 1
		if index < 0 || index >= len(steps) {
			t.Fatalf("unexpected request count = %d", reqCount.Load())
		}

		step := steps[index]
		step.check(t, body)
		step.respond(t, w)
	}))
}

func preparedImageServerSteps(
	originalPrompt, preparedPrompt string,
	shouldGround bool,
	secondCheck func(t *testing.T, body map[string]any, wantPrompt string),
) []imageServerStep {
	classifierResponse := `{"should_ground":false}`

	if shouldGround {
		classifierResponse = `{"should_ground":true}`
	}

	return []imageServerStep{
		{
			check: func(t *testing.T, body map[string]any) {
				t.Helper()
				assertGroundingClassifierRequestBody(t, body, originalPrompt)
			},
			respond: func(t *testing.T, w http.ResponseWriter) {
				t.Helper()
				writeCLIProxyTextResponse(t, w, classifierResponse)
			},
		},
		{
			check: func(t *testing.T, body map[string]any) {
				t.Helper()
				secondCheck(t, body, originalPrompt)
			},
			respond: func(t *testing.T, w http.ResponseWriter) {
				t.Helper()
				writeCLIProxyTextResponse(t, w, preparedPrompt)
			},
		},
		{
			check: func(t *testing.T, body map[string]any) {
				t.Helper()
				assertGroundedImageRequestBody(t, body, preparedPrompt)
			},
			respond: func(t *testing.T, w http.ResponseWriter) {
				t.Helper()
				writeCLIProxyImageSSE(t, w, "gpt-test", "aGVsbG8=")
			},
		},
	}
}

func newCLIProxyImageRuntimeTestSetup(serverURL string) (*config.Config, *cliproxy.Client) {
	cfg := &config.Config{
		CLIProxyBaseURL:               serverURL,
		CLIProxyAPIKey:                "proxy-key",
		CLIProxyModel:                 "gpt-test",
		CLIProxyTimeout:               time.Second,
		CLIProxyDialTimeout:           time.Second,
		CLIProxyResponseHeaderTimeout: time.Second,
		CLIProxyIdleConnTimeout:       90 * time.Second,
		CLIProxyMaxIdleConns:          10,
		CLIProxyMaxIdleConnsPerHost:   10,
		CLIProxyBreakerEnabled:        false,
	}

	return cfg, newCLIProxyImageRuntimeTestClient(cfg)
}

func newCLIProxyImageRuntimeTestClient(cfg *config.Config) *cliproxy.Client {
	return cliproxy.NewClient(
		cfg.CLIProxyBaseURL,
		cfg.CLIProxyAPIKey,
		cfg.CLIProxyModel,
		cfg.CLIProxyReasoningEffort,
		cfg.CLIProxyTemperature,
		&cliproxy.ClientOptions{
			Timeout:               cfg.CLIProxyTimeout,
			DialTimeout:           cfg.CLIProxyDialTimeout,
			ResponseHeaderTimeout: cfg.CLIProxyResponseHeaderTimeout,
			IdleConnTimeout:       cfg.CLIProxyIdleConnTimeout,
			MaxIdleConns:          cfg.CLIProxyMaxIdleConns,
			MaxIdleConnsPerHost:   cfg.CLIProxyMaxIdleConnsPerHost,
			BreakerEnabled:        cfg.CLIProxyBreakerEnabled,
		},
	)
}

func assertCLIProxyImageEditPayloadOmitsInputFidelity(t *testing.T, body map[string]any) {
	t.Helper()

	tool := singleObjectFromArray(t, body["tools"], "tools", "single image_generation tool")

	if got := tool["action"]; got != "edit" {
		t.Fatalf("tool action = %#v, want edit", got)
	}

	if _, exists := tool["input_fidelity"]; exists {
		t.Fatalf("tool input_fidelity = %#v, want omitted for current image tool model", tool["input_fidelity"])
	}

	message := singleObjectFromArray(t, body["input"], "input", "single user message")

	content, ok := message["content"].([]any)
	if !ok || len(content) != 2 {
		t.Fatalf("content = %#v, want text and input image", message["content"])
	}

	imageItem, ok := content[1].(map[string]any)
	if !ok {
		t.Fatalf("content[1] = %#v, want input image object", content[1])
	}

	if got := imageItem["type"]; got != "input_image" {
		t.Fatalf("input image type = %#v, want input_image", got)
	}

	if got := imageItem["image_url"]; got != "data:image/png;base64,cHJldmlvdXMtaW1hZ2U=" {
		t.Fatalf("input image url = %#v, want previous image data URL", got)
	}
}

func singleObjectFromArray(t *testing.T, raw any, field, want string) map[string]any {
	t.Helper()

	items, ok := raw.([]any)
	if !ok || len(items) != 1 {
		t.Fatalf("%s = %#v, want %s", field, raw, want)
	}

	item, ok := items[0].(map[string]any)
	if !ok {
		t.Fatalf("%s[0] = %#v, want object", field, items[0])
	}

	return item
}

func newImagePromptPreparingCreatorForTest(t *testing.T, serverURL string, inner imageCreatorIface) *imagePromptPreparingCreator {
	t.Helper()

	_, client := newCLIProxyImageRuntimeTestSetup(serverURL)

	return &imagePromptPreparingCreator{
		inner:        inner,
		promptClient: client,
		prompts:      newImagePromptStoreForTest(t),
		logger:       slog.New(slog.NewTextHandler(io.Discard, nil)),
	}
}

func newImagePromptStoreForTest(t *testing.T) *prompt.Store {
	t.Helper()

	prompts, err := prompt.NewStoreFromYAML(`
image_generation:
  grounding_classifier_system: |
    Decide whether the request needs grounding.
  rewrite_system: |
    Rewrite the user's image request into English.
  grounding_system: |
    Build a grounded image prompt.
  edit_refresh_user: |
    Refresh {previous} with {latest}.
  edit_fallback_user: |
    Previous image prompt:
    {previous}

    Apply this edit in the next image:
    {latest}
`)
	if err != nil {
		t.Fatalf("NewStoreFromYAML() error = %v", err)
	}

	return prompts
}

const (
	appTestCLIProxyImageData = "hello"
	appTestPNGMediaType      = "image/png"
	appTestTinyPNGBase64     = "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+a7W0AAAAASUVORK5CYII="
)

func decodeJSONRequestBody(t *testing.T, r *http.Request) map[string]any {
	t.Helper()

	t.Cleanup(func() {
		if err := r.Body.Close(); err != nil {
			t.Fatalf("Close(request body) error = %v", err)
		}
	})

	var body map[string]any
	if err := jsonx.NewDecoder(r.Body).Decode(&body); err != nil {
		t.Fatalf("Decode(request body) error = %v", err)
	}

	return body
}

func logEntriesForAppTest(t *testing.T, buf *bytes.Buffer) []map[string]any {
	t.Helper()

	return testutil.DecodeJSONLogLines(t, buf.String())
}

func assertPromptPreparationResultLog(t *testing.T, buf *bytes.Buffer, wantShouldGround, wantGroundingApplied, wantRewriteApplied bool, wantReason string) {
	t.Helper()

	entries := logEntriesForAppTest(t, buf)
	if len(entries) == 0 {
		t.Fatal("expected log entry")
	}

	entry := entries[len(entries)-1]
	if entry["msg"] != "draw_image_prompt_preparation_result" {
		t.Fatalf("msg = %#v", entry["msg"])
	}

	if entry["should_ground"] != wantShouldGround || entry["grounding_applied"] != wantGroundingApplied || entry["rewrite_applied"] != wantRewriteApplied {
		t.Fatalf("entry = %#v", entry)
	}

	if entry["reason"] != wantReason {
		t.Fatalf("reason = %#v", entry["reason"])
	}
}

func assertAppPromptContainsAll(t *testing.T, label, value string, wants []string) {
	t.Helper()

	for _, want := range wants {
		if !strings.Contains(value, want) {
			t.Fatalf("%s = %q, want substring %q", label, value, want)
		}
	}
}

func assertAppPromptContainsNone(t *testing.T, label, value string, unwanted []string) {
	t.Helper()

	for _, want := range unwanted {
		if strings.Contains(value, want) {
			t.Fatalf("%s = %q, want substring %q omitted", label, value, want)
		}
	}
}

func assertGroundingClassifierRequestBody(t *testing.T, body map[string]any, wantPrompt string) {
	t.Helper()

	if got := body["model"]; got != "gpt-5.4-mini" {
		t.Fatalf("model = %#v, want %#v", got, "gpt-5.4-mini")
	}

	if _, ok := body["tools"]; ok {
		t.Fatalf("tools = %#v, want omitted for classifier", body["tools"])
	}

	if _, ok := body["tool_choice"]; ok {
		t.Fatalf("tool_choice = %#v, want omitted for classifier", body["tool_choice"])
	}

	text, ok := body["text"].(map[string]any)
	if !ok {
		t.Fatalf("text = %#v, want object", body["text"])
	}

	format, ok := text["format"].(map[string]any)
	if !ok || format["type"] != "json_schema" {
		t.Fatalf("text.format = %#v, want json_schema", text["format"])
	}

	input, ok := body["input"].([]any)
	if !ok || len(input) != 2 {
		t.Fatalf("input = %#v, want system + user messages", body["input"])
	}

	userMessage, ok := input[1].(map[string]any)
	if !ok || userMessage["content"] != wantPrompt {
		t.Fatalf("user message = %#v, want prompt %q", input[1], wantPrompt)
	}
}

func assertRewriteRequestBody(t *testing.T, body map[string]any, wantPrompt string) {
	t.Helper()

	if got := body["model"]; got != "gpt-5.4-mini" {
		t.Fatalf("model = %#v, want %#v", got, "gpt-5.4-mini")
	}

	if _, ok := body["tools"]; ok {
		t.Fatalf("tools = %#v, want omitted for rewrite", body["tools"])
	}

	if _, ok := body["tool_choice"]; ok {
		t.Fatalf("tool_choice = %#v, want omitted for rewrite", body["tool_choice"])
	}

	if _, ok := body["text"]; ok {
		t.Fatalf("text = %#v, want omitted for rewrite", body["text"])
	}

	input, ok := body["input"].([]any)
	if !ok || len(input) != 2 {
		t.Fatalf("input = %#v, want system + user messages", body["input"])
	}

	userMessage, ok := input[1].(map[string]any)
	if !ok || userMessage["content"] != wantPrompt {
		t.Fatalf("user message = %#v, want prompt %q", input[1], wantPrompt)
	}
}

func assertGroundingRequestBody(t *testing.T, body map[string]any, wantPrompt string) {
	t.Helper()

	tools, ok := body["tools"].([]any)
	if !ok || len(tools) != 1 {
		t.Fatalf("tools = %#v, want single web_search tool", body["tools"])
	}

	tool, ok := tools[0].(map[string]any)
	if !ok || tool["type"] != "web_search" {
		t.Fatalf("tool = %#v, want web_search", tools[0])
	}

	if got := body["tool_choice"]; got != "auto" {
		t.Fatalf("tool_choice = %#v, want auto", got)
	}

	input, ok := body["input"].([]any)
	if !ok || len(input) != 2 {
		t.Fatalf("input = %#v, want system + user messages", body["input"])
	}

	userMessage, ok := input[1].(map[string]any)
	if !ok || userMessage["content"] != wantPrompt {
		t.Fatalf("user message = %#v, want prompt %q", input[1], wantPrompt)
	}
}

func assertGroundedImageRequestBody(t *testing.T, body map[string]any, wantPrompt string) {
	t.Helper()

	assertGroundedImagePromptInput(t, body, wantPrompt)
	assertGroundedImageGenerationTool(t, body)
	assertGroundedImageVisibleTextInstructions(t, body)
}

func assertGroundedImagePromptInput(t *testing.T, body map[string]any, wantPrompt string) {
	t.Helper()

	input, ok := body["input"].([]any)
	if !ok || len(input) != 1 {
		t.Fatalf("input = %#v, want single user message", body["input"])
	}

	message, ok := input[0].(map[string]any)
	if !ok {
		t.Fatalf("input[0] = %#v, want object", input[0])
	}

	content, ok := message["content"].([]any)
	if !ok || len(content) != 1 {
		t.Fatalf("input[0].content = %#v, want single input_text item", message["content"])
	}

	contentItem, ok := content[0].(map[string]any)
	if !ok || contentItem["text"] != wantPrompt {
		t.Fatalf("input[0].content[0] = %#v, want prompt %q", content[0], wantPrompt)
	}
}

func assertGroundedImageGenerationTool(t *testing.T, body map[string]any) {
	t.Helper()

	tools, ok := body["tools"].([]any)
	if !ok || len(tools) != 1 {
		t.Fatalf("tools = %#v, want single image_generation tool", body["tools"])
	}

	tool, ok := tools[0].(map[string]any)
	if !ok || tool["type"] != "image_generation" {
		t.Fatalf("tool = %#v, want image_generation", tools[0])
	}
}

func assertGroundedImageVisibleTextInstructions(t *testing.T, body map[string]any) {
	t.Helper()

	instructions, ok := body["instructions"].(string)
	if !ok {
		t.Fatalf("instructions = %#v, want string", body["instructions"])
	}

	assertAppPromptContainsAll(t, "image generation instructions", instructions, []string{
		"The visible text contract is a hard constraint.",
		"Do not alter allowed visible text during prompt revision or optimization.",
		"Do not add any other visible text",
	})
}

func writeCLIProxyTextResponse(t *testing.T, w http.ResponseWriter, text string) {
	t.Helper()

	w.Header().Set("Content-Type", "application/json")

	encodedText, err := jsonx.Marshal(text)
	if err != nil {
		t.Fatalf("json.Marshal(text) error = %v", err)
	}

	body := `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":` + string(encodedText) + `,"annotations":[]}]}]}`

	if _, err := w.Write([]byte(body)); err != nil {
		t.Fatalf("Write(response body) error = %v", err)
	}
}

func writeCLIProxyImageSSE(t *testing.T, w http.ResponseWriter, model, imageB64 string) {
	t.Helper()

	w.Header().Set("Content-Type", "text/event-stream")
	w.Header().Set("Cache-Control", "no-cache")

	flusher, ok := w.(http.Flusher)
	if !ok {
		t.Fatal("response writer does not implement http.Flusher")
	}

	if _, err := w.Write([]byte(
		"event: response.output_item.done\n" +
			"data: {\"type\":\"response.output_item.done\",\"sequence_number\":1,\"output_index\":0,\"item\":{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"" + imageB64 + "\"}}\n\n" +
			"event: response.completed\n" +
			"data: {\"type\":\"response.completed\",\"sequence_number\":2,\"response\":{\"id\":\"resp-1\",\"model\":\"" + model + "\",\"status\":\"completed\",\"output\":[{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"" + imageB64 + "\"}]}}\n\n",
	)); err != nil {
		t.Fatalf("Write(response body) error = %v", err)
	}

	flusher.Flush()
}

func newMemoryHTTPTransportConfig(paths repoFilePaths) *config.Config {
	userTemplatesDir := paths.userTemplatesDir
	if userTemplatesDir == "" {
		userTemplatesDir = "configs/user_templates"
	}

	return &config.Config{
		GuardEnabled:                       false,
		MessagesPath:                       paths.messagesPath,
		PromptsPath:                        paths.promptsPath,
		UserTemplatesDir:                   userTemplatesDir,
		CLIProxyBaseURL:                    "http://proxy.example/v1",
		CLIProxyAPIKey:                     "proxy-key",
		CLIProxyModel:                      "gpt-test",
		CLIProxyTimeout:                    5 * time.Second,
		GeminiTimeout:                      20 * time.Second,
		GeminiVisionTimeout:                45 * time.Second,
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

func stubMetadataRepoOpen(t *testing.T) {
	t.Helper()

	prev := openSessionMetadataRepo

	openSessionMetadataRepo = newStubSessionMetadataRepoOpener(t)

	t.Cleanup(func() {
		openSessionMetadataRepo = prev
	})
}

func newStubSessionMetadataRepoOpener(t *testing.T) func(context.Context, string, *config.Config, *slog.Logger) (*pgxpool.Pool, *session.PGMetadataRepo, error) {
	t.Helper()

	return func(ctx context.Context, _ string, _ *config.Config, _ *slog.Logger) (*pgxpool.Pool, *session.PGMetadataRepo, error) {
		poolCfg, err := pgxpool.ParseConfig("postgres://stub:stub@127.0.0.1:1/stub?sslmode=disable")
		if err != nil {
			t.Fatalf("pgxpool.ParseConfig() error = %v", err)
		}

		pool, err := pgxpool.NewWithConfig(ctx, poolCfg)
		if err != nil {
			t.Fatalf("pgxpool.NewWithConfig() error = %v", err)
		}

		return pool, &session.PGMetadataRepo{}, nil
	}
}

type buildBotRuntimeTestSetup struct {
	cfg           *config.Config
	msgProvider   *messageprovider.Provider
	promptStore   *prompt.Store
	userTemplates *prompt.UserTemplateStore
	sessionStore  *session.Store
	valkeyClient  valkey.Client
}

func newBuildBotRuntimeTestSetup(t *testing.T) buildBotRuntimeTestSetup {
	t.Helper()

	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)

	cfg := newMemoryHTTPTransportConfig(paths)

	cfg.IrisBaseURL = "http://iris.example"
	cfg.IrisBotToken = "bot-token"
	cfg.IrisWebhookToken = "webhook-token"

	msgProvider, promptStore, userTemplates, err := loadBotStores(cfg)
	if err != nil {
		t.Fatalf("loadBotStores() error = %v", err)
	}

	return buildBotRuntimeTestSetup{
		cfg:           cfg,
		msgProvider:   msgProvider,
		promptStore:   promptStore,
		userTemplates: userTemplates,
		sessionStore:  session.NewStore(valkeyEnv.client, time.Hour, 12),
		valkeyClient:  valkeyEnv.client,
	}
}

func buildBotRuntimeForTest(t *testing.T) builtBotRuntime {
	t.Helper()

	setup := newBuildBotRuntimeTestSetup(t)

	runtime, err := buildBotRuntime(t.Context(), &botBuildInput{
		Cfg:               setup.cfg,
		Logger:            slog.New(slog.NewTextHandler(io.Discard, nil)),
		Metrics:           observability.NewMetrics(),
		ValkeyClient:      setup.valkeyClient,
		SessionStore:      setup.sessionStore,
		MsgProvider:       setup.msgProvider,
		PromptStore:       setup.promptStore,
		UserTemplateStore: setup.userTemplates,
	})
	if err != nil {
		t.Fatalf("buildBotRuntime() error = %v", err)
	}

	return runtime
}

func TestBuildBotRuntime_UsesDedicatedGeminiVisionTimeout(t *testing.T) {
	setup := newBuildBotRuntimeTestSetup(t)

	runtime, err := buildBotRuntime(t.Context(), &botBuildInput{
		Cfg:               setup.cfg,
		Logger:            slog.New(slog.NewTextHandler(io.Discard, nil)),
		Metrics:           observability.NewMetrics(),
		ValkeyClient:      setup.valkeyClient,
		SessionStore:      setup.sessionStore,
		MsgProvider:       setup.msgProvider,
		PromptStore:       setup.promptStore,
		UserTemplateStore: setup.userTemplates,
	})
	if err != nil {
		t.Fatalf("buildBotRuntime() error = %v", err)
	}

	value := reflect.ValueOf(runtime.Service).Elem()

	if got := time.Duration(value.FieldByName("generationTimeout").Int()); got != setup.cfg.CLIProxyTimeout {
		t.Fatalf("generationTimeout = %v, want %v", got, setup.cfg.CLIProxyTimeout)
	}

	if got := time.Duration(value.FieldByName("imageGenerationTimeout").Int()); got != setup.cfg.GeminiVisionTimeout {
		t.Fatalf("imageGenerationTimeout = %v, want %v", got, setup.cfg.GeminiVisionTimeout)
	}
}

func TestBuildBotRuntime_DisablesStrictStructuredOutputsForMoonshot(t *testing.T) {
	setup := newBuildBotRuntimeTestSetup(t)

	setup.cfg.PromptsStructuredOutputs = true
	setup.cfg.CLIProxyBaseURL = "https://api.moonshot.ai"
	setup.cfg.CLIProxyAPIKey = "kimi-key"
	setup.cfg.CLIProxyProvider = "moonshot_chat_completions"
	setup.cfg.CLIProxyModel = "kimi-k2.6"
	setup.cfg.ResponseSchemaDir = filepath.Join("..", "..", "configs", "schemas")
	setup.cfg.UILabelsPath = filepath.Join("..", "..", "configs", "ui_labels.yml")
	setup.cfg.ResponseRendererPath = filepath.Join("..", "..", "configs", "response_renderer.yml")

	runtime, err := buildBotRuntime(t.Context(), &botBuildInput{
		Cfg:               setup.cfg,
		Logger:            slog.New(slog.NewTextHandler(io.Discard, nil)),
		Metrics:           observability.NewMetrics(),
		ValkeyClient:      setup.valkeyClient,
		SessionStore:      setup.sessionStore,
		MsgProvider:       setup.msgProvider,
		PromptStore:       setup.promptStore,
		UserTemplateStore: setup.userTemplates,
	})
	if err != nil {
		t.Fatalf("buildBotRuntime() error = %v", err)
	}

	serviceValue := reflect.ValueOf(runtime.Service).Elem()
	if serviceValue.FieldByName("structuredOutputsEnabled").Bool() {
		t.Fatal("structuredOutputsEnabled = true, want false for moonshot provider")
	}

	storeValue := reflect.ValueOf(setup.sessionStore).Elem()

	memoryV2Value := storeValue.FieldByName("memoryV2")
	if memoryV2Value.IsNil() {
		t.Fatal("memoryV2 = nil, want initialized runtime")
	}

	generatorValue := memoryV2Value.Elem().FieldByName("generator")
	if !generatorValue.IsNil() {
		t.Fatal("memoryV2.generator != nil, want disabled for moonshot provider")
	}
}

func TestBuildSimStores_StateStoreImplementsSerializer(t *testing.T) {
	t.Helper()

	setup := newBuildBotRuntimeTestSetup(t)

	stores := buildSimStores(&botBuildInput{
		Cfg:          setup.cfg,
		ValkeyClient: setup.valkeyClient,
	})

	if stores.StateStore == nil {
		t.Fatal("StateStore is nil")
	}

	type simStateSerializerContract interface {
		Export(simstate.SimState) (string, error)
		Import(string) (simstate.SimState, error)
	}

	var serializer simStateSerializerContract = stores.StateStore

	_ = serializer
}

func TestNew(t *testing.T) {
	t.Run("success with injected seams", func(t *testing.T) {
		valkeyEnv := newTestValkeyClient(t)
		defer valkeyEnv.cleanup()

		dir := t.TempDir()
		paths := writeRepoFiles(t, dir)
		oldCreateValkeyClient := createValkeyClient
		oldBuildBotRuntimeForApp := buildBotRuntimeForApp
		oldNewMetrics := newMetrics
		oldOpenSessionMetadataRepo := openSessionMetadataRepo

		defer func() {
			createValkeyClient = oldCreateValkeyClient
			buildBotRuntimeForApp = oldBuildBotRuntimeForApp
			newMetrics = oldNewMetrics
			openSessionMetadataRepo = oldOpenSessionMetadataRepo
		}()

		newMetrics = observability.NewMetrics
		createValkeyClient = func(string, bool) (valkey.Client, error) { return valkeyEnv.client, nil }
		openSessionMetadataRepo = newStubSessionMetadataRepoOpener(t)
		buildBotRuntimeForApp = func(context.Context, *botBuildInput) (builtBotRuntime, error) {
			return builtBotRuntime{
				Handler:      stubMessageHandler{},
				IrisClient:   iris.NewH2CClient("http://127.0.0.1:1", "stub-token", iris.WithTransport("http1")),
				MemoryClient: memoryhttp.NewClient("http://127.0.0.1:2", "", memoryhttp.ClientOptions{}),
			}, nil
		}

		app, err := New(t.Context(), &config.Config{ServerPort: 30001, LogLevel: slog.LevelInfo, LogDir: dir, LogFile: "bot.log", MetricsEnabled: true, ValkeyURL: "redis://127.0.0.1:6379/0", MessagesPath: paths.messagesPath, PromptsPath: paths.promptsPath, UserTemplatesDir: paths.userTemplatesDir, MemoryServiceBaseURL: "http://memory-service", MemoryServiceToken: "token", WebhookWorkerCount: 1, WebhookQueueSize: 1, WebhookEnqueueTimeout: time.Millisecond, WebhookHandlerTimeout: time.Millisecond, WebhookDedupTTL: time.Second, WebhookDedupTimeout: time.Millisecond, HTTPReadHeaderTimeout: time.Second, HTTPIdleTimeout: time.Second, MemoryTopK: 5, MemoryMinScore: 0.25, MemoryContextLimit: 3, IndexingTimeout: time.Second, IrisWebhookToken: "webhook-token"})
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
