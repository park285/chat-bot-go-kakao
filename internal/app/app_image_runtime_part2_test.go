package app

import (
	"log/slog"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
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

func TestCLIProxyImageCreatorEditOmitsUnsupportedInputFidelity(t *testing.T) {
	t.Parallel()

	server := newCLIProxyImageEditPayloadServer(t, assertCLIProxyImageEditPayloadOmitsInputFidelity)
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

	server := newCLIProxyImageEditPayloadServer(t, assertCLIProxyImageEditPayloadOmitsInputFidelity)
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
