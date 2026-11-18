package app

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"testing/synctest"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/openaicompat"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/openaicompattest"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestBuildImageRuntime_FailsWhenQuotaDBMissing(t *testing.T) {
	t.Parallel()

	cfg, client := newOpenAIImageRuntimeTestSetup(t, "http://proxy.example/v1")

	cfg.ImageQuotaDaily = 5

	var logs bytes.Buffer

	_, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.NewTextHandler(&logs, nil)),
	}, newTestOpenAIImageCreator(client))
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

	if enforcer == nil || enforcer.Limit() != 0 {
		t.Fatalf("buildQuotaEnforcer() = %T, want durable operations with disabled quota", enforcer)
	}
}

func TestBuildImageRuntime_UsesInMemoryCoordinationStores(t *testing.T) {
	t.Parallel()

	valkeyEnv := newTestValkeyClient(t)
	t.Cleanup(valkeyEnv.cleanup)

	cfg, client := newOpenAIImageRuntimeTestSetup(t, "http://proxy.example/v1")

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:          cfg,
		Logger:       slog.New(slog.DiscardHandler),
		ValkeyClient: valkeyEnv.client,
	}, newTestOpenAIImageCreator(client))
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	if _, ok := any(runtime.UserLocker).(*userlock.InMemoryLocker); !ok {
		t.Fatalf("UserLocker type = %T, want *userlock.InMemoryLocker", runtime.UserLocker)
	}
}

func TestBuildImageRuntime_UsesConfiguredOpenAIImageCreator(t *testing.T) {
	t.Parallel()

	server := newOpenAIImageGenerationServerWithCheck(t, func(t *testing.T, body map[string]any) {
		t.Helper()
		assertOpenAIImageRequestSettings(t, body, "generate", appTestImageQuality)
	})
	defer server.Close()

	cfg, client := newOpenAIImageRuntimeTestSetup(t, server.URL+"/v1")

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:          cfg,
		Logger:       slog.New(slog.DiscardHandler),
		ValkeyClient: testutil.NewValkeyClient(t),
	}, newTestOpenAIImageCreator(client))
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	if runtime.ImageCreator == nil {
		t.Fatal("ImageCreator = nil, want OpenAI-backed creator")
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

	if string(result.ImageData) != appTestOpenAIImageData {
		t.Fatalf("ImageCreator.GenerateImage().ImageData = %q, want %q", string(result.ImageData), appTestOpenAIImageData)
	}
}

func TestBuildImageRuntime_RequiresImageCreator(t *testing.T) {
	t.Parallel()

	cfg, _ := newOpenAIImageRuntimeTestSetup(t, "http://proxy.example/v1")

	_, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.DiscardHandler),
	}, nil)
	if err == nil || !strings.Contains(err.Error(), "OpenAI Responses provider") {
		t.Fatalf("buildImageRuntime() error = %v, want missing image provider rejection", err)
	}
}

func TestBuildImageRuntime_DisabledDrawAllowsDeepSeekWithoutImageBackend(t *testing.T) {
	t.Parallel()

	cfg, _ := newOpenAIImageRuntimeTestSetup(t, "http://proxy.example/v1")

	cfg.DrawEnabled = false
	cfg.OpenAIAPIKey = ""
	cfg.ImageQuotaDaily = 50

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg: cfg, Logger: slog.New(slog.DiscardHandler), ValkeyClient: testutil.NewValkeyClient(t),
	}, nil)
	if err != nil {
		t.Fatalf("disabled draw requires image backend or quota storage: %v", err)
	}

	if runtime.ImageCreator != nil || runtime.QuotaEnforcer != nil {
		t.Fatal("disabled draw constructed image generation or quota admission")
	}

	if runtime.ObservedStore == nil || runtime.UserLocker == nil {
		t.Fatal("disabling draw removed shared image context or user coordination")
	}
}

type waitForImageDeadline struct{}

func (waitForImageDeadline) GenerateImage(ctx context.Context, _, _ string) (*draw.DrawImageResult, error) {
	<-ctx.Done()

	return nil, ctx.Err()
}

func TestBuildImageRuntime_AppliesConfiguredPrimaryTimeout(t *testing.T) {
	t.Parallel()

	cfg := &config.Config{DrawEnabled: true, DrawPrimaryTimeout: 50 * time.Millisecond}

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:          cfg,
		Logger:       slog.New(slog.DiscardHandler),
		ValkeyClient: testutil.NewValkeyClient(t),
	}, waitForImageDeadline{})
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	synctest.Test(t, func(t *testing.T) {
		startedAt := time.Now()

		_, err := runtime.ImageCreator.GenerateImage(t.Context(), "blue cube", testDrawSafely)
		if !errors.Is(err, context.DeadlineExceeded) {
			t.Fatalf("GenerateImage() error = %v, want primary deadline exceeded", err)
		}

		if elapsed := time.Since(startedAt); elapsed != cfg.DrawPrimaryTimeout {
			t.Fatalf("GenerateImage() elapsed = %v, want %v", elapsed, cfg.DrawPrimaryTimeout)
		}
	})
}

func TestOpenAIImageCreatorEditUsesMultipartImagesEndpoint(t *testing.T) {
	t.Parallel()

	server := newOpenAIImageEditServer(t, "인형을 더 많이 추가해줘")
	defer server.Close()

	client := openaicompattest.NewClient(t, server.URL+"/v1", "proxy-key", appTestImageModel, appTestImageModeration, &openaicompat.ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})

	adapter := newTestOpenAIImageCreator(client)

	result, err := adapter.GenerateImageEdit(t.Context(), &draw.DrawImageEditRequest{
		Prompt:            "인형을 더 많이 추가해줘",
		SystemInstruction: testDrawSafely,
		BaseImage:         types.ImageDownloadResult{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
	})
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if result == nil || string(result.ImageData) != appTestOpenAIImageData {
		t.Fatalf("GenerateImageEdit() result = %#v, want edited image data", result)
	}
}

func TestOpenAIImageCreatorRefreshStillEditsReferenceImage(t *testing.T) {
	t.Parallel()

	server := newOpenAIImageEditServer(t, "반복 편집 노이즈를 줄이고 배경을 밤하늘로 바꿔줘")
	defer server.Close()

	client := openaicompattest.NewClient(t, server.URL+"/v1", "proxy-key", appTestImageModel, appTestImageModeration, &openaicompat.ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})

	adapter := newTestOpenAIImageCreator(client)

	result, err := adapter.GenerateImageEdit(t.Context(), &draw.DrawImageEditRequest{
		Prompt:            "반복 편집 노이즈를 줄이고 배경을 밤하늘로 바꿔줘",
		SystemInstruction: testDrawSafely,
		BaseImage:         types.ImageDownloadResult{Data: []byte("previous-image"), MIMEType: appTestPNGMediaType},
		Refresh:           true,
	})
	if err != nil {
		t.Fatalf("GenerateImageEdit() error = %v", err)
	}

	if result == nil || string(result.ImageData) != appTestOpenAIImageData {
		t.Fatalf("GenerateImageEdit() result = %#v, want edited image data", result)
	}
}

func TestOpenAIImageCreatorEditMapsModerationRefusal(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusBadRequest)

		testutil.WriteResponse(t, w, `{"error":{"message":"private-provider-message","type":"image_generation_user_error","code":"moderation_blocked"}}`)
	}))
	defer server.Close()

	client := openaicompattest.NewClient(t, server.URL+"/v1", "proxy-key", appTestImageModel, appTestImageModeration, &openaicompat.ClientOptions{
		Timeout:        time.Second,
		BreakerEnabled: false,
	})

	adapter := newTestOpenAIImageCreator(client)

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
