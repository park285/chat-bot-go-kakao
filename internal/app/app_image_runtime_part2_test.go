package app

import (
	"errors"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/ima2"
)

func TestBuildImageRuntime_AppliesConfiguredPrimaryTimeout(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		time.Sleep(500 * time.Millisecond)
		http.Error(w, "delayed", http.StatusGatewayTimeout)
	}))
	defer server.Close()

	cfg, client := newCLIProxyImageRuntimeTestSetup(server.URL)

	cfg.DrawPrimaryTimeout = 50 * time.Millisecond

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.DiscardHandler),
	}, client)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	startedAt := time.Now()

	_, err = runtime.ImageCreator.GenerateImage(t.Context(), "blue cube", testDrawSafely)
	if err == nil {
		t.Fatal("GenerateImage() error = nil, want configured primary timeout")
	}

	if elapsed := time.Since(startedAt); elapsed > 250*time.Millisecond {
		t.Fatalf("GenerateImage() elapsed = %v, want primary timeout near 50ms", elapsed)
	}
}

func TestCLIProxyImageCreatorEditUsesMultipartImagesEndpoint(t *testing.T) {
	t.Parallel()

	server := newCLIProxyImageEditServer(t, "인형을 더 많이 추가해줘")
	defer server.Close()

	client := cliproxy.NewClient(server.URL, "proxy-key", appTestImageModel, appTestImageModeration, 0.4, &cliproxy.ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})
	adapter := newTestCLIProxyImageCreator(client)

	result, err := adapter.GenerateImageEdit(t.Context(), &bot.DrawImageEditRequest{
		Prompt:            "인형을 더 많이 추가해줘",
		SystemInstruction: testDrawSafely,
		BaseImage:         bot.DrawImageBlob{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
	})
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if result == nil || string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("GenerateImageEdit() result = %#v, want edited image data", result)
	}
}

func TestCLIProxyImageCreatorRefreshStillEditsReferenceImage(t *testing.T) {
	t.Parallel()

	server := newCLIProxyImageEditServer(t, "반복 편집 노이즈를 줄이고 배경을 밤하늘로 바꿔줘")
	defer server.Close()

	client := cliproxy.NewClient(server.URL, "proxy-key", appTestImageModel, appTestImageModeration, 0.4, &cliproxy.ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})
	adapter := newTestCLIProxyImageCreator(client)

	result, err := adapter.GenerateImageEdit(t.Context(), &bot.DrawImageEditRequest{
		Prompt:            "반복 편집 노이즈를 줄이고 배경을 밤하늘로 바꿔줘",
		SystemInstruction: testDrawSafely,
		BaseImage:         bot.DrawImageBlob{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
		Refresh:           true,
	})
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if result == nil || string(result.ImageData) != appTestCLIProxyImageData {
		t.Fatalf("GenerateImageEdit() result = %#v, want edited image data", result)
	}
}

func TestCLIProxyImageCreatorEditMapsModerationRefusal(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusBadRequest)

		_, _ = w.Write([]byte(`{"error":{"message":"private-provider-message","type":"image_generation_user_error","code":"moderation_blocked"}}`))
	}))
	defer server.Close()

	client := cliproxy.NewClient(server.URL, "proxy-key", appTestImageModel, appTestImageModeration, 0.4, &cliproxy.ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})
	adapter := newTestCLIProxyImageCreator(client)

	_, err := adapter.GenerateImageEdit(t.Context(), &bot.DrawImageEditRequest{
		Prompt:            "피부를 깔끔하게 정리해줘",
		SystemInstruction: testDrawSafely,
		BaseImage:         bot.DrawImageBlob{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
	})
	if !errors.Is(err, draw.ErrImageGenerationRefused) {
		t.Fatalf("GenerateImageEdit() error = %v, want terminal draw.ErrImageGenerationRefused", err)
	}

	if strings.Contains(err.Error(), "private-provider-message") {
		t.Fatalf("GenerateImageEdit() leaked provider message: %v", err)
	}
}

func TestIMA2ImageCreatorMapsSafetyRefusal(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusUnprocessableEntity)

		_, _ = w.Write([]byte(`{"error":"private-provider-message","code":"SAFETY_REFUSAL"}`))
	}))
	defer server.Close()

	adapter := &ima2ImageCreatorAdapter{client: ima2.NewClient(ima2.Config{ServerURL: server.URL})}
	_, err := adapter.GenerateImage(t.Context(), "blocked", testDrawSafely)

	if !errors.Is(err, draw.ErrImageGenerationRefused) {
		t.Fatalf("GenerateImage() error = %v, want draw.ErrImageGenerationRefused", err)
	}

	if strings.Contains(err.Error(), "private-provider-message") {
		t.Fatalf("GenerateImage() leaked provider message: %v", err)
	}
}

func TestWithVisibleTextContractDoesNotDuplicateExistingContract(t *testing.T) {
	t.Parallel()

	prompt := "Latest edit\n\nVisible text contract:\n- Preserve exact text."
	result := withVisibleTextContract(prompt)

	if count := strings.Count(result, "Visible text contract:"); count != 1 {
		t.Fatalf("visible text contract count = %d, want 1; prompt=%q", count, result)
	}
}
