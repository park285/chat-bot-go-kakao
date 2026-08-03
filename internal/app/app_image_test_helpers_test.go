package app

import (
	"io"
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
		if isImageGroundingRequest(body) {
			if got := body["tool_choice"]; got != "required" {
				t.Fatalf("grounding tool_choice = %#v, want required", got)
			}

			if got, exists := body["max_tool_calls"]; exists {
				t.Fatalf("grounding max_tool_calls = %#v, want no search-count cap", got)
			}

			w.Header().Set("Content-Type", "application/json")

			_, _ = io.WriteString(w, `{"id":"resp-ground","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"ws-1","type":"web_search_call","status":"completed","action":{"type":"search","query":"visual reference"}},{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"{\"visual_facts\":[\"grounded violet face\"],\"uncertainties\":[]}","annotations":[]}]}]}`)

			return
		}

		if check != nil {
			check(t, body)
		}

		writeCLIProxyImageSSE(t, w, appTestImageModel, "aGVsbG8=")
	}))
}

func isImageGroundingRequest(body map[string]any) bool {
	tools, ok := body["tools"].([]any)
	if !ok || len(tools) != 1 {
		return false
	}

	tool, ok := tools[0].(map[string]any)

	return ok && tool["type"] == "web_search"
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
			ImageGenerationEnabled:      true,
			ImageGenerationBackend:      config.ImageGenerationBackendResponses,
			ImageGenerationModel:        appTestImageModel,
			ImageAPIGroundingModel:      config.DefaultImageAPIGroundingModel,
			ImageAPIModel:               config.DefaultImageAPIModel,
			ImageEditModel:              config.DefaultImageEditModel,
			ImageGenerationSize:         appTestImageSize,
			ImageGenerationQuality:      appTestImageQuality,
			ImageGenerationModeration:   appTestImageModeration,
			ImageGenerationGrounding:    config.DefaultImageGenerationGrounding,
			ImageGroundingTimeout:       time.Second,
			ImageGroundingHeaderTimeout: time.Second,
		},
	}

	return cfg, newCLIProxyImageRuntimeTestClient(cfg)
}

func newTestCLIProxyImageCreator(client *cliproxy.Client) *cliproxyImageCreatorAdapter {
	return &cliproxyImageCreatorAdapter{
		client:            client,
		imagesClient:      cliproxy.NewImagesAPIClient(client),
		groundingClient:   client,
		backend:           config.ImageGenerationBackendResponses,
		model:             appTestImageModel,
		apiGroundingModel: config.DefaultImageAPIGroundingModel,
		apiModel:          config.DefaultImageAPIModel,
		editModel:         config.DefaultImageEditModel,
		size:              appTestImageSize,
		quality:           appTestImageQuality,
		moderation:        appTestImageModeration,
		grounding:         config.DefaultImageGenerationGrounding,
	}
}
