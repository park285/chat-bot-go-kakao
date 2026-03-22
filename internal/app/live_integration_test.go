//go:build integration

package app

import (
	"bytes"
	"context"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"os"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/memoryhttp"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	iris "github.com/park285/llm-kakao-bots/shared-go/pkg/iris"
	"github.com/park285/llm-kakao-bots/shared-go/pkg/iris/webhook"
	"github.com/valkey-io/valkey-go"
)

type liveHandler struct {
	replyClient *iris.H2CClient
}

func (h liveHandler) HandleMessage(ctx context.Context, msg *webhook.Message) {
	if h.replyClient == nil || msg == nil {
		return
	}
	var opts []iris.SendOption
	if msg.JSON != nil && msg.JSON.ThreadID != nil && *msg.JSON.ThreadID != "" {
		opts = append(opts, iris.WithThreadID(*msg.JSON.ThreadID))
	}
	_ = h.replyClient.SendMessage(ctx, msg.Room, "e2e-answer", opts...)
}

func TestLiveIntegrationWebhookAndAdminCrossRoomFlow(t *testing.T) {
	if os.Getenv("CHATBOT_LIVE_E2E") != "1" {
		t.Skip("set CHATBOT_LIVE_E2E=1 to run live integration E2E")
	}

	valkeyURL := os.Getenv("VALKEY_URL")
	if valkeyURL == "" {
		valkeyURL = "redis://127.0.0.1:6379/0"
	}

	replyCh := make(chan iris.ReplyRequest, 1)
	irisStub := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReady:
			w.WriteHeader(http.StatusOK)
		case iris.PathReply:
			var req iris.ReplyRequest
			if err := jsonx.NewDecoder(r.Body).Decode(&req); err != nil {
				t.Fatalf("Decode reply: %v", err)
			}
			replyCh <- req
			w.WriteHeader(http.StatusNoContent)
		default:
			http.NotFound(w, r)
		}
	}))
	defer irisStub.Close()

	oldBuildBotService := buildBotService
	defer func() {
		buildBotService = oldBuildBotService
	}()

	buildBotService = func(ctx context.Context, cfg *config.Config, logger *slog.Logger, metrics *observability.Metrics, valkeyClient valkey.Client, sessionStore *session.Store, msgProvider *messageprovider.Provider, promptStore *prompt.Store) (webhook.MessageHandler, *iris.H2CClient, *memoryhttp.Client, error) {
		irisClient := iris.NewH2CClient(cfg.IrisBaseURL, cfg.IrisBotToken, iris.WithTransport("http1"), iris.WithLogger(logger))
		memoryClient := memoryhttp.NewClient(cfg.MemoryServiceBaseURL, cfg.MemoryServiceToken, memoryhttp.ClientOptions{Timeout: cfg.MemoryServiceTimeout, Logger: logger})
		return liveHandler{replyClient: irisClient}, irisClient, memoryClient, nil
	}

	app, err := New(context.Background(), &config.Config{
		ServerPort:                    30001,
		LogLevel:                      slog.LevelInfo,
		LogFormat:                     "json",
		LogDir:                        t.TempDir(),
		LogFile:                       "live-e2e.log",
		OTelServiceName:               "chat-bot-go-kakao",
		OTelTraceSampleRatio:          0.1,
		MetricsEnabled:                true,
		AdminEnabled:                  true,
		AdminToken:                    "admin-secret",
		AdminUserIDs:                  []string{"admin-user"},
		AdminRateLimit:                10,
		AdminRateWindow:               time.Minute,
		AdminAuditMaxEntries:          100,
		AdminAuditRetention:           24 * time.Hour,
		IrisBaseURL:                   irisStub.URL,
		IrisWebhookToken:              "webhook-secret",
		IrisBotToken:                  "bot-secret",
		IrisTransport:                 "http1",
		CLIProxyBaseURL:               "http://example.com/v1",
		CLIProxyAPIKey:                "dummy",
		CLIProxyModel:                 "dummy",
		GeminiAPIKey:                  "dummy",
		GeminiIndexModel:              "gemini-3.1-flash-lite-preview",
		GeminiEmbeddingModel:          "gemini-embedding-2-preview",
		GeminiEmbeddingDim:            1536,
		ValkeyURL:                     valkeyURL,
		ValkeyDisableCache:            true,
		ReadyCacheTTL:                 time.Second,
		SessionTTL:                    24 * time.Hour,
		SessionMaxTurns:               12,
		MemoryServiceBaseURL:          irisStub.URL,
		MemoryServiceToken:            "memory-token",
		MemoryServiceTimeout:          3 * time.Second,
		MemoryCaptureStreamKey:        "chatbot:memory:capture",
		MemoryCaptureDLQStreamKey:     "chatbot:memory:capture:dlq",
		MemoryCaptureConsumerGroup:    "memory-service",
		MemoryCaptureConsumerCount:    1,
		MemoryCaptureMaxRetries:       5,
		MemoryCaptureClaimIdle:        time.Minute,
		MemoryTopK:                    5,
		MemoryMinScore:                0.25,
		MemoryContextLimit:            3,
		MemoryScoreSemanticWeight:     0.8,
		MemoryScoreImportanceWeight:   0.15,
		MemoryScoreFreshnessWeight:    0.05,
		MemoryFreshnessHalfLife:       30 * 24 * time.Hour,
		IndexingTimeout:               5 * time.Second,
		WebhookWorkerCount:            1,
		WebhookQueueSize:              8,
		WebhookEnqueueTimeout:         100 * time.Millisecond,
		WebhookHandlerTimeout:         3 * time.Second,
		WebhookDedupTTL:               time.Minute,
		WebhookDedupTimeout:           100 * time.Millisecond,
		HTTPReadHeaderTimeout:         5 * time.Second,
		HTTPIdleTimeout:               30 * time.Second,
		HTTPShutdownTimeout:           5 * time.Second,
		IrisClientTimeout:             3 * time.Second,
		IrisDialTimeout:               time.Second,
		IrisResponseHeaderTimeout:     2 * time.Second,
		IrisIdleConnTimeout:           90 * time.Second,
		IrisMaxIdleConns:              10,
		IrisMaxIdleConnsPerHost:       10,
		CLIProxyTimeout:               5 * time.Second,
		CLIProxyDialTimeout:           time.Second,
		CLIProxyResponseHeaderTimeout: 2 * time.Second,
		CLIProxyIdleConnTimeout:       90 * time.Second,
		CLIProxyMaxIdleConns:          10,
		CLIProxyMaxIdleConnsPerHost:   10,
		CLIProxyBreakerEnabled:        false,
		GeminiTimeout:                 5 * time.Second,
		MessagesPath:                  "configs/messages.ko.yml",
		PromptsPath:                   "configs/prompts.ko.yml",
		GuardEnabled:                  false,
		GuardThreshold:                0.65,
		GuardCacheSize:                1000,
		GuardCacheTTL:                 time.Hour,
	})
	if err != nil {
		t.Fatalf("New() error = %v", err)
	}
	defer func() { _ = app.Close(context.Background()) }()

	server := httptest.NewServer(app.server.Handler)
	defer server.Close()

	reqBody := bytes.NewBufferString(`{"text":"!질문 hello","room":"room-live","sender":"user","userId":"user-live","threadId":"thread-live"}`)
	req, err := http.NewRequest(http.MethodPost, server.URL+webhook.PathWebhook, reqBody)
	if err != nil {
		t.Fatalf("NewRequest() error = %v", err)
	}
	req.Header.Set(webhook.HeaderIrisToken, "webhook-secret")
	req.Header.Set(webhook.HeaderIrisMessageID, "mid-live-1")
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
	case <-time.After(3 * time.Second):
		t.Fatal("timed out waiting for Iris /reply")
	}

	store, ok := app.sessionStore.(*session.Store)
	if !ok {
		t.Fatalf("sessionStore type = %T", app.sessionStore)
	}
	if err := store.AppendTurnPair(context.Background(), "room-other", "thread-other", "user-other", "p", "a"); err != nil {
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
