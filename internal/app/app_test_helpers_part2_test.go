package app

import (
	"io"
	"log/slog"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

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
