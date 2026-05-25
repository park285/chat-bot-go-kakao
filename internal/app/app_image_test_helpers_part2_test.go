package app

import (
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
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
		},
	)
}

func assertCLIProxyImageEditPayloadUsesHighFidelityReferenceImage(t *testing.T, body map[string]any) {
	t.Helper()

	tool := singleObjectFromArray(t, body["tools"], "tools", "single image_generation tool")

	if got := tool["action"]; got != "edit" {
		t.Fatalf("tool action = %#v, want edit", got)
	}

	if got := tool["input_fidelity"]; got != "high" {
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

func newImagePromptPreparingCreatorForTest(t *testing.T, serverURL string, inner imageCreatorIface) *imagePromptPreparingCreator {
	t.Helper()

	_, client := newCLIProxyImageRuntimeTestSetup(serverURL)

	return &imagePromptPreparingCreator{
		inner:        inner,
		promptClient: client,
		prompts:      newImagePromptStoreForTest(t),
		logger:       slog.New(slog.DiscardHandler),
	}
}

func newImagePromptStoreForTest(t *testing.T) *prompt.Store {
	t.Helper()

	prompts, err := prompt.NewStoreFromYAML(`
image_generation:
  grounding_classifier_system: |
    Decide whether the request needs grounding.
  rewrite_system: |
    Rewrite the user's image request into English.
  grounding_system: |
    Build a grounded image prompt.
  edit_refresh_user: |
    Refresh {previous} with {latest}.
  edit_fallback_user: |
    Previous image prompt:
    {previous}

    Apply this edit in the next image:
    {latest}
`)
	if err != nil {
		t.Fatalf("NewStoreFromYAML() error = %v", err)
	}

	return prompts
}

const (
	appTestCLIProxyImageData = "hello"
	appTestPNGMediaType      = "image/png"
	appTestTinyPNGBase64     = "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+a7W0AAAAASUVORK5CYII="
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

func assertAppPromptContainsAll(t *testing.T, label, value string, wants []string) {
	t.Helper()

	for _, want := range wants {
		if !strings.Contains(value, want) {
			t.Fatalf("%s = %q, want substring %q", label, value, want)
		}
	}
}

func assertAppPromptContainsNone(t *testing.T, label, value string, unwanted []string) {
	t.Helper()

	for _, want := range unwanted {
		if strings.Contains(value, want) {
			t.Fatalf("%s = %q, want substring %q omitted", label, value, want)
		}
	}
}

func assertGroundingClassifierRequestBody(t *testing.T, body map[string]any, wantPrompt string) {
	t.Helper()

	if got := body["model"]; got != imageGenerationModel {
		t.Fatalf("model = %#v, want %#v", got, imageGenerationModel)
	}

	if _, ok := body["tools"]; ok {
		t.Fatalf("tools = %#v, want omitted for classifier", body["tools"])
	}

	if _, ok := body["tool_choice"]; ok {
		t.Fatalf("tool_choice = %#v, want omitted for classifier", body["tool_choice"])
	}

	text, ok := body["text"].(map[string]any)
	if !ok {
		t.Fatalf("text = %#v, want object", body["text"])
	}

	format, ok := text["format"].(map[string]any)
	if !ok || format["type"] != "json_schema" {
		t.Fatalf("text.format = %#v, want json_schema", text["format"])
	}

	input, ok := body["input"].([]any)
	if !ok || len(input) != 2 {
		t.Fatalf("input = %#v, want system + user messages", body["input"])
	}

	userMessage, ok := input[1].(map[string]any)
	if !ok || userMessage["content"] != wantPrompt {
		t.Fatalf("user message = %#v, want prompt %q", input[1], wantPrompt)
	}
}

func assertRewriteRequestBody(t *testing.T, body map[string]any, wantPrompt string) {
	t.Helper()

	if got := body["model"]; got != imageGenerationModel {
		t.Fatalf("model = %#v, want %#v", got, imageGenerationModel)
	}

	if _, ok := body["tools"]; ok {
		t.Fatalf("tools = %#v, want omitted for rewrite", body["tools"])
	}

	if _, ok := body["tool_choice"]; ok {
		t.Fatalf("tool_choice = %#v, want omitted for rewrite", body["tool_choice"])
	}

	if _, ok := body["text"]; ok {
		t.Fatalf("text = %#v, want omitted for rewrite", body["text"])
	}

	input, ok := body["input"].([]any)
	if !ok || len(input) != 2 {
		t.Fatalf("input = %#v, want system + user messages", body["input"])
	}

	userMessage, ok := input[1].(map[string]any)
	if !ok || userMessage["content"] != wantPrompt {
		t.Fatalf("user message = %#v, want prompt %q", input[1], wantPrompt)
	}
}

func assertGroundingRequestBody(t *testing.T, body map[string]any, wantPrompt string) {
	t.Helper()

	tools, ok := body["tools"].([]any)
	if !ok || len(tools) != 1 {
		t.Fatalf("tools = %#v, want single web_search tool", body["tools"])
	}

	tool, ok := tools[0].(map[string]any)
	if !ok || tool["type"] != "web_search" {
		t.Fatalf("tool = %#v, want web_search", tools[0])
	}

	if got := body["tool_choice"]; got != "auto" {
		t.Fatalf("tool_choice = %#v, want auto", got)
	}

	input, ok := body["input"].([]any)
	if !ok || len(input) != 2 {
		t.Fatalf("input = %#v, want system + user messages", body["input"])
	}

	userMessage, ok := input[1].(map[string]any)
	if !ok || userMessage["content"] != wantPrompt {
		t.Fatalf("user message = %#v, want prompt %q", input[1], wantPrompt)
	}
}

func assertGroundedImageRequestBody(t *testing.T, body map[string]any, wantPrompt string) {
	t.Helper()

	assertGroundedImagePromptInput(t, body, wantPrompt)
	assertGroundedImageGenerationTool(t, body)
	assertGroundedImageVisibleTextInstructions(t, body)
}

func assertGroundedImagePromptInput(t *testing.T, body map[string]any, wantPrompt string) {
	t.Helper()

	input, ok := body["input"].([]any)
	if !ok || len(input) != 1 {
		t.Fatalf("input = %#v, want single user message", body["input"])
	}

	message, ok := input[0].(map[string]any)
	if !ok {
		t.Fatalf("input[0] = %#v, want object", input[0])
	}

	content, ok := message["content"].([]any)
	if !ok || len(content) != 1 {
		t.Fatalf("input[0].content = %#v, want single input_text item", message["content"])
	}

	contentItem, ok := content[0].(map[string]any)
	if !ok || contentItem["text"] != wantPrompt {
		t.Fatalf("input[0].content[0] = %#v, want prompt %q", content[0], wantPrompt)
	}
}
