package app

import (
	"context"
	"errors"
	"log/slog"
	"path/filepath"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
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

func TestCLIProxyRequestTimeoutCoversLongestGenerationBudget(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		text, image, stream, want time.Duration
	}{
		{text: 60 * time.Second, image: 90 * time.Second, stream: 30 * time.Second, want: 90 * time.Second},
		{text: 120 * time.Second, image: 90 * time.Second, stream: 30 * time.Second, want: 120 * time.Second},
		// 운영 CLIPROXY_STREAM_TIMEOUT(600s)이 가장 길면 !질문 스트림이 클라이언트 상한에 먼저 끊기지 않아야 한다.
		{text: 180 * time.Second, image: 90 * time.Second, stream: 600 * time.Second, want: 600 * time.Second},
	} {
		if got := cliProxyRequestTimeout(tc.text, tc.image, tc.stream); got != tc.want {
			t.Fatalf("cliProxyRequestTimeout(%v, %v, %v) = %v, want %v", tc.text, tc.image, tc.stream, got, tc.want)
		}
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

// 구조화 출력 미지원 provider는 기동을 거절한다. 지원 provider는 질문 답변과 memoryv2 patch에 같은 generator를 쓴다.
func TestBuildBotRuntime_StructuredOutputsByChatCompletionsProvider(t *testing.T) {
	cases := []struct {
		name     string
		baseURL  string
		apiKey   string
		provider string
		model    string
		wantErr  bool
	}{
		{name: "moonshot", baseURL: "https://api.moonshot.ai", apiKey: "kimi-key", provider: "moonshot_chat_completions", model: "kimi-k2.6", wantErr: true},
		{name: "deepseek host auto-detect", baseURL: "https://api.deepseek.com", apiKey: "deepseek-key", provider: "", model: "deepseek-v4-flash-vision-exp"},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			setup := newBuildBotRuntimeTestSetup(t)

			setup.cfg.DrawEnabled = false

			draw := setup.cfg.WorkerProfile.Loaded.Profile.Workers["draw"]

			draw.Executor.Enabled = false
			setup.cfg.WorkerProfile.Loaded.Profile.Workers["draw"] = draw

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

			if tc.wantErr {
				if !errors.Is(err, errStructuredOutputsUnsupported) {
					t.Fatalf("buildBotRuntime() error = %v, want %v", err, errStructuredOutputsUnsupported)
				}

				return
			}

			if err != nil {
				t.Fatalf("buildBotRuntime() error = %v", err)
			}

			if runtime.Service == nil {
				t.Fatal("buildBotRuntime() service = nil")
			}
		})
	}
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
