package app

import (
	"errors"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw/imagecreator"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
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

func TestCLIProxyImageGroundingUsesDedicatedTimeout(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeJSONRequestBody(t, r)
		if !isImageGroundingRequest(body) {
			t.Fatalf("request is not image grounding: %#v", body)
		}

		time.Sleep(75 * time.Millisecond)
		w.Header().Set("Content-Type", "application/json")

		testutil.WriteResponse(t, w, `{"id":"resp-ground","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"ws-1","type":"web_search_call","status":"completed","action":{"type":"search","query":"visual reference"}},{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"{\"visual_facts\":[\"grounded violet face\"],\"uncertainties\":[]}","annotations":[]}]}]}`)
	}))
	defer server.Close()

	cfg, primaryClient := newCLIProxyImageRuntimeTestSetup(server.URL)

	cfg.CLIProxyTimeout = 20 * time.Millisecond
	cfg.CLIProxyResponseHeaderTimeout = 20 * time.Millisecond
	cfg.ImageGroundingTimeout = 500 * time.Millisecond
	cfg.ImageGroundingHeaderTimeout = 500 * time.Millisecond

	creator, ok := buildCLIProxyImageCreator(&botBuildInput{Cfg: cfg, Logger: slog.New(slog.DiscardHandler)}, primaryClient).(*imagecreator.Creator)
	if !ok {
		t.Fatal("buildCLIProxyImageCreator() did not return cliproxy adapter")
	}

	prompt, err := creator.GroundPrompt(t.Context(), "draw subject")
	if err != nil {
		t.Fatalf("groundImagePrompt() error = %v", err)
	}

	if !strings.Contains(prompt, "grounded violet face") {
		t.Fatalf("groundImagePrompt() = %q, want dedicated-timeout response", prompt)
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

	result, err := adapter.GenerateImageEdit(t.Context(), &draw.DrawImageEditRequest{
		Prompt:            "인형을 더 많이 추가해줘",
		SystemInstruction: testDrawSafely,
		BaseImage:         types.ImageDownloadResult{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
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

	result, err := adapter.GenerateImageEdit(t.Context(), &draw.DrawImageEditRequest{
		Prompt:            "반복 편집 노이즈를 줄이고 배경을 밤하늘로 바꿔줘",
		SystemInstruction: testDrawSafely,
		BaseImage:         types.ImageDownloadResult{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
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

		testutil.WriteResponse(t, w, `{"error":{"message":"private-provider-message","type":"image_generation_user_error","code":"moderation_blocked"}}`)
	}))
	defer server.Close()

	client := cliproxy.NewClient(server.URL, "proxy-key", appTestImageModel, appTestImageModeration, 0.4, &cliproxy.ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})
	adapter := newTestCLIProxyImageCreator(client)

	_, err := adapter.GenerateImageEdit(t.Context(), &draw.DrawImageEditRequest{
		Prompt:            "피부를 깔끔하게 정리해줘",
		SystemInstruction: testDrawSafely,
		BaseImage:         types.ImageDownloadResult{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
	})
	if !errors.Is(err, draw.ErrImageGenerationRefused) {
		t.Fatalf("GenerateImageEdit() error = %v, want terminal draw.ErrImageGenerationRefused", err)
	}

	if strings.Contains(err.Error(), "private-provider-message") {
		t.Fatalf("GenerateImageEdit() leaked provider message: %v", err)
	}
}
