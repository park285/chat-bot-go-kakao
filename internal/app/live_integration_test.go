//go:build integration

package app

import (
	"bytes"
	"context"
	"database/sql"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"
	"github.com/park285/iris-client-go/webhook"
	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/dbtest"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type liveHandler struct {
	replyClient *iris.H2CClient
	replyErr    chan<- error
}

func (h liveHandler) HandleMessage(ctx context.Context, msg *webhook.Message) {
	if h.replyClient == nil || msg == nil {
		return
	}
	var opts []iris.SendOption
	if msg.JSON != nil && msg.JSON.ThreadID != nil && *msg.JSON.ThreadID != "" {
		opts = append(opts, iris.WithThreadID(*msg.JSON.ThreadID))
	}
	if err := h.replyClient.SendMessage(ctx, msg.Room, "e2e-answer", opts...); err != nil && h.replyErr != nil {
		h.replyErr <- err
	}
}

func TestLiveIntegrationWebhookAndAdminCrossRoomFlow(t *testing.T) {
	if os.Getenv("CHATBOT_LIVE_E2E") != "1" {
		t.Skip("set CHATBOT_LIVE_E2E=1 to run live integration E2E")
	}

	valkeyURL := os.Getenv("VALKEY_URL")
	if valkeyURL == "" {
		t.Fatal("VALKEY_URL must target a dedicated disposable Valkey server")
	}
	databaseURL := os.Getenv("TEST_DATABASE_URL")
	if databaseURL == "" {
		t.Fatal("TEST_DATABASE_URL must target a dedicated disposable PostgreSQL server")
	}
	database, err := sql.Open("pgx", databaseURL)
	if err != nil {
		t.Fatalf("open PostgreSQL ownership connection: %v", err)
	}
	t.Cleanup(func() { _ = database.Close() })
	var ownershipToken string
	ownershipErr := database.QueryRowContext(t.Context(), dbtest.SentinelQuery).Scan(&ownershipToken)
	dbtest.RequireOwnedAdmin(t, ownershipToken, ownershipErr)

	configDir := filepath.Join("..", "..", "configs")

	replyCh := make(chan iris.ReplyRequest, 1)
	replyErrCh := make(chan error, 1)
	irisStub := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReady:
			w.WriteHeader(http.StatusOK)
		case iris.PathReply:
			var req iris.ReplyRequest
			if err := json.NewDecoder(r.Body).Decode(&req); err != nil {
				t.Fatalf("Decode reply: %v", err)
			}
			replyCh <- req
			w.WriteHeader(http.StatusNoContent)
		default:
			http.NotFound(w, r)
		}
	}))
	defer irisStub.Close()

	oldBuildBotRuntimeForApp := buildBotRuntimeForApp
	defer func() {
		buildBotRuntimeForApp = oldBuildBotRuntimeForApp
	}()

	buildBotRuntimeForApp = func(_ context.Context, in *botBuildInput) (builtBotRuntime, error) {
		logger := in.Logger
		cfg := in.Cfg
		irisClient, irisClientErr := iris.NewClient(
			iris.WithBaseURL(cfg.IrisBaseURL),
			iris.WithBotToken(cfg.IrisBotToken),
			iris.WithTransport(cfg.IrisTransport),
			iris.WithLogger(logger),
			iris.WithHMACSecret(cfg.IrisBotToken),
		)
		if irisClientErr != nil {
			return builtBotRuntime{}, irisClientErr
		}
		return builtBotRuntime{
			Handler:    liveHandler{replyClient: irisClient, replyErr: replyErrCh},
			IrisClient: irisClient,
		}, nil
	}

	t.Setenv("IRIS_BASE_URL", "")
	t.Setenv("IRIS_WEBHOOK_TOKEN", "")
	t.Setenv("IRIS_BOT_TOKEN", "")

	app, err := New(context.Background(), &config.Config{
		ServerPort:    30001,
		LogLevel:      slog.LevelInfo,
		LogFormat:     "json",
		LogDir:        t.TempDir(),
		LogFile:       "live-e2e.log",
		LogMaxSizeMB:  5,
		LogMaxBackups: 5,
		LogMaxAgeDays: 30,
		LogCompress:   true,

		ValkeyURL:          valkeyURL,
		ValkeyDisableCache: true,

		Session: config.SessionConfig{
			TTL:                24 * time.Hour,
			MaxTurns:           12,
			MaxCount:           50,
			MaxPinned:          10,
			MaxListSize:        20,
			IndexPruneInterval: time.Hour,
			TemperatureMax:     1.5,
		}, ObservabilityConfig: config.ObservabilityConfig{
			OTelServiceName:      "chat-bot-go-kakao",
			OTelTraceSampleRatio: 0.1,
			MetricsEnabled:       true,

			ReadyCacheTTL: time.Second,
		}, AdminConfig: config.AdminConfig{
			AdminEnabled:         true,
			AdminToken:           "admin-secret",
			AdminUserIDs:         []string{"admin-user"},
			AdminRateLimit:       10,
			AdminRateWindow:      time.Minute,
			AdminAuditMaxEntries: 100,
			AdminAuditRetention:  24 * time.Hour,
		}, IrisConfig: config.IrisConfig{
			IrisBaseURL:      irisStub.URL,
			IrisWebhookToken: "webhook-secret",
			IrisBotToken:     "bot-secret",
			IrisTransport:    "http1",

			IrisClientTimeout:         3 * time.Second,
			IrisDialTimeout:           time.Second,
			IrisResponseHeaderTimeout: 2 * time.Second,
			IrisIdleConnTimeout:       90 * time.Second,
			IrisMaxIdleConns:          10,
			IrisMaxIdleConnsPerHost:   10,
		}, CLIProxyConfig: config.CLIProxyConfig{
			CLIProxyBaseURL: "http://example.com/v1",
			CLIProxyAPIKey:  "dummy",
			CLIProxyModel:   "dummy",

			CLIProxyTimeout:               5 * time.Second,
			CLIProxyDialTimeout:           time.Second,
			CLIProxyResponseHeaderTimeout: 2 * time.Second,
			CLIProxyIdleConnTimeout:       90 * time.Second,
			CLIProxyMaxIdleConns:          10,
			CLIProxyMaxIdleConnsPerHost:   10,
			CLIProxyBreakerEnabled:        false,
		}, GeminiConfig: config.GeminiConfig{
			GeminiAPIKey:     "dummy",
			GeminiIndexModel: "gemini-3.1-flash-lite-preview",
			GeminiTimeout:    5 * time.Second,
		}, MemoryStoreConfig: config.MemoryStoreConfig{
			DatabaseURL:          databaseURL,
			DatabaseMaxOpenConns: 4,
			DatabaseMaxIdleConns: 2,
			MemoryTopK:           5,
			MemoryContextLimit:   3,
			IndexingTimeout:      5 * time.Second,
		}, WebhookConfig: config.WebhookConfig{
			WebhookWorkerCount:    1,
			WebhookQueueSize:      8,
			WebhookEnqueueTimeout: 100 * time.Millisecond,
			WebhookHandlerTimeout: 3 * time.Second,
			WebhookDedupTTL:       time.Minute,
			WebhookDedupTimeout:   100 * time.Millisecond,
		}, HTTPServerConfig: config.HTTPServerConfig{
			HTTPReadHeaderTimeout: 5 * time.Second,
			HTTPIdleTimeout:       30 * time.Second,
			HTTPShutdownTimeout:   5 * time.Second,
		}, AssetPathsConfig: config.AssetPathsConfig{
			MessagesPath:     filepath.Join(configDir, "messages.ko.yml"),
			PromptsPath:      filepath.Join(configDir, "prompts.ko.yml"),
			UserTemplatesDir: filepath.Join(configDir, "user_templates"),
		}, GuardConfig: config.GuardConfig{
			GuardEnabled:   false,
			GuardCacheSize: 1000,
			GuardCacheTTL:  time.Hour,
		},
	})
	if err != nil {
		t.Fatalf("New() error = %v", err)
	}
	defer func() { _ = app.Close(context.Background()) }()

	server := httptest.NewServer(app.routes())
	defer server.Close()

	webhookBody := `{"text":"!질문 hello","room":"room-live","sender":"user","userId":"user-live","threadId":"101"}`
	reqBody := bytes.NewBufferString(webhookBody)
	req, err := http.NewRequest(http.MethodPost, server.URL+webhook.PathWebhook, reqBody)
	if err != nil {
		t.Fatalf("NewRequest() error = %v", err)
	}
	req.Header.Set(webhook.HeaderIrisToken, "webhook-secret")
	req.Header.Set(webhook.HeaderIrisMessageID, "mid-live-1")
	req.Header.Set("Content-Type", "application/json")
	signIrisWebhookTestRequest(req, "webhook-secret", webhookBody)
	resp, err := http.DefaultClient.Do(req)
	if err != nil {
		t.Fatalf("Do(webhook) error = %v", err)
	}
	defer resp.Body.Close()
	if resp.StatusCode != http.StatusOK {
		t.Fatalf("webhook status = %d, want %d", resp.StatusCode, http.StatusOK)
	}

	select {
	case reply := <-replyCh:
		if reply.Room != "room-live" || reply.Data != "e2e-answer" {
			t.Fatalf("reply = %#v", reply)
		}
	case replyErr := <-replyErrCh:
		t.Fatalf("Iris reply failed: %v", replyErr)
	case <-time.After(3 * time.Second):
		t.Fatal("timed out waiting for Iris /reply")
	}

	store, ok := app.sessionStore.(*session.Store)
	if !ok {
		t.Fatalf("sessionStore type = %T", app.sessionStore)
	}
	if err := store.AppendTurnPair(context.Background(), "room-other", "thread-other", "user-other", "p", "a", cliproxy.TokenUsage{}, ""); err != nil {
		t.Fatalf("AppendTurnPair() error = %v", err)
	}

	resetReq, err := http.NewRequest(http.MethodPost, server.URL+"/admin/sessions/reset", bytes.NewBufferString(`{"roomId":"room-other","threadId":"thread-other","userId":"user-other"}`))
	if err != nil {
		t.Fatalf("NewRequest(reset) error = %v", err)
	}
	resetReq.Header.Set(admin.HeaderAdminToken, "admin-secret")
	resetReq.Header.Set(admin.HeaderAdminUserID, "admin-user")
	resetResp, err := http.DefaultClient.Do(resetReq)
	if err != nil {
		t.Fatalf("Do(admin reset) error = %v", err)
	}
	defer resetResp.Body.Close()
	if resetResp.StatusCode != http.StatusOK {
		t.Fatalf("admin reset status = %d, want %d", resetResp.StatusCode, http.StatusOK)
	}

	loaded, err := store.Load(context.Background(), "room-other", "thread-other", "user-other")
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}
	if len(loaded.Turns) != 0 {
		t.Fatalf("loaded turns = %#v, want empty", loaded.Turns)
	}
}
