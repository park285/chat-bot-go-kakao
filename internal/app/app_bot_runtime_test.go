package app

import (
	"context"
	"log/slog"
	"path/filepath"
	"reflect"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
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

	testutil.CloseOnCleanup(t, "clients.IrisClient.Close", clients.IrisClient.Close)

	if clients.IrisClient.InitError() != nil {
		t.Fatalf("IrisClient.InitError() = %v", clients.IrisClient.InitError())
	}
}

func TestBuildBotRuntime_StructuredOutputsByChatCompletionsProvider(t *testing.T) {
	cases := []struct {
		name        string
		baseURL     string
		apiKey      string
		provider    string
		model       string
		wantEnabled bool
	}{
		{name: "moonshot", baseURL: "https://api.moonshot.ai", apiKey: "kimi-key", provider: "moonshot_chat_completions", model: "kimi-k2.6", wantEnabled: false},
		{name: "deepseek host auto-detect", baseURL: "https://api.deepseek.com", apiKey: "deepseek-key", provider: "", model: "deepseek-v4-flash-vision-exp", wantEnabled: true},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			setup := newBuildBotRuntimeTestSetup(t)

			setup.cfg.PromptsStructuredOutputs = true
			setup.cfg.CLIProxyBaseURL = tc.baseURL
			setup.cfg.CLIProxyAPIKey = tc.apiKey
			setup.cfg.CLIProxyProvider = tc.provider
			setup.cfg.CLIProxyModel = tc.model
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
			promptDepsValue := serviceValue.FieldByName("servicePromptDeps")
			structuredOutputValue := promptDepsValue.FieldByName("structuredOutput")

			if got := structuredOutputValue.FieldByName("enabled").Bool(); got != tc.wantEnabled {
				t.Fatalf("structuredOutput.enabled = %v, want %v for %s provider", got, tc.wantEnabled, tc.name)
			}

			storeValue := reflect.ValueOf(setup.sessionStore).Elem()

			memoryV2Value := storeValue.FieldByName("memoryV2")
			if memoryV2Value.IsNil() {
				t.Fatal("memoryV2 = nil, want initialized runtime")
			}

			generatorValue := memoryV2Value.Elem().FieldByName("generator")
			if got := !generatorValue.IsNil(); got != tc.wantEnabled {
				t.Fatalf("memoryV2.generator enabled = %v, want %v for %s provider", got, tc.wantEnabled, tc.name)
			}
		})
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
		oldNewMetrics := newMetrics
		oldOpenQuotaPoolForBotInit := openQuotaPoolForBotInit
		oldOpenSessionMetadataRepo := openSessionMetadataRepo
		oldVerifyRequiredSchema := verifyRequiredSchema

		defer func() {
			createValkeyClient = oldCreateValkeyClient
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

		cfg := newBotHTTPTransportConfig(paths)

		cfg.ServerPort = 30001
		cfg.LogLevel = slog.LevelInfo
		cfg.LogDir = dir
		cfg.LogFile = defaultLogFileName
		cfg.LogMaxSizeMB = 5
		cfg.LogMaxBackups = 5
		cfg.LogMaxAgeDays = 30
		cfg.LogCompress = true
		cfg.ValkeyURL = testValkeyURL
		cfg.MetricsEnabled = true
		cfg.DatabaseURL = testUnavailablePostgresURL
		cfg.IrisBaseURL = "http://127.0.0.1:1"
		cfg.IrisBotToken = "stub-token"
		cfg.IrisWebhookToken = "webhook-token"
		cfg.HTTPTransports = []string{"h3"}
		cfg.HTTPReadHeaderTimeout = time.Second
		cfg.HTTPIdleTimeout = time.Second

		app, err := New(t.Context(), cfg)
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
