package app

import (
	"net/http"
	"net/http/httptest"
	"testing"

	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func newCLIProxyImageRuntimeTestClient(cfg *config.Config) *cliproxy.Client {
	return cliproxy.NewClient(
		cfg.CLIProxyBaseURL,
		cfg.CLIProxyAPIKey,
		cfg.CLIProxyModel,
		cfg.CLIProxyReasoningEffort,
		cfg.CLIProxyTemperature,
		&cliproxy.ClientOptions{
			Timeout:               cfg.CLIProxyTimeout,
			DialTimeout:           cfg.CLIProxyDialTimeout,
			ResponseHeaderTimeout: cfg.CLIProxyResponseHeaderTimeout,
			IdleConnTimeout:       cfg.CLIProxyIdleConnTimeout,
			MaxIdleConns:          cfg.CLIProxyMaxIdleConns,
			MaxIdleConnsPerHost:   cfg.CLIProxyMaxIdleConnsPerHost,
			BreakerEnabled:        cfg.CLIProxyBreakerEnabled,
			Provider:              cfg.CLIProxyProvider,
		},
	)
}

func assertCLIProxyImageEditPayloadUsesHighFidelityReferenceImage(t *testing.T, body map[string]any) {
	t.Helper()

	assertCLIProxyImageRequestSettings(t, body, "edit")

	tool := singleObjectFromArray(t, body["tools"], "tools", "single image_generation tool")

	if got := tool["action"]; got != "edit" {
		t.Fatalf("tool action = %#v, want edit", got)
	}

	if got := tool["input_fidelity"]; got != imageGenerationHigh {
		t.Fatalf("tool input_fidelity = %#v, want high", got)
	}

	message := singleObjectFromArray(t, body["input"], "input", "single user message")

	content, ok := message["content"].([]any)
	if !ok || len(content) != 2 {
		t.Fatalf("content = %#v, want text and input image", message["content"])
	}

	imageItem, ok := content[1].(map[string]any)
	if !ok {
		t.Fatalf("content[1] = %#v, want input image object", content[1])
	}

	if got := imageItem["type"]; got != "input_image" {
		t.Fatalf("input image type = %#v, want input_image", got)
	}

	if got := imageItem["detail"]; got != "auto" {
		t.Fatalf("input image detail = %#v, want auto", got)
	}

	if got := imageItem["image_url"]; got != "data:image/png;base64,cHJldmlvdXMtaW1hZ2U=" {
		t.Fatalf("input image url = %#v, want previous image data URL", got)
	}
}

func assertCLIProxyImageEditPayloadOmitsInputFidelity(t *testing.T, body map[string]any) {
	t.Helper()

	assertCLIProxyImageEditPayloadHasReferenceImage(t, body)

	tool := singleObjectFromArray(t, body["tools"], "tools", "single image_generation tool")
	if _, exists := tool["input_fidelity"]; exists {
		t.Fatalf("tool input_fidelity = %#v, want omitted", tool["input_fidelity"])
	}
}

func assertCLIProxyImageEditPayloadHasReferenceImage(t *testing.T, body map[string]any) {
	t.Helper()

	assertCLIProxyImageRequestSettings(t, body, "edit")

	tool := singleObjectFromArray(t, body["tools"], "tools", "single image_generation tool")

	if got := tool["action"]; got != "edit" {
		t.Fatalf("tool action = %#v, want edit", got)
	}

	message := singleObjectFromArray(t, body["input"], "input", "single user message")

	content, ok := message["content"].([]any)
	if !ok || len(content) != 2 {
		t.Fatalf("content = %#v, want text and input image", message["content"])
	}

	imageItem, ok := content[1].(map[string]any)
	if !ok {
		t.Fatalf("content[1] = %#v, want input image object", content[1])
	}

	if got := imageItem["type"]; got != "input_image" {
		t.Fatalf("input image type = %#v, want input_image", got)
	}

	if got := imageItem["detail"]; got != "auto" {
		t.Fatalf("input image detail = %#v, want auto", got)
	}

	if got := imageItem["image_url"]; got != "data:image/png;base64,cHJldmlvdXMtaW1hZ2U=" {
		t.Fatalf("input image url = %#v, want previous image data URL", got)
	}
}

func assertCLIProxyImageRequestSettings(t *testing.T, body map[string]any, action string) {
	t.Helper()

	if got := body["model"]; got != appTestImageModel {
		t.Fatalf("model = %#v, want %q", got, appTestImageModel)
	}

	if got := body["parallel_tool_calls"]; got != false {
		t.Fatalf("parallel_tool_calls = %#v, want false", got)
	}

	if got, exists := body["max_tool_calls"]; exists {
		t.Fatalf("max_tool_calls = %#v, want omitted for Codex backend compatibility", got)
	}

	tool := singleObjectFromArray(t, body["tools"], "tools", "single image_generation tool")

	for field, want := range map[string]any{
		"type":          "image_generation",
		"action":        action,
		"size":          appTestImageSize,
		"quality":       imageGenerationHigh,
		"moderation":    appTestImageModeration,
		"output_format": "png",
	} {
		if got := tool[field]; got != want {
			t.Fatalf("tool %s = %#v, want %#v", field, got, want)
		}
	}

	toolChoice, ok := body["tool_choice"].(map[string]any)
	if !ok || toolChoice["type"] != "image_generation" {
		t.Fatalf("tool_choice = %#v, want forced image_generation", body["tool_choice"])
	}
}

func newCLIProxyImageEditPayloadServer(t *testing.T, assertBody func(*testing.T, map[string]any)) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != "/v1/responses" {
			t.Fatalf("path = %q, want /v1/responses", r.URL.Path)
		}

		var body map[string]any

		if err := json.NewDecoder(r.Body).Decode(&body); err != nil {
			t.Fatalf("Decode(request body) error = %v", err)
		}

		assertBody(t, body)
		writeCLIProxyImageSSE(t, w, "gpt-test", "aGVsbG8=")
	}))
}

func singleObjectFromArray(t *testing.T, raw any, field, want string) map[string]any {
	t.Helper()

	items, ok := raw.([]any)
	if !ok || len(items) != 1 {
		t.Fatalf("%s = %#v, want %s", field, raw, want)
	}

	item, ok := items[0].(map[string]any)
	if !ok {
		t.Fatalf("%s[0] = %#v, want object", field, items[0])
	}

	return item
}

const testDrawSafely = "draw safely"

const (
	appTestCLIProxyImageData = "hello"
	appTestPNGMediaType      = "image/png"
	appTestImageModel        = "gpt-test"
	appTestImageSize         = "1024x1536"
	appTestImageModeration   = "low"
)

func decodeJSONRequestBody(t *testing.T, r *http.Request) map[string]any {
	t.Helper()

	t.Cleanup(func() {
		if err := r.Body.Close(); err != nil {
			t.Fatalf("Close(request body) error = %v", err)
		}
	})

	var body map[string]any

	if err := json.NewDecoder(r.Body).Decode(&body); err != nil {
		t.Fatalf("Decode(request body) error = %v", err)
	}

	return body
}
