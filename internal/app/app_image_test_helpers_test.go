package app

import (
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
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
			ImageGenerationBackend:    config.ImageGenerationBackendCLIProxy,
			ImageGenerationModel:      appTestImageModel,
			ImageEditModel:            "gpt-image-2",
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
		editModel:  "gpt-image-2",
		size:       appTestImageSize,
		moderation: appTestImageModeration,
	}
}
