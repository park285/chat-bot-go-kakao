package cliproxy

import (
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"fmt"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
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

// writeTestChatCompletionStream은 chat.completion 본문을 같은 내용의 chunk 스트림으로 보낸다.
func writeTestChatCompletionStream(t *testing.T, w http.ResponseWriter, completion string) {
	t.Helper()

	type chunkChoice struct {
		Index        int               `json:"index"`
		Delta        map[string]string `json:"delta"`
		FinishReason string            `json:"finish_reason,omitempty"`
	}

	type chunk struct {
		ID      string         `json:"id"`
		Object  string         `json:"object"`
		Created int64          `json:"created"`
		Model   string         `json:"model"`
		Choices []chunkChoice  `json:"choices"`
		Usage   jsontext.Value `json:"usage,omitempty"`
	}

	var decoded struct {
		ID      string `json:"id"`
		Created int64  `json:"created"`
		Model   string `json:"model"`
		Choices []struct {
			Index        int    `json:"index"`
			FinishReason string `json:"finish_reason"`
			Message      struct {
				Role    string `json:"role"`
				Content string `json:"content"`
			} `json:"message"`
		} `json:"choices"`
		Usage jsontext.Value `json:"usage"`
	}

	if err := jsonv2.Unmarshal([]byte(completion), &decoded); err != nil {
		t.Fatalf("Unmarshal(chat completion) error = %v", err)
	}

	event := func(choices []chunkChoice, usage jsontext.Value) string {
		raw, err := jsonv2.Marshal(chunk{
			ID: decoded.ID, Object: "chat.completion.chunk", Created: decoded.Created, Model: decoded.Model,
			Choices: choices, Usage: usage,
		})
		if err != nil {
			t.Fatalf("Marshal(chat completion chunk) error = %v", err)
		}

		return "data: " + string(raw) + "\n\n"
	}

	events := make([]string, 0, len(decoded.Choices)*2+2)

	for _, choice := range decoded.Choices {
		events = append(events,
			event([]chunkChoice{{Index: choice.Index, Delta: map[string]string{"role": choice.Message.Role, "content": choice.Message.Content}}}, nil),
			event([]chunkChoice{{Index: choice.Index, Delta: map[string]string{}, FinishReason: choice.FinishReason}}, nil),
		)
	}

	if len(decoded.Usage) > 0 {
		events = append(events, event([]chunkChoice{}, decoded.Usage))
	}

	writeTestSSE(t, w, append(events, "data: [DONE]\n\n")...)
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

	if err := jsonv2.UnmarshalRead(r.Body, &body); err != nil {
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

func assertGoogleChatRequestBody(t *testing.T, body map[string]any) {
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

	if got, ok := body["stream"].(bool); !ok || !got {
		t.Fatalf("stream = %#v, want true", body["stream"])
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

// assertJSONObjectResponseFormat는 prompt-schema provider(DeepSeek)의 json_object 응답 형식을 검사한다.
func assertJSONObjectResponseFormat(t *testing.T, raw any) {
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

	if _, ok := body["response_format"]; ok {
		t.Fatalf("response_format = %#v, want omitted for plain moonshot request", body["response_format"])
	}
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

		testutil.WriteResponsesCompleted(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"ok","annotations":[]}]}]}`)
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
		testutil.WriteResponsesCompleted(t, w, raw)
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
