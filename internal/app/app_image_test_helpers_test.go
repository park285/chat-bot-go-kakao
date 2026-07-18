package app

import (
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func newCLIProxyImageGenerationServerWithCheck(t *testing.T, check func(*testing.T, map[string]any)) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != "/v1/responses" {
			t.Fatalf("path = %q, want /v1/responses", r.URL.Path)
		}

		body := decodeJSONRequestBody(t, r)

		if check != nil {
			check(t, body)
		}

		writeCLIProxyImageSSE(t, w, appTestImageModel, "aGVsbG8=")
	}))
}

type imageServerStep struct {
	check   func(t *testing.T, body map[string]any)
	respond func(t *testing.T, w http.ResponseWriter)
}

func newSequentialImageServer(t *testing.T, steps []imageServerStep) *httptest.Server {
	t.Helper()

	var reqCount atomic.Int32

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeJSONRequestBody(t, r)

		index := int(reqCount.Add(1)) - 1
		if index < 0 || index >= len(steps) {
			t.Fatalf("unexpected request count = %d", reqCount.Load())
		}

		step := steps[index]
		step.check(t, body)
		step.respond(t, w)
	}))
}

func newCLIProxyImageRuntimeTestSetup(serverURL string) (*config.Config, *cliproxy.Client) {
	cfg := &config.Config{
		CLIProxyConfig: config.CLIProxyConfig{
			CLIProxyBaseURL:               serverURL,
			CLIProxyAPIKey:                "proxy-key",
			CLIProxyModel:                 appTestImageModel,
			CLIProxyTimeout:               time.Second,
			CLIProxyDialTimeout:           time.Second,
			CLIProxyResponseHeaderTimeout: time.Second,
			CLIProxyIdleConnTimeout:       90 * time.Second,
			CLIProxyMaxIdleConns:          10,
			CLIProxyMaxIdleConnsPerHost:   10,
			CLIProxyBreakerEnabled:        false,
		},
		ImageConfig: config.ImageConfig{
			ImageGenerationEnabled:    true,
			ImageGenerationModel:      appTestImageModel,
			ImageGenerationSize:       appTestImageSize,
			ImageGenerationModeration: appTestImageModeration,
		},
	}

	return cfg, newCLIProxyImageRuntimeTestClient(cfg)
}

func newTestCLIProxyImageCreator(client *cliproxy.Client) *cliproxyImageCreatorAdapter {
	return &cliproxyImageCreatorAdapter{
		client:     client,
		model:      appTestImageModel,
		size:       appTestImageSize,
		moderation: appTestImageModeration,
	}
}
