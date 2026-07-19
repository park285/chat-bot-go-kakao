package cliproxy

import (
	"net/http"
	"strings"
	"testing"

	json "github.com/park285/shared-go/pkg/json"
)

const (
	testResponsesPath         = "/v1/responses"
	testGeneratedImagePayload = "hello"
	testImageDetailHigh       = "high"

	testInstructions      = "instructions"
	testCacheKey          = "cache-key-1"
	testAssistantResponse = "assistant_response"
	testSchemaTypeObject  = "object"
	testDrawInstructions  = "draw safely"
	testImagePrompt       = "blue cube"
	testModelName         = "gpt-test"
	testRoleUser          = "user"
	testRoleSystem        = "system"
	testResearchPrompt    = "research"
	testLabeledInvariant  = "[APPLICATION INVARIANTS]\n" + testInstructions
)

func writeTestJSONResponse(t *testing.T, w http.ResponseWriter, body string) {
	t.Helper()

	w.Header().Set("Content-Type", "application/json")

	if _, err := w.Write([]byte(body)); err != nil {
		t.Fatalf("Write(response body) error = %v", err)
	}
}

func writeTestSSE(t *testing.T, w http.ResponseWriter, chunks ...string) {
	t.Helper()

	w.Header().Set("Content-Type", "text/event-stream")
	w.Header().Set("Cache-Control", "no-cache")

	flusher, ok := w.(http.Flusher)
	if !ok {
		t.Fatal("response writer does not implement http.Flusher")
	}

	for _, chunk := range chunks {
		if _, err := w.Write([]byte(chunk)); err != nil {
			t.Fatalf("Write(SSE chunk) error = %v", err)
		}

		flusher.Flush()
	}
}

func decodeRequestBody(t *testing.T, r *http.Request) map[string]any {
	t.Helper()

	var body map[string]any

	if err := json.NewDecoder(r.Body).Decode(&body); err != nil {
		t.Fatalf("Decode(request body) error = %v", err)
	}

	return body
}

func assertCompleteRequest(t *testing.T, r *http.Request, wantWebSearch bool) {
	t.Helper()

	if r.URL.Path != testResponsesPath {
		t.Fatalf("path = %q, want %q", r.URL.Path, testResponsesPath)
	}

	if got := r.Header.Get("Authorization"); !strings.HasPrefix(got, "Bearer ") {
		t.Fatalf("authorization = %q", got)
	}

	assertCompleteRequestBody(t, decodeRequestBody(t, r), wantWebSearch)
}

func assertCompleteRequestBody(t *testing.T, body map[string]any, wantWebSearch bool) {
	t.Helper()

	assertCompleteRequestCommonBody(t, body)

	if _, ok := body["text"]; ok {
		t.Fatalf("text = %#v, want omitted by default", body["text"])
	}

	if !wantWebSearch {
		if _, ok := body["tool_choice"]; ok {
			t.Fatalf("tool_choice = %#v, want omitted by default", body["tool_choice"])
		}

		if _, ok := body["tools"]; ok {
			t.Fatalf("tools = %#v, want omitted by default", body["tools"])
		}

		assertMessageInput(t, body["input"])

		return
	}

	if got := body["tool_choice"]; got != toolChoiceAuto {
		t.Fatalf("tool_choice = %#v, want %#v", got, toolChoiceAuto)
	}

	tools, ok := body["tools"].([]any)
	if !ok || len(tools) != 1 {
		t.Fatalf("tools = %#v, want single web_search tool", body["tools"])
	}

	tool, ok := tools[0].(map[string]any)
	if !ok || tool["type"] != responseToolTypeWebSearch {
		t.Fatalf("tool = %#v, want web_search", tools[0])
	}

	assertMessageInput(t, body["input"])
}

func assertGoogleChatRequest(t *testing.T, r *http.Request, _ bool) {
	t.Helper()

	if r.URL.Path != "/v1beta/openai/chat/completions" {
		t.Fatalf("path = %q, want %q", r.URL.Path, "/v1beta/openai/chat/completions")
	}

	if got := r.Header.Get("Authorization"); !strings.HasPrefix(got, "Bearer ") {
		t.Fatalf("authorization = %q", got)
	}

	if got := r.Header.Get("X-Goog-Api-Client"); got == "" {
		t.Fatal("x-goog-api-client header = empty, want provider marker")
	}
}

func assertMoonshotChatRequest(t *testing.T, r *http.Request, _ bool) {
	t.Helper()

	if r.URL.Path != "/v1/chat/completions" {
		t.Fatalf("path = %q, want %q", r.URL.Path, "/v1/chat/completions")
	}

	if got := r.Header.Get("Authorization"); !strings.HasPrefix(got, "Bearer ") {
		t.Fatalf("authorization = %q", got)
	}

	if got := r.Header.Get("X-Goog-Api-Client"); got != "" {
		t.Fatalf("x-goog-api-client header = %q, want empty", got)
	}
}

func assertGoogleChatRequestBody(t *testing.T, body map[string]any, wantStream bool) {
	t.Helper()

	if got := body["model"]; got != "gemini-test" {
		t.Fatalf("model = %#v, want %#v", got, "gemini-test")
	}

	if got := body["temperature"]; got != float64(1) {
		t.Fatalf("temperature = %#v, want %#v", got, 1)
	}

	if got := body["reasoning_effort"]; got != reasoningEffortLow {
		t.Fatalf("reasoning_effort = %#v, want %#v", got, reasoningEffortLow)
	}

	if _, ok := body["prompt_cache_key"]; ok {
		t.Fatalf("prompt_cache_key = %#v, want omitted for google backend", body["prompt_cache_key"])
	}

	if _, ok := body["tool_choice"]; ok {
		t.Fatalf("tool_choice = %#v, want omitted for google backend", body["tool_choice"])
	}

	if _, ok := body["tools"]; ok {
		t.Fatalf("tools = %#v, want omitted for google backend", body["tools"])
	}

	if got, ok := body["stream"].(bool); ok != wantStream || got != wantStream {
		t.Fatalf("stream = %#v, want %v", body["stream"], wantStream)
	}

	messages, ok := body["messages"].([]any)
	if !ok || len(messages) != 2 {
		t.Fatalf("messages = %#v, want 2 messages", body["messages"])
	}

	assertMessage(t, messages[0], testRoleSystem, testLabeledInvariant, "messages[0]")
	assertMessage(t, messages[1], testRoleUser, "hi", "messages[1]")
}

func assertGoogleStructuredResponseFormat(t *testing.T, raw any) {
	t.Helper()

	responseFormat, ok := raw.(map[string]any)
	if !ok {
		t.Fatalf("response_format = %#v, want object", raw)
	}

	if got := responseFormat["type"]; got != "json_schema" {
		t.Fatalf("response_format.type = %#v, want %#v", got, "json_schema")
	}

	jsonSchema, ok := responseFormat["json_schema"].(map[string]any)
	if !ok {
		t.Fatalf("response_format.json_schema = %#v, want object", responseFormat["json_schema"])
	}

	if got := jsonSchema["name"]; got != testAssistantResponse {
		t.Fatalf("response_format.json_schema.name = %#v, want %#v", got, testAssistantResponse)
	}

	if got := jsonSchema["strict"]; got != true {
		t.Fatalf("response_format.json_schema.strict = %#v, want %#v", got, true)
	}

	schema, ok := jsonSchema["schema"].(map[string]any)
	if !ok {
		t.Fatalf("response_format.json_schema.schema = %#v, want object", jsonSchema["schema"])
	}

	if got := schema["type"]; got != testSchemaTypeObject {
		t.Fatalf("response_format.json_schema.schema.type = %#v, want %#v", got, "object")
	}
}

func assertMoonshotResponseFormat(t *testing.T, raw any) {
	t.Helper()

	responseFormat, ok := raw.(map[string]any)
	if !ok {
		t.Fatalf("response_format = %#v, want object", raw)
	}

	if got := responseFormat["type"]; got != "json_object" {
		t.Fatalf("response_format.type = %#v, want %#v", got, "json_object")
	}
}

func assertMoonshotChatRequestBody(t *testing.T, body map[string]any) {
	t.Helper()

	if got := body["model"]; got != goldenModelOverride {
		t.Fatalf("model = %#v, want %#v", got, goldenModelOverride)
	}

	if got := body["temperature"]; got != float64(1) {
		t.Fatalf("temperature = %#v, want %#v", got, 1)
	}

	if got := body["reasoning_effort"]; got != reasoningEffortLow {
		t.Fatalf("reasoning_effort = %#v, want %#v", got, reasoningEffortLow)
	}

	if _, ok := body["prompt_cache_key"]; ok {
		t.Fatalf("prompt_cache_key = %#v, want omitted for moonshot backend", body["prompt_cache_key"])
	}

	if _, ok := body["tool_choice"]; ok {
		t.Fatalf("tool_choice = %#v, want omitted for moonshot backend", body["tool_choice"])
	}

	if _, ok := body["tools"]; ok {
		t.Fatalf("tools = %#v, want omitted for moonshot backend", body["tools"])
	}

	messages, ok := body["messages"].([]any)
	if !ok || len(messages) != 2 {
		t.Fatalf("messages = %#v, want 2 messages", body["messages"])
	}

	assertMessage(t, messages[0], testRoleSystem, testLabeledInvariant, "messages[0]")
	assertMessage(t, messages[1], testRoleUser, "hi", "messages[1]")
	assertMoonshotResponseFormat(t, body["response_format"])
}

func assertCompleteRequestCommonBody(t *testing.T, body map[string]any) {
	t.Helper()

	if got := body["model"]; got != testModelName {
		t.Fatalf("model = %#v, want %#v", got, testModelName)
	}

	if got := body["temperature"]; got != float64(1) {
		t.Fatalf("temperature = %#v, want %#v", got, 1)
	}

	if got := body["prompt_cache_key"]; got != testCacheKey {
		t.Fatalf("prompt_cache_key = %#v, want %#v", got, testCacheKey)
	}
}

func assertMessageInput(t *testing.T, rawInput any) {
	t.Helper()

	input, ok := rawInput.([]any)
	if !ok || len(input) != 2 {
		t.Fatalf("input = %#v, want 2 messages", rawInput)
	}

	assertMessage(t, input[0], messageRoleDeveloper, testLabeledInvariant, "input[0]")
	assertMessage(t, input[1], testRoleUser, "hi", "input[1]")
}

func assertMessage(t *testing.T, raw any, wantRole, wantContent, label string) {
	t.Helper()

	message, ok := raw.(map[string]any)
	if !ok {
		t.Fatalf("%s = %#v", label, raw)
	}

	if message["role"] != wantRole || message["content"] != wantContent {
		t.Fatalf("%s = %#v, want %s %s message", label, message, wantRole, wantContent)
	}
}

func assertCompletionImageInput(t *testing.T, rawInput any) {
	t.Helper()

	input, ok := rawInput.([]any)
	if !ok || len(input) != 2 {
		t.Fatalf("input = %#v, want developer and user messages", rawInput)
	}

	assertMessage(t, input[0], messageRoleDeveloper, testLabeledInvariant, "input[0]")
	assertCompletionImageUserMessage(t, input[1])
}

func assertCompletionImageUserMessage(t *testing.T, rawMessage any) {
	t.Helper()

	message, ok := rawMessage.(map[string]any)
	if !ok {
		t.Fatalf("input[1] = %#v, want object", rawMessage)
	}

	if got := message["role"]; got != testRoleUser {
		t.Fatalf("input[1].role = %#v, want user", got)
	}

	assertCompletionImageContent(t, message["content"])
}

func assertCompletionImageContent(t *testing.T, rawContent any) {
	t.Helper()

	content, ok := rawContent.([]any)
	if !ok || len(content) != 2 {
		t.Fatalf("input[1].content = %#v, want text and image content", rawContent)
	}

	assertCompletionImageTextItem(t, content[0])
	assertCompletionImageItem(t, content[1])
}

func assertCompletionImageTextItem(t *testing.T, rawItem any) {
	t.Helper()

	textItem, ok := rawItem.(map[string]any)
	if !ok || textItem["type"] != payloadTypeInputText || textItem["text"] != "describe image" {
		t.Fatalf("input[1].content[0] = %#v, want input_text describe image", rawItem)
	}
}

func assertCompletionImageItem(t *testing.T, rawItem any) {
	t.Helper()

	imageItem, ok := rawItem.(map[string]any)
	if !ok {
		t.Fatalf("input[1].content[1] = %#v, want object", rawItem)
	}

	if imageItem["type"] != "input_image" {
		t.Fatalf("input image type = %#v, want input_image", imageItem["type"])
	}

	if got := imageItem["image_url"]; got != "data:image/png;base64,aW1hZ2U=" {
		t.Fatalf("input image url = %#v, want data URL", got)
	}

	if got := imageItem["detail"]; got != testImageDetailHigh {
		t.Fatalf("input image detail = %#v, want %s", got, testImageDetailHigh)
	}
}
