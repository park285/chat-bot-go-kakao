package app

import (
	"context"
	"log/slog"
	"os"
	"path/filepath"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v5/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/admin/audit"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type repoFilePaths struct {
	messagesPath string
	promptsPath  string
	personasPath string
}

func newReadyStatusCache() *runtimekit.ReadyStatusCache {
	return runtimekit.NewReadyStatusCache(time.Second)
}

func withAdminAccess(app *App) *App {
	app.adminAuthorizer = newAdminAuthorizer(app.cfg)
	app.adminAudit = audit.NewPostgresAuditLog(app.metadataPool, app.cfg.AdminAuditMaxEntries, app.cfg.AdminAuditRetention)

	return app
}

type noopMessageAdmitter struct{}

func (noopMessageAdmitter) AdmitMessage(context.Context, *webhook.Message, []byte) error { return nil }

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
    status_failed: "persona_status_failed"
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
    outcome_unknown: "draw_outcome_unknown"
    quota_unavailable: "draw_quota_unavailable"
    quota_exceeded: "draw_quota_exceeded"
    quota_remaining: "draw_quota_remaining"
  hangang:
    error: "hangang_error"
  stock:
    usage: "stock_usage"
    disabled: "stock_disabled"
    invalid_query: "stock_invalid_query"
    not_found: "stock_not_found"
    ambiguous: "stock_ambiguous {Candidates}"
    insufficient_data: "stock_insufficient_data"
    ip_forbidden: "stock_ip_forbidden"
    rate_limited: "stock_rate_limited"
    unavailable: "stock_unavailable"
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
    video_generation_failed: "video_generation_failed"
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
  memory:
    header: "header"
    item: "- [{id}] {title} | {summary}"
    item_with_body: "- [{id}] {title} | {summary} | {body}"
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

func writeTestFile(t *testing.T, path, content string) {
	t.Helper()

	if err := os.WriteFile(path, []byte(content), 0o600); err != nil {
		t.Fatalf("WriteFile(%s) error = %v", filepath.Base(path), err)
	}
}

func newTestWebhook(ctx context.Context) *webhook.Handler {
	handler, err := webhook.NewDurableHandler(
		noopMessageAdmitter{},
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

	writeTestFile(t, messagesPath, testMessagesYAML)
	writeTestFile(t, promptsPath, testPromptsYAML)
	writeTestFile(t, personasPath, testPersonasYAML)

	return repoFilePaths{messagesPath: messagesPath, promptsPath: promptsPath, personasPath: personasPath}
}

func newBotHTTPTransportConfig(paths repoFilePaths) *config.Config {
	cfg := &config.Config{
		AdminAuditMaxEntries: 100,
		HangangCommentsPath:  filepath.Join("..", "..", "configs", "hangang_comments.ko.yml"),
		HangangAPITimeout:    5 * time.Second,
		ImageGenerationModel: config.DefaultImageGenerationModel,
		AdminAuditRetention:  24 * time.Hour,
		IrisTransport:        "http1",
		IrisClientTimeout:    3 * time.Second,
		OpenAIAPIKey:         "proxy-key",
		ChatProvider:         config.ChatProviderOpenAI,
		WebSearchMode:        config.WebSearchModeNative,
		ChatModel:            "gpt-test",
		AITimeout:            5 * time.Second,
		AIStreamTimeout:      3 * time.Minute,

		StreamNotifyFirstDelay:  10 * time.Second,
		StreamNotifySecondDelay: 40 * time.Second,

		AIDialTimeout:               time.Second,
		AIResponseHeaderTimeout:     2 * time.Second,
		AIIdleConnTimeout:           90 * time.Second,
		AIMaxIdleConns:              10,
		AIMaxIdleConnsPerHost:       10,
		AIBreakerEnabled:            false,
		ImageVisionTimeout:          90 * time.Second,
		ImageVisionMinBudget:        30 * time.Second,
		ImageGroundingTimeout:       config.DefaultImageGroundingTimeout,
		ImageGroundingHeaderTimeout: config.DefaultImageGroundingHeaderTimeout,
		AIUsageRetentionDays:        30,
		QuestionStatusLookupTimeout: 2 * time.Second,
		AIUsageWriteTimeout:         2 * time.Second,
		AIUsagePruneTimeout:         5 * time.Second,
		MentionInboxRetention:       30 * 24 * time.Hour,
		MentionInboxPruneInterval:   24 * time.Hour,
		MentionInboxPruneBatchSize:  500,
		Session:                     config.SessionConfig{TTL: 24 * time.Hour, AppendTimeout: 3 * time.Second, MaxCount: 50, MaxPinned: 10, MaxListSize: 20},
		MessagesPath:                paths.messagesPath,
		PromptsPath:                 paths.promptsPath,
		PersonasPath:                paths.personasPath,
		GuardEnabled:                false,
		ResponseSchemaDir:           filepath.Join("..", "..", "configs", "schemas"),
		UILabelsPath:                filepath.Join("..", "..", "configs", "ui_labels.yml"),
		ResponseRendererPath:        filepath.Join("..", "..", "configs", "response_renderer.yml"),
	}
	applyTestWorkerProfile(cfg)

	return cfg
}

func newBuildBotRuntimeTestSetup(t *testing.T) buildBotRuntimeTestSetup {
	t.Helper()

	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)

	cfg := newBotHTTPTransportConfig(paths)

	cfg.IrisBaseURL = "http://127.0.0.1:1"
	cfg.IrisBotToken = testIrisBotToken
	cfg.IrisWebhookToken = "webhook-token"

	msgProvider, promptStore, err := loadBotStores(cfg)
	if err != nil {
		t.Fatalf("loadBotStores() error = %v", err)
	}

	return buildBotRuntimeTestSetup{
		cfg:          cfg,
		msgProvider:  msgProvider,
		promptStore:  promptStore,
		valkeyClient: valkeyEnv.client,
	}
}

func newTestSessionID(t *testing.T) string {
	t.Helper()

	id, err := session.NewSessionID()
	if err != nil {
		t.Fatal(err)
	}

	return id
}

func newUnavailableTestPool(t *testing.T) *pgxpool.Pool {
	t.Helper()

	pool, err := pgxpool.New(t.Context(), testUnavailablePostgresURL)
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(pool.Close)

	return pool
}

func buildBotRuntimeForTest(t *testing.T) builtBotRuntime {
	t.Helper()

	setup := newBuildBotRuntimeTestSetup(t)

	pool := newUnavailableTestPool(t)
	store := session.NewStore(pool, setup.cfg.Session.TTL)

	runtime, err := buildBotRuntime(t.Context(), &botBuildInput{
		Cfg:          setup.cfg,
		Logger:       slog.New(slog.DiscardHandler),
		Metrics:      observability.NewMetrics(),
		QuotaPool:    pool,
		ValkeyClient: setup.valkeyClient,
		SessionStore: store,
		MetadataPool: pool,
		MetadataRepo: session.NewPGMetadataRepo(pool),
		Catalog:      session.NewPGSessionCatalog(pool, setup.cfg.Session.TTL),
		MsgProvider:  setup.msgProvider,
		PromptStore:  setup.promptStore,
	})
	if err != nil {
		t.Fatalf("buildBotRuntime() error = %v", err)
	}

	app := &App{cfg: setup.cfg, botCloser: runtime.Service, analytics: runtime.Analytics, irisClient: runtime.IrisClient, sessionStore: store}

	t.Cleanup(func() {
		if err := app.Close(context.WithoutCancel(t.Context())); err != nil {
			t.Error(err)
		}
	})

	return runtime
}
