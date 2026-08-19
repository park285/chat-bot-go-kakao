package app

import (
	"context"
	"log/slog"
	"os"
	"path/filepath"
	"runtime"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/park285/iris-client-go/v2/webhook"
	"github.com/park285/shared-go/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
)

type repoFilePaths struct {
	messagesPath     string
	promptsPath      string
	personasPath     string
	lawPromptsPath   string
	userTemplatesDir string
}

func newReadyStatusCache(ttl time.Duration) *runtimekit.ReadyStatusCache {
	return runtimekit.NewReadyStatusCache(ttl)
}

type noopMsgHandler struct{}

func (noopMsgHandler) HandleMessage(context.Context, *webhook.Message) {}

type signalMsgHandler struct {
	called chan *webhook.Message
}

func (h signalMsgHandler) HandleMessage(_ context.Context, msg *webhook.Message) {
	if h.called == nil {
		return
	}

	select {
	case h.called <- msg:
	default:
	}
}

type stubMessageHandler struct{}

func (stubMessageHandler) HandleMessage(context.Context, *webhook.Message) {}

const (
	testRoomID                 = "room-1"
	testMemorySummary          = "summary"
	testMemoryBody             = "body"
	testSafeTitle              = "safe"
	testViewerUserID           = "viewer-1"
	testUnavailablePostgresURL = "postgres://127.0.0.1:1/stub?sslmode=disable"
)

const testMessagesYAML = `
bot:
  usage: "usage"
  status:
    dashboard: "{Name} {Memory} {Thread} {Image} {Usage} {Help}"
  thread:
    enabled: "thread_enabled"
    disabled: "thread_disabled"
    toggle_failed: "thread_toggle_failed"
  persona:
    status: "persona_status {Current} {Choices}"
    changed: "persona_changed {Current}"
    unknown: "persona_unknown {Choices}"
    change_failed: "persona_change_failed"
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
  session:
    list_empty: "session_list_empty"
    list_header: "session_list_header"
    list_footer: "session_list_footer"
    load_done: "session_load_done"
    new_done: "session_new_done"
    delete_done: "session_delete_done"
    pin_done: "session_pin_done"
    unpin_done: "session_unpin_done"
    model_fixed: "session_model_fixed"
    compressing: "session_compressing"
    errors:
      unavailable: "session_unavailable"
      not_found: "session_not_found"
      invalid_number: "session_invalid_number"
      already_current: "session_already_current"
      list_failed: "session_list_failed"
      load_failed: "session_load_failed"
      pinned_limit: "session_pinned_limit"
      delete_retry_required: "session_delete_retry_required"
      deleted_active: "session_deleted_active"
  errors:
    generation_failed: "generation_failed"
    queue_full: "queue_full"
    safety_blocked: "safety_blocked"
    template_failed: "template_failed"
    session_reset_failed: "session_reset_failed"
    answer_blocked: "answer_blocked"
    already_processing: "already_processing"
`

const testPromptsYAML = `
chat_summary:
  system: "chat summary system"
  developer: "chat summary developer"
  user: "chat summary user {roomId} {threadId} {messageCount} {messages}"
bot:
  system: "system"
  developer: |
    역할: 당신의 이름은 카푸봇이다.

    [[developer_shared]]

    developer
  developer_guidance:
    context: "user context"
    constraints: "user constraints"
    desired_output: "user desired output"
  structured:
    system: "structured system"
    developer: |
      역할: 당신의 이름은 카푸봇이다.

      [[developer_shared]]

      structured developer
    time_context: "structured current time {currentTime}"
    developer_guidance:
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
  developer: "sim developer"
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
    developer: "sim save developer"
    user: "sim save user"
  state_update:
    system: "sim state update system"
    developer: "sim state update developer"
    user: "sim state update user\nstate={state}\nprompt={prompt}\nnarrative={narrative}"
memory:
  extract:
    system: "extract system"
    user: "roomId: {roomId}"
image_generation:
  system: "image generation system"
  edit_refresh_user: "Previous: {previous} Latest: {latest}"
`

const testPersonasYAML = `
persona:
  sosuke:
    anchor: "sosuke anchor"
  miku:
    anchor: "miku anchor"
`

const testLawPromptsYAML = `
law:
  system: "law system {law_text}"
  developer: "law developer"
  structured_system: "law structured system"
  keyword_system: "law keyword invariant"
  keyword_extraction: "law keyword developer"
  followup_developer: "law followup developer"
  no_results: "law no results"
`

func writeTestFile(t *testing.T, path, content string) {
	t.Helper()

	if err := os.WriteFile(path, []byte(content), 0o600); err != nil {
		t.Fatalf("WriteFile(%s) error = %v", filepath.Base(path), err)
	}
}

func newTestWebhook(ctx context.Context) *webhook.Handler {
	handler, err := iris.NewWebhookHandler(
		noopMsgHandler{},
		webhook.WithContext(ctx),
		webhook.WithWebhookToken("test-token"),
		webhook.WithWebhookLogger(slog.Default()),
		webhook.WithNonceStore(&testWebhookNonceStore{}),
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
	personasPath := filepath.Join(dir, "personas.yml")
	lawPromptsPath := filepath.Join(dir, "prompts.law.yml")
	userTemplatesDir := filepath.Join(dir, "user_templates")

	writeTestFile(t, messagesPath, testMessagesYAML)
	writeTestFile(t, promptsPath, testPromptsYAML)
	writeTestFile(t, personasPath, testPersonasYAML)
	writeTestFile(t, lawPromptsPath, testLawPromptsYAML)

	if err := os.MkdirAll(userTemplatesDir, 0o750); err != nil {
		t.Fatalf("MkdirAll(user_templates) error = %v", err)
	}

	writeTestFile(t, filepath.Join(userTemplatesDir, "standard.tmpl"), "{task}\n")
	writeTestFile(t, filepath.Join(userTemplatesDir, "long_context.tmpl"), "{documents}\n\n{task}\n")

	return repoFilePaths{messagesPath: messagesPath, promptsPath: promptsPath, personasPath: personasPath, lawPromptsPath: lawPromptsPath, userTemplatesDir: userTemplatesDir}
}

func newBotHTTPTransportConfig(paths repoFilePaths) *config.Config {
	userTemplatesDir := paths.userTemplatesDir
	if userTemplatesDir == "" {
		userTemplatesDir = "configs/user_templates"
	}

	cfg := &config.Config{
		AdminConfig: config.AdminConfig{
			AdminAuditMaxEntries: 100,
			AdminAuditRetention:  24 * time.Hour,
		}, IrisConfig: config.IrisConfig{
			IrisTransport:             "http1",
			IrisClientTimeout:         3 * time.Second,
			IrisDialTimeout:           time.Second,
			IrisResponseHeaderTimeout: 2 * time.Second,
			IrisIdleConnTimeout:       90 * time.Second,
			IrisMaxIdleConns:          10,
			IrisMaxIdleConnsPerHost:   10,
		}, CLIProxyConfig: config.CLIProxyConfig{
			CLIProxyBaseURL: "http://proxy.example/v1",
			CLIProxyAPIKey:  "proxy-key",
			CLIProxyModel:   "gpt-test",
			CLIProxyTimeout: 5 * time.Second,

			CLIProxyDialTimeout:           time.Second,
			CLIProxyResponseHeaderTimeout: 2 * time.Second,
			CLIProxyIdleConnTimeout:       90 * time.Second,
			CLIProxyMaxIdleConns:          10,
			CLIProxyMaxIdleConnsPerHost:   10,
			CLIProxyBreakerEnabled:        false,
		}, ImageConfig: config.ImageConfig{
			ImageVisionTimeout:   90 * time.Second,
			ImageVisionMinBudget: 30 * time.Second,
		}, AssetPathsConfig: config.AssetPathsConfig{
			MessagesPath:     paths.messagesPath,
			PromptsPath:      paths.promptsPath,
			PersonasPath:     paths.personasPath,
			UserTemplatesDir: userTemplatesDir,
		}, GuardConfig: config.GuardConfig{GuardEnabled: false},
	}
	applyTestWorkerProfile(cfg)
	return cfg
}

func applyTestWorkerProfile(cfg *config.Config) {
	_, sourceFile, _, ok := runtime.Caller(0)
	if !ok {
		panic("resolve app test helper source path")
	}
	loaded, err := workercontract.LoadProfileFile(
		filepath.Join(filepath.Dir(sourceFile), "..", "config", "testdata", "stack-worker-profile.json"),
		workercontract.Identity{Service: "chatbotgo", Role: "bot", WorkerIDs: []string{"command", "compaction", "draw", "summary", "webhook_inbox"}},
	)
	if err != nil {
		panic(err)
	}
	workers := loaded.Profile.Workers
	cfg.WorkerProfile = &config.BotWorkerProfile{Loaded: loaded}
	cfg.WebhookWorkerCount = workers["webhook_inbox"].Executor.ConfiguredWorkers
	cfg.WebhookQueueSize = 128
	cfg.WebhookEnqueueTimeout = 30 * time.Second
	cfg.WebhookHandlerTimeout = 2 * time.Minute
	cfg.WebhookDedupTTL = 16 * time.Minute
	cfg.WebhookDedupTimeout = 200 * time.Millisecond
	cfg.WebhookMaxBodyBytes = 1 << 20
	cfg.InboxWorkers = workers["webhook_inbox"].Executor.ConfiguredWorkers
	cfg.InboxQueueSize = 128
	cfg.InboxJobTimeout = 2 * time.Minute
	cfg.InboxMaxQueueAge = 10 * time.Minute
	cfg.InboxCleanupTimeout = 15 * time.Second
	cfg.InboxFinalizeConcurrency = 16
	cfg.InboxFinalizeCapacity = 144
	cfg.InboxPollInterval = 500 * time.Millisecond
	cfg.InboxClaimBatchSize = 16
	cfg.InboxProcessingLease = 24 * time.Minute
	cfg.InboxRetryBaseDelay = time.Second
	cfg.InboxMaxAttempts = 6
	cfg.InboxTerminalRetention = 7 * 24 * time.Hour
	cfg.InboxPruneInterval = 5 * time.Minute
	cfg.InboxPruneBatchSize = 1000
	cfg.InboxPruneMaxBatches = 10
	cfg.CommandWorkers = workers["command"].Executor.ConfiguredWorkers
	cfg.CommandQueueSize = 100
	cfg.CommandAskJobTimeout = 255 * time.Second
	cfg.CommandImageJobTimeout = 135 * time.Second
	cfg.CommandLawJobTimeout = 90 * time.Second
	cfg.CommandSimJobTimeout = 90 * time.Second
	cfg.CommandMaxQueueAge = 30 * time.Second
	cfg.CommandCleanupTimeout = 15 * time.Second
	cfg.CommandFinalizeConcurrency = 10
	cfg.CommandFinalizeCapacity = 110
	cfg.DrawWorkers = workers["draw"].Executor.ConfiguredWorkers
	cfg.DrawQueueSize = 32
	cfg.DrawJobTimeout = 10 * time.Minute
	cfg.DrawMaxQueueAge = 30 * time.Second
	cfg.DrawCleanupTimeout = 15 * time.Second
	cfg.DrawCleanupReserve = 15 * time.Second
	cfg.DrawFinalizeConcurrency = 2
	cfg.DrawFinalizeCapacity = 34
	cfg.ChatSummaryWorkers = workers["summary"].Executor.ConfiguredWorkers
	cfg.ChatSummaryQueueSize = 64
	cfg.ChatSummaryJobTimeout = 2 * time.Minute
	cfg.ChatSummaryMaxQueueAge = 30 * time.Second
	cfg.ChatSummaryCleanupTimeout = 15 * time.Second
	cfg.ChatSummaryFinalizeConcurrency = 4
	cfg.ChatSummaryFinalizeCapacity = 68
	cfg.CompactionWorkers = workers["compaction"].Executor.ConfiguredWorkers
	cfg.CompactionQueueSize = 64
	cfg.CompactionJobTimeout = 20 * time.Second
	cfg.CompactionMaxQueueAge = 30 * time.Second
	cfg.CompactionCleanupTimeout = 5 * time.Second
	cfg.CompactionFinalizeConcurrency = 2
	cfg.CompactionFinalizeCapacity = 66
	cfg.WorkerShutdownTimeout = 30 * time.Second
}

func stubMetadataRepoOpen(t *testing.T) {
	t.Helper()

	prev := openSessionMetadataRepo
	prevVerify := verifyRequiredSchema

	openSessionMetadataRepo = newStubSessionMetadataRepoOpener(t)
	verifyRequiredSchema = func(context.Context, dbmigrate.Queryer) error { return nil }

	t.Cleanup(func() {
		openSessionMetadataRepo = prev
		verifyRequiredSchema = prevVerify
	})
}

func newStubSessionMetadataRepoOpener(t *testing.T) func(context.Context, string, *config.Config, *slog.Logger) (*pgxpool.Pool, *session.PGMetadataRepo, error) {
	t.Helper()

	return func(ctx context.Context, _ string, _ *config.Config, _ *slog.Logger) (*pgxpool.Pool, *session.PGMetadataRepo, error) {
		poolCfg, err := pgxpool.ParseConfig(testUnavailablePostgresURL)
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
