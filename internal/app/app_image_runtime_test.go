package app

import (
	"bytes"
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
)

func TestBuildImageRuntime_FailsWhenQuotaDBMissingAndNotFailOpen(t *testing.T) {
	t.Parallel()

	cfg := newMemoryHTTPTransportConfig(repoFilePaths{})

	cfg.ImageQuotaDaily = 5
	cfg.ImageQuotaFailOpen = false

	var logs bytes.Buffer

	_, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.NewTextHandler(&logs, nil)),
	}, nil)
	if err == nil {
		t.Fatal("buildImageRuntime() error = nil, want error for missing DB with failOpen=false")
	}

	logOutput := logs.String()

	for _, want := range []string{
		"image_quota_database_missing",
		"image_quota_daily=5",
		"image_quota_fail_open=false",
	} {
		if !strings.Contains(logOutput, want) {
			t.Fatalf("buildImageRuntime() logs = %q, want substring %q", logOutput, want)
		}
	}
}

func TestBuildImageRuntime_UsesUnavailableQuotaEnforcerWhenQuotaDBMissingAndFailOpen(t *testing.T) {
	t.Parallel()

	cfg := newMemoryHTTPTransportConfig(repoFilePaths{})

	cfg.ImageQuotaDaily = 5
	cfg.ImageQuotaFailOpen = true

	var logs bytes.Buffer

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.NewTextHandler(&logs, nil)),
	}, nil)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v, want nil for failOpen=true", err)
	}

	if runtime.QuotaEnforcer == nil {
		t.Fatal("QuotaEnforcer = nil, want unavailable enforcer")
	}

	// failOpen=true이므로 unavailable enforcer가 생성 함수를 통과시킨다.
	result, _, execErr := runtime.QuotaEnforcer.Execute(t.Context(), "user-1", func() (*bot.DrawImageResult, error) {
		return &bot.DrawImageResult{Text: "ok"}, nil
	})
	if execErr != nil {
		t.Fatalf("Execute() error = %v, want nil for failOpen", execErr)
	}

	if result == nil || result.Text != "ok" {
		t.Fatalf("Execute() result = %v, want text=ok", result)
	}
}

func TestBuildImageRuntime_UsesInMemoryCoordinationStores(t *testing.T) {
	t.Parallel()

	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	cfg := newMemoryHTTPTransportConfig(repoFilePaths{})

	cfg.ImageQuotaFailOpen = true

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
