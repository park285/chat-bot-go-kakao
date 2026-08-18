package app

import (
	"bytes"
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
)

func TestBuildImageRuntime_FailsWhenQuotaDBMissing(t *testing.T) {
	t.Parallel()

	cfg := newBotHTTPTransportConfig(repoFilePaths{})

	cfg.ImageQuotaDaily = 5

	var logs bytes.Buffer

	_, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.NewTextHandler(&logs, nil)),
	}, nil)
	if err == nil {
		t.Fatal("buildImageRuntime() error = nil, want error for missing quota database")
	}

	logOutput := logs.String()

	for _, want := range []string{
		"image_quota_database_missing",
		"image_quota_daily=5",
	} {
		if !strings.Contains(logOutput, want) {
			t.Fatalf("buildImageRuntime() logs = %q, want substring %q", logOutput, want)
		}
	}
}

func TestBuildQuotaEnforcer_DisabledLimitNeedsNoDatabase(t *testing.T) {
	t.Parallel()

	cfg := newBotHTTPTransportConfig(repoFilePaths{})

	cfg.ImageQuotaDaily = 0

	enforcer, err := buildQuotaEnforcer(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.DiscardHandler),
	})
	if err != nil {
		t.Fatalf("buildQuotaEnforcer() error = %v", err)
	}

	if enforcer != nil {
		t.Fatalf("buildQuotaEnforcer() = %T, want nil for disabled quota", enforcer)
	}
}

func TestBuildImageRuntime_UsesInMemoryCoordinationStores(t *testing.T) {
	t.Parallel()

	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	cfg := newBotHTTPTransportConfig(repoFilePaths{})

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:          cfg,
		Logger:       slog.New(slog.DiscardHandler),
		ValkeyClient: valkeyEnv.client,
	}, nil)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	if _, ok := any(runtime.UserLocker).(*userlock.InMemoryLocker); !ok {
		t.Fatalf("UserLocker type = %T, want *userlock.InMemoryLocker", runtime.UserLocker)
	}
}

func TestBuildImageRuntime_UsesConfiguredCLIProxyImageCreator(t *testing.T) {
	t.Parallel()

	server := newCLIProxyImageGenerationServerWithCheck(t, func(t *testing.T, body map[string]any) {
		t.Helper()
		assertCLIProxyImageRequestSettings(t, body, "generate", "medium")
	})
	defer server.Close()

	cfg, client := newCLIProxyImageRuntimeTestSetup(server.URL)

	cfg.ImageGenerationQuality = "medium"

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.DiscardHandler),
	}, client)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	if runtime.ImageCreator == nil {
		t.Fatal("ImageCreator = nil, want CLIProxy-backed creator")
	}

	result, err := runtime.ImageCreator.GenerateImage(t.Context(), "blue cube", "draw safely")
	if err != nil {
		t.Fatalf("ImageCreator.GenerateImage() error = %v", err)
	}

	if result == nil {
		t.Fatal("ImageCreator.GenerateImage() result = nil")

		return
	}

	if result.MIMEType != appTestPNGMediaType {
		t.Fatalf("ImageCreator.GenerateImage().MIMEType = %q, want %q", result.MIMEType, appTestPNGMediaType)
	}

	if string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("ImageCreator.GenerateImage().ImageData = %q, want %q", string(result.ImageData), appTestCLIProxyImageData)
	}
}

func TestBuildImageRuntime_DisablesImageCreator(t *testing.T) {
	t.Parallel()

	cfg, client := newCLIProxyImageRuntimeTestSetup("http://proxy.example/v1")

	cfg.ImageGenerationEnabled = false

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.DiscardHandler),
	}, client)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	if runtime.ImageCreator != nil {
		t.Fatalf("ImageCreator = %T, want nil when image generation is disabled", runtime.ImageCreator)
	}
}

func TestBuildImageRuntime_RejectsIncompatibleCLIProxyProvider(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		baseURL  string
		provider string
	}{
		{
			name:     "explicit Google chat completions",
			baseURL:  "https://proxy.example/v1",
			provider: "google_chat_completions",
		},
		{
			name:    "auto-detected Google chat completions",
			baseURL: "https://generativelanguage.googleapis.com/v1beta/openai",
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			cfg, _ := newCLIProxyImageRuntimeTestSetup(test.baseURL)

			cfg.CLIProxyProvider = test.provider

			client := newCLIProxyImageRuntimeTestClient(cfg)

			_, err := buildImageRuntime(t.Context(), &botBuildInput{
				Cfg:    cfg,
				Logger: slog.New(slog.DiscardHandler),
			}, client)
			if err == nil || !strings.Contains(err.Error(), "CLIProxy Responses provider") {
				t.Fatalf("buildImageRuntime() error = %v, want incompatible provider rejection", err)
			}
		})
	}
}
