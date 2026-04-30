package app

import (
	"context"
	"io"
	"log/slog"
	"os"
	"path/filepath"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/jackc/pgx/v5/pgxpool"
	iris "github.com/park285/iris-client-go/iris"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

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
		ImageVisionTimeout:                 90 * time.Second,
		ImageVisionMinBudget:               30 * time.Second,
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
