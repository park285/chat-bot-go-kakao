package app

import (
	"context"
	"encoding/base64"
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type capturingImageCreator struct {
	prompt            string
	systemInstruction string
	calls             int
	result            *bot.DrawImageResult
	err               error
}

func (c *capturingImageCreator) GenerateImage(_ context.Context, promptText, systemInstruction string) (*bot.DrawImageResult, error) {
	c.calls++

	c.prompt = promptText
	c.systemInstruction = systemInstruction

	if c.err != nil {
		return nil, c.err
	}

	if c.result != nil {
		return c.result, nil
	}

	return &bot.DrawImageResult{ImageData: []byte(appTestCLIProxyImageData), MIMEType: appTestPNGMediaType}, nil
}

type capturingImageEditor struct {
	capturingImageCreator

	editCalls   int
	editRequest *bot.DrawImageEditRequest
}

func (c *capturingImageEditor) GenerateImageEdit(_ context.Context, req *bot.DrawImageEditRequest) (*bot.DrawImageResult, error) {
	c.editCalls++

	if req != nil {
		copied := *req

		copied.BaseImage.Data = append([]byte(nil), req.BaseImage.Data...)
		c.editRequest = &copied
	}

	if c.err != nil {
		return nil, c.err
	}

	if c.result != nil {
		return c.result, nil
	}

	return &bot.DrawImageResult{ImageData: []byte(appTestCLIProxyImageData), MIMEType: appTestPNGMediaType}, nil
}

func newSlowGroundingImageServer(t *testing.T, delay time.Duration) *httptest.Server {
	t.Helper()

	steps := preparedImageServerSteps(
		"손오공 캐릭터 전신 일러스트",
		"grounded prompt",
		true,
		assertGroundingRequestBody,
	)

	steps[1].respond = func(t *testing.T, w http.ResponseWriter) {
		t.Helper()
		w.Header().Set("Content-Type", "application/json")

		if flusher, ok := w.(http.Flusher); ok {
			flusher.Flush()
		}

		time.Sleep(delay)

		writeCLIProxyTextResponse(t, w, "grounded prompt")
	}

	return newSequentialImageServer(t, steps)
}

func newCLIProxyImageTestServer(t *testing.T) *httptest.Server {
	t.Helper()

	return newSequentialImageServer(t, preparedImageServerSteps(
		"blue cube",
		"minimal blue cube product render",
		false,
		assertRewriteRequestBody,
	))
}

func newCLIProxyImagePromptOnlyServer(t *testing.T) *httptest.Server {
	t.Helper()

	steps := preparedImageServerSteps(
		"blue cube",
		"minimal blue cube product render",
		false,
		assertRewriteRequestBody,
	)

	return newSequentialImageServer(t, steps[:2])
}

func newIMA2ImageServerForAppTest(t *testing.T, wantPrompt string, fail bool) *httptest.Server {
	t.Helper()

	return newIMA2ImageServerWithPromptCheck(t, func(t *testing.T, promptText string) {
		t.Helper()

		wantPrompt = withVisibleTextContract(wantPrompt)
		if promptText != wantPrompt {
			t.Fatalf("prompt = %#v, want %q", promptText, wantPrompt)
		}
	}, fail)
}

func newIMA2ImageServerWithPromptCheck(t *testing.T, checkPrompt func(*testing.T, string), fail bool) *httptest.Server {
	t.Helper()

	return newIMA2ImageServerWithRequestCheck(t, func(t *testing.T, body map[string]any) {
		t.Helper()

		promptText, ok := body["prompt"].(string)
		if !ok {
			t.Fatalf("prompt = %#v, want string", body["prompt"])
		}

		if checkPrompt != nil {
			checkPrompt(t, promptText)
		}
	}, fail)
}

func newIMA2ImageServerWithRequestCheck(t *testing.T, checkBody func(*testing.T, map[string]any), fail bool) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeJSONRequestBody(t, r)
		if r.URL.Path != "/api/generate" {
			t.Fatalf("path = %q, want /api/generate", r.URL.Path)
		}

		if checkBody != nil {
			checkBody(t, body)
		}

		if got := body["provider"]; got != "oauth" {
			t.Fatalf("provider = %#v, want oauth", got)
		}

		w.Header().Set("Content-Type", "application/json")

		if fail {
			http.Error(w, "ima2 failed", http.StatusInternalServerError)

			return
		}

		if _, err := w.Write([]byte(`{"image":"data:image/png;base64,` + appTestTinyPNGBase64 + `"}`)); err != nil {
			t.Fatalf("Write(response body) error = %v", err)
		}
	}))
}

func newIMA2SafetyRefusalServerForAppTest(t *testing.T, wantPrompt string) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeJSONRequestBody(t, r)
		if r.URL.Path != "/api/generate" {
			t.Fatalf("path = %q, want /api/generate", r.URL.Path)
		}

		wantPrompt = withVisibleTextContract(wantPrompt)
		if got := body["prompt"]; got != wantPrompt {
			t.Fatalf("prompt = %#v, want %q", got, wantPrompt)
		}

		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusUnprocessableEntity)

		if _, err := w.Write([]byte(`{"error":"Content generation refused after retries","code":"SAFETY_REFUSAL","status":422}`)); err != nil {
			t.Fatalf("Write(response body) error = %v", err)
		}
	}))
}

func newIMA2ImageEditServerForAppTest(t *testing.T, wantPrompt string, wantImage []byte, wantMIMEType string, fail bool) *httptest.Server {
	t.Helper()

	return newIMA2ImageEditServerWithPromptCheck(t, func(t *testing.T, promptText string) {
		t.Helper()

		wantPrompt = withVisibleTextContract(wantPrompt)
		if promptText != wantPrompt {
			t.Fatalf("prompt = %#v, want %q", promptText, wantPrompt)
		}
	}, wantImage, wantMIMEType, fail)
}

func newIMA2ImageEditServerWithPromptCheck(t *testing.T, checkPrompt func(*testing.T, string), wantImage []byte, wantMIMEType string, fail bool) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeJSONRequestBody(t, r)

		assertIMA2EditRequestBody(t, r, body, checkPrompt, wantImage, wantMIMEType)
		writeIMA2EditResponse(t, w, fail)
	}))
}

func assertIMA2EditRequestBody(t *testing.T, r *http.Request, body map[string]any, checkPrompt func(*testing.T, string), wantImage []byte, wantMIMEType string) {
	t.Helper()

	if r.URL.Path != "/api/edit" {
		t.Fatalf("path = %q, want /api/edit", r.URL.Path)
	}

	promptText, ok := body["prompt"].(string)
	if !ok {
		t.Fatalf("prompt = %#v, want string", body["prompt"])
	}

	if checkPrompt != nil {
		checkPrompt(t, promptText)
	}

	if _, exists := body["input_fidelity"]; exists {
		t.Fatalf("input_fidelity = %#v, want omitted for ima2 edit", body["input_fidelity"])
	}

	wantImageURL := "data:" + wantMIMEType + ";base64," + base64.StdEncoding.EncodeToString(wantImage)
	if got := body["image"]; got != wantImageURL {
		t.Fatalf("image = %#v, want %q", got, wantImageURL)
	}
}

func writeIMA2EditResponse(t *testing.T, w http.ResponseWriter, fail bool) {
	t.Helper()

	w.Header().Set("Content-Type", "application/json")

	if fail {
		w.WriteHeader(http.StatusUnprocessableEntity)

		if _, err := w.Write([]byte(`{"error":"Content generation refused after retries","code":"SAFETY_REFUSAL","status":422}`)); err != nil {
			t.Fatalf("Write(response body) error = %v", err)
		}

		return
	}

	if _, err := w.Write([]byte(`{"image":"data:image/png;base64,` + appTestTinyPNGBase64 + `"}`)); err != nil {
		t.Fatalf("Write(response body) error = %v", err)
	}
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

func preparedImageServerSteps(
	originalPrompt, preparedPrompt string,
	shouldGround bool,
	secondCheck func(t *testing.T, body map[string]any, wantPrompt string),
) []imageServerStep {
	classifierResponse := `{"should_ground":false}`

	if shouldGround {
		classifierResponse = `{"should_ground":true}`
	}

	return []imageServerStep{
		{
			check: func(t *testing.T, body map[string]any) {
				t.Helper()
				assertGroundingClassifierRequestBody(t, body, originalPrompt)
			},
			respond: func(t *testing.T, w http.ResponseWriter) {
				t.Helper()
				writeCLIProxyTextResponse(t, w, classifierResponse)
			},
		},
		{
			check: func(t *testing.T, body map[string]any) {
				t.Helper()
				secondCheck(t, body, originalPrompt)
			},
			respond: func(t *testing.T, w http.ResponseWriter) {
				t.Helper()
				writeCLIProxyTextResponse(t, w, preparedPrompt)
			},
		},
		{
			check: func(t *testing.T, body map[string]any) {
				t.Helper()
				assertGroundedImageRequestBody(t, body, preparedPrompt)
			},
			respond: func(t *testing.T, w http.ResponseWriter) {
				t.Helper()
				writeCLIProxyImageSSE(t, w, "gpt-test", "aGVsbG8=")
			},
		},
	}
}

func newCLIProxyImageRuntimeTestSetup(serverURL string) (*config.Config, *cliproxy.Client) {
	cfg := &config.Config{
		CLIProxyBaseURL:               serverURL,
		CLIProxyAPIKey:                "proxy-key",
		CLIProxyModel:                 "gpt-test",
		CLIProxyTimeout:               time.Second,
		CLIProxyDialTimeout:           time.Second,
		CLIProxyResponseHeaderTimeout: time.Second,
		CLIProxyIdleConnTimeout:       90 * time.Second,
		CLIProxyMaxIdleConns:          10,
		CLIProxyMaxIdleConnsPerHost:   10,
		CLIProxyBreakerEnabled:        false,
	}

	return cfg, newCLIProxyImageRuntimeTestClient(cfg)
}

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
		if err := jsonx.NewDecoder(r.Body).Decode(&body); err != nil {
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
		logger:       slog.New(slog.NewTextHandler(io.Discard, nil)),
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
	if err := jsonx.NewDecoder(r.Body).Decode(&body); err != nil {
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

	if got := body["model"]; got != "gpt-5.5" {
		t.Fatalf("model = %#v, want %#v", got, "gpt-5.5")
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

	if got := body["model"]; got != "gpt-5.5" {
		t.Fatalf("model = %#v, want %#v", got, "gpt-5.5")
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

func assertGroundedImageGenerationTool(t *testing.T, body map[string]any) {
	t.Helper()

	tools, ok := body["tools"].([]any)
	if !ok || len(tools) != 1 {
		t.Fatalf("tools = %#v, want single image_generation tool", body["tools"])
	}

	tool, ok := tools[0].(map[string]any)
	if !ok || tool["type"] != "image_generation" {
		t.Fatalf("tool = %#v, want image_generation", tools[0])
	}
}

func assertGroundedImageVisibleTextInstructions(t *testing.T, body map[string]any) {
	t.Helper()

	instructions, ok := body["instructions"].(string)
	if !ok {
		t.Fatalf("instructions = %#v, want string", body["instructions"])
	}

	assertAppPromptContainsAll(t, "image generation instructions", instructions, []string{
		"The visible text contract is a hard constraint.",
		"Preserve allowed visible text exactly during prompt revision or optimization.",
		"Add only allowed visible text",
	})
}

func writeCLIProxyTextResponse(t *testing.T, w http.ResponseWriter, text string) {
	t.Helper()

	w.Header().Set("Content-Type", "application/json")

	encodedText, err := jsonx.Marshal(text)
	if err != nil {
		t.Fatalf("json.Marshal(text) error = %v", err)
	}

	body := `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":` + string(encodedText) + `,"annotations":[]}]}]}`

	if _, err := w.Write([]byte(body)); err != nil {
		t.Fatalf("Write(response body) error = %v", err)
	}
}

func writeCLIProxyImageSSE(t *testing.T, w http.ResponseWriter, model, imageB64 string) {
	t.Helper()

	w.Header().Set("Content-Type", "text/event-stream")
	w.Header().Set("Cache-Control", "no-cache")

	flusher, ok := w.(http.Flusher)
	if !ok {
		t.Fatal("response writer does not implement http.Flusher")
	}

	if _, err := w.Write([]byte(
		"event: response.output_item.done\n" +
			"data: {\"type\":\"response.output_item.done\",\"sequence_number\":1,\"output_index\":0,\"item\":{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"" + imageB64 + "\"}}\n\n" +
			"event: response.completed\n" +
			"data: {\"type\":\"response.completed\",\"sequence_number\":2,\"response\":{\"id\":\"resp-1\",\"model\":\"" + model + "\",\"status\":\"completed\",\"output\":[{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"" + imageB64 + "\"}]}}\n\n",
	)); err != nil {
		t.Fatalf("Write(response body) error = %v", err)
	}

	flusher.Flush()
}
