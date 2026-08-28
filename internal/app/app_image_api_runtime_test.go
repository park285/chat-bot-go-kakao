package app

import (
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestImagesAPIBackendIsRejectedBeforeProviderCalls(t *testing.T) {
	t.Parallel()

	var requests atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(http.ResponseWriter, *http.Request) {
		requests.Add(1)
	}))

	defer server.Close()

	cfg, client := newCLIProxyImageRuntimeTestSetup(server.URL)

	cfg.ImageGenerationBackend = config.ImageGenerationBackendImagesAPI

	runtime, err := buildImageRuntime(t.Context(), &botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.DiscardHandler),
	}, client)
	if err != nil {
		t.Fatalf("buildImageRuntime() error = %v", err)
	}

	_, err = runtime.ImageCreator.GenerateImage(t.Context(), "blue cube", "draw safely")
	if err == nil || !strings.Contains(err.Error(), "unsupported backend") {
		t.Fatalf("ImageCreator.GenerateImage() error = %v, want unsupported backend", err)
	}

	if got := requests.Load(); got != 0 {
		t.Fatalf("provider requests = %d, want 0", got)
	}
}
