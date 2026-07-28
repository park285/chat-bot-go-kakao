package app

import (
	"log/slog"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func newBuildBotRuntimeTestSetup(t *testing.T) buildBotRuntimeTestSetup {
	t.Helper()

	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	dir := t.TempDir()
	paths := writeRepoFiles(t, dir)

	cfg := newBotHTTPTransportConfig(paths)

	cfg.IrisBaseURL = "http://iris.example"
	cfg.IrisBotToken = testIrisBotToken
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
		sessionStore:  session.NewStore(valkeyEnv.client, time.Hour),
		valkeyClient:  valkeyEnv.client,
	}
}

func buildBotRuntimeForTest(t *testing.T) builtBotRuntime {
	t.Helper()

	setup := newBuildBotRuntimeTestSetup(t)

	runtime, err := buildBotRuntime(t.Context(), &botBuildInput{
		Cfg:               setup.cfg,
		Logger:            slog.New(slog.DiscardHandler),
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
