package cliproxy

import (
	"fmt"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"
)

func assertImageGenerationRequestBody(t *testing.T, body map[string]any) {
	t.Helper()

	if got := body["model"]; got != testModelName {
		t.Fatalf("model = %#v, want %#v", got, testModelName)
	}

	if got := body["instructions"]; got != testDrawInstructions {
		t.Fatalf("instructions = %#v, want %#v", got, testDrawInstructions)
	}

	if got := body["store"]; got != false {
		t.Fatalf("store = %#v, want %#v", got, false)
	}

	if got := body["parallel_tool_calls"]; got != false {
		t.Fatalf("parallel_tool_calls = %#v, want %#v", got, false)
	}

	if got, exists := body["max_tool_calls"]; exists {
		t.Fatalf("max_tool_calls = %#v, want omitted for Codex backend compatibility", got)
	}

	assertImageGenerationInput(t, body["input"])
	assertImageGenerationTools(t, body["tools"])

	toolChoice, ok := body["tool_choice"].(map[string]any)
	if !ok {
		t.Fatalf("tool_choice = %#v, want object", body["tool_choice"])
	}

	if got := toolChoice["type"]; got != "image_generation" {
		t.Fatalf("tool_choice.type = %#v, want %#v", got, "image_generation")
	}
}

func assertImageGenerationInput(t *testing.T, rawInput any) {
	t.Helper()

	input, ok := rawInput.([]any)
	if !ok || len(input) != 1 {
		t.Fatalf("input = %#v, want single user message", rawInput)
	}

	message, ok := input[0].(map[string]any)
	if !ok {
		t.Fatalf("input[0] = %#v, want object", input[0])
	}

	if got := message["role"]; got != testRoleUser {
		t.Fatalf("input[0].role = %#v, want %#v", got, "user")
	}

	content, ok := message["content"].([]any)
	if !ok || len(content) != 1 {
		t.Fatalf("input[0].content = %#v, want single input_text item", message["content"])
	}

	contentItem, ok := content[0].(map[string]any)
	if !ok {
		t.Fatalf("input[0].content[0] = %#v, want object", content[0])
	}

	if got := contentItem["type"]; got != payloadTypeInputText {
		t.Fatalf("input[0].content[0].type = %#v, want %#v", got, payloadTypeInputText)
	}

	if got := contentItem["text"]; got != testImagePrompt {
		t.Fatalf("input[0].content[0].text = %#v, want %#v", got, testImagePrompt)
	}
}

func assertImageGenerationTools(t *testing.T, rawTools any) {
	t.Helper()

	tools, ok := rawTools.([]any)
	if !ok || len(tools) != 1 {
		t.Fatalf("tools = %#v, want single image_generation tool", rawTools)
	}

	tool, ok := tools[0].(map[string]any)
	if !ok {
		t.Fatalf("tools[0] = %#v, want object", tools[0])
	}

	if got := tool["type"]; got != "image_generation" {
		t.Fatalf("tools[0].type = %#v, want %#v", got, "image_generation")
	}

	if got := tool["size"]; got != defaultSize {
		t.Fatalf("tools[0].size = %#v, want %#v", got, defaultSize)
	}

	if got := tool["quality"]; got != testImageDetailHigh {
		t.Fatalf("tools[0].quality = %#v, want %#v", got, testImageDetailHigh)
	}

	if got := tool["action"]; got != defaultAction {
		t.Fatalf("tools[0].action = %#v, want %#v", got, defaultAction)
	}

	if got := tool["output_format"]; got != defaultOutputFormat {
		t.Fatalf("tools[0].output_format = %#v, want %#v", got, defaultOutputFormat)
	}

	if got := tool["moderation"]; got != imageGenerationModerationLow {
		t.Fatalf("tools[0].moderation = %#v, want %#v", got, imageGenerationModerationLow)
	}
}

func assertImageGenerationEditRequestBody(t *testing.T, body map[string]any) {
	t.Helper()

	assertImageGenerationEditInput(t, body["input"])
	assertImageGenerationEditTool(t, body["tools"])
}

func assertImageGenerationEditInput(t *testing.T, rawInput any) {
	t.Helper()

	input, ok := rawInput.([]any)
	if !ok || len(input) != 1 {
		t.Fatalf("input = %#v, want single user message", rawInput)
	}

	message, ok := input[0].(map[string]any)
	if !ok {
		t.Fatalf("input[0] = %#v, want object", input[0])
	}

	content, ok := message["content"].([]any)
	if !ok || len(content) != 2 {
		t.Fatalf("content = %#v, want text and image items", message["content"])
	}

	imageItem, ok := content[1].(map[string]any)
	if !ok {
		t.Fatalf("content[1] = %#v, want object", content[1])
	}

	if got := imageItem["type"]; got != "input_image" {
		t.Fatalf("input image type = %#v, want input_image", got)
	}

	if got := imageItem["image_url"]; got != "data:image/png;base64,cHJldmlvdXMtaW1hZ2U=" {
		t.Fatalf("input image url = %#v, want data URL", got)
	}
}

func assertImageGenerationEditTool(t *testing.T, rawTools any) {
	t.Helper()

	tools, ok := rawTools.([]any)
	if !ok || len(tools) != 1 {
		t.Fatalf("tools = %#v, want single image_generation tool", rawTools)
	}

	tool, ok := tools[0].(map[string]any)
	if !ok {
		t.Fatalf("tool = %#v, want object", tools[0])
	}

	if got := tool["action"]; got != "edit" {
		t.Fatalf("tool action = %#v, want edit", got)
	}

	if got := tool["input_fidelity"]; got != testImageDetailHigh {
		t.Fatalf("tool input_fidelity = %#v, want high", got)
	}

	if got := tool["moderation"]; got != imageGenerationModerationLow {
		t.Fatalf("tool moderation = %#v, want low", got)
	}
}

func writeGeneratedImageSSE(t *testing.T, w http.ResponseWriter) {
	t.Helper()

	writeTestSSE(t, w,
		"event: response.output_item.done\n"+
			"data: {\"type\":\"response.output_item.done\",\"sequence_number\":1,\"output_index\":0,\"item\":{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"aGVsbG8=\"}}\n\n"+
			"event: response.completed\n"+
			"data: {\"type\":\"response.completed\",\"sequence_number\":2,\"response\":{\"id\":\"resp-1\",\"model\":\"gpt-test\",\"status\":\"completed\",\"output\":[{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"aGVsbG8=\"}]}}\n\n",
	)
}

func writeDelayedImageGenerationEvents(t *testing.T, w http.ResponseWriter, delay time.Duration) {
	t.Helper()

	w.Header().Set("Content-Type", "text/event-stream")
	w.Header().Set("Cache-Control", "no-cache")

	flusher, ok := w.(http.Flusher)
	if !ok {
		t.Fatal("response writer does not implement http.Flusher")
	}

	if _, err := w.Write([]byte(
		"event: response.created\n" +
			"data: {\"type\":\"response.created\",\"sequence_number\":0,\"response\":{\"id\":\"resp-1\",\"model\":\"gpt-test\",\"status\":\"in_progress\",\"output\":[]}}\n\n",
	)); err != nil {
		t.Fatalf("Write(response.created) error = %v", err)
	}

	flusher.Flush()
	time.Sleep(delay)

	if _, err := w.Write([]byte(
		"event: response.output_item.done\n" +
			"data: {\"type\":\"response.output_item.done\",\"sequence_number\":1,\"output_index\":0,\"item\":{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"aGVsbG8=\"}}\n\n" +
			"event: response.completed\n" +
			"data: {\"type\":\"response.completed\",\"sequence_number\":2,\"response\":{\"id\":\"resp-1\",\"model\":\"gpt-test\",\"status\":\"completed\",\"output\":[{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"aGVsbG8=\"}]}}\n\n",
	)); err != nil {
		t.Fatalf("Write(image events) error = %v", err)
	}

	flusher.Flush()
}

func reasoningEffortHandler(t *testing.T, wantEffort string) http.Handler {
	t.Helper()

	return http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeRequestBody(t, r)

		reasoning, ok := body["reasoning"].(map[string]any)
		if !ok {
			t.Fatalf("reasoning = %#v, want map with effort", body["reasoning"])
		}

		if got := reasoning["effort"]; got != wantEffort {
			t.Fatalf("reasoning.effort = %#v, want %q", got, wantEffort)
		}

		writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"ok","annotations":[]}]}]}`)
	})
}

func completeWithRawResponse(t *testing.T, raw string) CompletionResult {
	t.Helper()

	got, err := completeWithRawResponseResult(t, raw)
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	return got
}

func completeWithRawResponseResult(t *testing.T, raw string) (CompletionResult, error) {
	t.Helper()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertCompleteRequest(t, r, true)
		writeTestJSONResponse(t, w, raw)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "hi"},
		},
		AllowWebSearch: true,
		CacheKey:       testCacheKey,
	})
	if err != nil {
		return CompletionResult{}, fmt.Errorf("complete raw response: %w", err)
	}

	return got, nil
}

func assertStructuredResponseFormat(t *testing.T, rawText any) {
	t.Helper()

	text, ok := rawText.(map[string]any)
	if !ok {
		t.Fatalf("text = %#v, want object", rawText)
	}

	format, ok := text["format"].(map[string]any)
	if !ok {
		t.Fatalf("text.format = %#v, want object", text["format"])
	}

	if got := format["type"]; got != "json_schema" {
		t.Fatalf("text.format.type = %#v, want %#v", got, "json_schema")
	}

	if got := format["name"]; got != testAssistantResponse {
		t.Fatalf("text.format.name = %#v, want %#v", got, testAssistantResponse)
	}

	if got := format["strict"]; got != true {
		t.Fatalf("text.format.strict = %#v, want %#v", got, true)
	}

	schema, ok := format["schema"].(map[string]any)
	if !ok {
		t.Fatalf("text.format.schema = %#v, want object", format["schema"])
	}

	if got := schema["type"]; got != testSchemaTypeObject {
		t.Fatalf("text.format.schema.type = %#v, want %#v", got, "object")
	}
}
