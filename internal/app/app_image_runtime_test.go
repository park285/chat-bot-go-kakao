package app

import (
	"bytes"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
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
		assertCLIProxyImageRequestSettings(t, body, "generate")
	})
	defer server.Close()

	cfg, client := newCLIProxyImageRuntimeTestSetup(server.URL)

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

func TestBuildImageRuntime_UsesConfiguredIMA2ImageCreator(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != "/api/generate" {
			t.Fatalf("path = %q, want /api/generate", r.URL.Path)
		}

		body := decodeJSONRequestBody(t, r)

		for field, want := range map[string]any{
			"quality":   "high",
			"size":      appTestImageSize,
			"provider":  "oauth",
			"grounding": "force",
			"mode":      "direct",
		} {
			if got := body[field]; got != want {
				t.Fatalf("%s = %#v, want %#v", field, got, want)
			}
		}

		prompt, ok := body["prompt"].(string)
		if !ok || !strings.Contains(prompt, "blue cube") || !strings.Contains(prompt, "Visible text contract") {
			t.Fatalf("prompt = %#v, want user prompt plus visible-text contract", body["prompt"])
		}

		if strings.Contains(prompt, "ignored system instruction") {
			t.Fatalf("prompt = %q, IMA2 direct path must not include Responses orchestration instructions", prompt)
		}

		w.Header().Set("Content-Type", "application/json")

		_, _ = w.Write([]byte(`{"image":"data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+a7W0AAAAASUVORK5CYII="}`))
	}))
	defer server.Close()

	cfg, _ := newCLIProxyImageRuntimeTestSetup("http://proxy.invalid/v1")

	cfg.ImageGenerationBackend = config.ImageGenerationBackendIMA2
	cfg.IMA2ServerURL = server.URL

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.DiscardHandler),
	}, nil)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	result, err := runtime.ImageCreator.GenerateImage(t.Context(), "blue cube", "ignored system instruction")
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if result == nil || result.MIMEType != appTestPNGMediaType || len(result.ImageData) == 0 {
		t.Fatalf("GenerateImage() result = %#v, want IMA2 image", result)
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
