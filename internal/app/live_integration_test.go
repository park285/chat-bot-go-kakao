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
	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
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

type liveMemoryStore struct{}

func (liveMemoryStore) Ping(context.Context) error { return nil }
func (liveMemoryStore) Close()                     {}
func (liveMemoryStore) ListByScope(context.Context, string, int) ([]memory.Record, error) {
	return nil, nil
}
func (liveMemoryStore) DeleteByID(context.Context, string) error { return nil }
func (liveMemoryStore) MigrateScope(context.Context, string, string) (memory.MigrationResult, error) {
	return memory.MigrationResult{}, nil
}

type liveMemoryClient struct{}

func (liveMemoryClient) Retrieve(context.Context, string, string, string) ([]memory.Hit, []memory.Record, error) {
	return nil, nil, nil
}

func (liveMemoryClient) Capture(context.Context, memory.CaptureInput) error { return nil }

type liveGenerator struct{}

func (liveGenerator) Complete(context.Context, []cliproxy.Message) (string, error) {
	return "e2e-answer", nil
}

type liveGuard struct{}

func (liveGuard) EnsureSafe(string) error { return nil }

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

	oldNewMemoryStore := newMemoryStore
	oldBuildBotService := buildBotService
	defer func() {
		newMemoryStore = oldNewMemoryStore
		buildBotService = oldBuildBotService
	}()

	newMemoryStore = func(context.Context, string, int, memory.StoreOptions, *slog.Logger) (appMemoryStore, error) {
		return liveMemoryStore{}, nil
	}
	buildBotService = func(ctx context.Context, cfg *config.Config, logger *slog.Logger, metrics *observability.Metrics, valkeyClient valkey.Client, _ appMemoryStore, msgProvider *messageprovider.Provider, promptStore *prompt.Store) (iris.MessageHandler, *iris.Client, error) {
		sessionStore := session.NewStore(valkeyClient, cfg.SessionTTL, cfg.SessionMaxTurns)
		irisClient := iris.NewClient(cfg.IrisBaseURL, cfg.IrisBotToken, logger, iris.ClientOptions{Transport: "http1"})
		service, err := bot.NewService(sessionStore, liveMemoryClient{}, liveGenerator{}, irisClient, liveGuard{}, msgProvider, promptStore, metrics, bot.Options{
			BaseContext:     ctx,
			IndexingTimeout: cfg.IndexingTimeout,
			IndexWorkers:    cfg.MemoryIndexWorkers,
			IndexQueueSize:  cfg.MemoryIndexQueueSize,
		}, logger)
		if err != nil {
			return nil, nil, err
		}
		return service, irisClient, nil
	}

	app, err := New(context.Background(), &config.Config{
		ServerPort:                  30001,
		LogLevel:                    slog.LevelInfo,
		OTelServiceName:             "chat-bot-go-kakao",
		OTelTraceSampleRatio:        0.1,
		AdminEnabled:                true,
		AdminToken:                  "admin-secret",
		IrisBaseURL:                 irisStub.URL,
		IrisWebhookToken:            "webhook-secret",
		IrisBotToken:                "bot-secret",
		IrisTransport:               "http1",
		CLIProxyBaseURL:             "http://example.com/v1",
		CLIProxyAPIKey:              "dummy",
		CLIProxyModel:               "dummy",
		GeminiAPIKey:                "dummy",
		GeminiIndexModel:            "gemini-3.1-flash-lite-preview",
		GeminiEmbeddingModel:        "gemini-embedding-2-preview",
		GeminiEmbeddingDim:          1536,
		ValkeyURL:                   valkeyURL,
		ValkeyDisableCache:          true,
		SessionTTL:                  24 * time.Hour,
		SessionMaxTurns:             12,
		DatabaseURL:                 "postgres://unused",
		MemoryTopK:                  5,
		MemoryMinScore:              0.25,
		MemoryContextLimit:          3,
		MemoryScoreSemanticWeight:   0.8,
		MemoryScoreImportanceWeight: 0.15,
		MemoryScoreFreshnessWeight:  0.05,
		MemoryFreshnessHalfLife:     30 * 24 * time.Hour,
		IndexingTimeout:             5 * time.Second,
		WebhookWorkerCount:          1,
		WebhookQueueSize:            8,
		WebhookEnqueueTimeout:       100 * time.Millisecond,
		WebhookHandlerTimeout:       3 * time.Second,
		WebhookDedupTTL:             time.Minute,
		WebhookDedupTimeout:         100 * time.Millisecond,
		HTTPReadHeaderTimeout:       5 * time.Second,
		HTTPIdleTimeout:             30 * time.Second,
		HTTPShutdownTimeout:         5 * time.Second,
		IrisClientTimeout:           3 * time.Second,
		IrisDialTimeout:             time.Second,
		IrisResponseHeaderTimeout:   2 * time.Second,
		CLIProxyTimeout:             5 * time.Second,
		GeminiTimeout:               5 * time.Second,
		MessagesPath:                "configs/messages.ko.yml",
		PromptsPath:                 "configs/prompts.ko.yml",
		GuardEnabled:                true,
		GuardThreshold:              0.65,
		GuardRulepacksDir:           "configs/rulepacks",
		GuardCacheSize:              1000,
		GuardCacheTTL:               time.Hour,
	})
	if err != nil {
		t.Fatalf("New() error = %v", err)
	}
	defer func() { _ = app.Close(context.Background()) }()

	server := httptest.NewServer(app.server.Handler)
	defer server.Close()

	reqBody := bytes.NewBufferString(`{"text":"!질문 hello","room":"room-live","sender":"user","userId":"user-live","threadId":"thread-live"}`)
	req, err := http.NewRequest(http.MethodPost, server.URL+iris.PathWebhook, reqBody)
	if err != nil {
		t.Fatalf("NewRequest() error = %v", err)
	}
	req.Header.Set(iris.HeaderIrisToken, "webhook-secret")
	req.Header.Set(iris.HeaderIrisMessageID, "mid-live-1")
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

	putReq, err := http.NewRequest(http.MethodPut, server.URL+"/admin/custom-prompt", bytes.NewBufferString(`{"roomId":"room-other","userId":"user-other","customPrompt":"다른 방도 관리"}`))
	if err != nil {
		t.Fatalf("NewRequest(PUT) error = %v", err)
	}
	putReq.Header.Set(admin.HeaderAdminToken, "admin-secret")
	putResp, err := http.DefaultClient.Do(putReq)
	if err != nil {
		t.Fatalf("Do(admin put) error = %v", err)
	}
	defer putResp.Body.Close()
	if putResp.StatusCode != http.StatusOK {
		t.Fatalf("admin put status = %d, want %d", putResp.StatusCode, http.StatusOK)
	}

	getReq, err := http.NewRequest(http.MethodGet, server.URL+"/admin/custom-prompt?roomId=room-other&userId=user-other", nil)
	if err != nil {
		t.Fatalf("NewRequest(GET) error = %v", err)
	}
	getReq.Header.Set(admin.HeaderAdminToken, "admin-secret")
	getResp, err := http.DefaultClient.Do(getReq)
	if err != nil {
		t.Fatalf("Do(admin get) error = %v", err)
	}
	defer getResp.Body.Close()
	if getResp.StatusCode != http.StatusOK {
		t.Fatalf("admin get status = %d, want %d", getResp.StatusCode, http.StatusOK)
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
