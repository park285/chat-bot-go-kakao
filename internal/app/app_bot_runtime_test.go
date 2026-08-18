package app

import (
	"context"
	"log/slog"
	"path/filepath"
	"reflect"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
)

func TestBuildBotRuntime_ReturnsServiceAndClients(t *testing.T) {
	t.Parallel()

	runtime := buildBotRuntimeForTest(t)

	if runtime.Handler == nil || runtime.Service == nil || runtime.IrisClient == nil {
		t.Fatalf("runtime = %#v", runtime)
	}
}

func TestBuildBotRuntime_UsesDedicatedImageVisionTimeout(t *testing.T) {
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

	value := reflect.ValueOf(runtime.Service).Elem()

	if got := time.Duration(value.FieldByName("generationTimeout").Int()); got != setup.cfg.CLIProxyTimeout {
		t.Fatalf("generationTimeout = %v, want %v", got, setup.cfg.CLIProxyTimeout)
	}

	if got := time.Duration(value.FieldByName("imageVisionTimeout").Int()); got != setup.cfg.ImageVisionTimeout {
		t.Fatalf("imageVisionTimeout = %v, want %v", got, setup.cfg.ImageVisionTimeout)
	}

	if got := time.Duration(value.FieldByName("imageVisionMinBudget").Int()); got != setup.cfg.ImageVisionMinBudget {
		t.Fatalf("imageVisionMinBudget = %v, want %v", got, setup.cfg.ImageVisionMinBudget)
	}
}

func TestCLIProxyRequestTimeoutUsesLongerImageBudgetWithoutChangingTextGenerationTimeout(t *testing.T) {
	t.Parallel()

	if got := cliProxyRequestTimeout(60*time.Second, 90*time.Second); got != 90*time.Second {
		t.Fatalf("cliProxyRequestTimeout() = %v, want 90s", got)
	}

	if got := cliProxyRequestTimeout(120*time.Second, 90*time.Second); got != 120*time.Second {
		t.Fatalf("cliProxyRequestTimeout() = %v, want 120s", got)
	}
}

func TestIrisTransportH3PassesTransportToSDK(t *testing.T) {
	setup := newBuildBotRuntimeTestSetup(t)
	certFile, _, _ := writeLocalhostTestCert(t)

	setup.cfg.IrisBaseURL = "https://iris.example:31001"
	setup.cfg.IrisTransport = "h3"
	setup.cfg.IrisH3CACertFile = certFile
	setup.cfg.IrisH3ServerName = "iris.example"

	clients, err := buildBoundaryClients(t.Context(), &botBuildInput{
		Cfg:          setup.cfg,
		Logger:       slog.New(slog.DiscardHandler),
		Metrics:      observability.NewMetrics(),
		ValkeyClient: setup.valkeyClient,
	})
	if err != nil {
		t.Fatalf("buildBoundaryClients() error = %v", err)
	}

	t.Cleanup(func() { _ = clients.IrisClient.Close() })

	if clients.IrisClient.InitError() != nil {
		t.Fatalf("IrisClient.InitError() = %v", clients.IrisClient.InitError())
	}
}

func TestBuildBotRuntime_DisablesStrictStructuredOutputsForMoonshot(t *testing.T) {
	setup := newBuildBotRuntimeTestSetup(t)

	setup.cfg.PromptsStructuredOutputs = true
	setup.cfg.CLIProxyBaseURL = "https://api.moonshot.ai"
	setup.cfg.CLIProxyAPIKey = "kimi-key"
	setup.cfg.CLIProxyProvider = "moonshot_chat_completions"
	setup.cfg.CLIProxyModel = "kimi-k2.6"
	setup.cfg.WebSearchMode = config.WebSearchModeDisabled
	setup.cfg.ResponseSchemaDir = filepath.Join("..", "..", "configs", "schemas")
	setup.cfg.UILabelsPath = filepath.Join("..", "..", "configs", "ui_labels.yml")
	setup.cfg.ResponseRendererPath = filepath.Join("..", "..", "configs", "response_renderer.yml")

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

	serviceValue := reflect.ValueOf(runtime.Service).Elem()
	featureDepsValue := serviceValue.FieldByName("serviceFeatureDeps").Elem()
	structuredOutputValue := featureDepsValue.FieldByName("structuredOutput")

	if structuredOutputValue.FieldByName("enabled").Bool() {
		t.Fatal("structuredOutput.enabled = true, want false for moonshot provider")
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
		oldOpenQuotaPoolForBotInit := openQuotaPoolForBotInit
		oldOpenSessionMetadataRepo := openSessionMetadataRepo
		oldVerifyRequiredSchema := verifyRequiredSchema

		defer func() {
			createValkeyClient = oldCreateValkeyClient
			buildBotRuntimeForApp = oldBuildBotRuntimeForApp
			newMetrics = oldNewMetrics
			openQuotaPoolForBotInit = oldOpenQuotaPoolForBotInit
			openSessionMetadataRepo = oldOpenSessionMetadataRepo
			verifyRequiredSchema = oldVerifyRequiredSchema
		}()

		newMetrics = observability.NewMetrics
		createValkeyClient = func(string, bool) (valkey.Client, error) { return valkeyEnv.client, nil }
		openQuotaPoolForBotInit = func(ctx context.Context, _ string, _ *config.Config, _ *slog.Logger) (*pgxpool.Pool, error) {
			return pgxpool.New(ctx, testUnavailablePostgresURL)
		}
		openSessionMetadataRepo = newStubSessionMetadataRepoOpener(t)
		verifyRequiredSchema = func(context.Context, dbmigrate.Queryer) error { return nil }
		buildBotRuntimeForApp = func(context.Context, *botBuildInput) (builtBotRuntime, error) {
			return builtBotRuntime{
				Handler:    stubMessageHandler{},
				IrisClient: iris.NewH2CClient("http://127.0.0.1:1", "stub-token", iris.WithTransport("http1")),
			}, nil
		}

		app, err := New(t.Context(), &config.Config{ServerPort: 30001, LogLevel: slog.LevelInfo, LogDir: dir, LogFile: defaultLogFileName, LogMaxSizeMB: 5, LogMaxBackups: 5, LogMaxAgeDays: 30, LogCompress: true, ValkeyURL: testValkeyURL, ObservabilityConfig: config.ObservabilityConfig{MetricsEnabled: true}, IrisConfig: config.IrisConfig{IrisWebhookToken: "webhook-token"}, DatabaseConfig: config.DatabaseConfig{DatabaseURL: testUnavailablePostgresURL}, WebhookConfig: config.WebhookConfig{WebhookWorkerCount: 1, WebhookQueueSize: 1, WebhookEnqueueTimeout: time.Millisecond, WebhookHandlerTimeout: time.Millisecond, WebhookDedupTTL: time.Second, WebhookDedupTimeout: time.Millisecond}, HTTPServerConfig: config.HTTPServerConfig{HTTPTransports: []string{"h3"}, HTTPReadHeaderTimeout: time.Second, HTTPIdleTimeout: time.Second}, AssetPathsConfig: config.AssetPathsConfig{MessagesPath: paths.messagesPath, PromptsPath: paths.promptsPath, PersonasPath: paths.personasPath, UserTemplatesDir: paths.userTemplatesDir}})
		if err != nil {
			t.Fatalf("New() error = %v", err)
		}

		defer func() {
			if closeErr := app.Close(t.Context()); closeErr != nil {
				t.Fatalf("app.Close() error = %v", closeErr)
			}
		}()

		if app == nil || app.webhook == nil || app.metrics == nil {
			t.Fatalf("app = %#v", app)
		}
	})
}
