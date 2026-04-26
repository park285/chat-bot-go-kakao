package cliproxy

import (
	"context"
	"errors"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

const (
	testResponsesPath         = "/v1/responses"
	testGeneratedImagePayload = "hello"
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
	if err := jsonx.NewDecoder(r.Body).Decode(&body); err != nil {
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

	if got := body["tool_choice"]; got != "auto" {
		t.Fatalf("tool_choice = %#v, want %#v", got, "auto")
	}

	tools, ok := body["tools"].([]any)
	if !ok || len(tools) != 1 {
		t.Fatalf("tools = %#v, want single web_search tool", body["tools"])
	}

	tool, ok := tools[0].(map[string]any)
	if !ok || tool["type"] != "web_search" {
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

	if got := body["reasoning_effort"]; got != "low" {
		t.Fatalf("reasoning_effort = %#v, want %#v", got, "low")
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

	assertMessage(t, messages[0], "system", "instructions", "messages[0]")
	assertMessage(t, messages[1], "user", "hi", "messages[1]")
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

	if got := jsonSchema["name"]; got != "assistant_response" {
		t.Fatalf("response_format.json_schema.name = %#v, want %#v", got, "assistant_response")
	}

	if got := jsonSchema["strict"]; got != true {
		t.Fatalf("response_format.json_schema.strict = %#v, want %#v", got, true)
	}

	schema, ok := jsonSchema["schema"].(map[string]any)
	if !ok {
		t.Fatalf("response_format.json_schema.schema = %#v, want object", jsonSchema["schema"])
	}

	if got := schema["type"]; got != "object" {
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

	if got := body["model"]; got != "kimi-k2.6" {
		t.Fatalf("model = %#v, want %#v", got, "kimi-k2.6")
	}

	if got := body["temperature"]; got != float64(1) {
		t.Fatalf("temperature = %#v, want %#v", got, 1)
	}

	if got := body["reasoning_effort"]; got != "low" {
		t.Fatalf("reasoning_effort = %#v, want %#v", got, "low")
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

	assertMessage(t, messages[0], "system", "instructions", "messages[0]")
	assertMessage(t, messages[1], "user", "hi", "messages[1]")
	assertMoonshotResponseFormat(t, body["response_format"])
}

func assertCompleteRequestCommonBody(t *testing.T, body map[string]any) {
	t.Helper()

	if got := body["model"]; got != "gpt-test" {
		t.Fatalf("model = %#v, want %#v", got, "gpt-test")
	}

	if got := body["temperature"]; got != float64(1) {
		t.Fatalf("temperature = %#v, want %#v", got, 1)
	}

	if got := body["prompt_cache_key"]; got != "cache-key-1" {
		t.Fatalf("prompt_cache_key = %#v, want %#v", got, "cache-key-1")
	}
}

func assertMessageInput(t *testing.T, rawInput any) {
	t.Helper()

	input, ok := rawInput.([]any)
	if !ok || len(input) != 2 {
		t.Fatalf("input = %#v, want 2 messages", rawInput)
	}

	assertMessage(t, input[0], "system", "instructions", "input[0]")
	assertMessage(t, input[1], "user", "hi", "input[1]")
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

func assertImageGenerationRequestBody(t *testing.T, body map[string]any) {
	t.Helper()

	const wantModel = "gpt-test"

	if got := body["model"]; got != wantModel {
		t.Fatalf("model = %#v, want %#v", got, wantModel)
	}

	if got := body["instructions"]; got != "draw safely" {
		t.Fatalf("instructions = %#v, want %#v", got, "draw safely")
	}

	if got := body["store"]; got != false {
		t.Fatalf("store = %#v, want %#v", got, false)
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

	if got := message["role"]; got != "user" {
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

	if got := contentItem["type"]; got != "input_text" {
		t.Fatalf("input[0].content[0].type = %#v, want %#v", got, "input_text")
	}

	if got := contentItem["text"]; got != "blue cube" {
		t.Fatalf("input[0].content[0].text = %#v, want %#v", got, "blue cube")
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

	if got := tool["size"]; got != "1024x1024" {
		t.Fatalf("tools[0].size = %#v, want %#v", got, "1024x1024")
	}

	if got := tool["quality"]; got != "high" {
		t.Fatalf("tools[0].quality = %#v, want %#v", got, "high")
	}

	if got := tool["action"]; got != "generate" {
		t.Fatalf("tools[0].action = %#v, want %#v", got, "generate")
	}

	if got := tool["output_format"]; got != "png" {
		t.Fatalf("tools[0].output_format = %#v, want %#v", got, "png")
	}
}

func TestNormalizeBaseURL(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name    string
		input   string
		wantURL string
	}{
		{name: "blank url stays blank", input: "   ", wantURL: ""},
		{name: "append version suffix", input: " http://proxy.example ", wantURL: "http://proxy.example/v1"},
		{name: "trim trailing slash", input: "http://proxy.example/", wantURL: "http://proxy.example/v1"},
		{name: "keep existing version suffix", input: "http://proxy.example/v1", wantURL: "http://proxy.example/v1"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			if got := normalizeBaseURL(tt.input); got != tt.wantURL {
				t.Fatalf("normalizeBaseURL() = %q, want %q", got, tt.wantURL)
			}
		})
	}
}

func TestNewClientAutoDetectsGoogleChatProviderFromBaseURL(t *testing.T) {
	t.Parallel()

	client := NewClient(" https://generativelanguage.googleapis.com/v1beta/openai/ ", "api-key", "gemini-test", "", 0.2, &ClientOptions{})
	if client == nil || client.openai == nil {
		t.Fatal("NewClient() returned nil client")
	}

	if client.provider != providerGoogleChatCompletions {
		t.Fatalf("provider = %q, want %q", client.provider, providerGoogleChatCompletions)
	}

	if client.baseURL != "https://generativelanguage.googleapis.com/v1beta/openai" {
		t.Fatalf("baseURL = %q, want trimmed google openai endpoint", client.baseURL)
	}
}

func TestNewClientAutoDetectsMoonshotChatProviderFromBaseURL(t *testing.T) {
	t.Parallel()

	client := NewClient(" https://api.moonshot.ai/ ", "api-key", "kimi-k2.6", "", 0.2, &ClientOptions{})
	if client == nil || client.openai == nil {
		t.Fatal("NewClient() returned nil client")
	}

	if client.provider != providerMoonshotChatCompletions {
		t.Fatalf("provider = %q, want %q", client.provider, providerMoonshotChatCompletions)
	}

	if client.baseURL != "https://api.moonshot.ai/v1" {
		t.Fatalf("baseURL = %q, want %q", client.baseURL, "https://api.moonshot.ai/v1")
	}
}

func TestConvertMessages(t *testing.T) {
	t.Parallel()

	converted := convertMessages([]Message{
		{Role: "system", Content: "system-content"},
		{Role: "assistant", Content: "assistant-content"},
		{Role: " user ", Content: "user-content"},
		{Role: "user", Content: "   "},
	})

	if len(converted) != 3 {
		t.Fatalf("len(converted) = %d, want %d", len(converted), 3)
	}

	wantRoles := []string{"system", "assistant", "user"}
	wantBodies := []string{"system-content", "assistant-content", "user-content"}

	for i := range converted {
		raw, err := jsonx.Marshal(converted[i])
		if err != nil {
			t.Fatalf("Marshal(converted[%d]) error = %v", i, err)
		}

		if !strings.Contains(string(raw), `"`+wantRoles[i]+`"`) {
			t.Fatalf("Marshal(converted[%d]) = %q, want to contain role %q", i, string(raw), wantRoles[i])
		}

		if !strings.Contains(string(raw), wantBodies[i]) {
			t.Fatalf("Marshal(converted[%d]) = %q, want to contain %q", i, string(raw), wantBodies[i])
		}
	}
}

func TestNewClientTrimsModelAndUsesDefaultTimeout(t *testing.T) {
	t.Parallel()

	client := NewClient("http://proxy.example", "api-key", " model-name ", " medium ", 0.2, &ClientOptions{})
	if client == nil || client.openai == nil {
		t.Fatal("NewClient() returned nil client")
	}

	if client.defaultModel != "model-name" {
		t.Fatalf("defaultModel = %q, want %q", client.defaultModel, "model-name")
	}

	if client.reasoningEffort != "medium" {
		t.Fatalf("reasoningEffort = %q, want %q", client.reasoningEffort, "medium")
	}

	if client.temperature != 1.0 {
		t.Fatalf("temperature = %v, want %v", client.temperature, 1.0)
	}

	timeoutClient := NewClient("http://proxy.example", "api-key", "model", "", 0, &ClientOptions{Timeout: 3 * time.Second})
	if timeoutClient == nil || timeoutClient.openai == nil {
		t.Fatal("NewClient() with timeout returned nil client")
	}
}

func TestWithDefaultClientOptions(t *testing.T) {
	t.Parallel()

	got := withDefaultClientOptions(&ClientOptions{})

	if got.Timeout != time.Minute {
		t.Fatalf("Timeout = %v, want %v", got.Timeout, time.Minute)
	}

	if got.DialTimeout != 3*time.Second {
		t.Fatalf("DialTimeout = %v, want %v", got.DialTimeout, 3*time.Second)
	}

	if got.ResponseHeaderTimeout != 5*time.Second {
		t.Fatalf("ResponseHeaderTimeout = %v, want %v", got.ResponseHeaderTimeout, 5*time.Second)
	}

	if got.IdleConnTimeout != 90*time.Second {
		t.Fatalf("IdleConnTimeout = %v, want %v", got.IdleConnTimeout, 90*time.Second)
	}

	if got.MaxIdleConns != 20 {
		t.Fatalf("MaxIdleConns = %d, want %d", got.MaxIdleConns, 20)
	}

	if got.MaxIdleConnsPerHost != 20 {
		t.Fatalf("MaxIdleConnsPerHost = %d, want %d", got.MaxIdleConnsPerHost, 20)
	}

	if got.BreakerInterval != time.Minute {
		t.Fatalf("BreakerInterval = %v, want %v", got.BreakerInterval, time.Minute)
	}

	if got.BreakerOpenTimeout != 30*time.Second {
		t.Fatalf("BreakerOpenTimeout = %v, want %v", got.BreakerOpenTimeout, 30*time.Second)
	}

	if got.BreakerFailureCount != 5 {
		t.Fatalf("BreakerFailureCount = %d, want %d", got.BreakerFailureCount, 5)
	}

	if got.BreakerHalfOpenMax != 1 {
		t.Fatalf("BreakerHalfOpenMax = %d, want %d", got.BreakerHalfOpenMax, 1)
	}
}

func TestWithDefaultClientOptionsPreservesExplicitValues(t *testing.T) {
	t.Parallel()

	want := ClientOptions{
		Timeout:               11 * time.Second,
		DialTimeout:           4 * time.Second,
		ResponseHeaderTimeout: 6 * time.Second,
		IdleConnTimeout:       99 * time.Second,
		MaxIdleConns:          7,
		MaxIdleConnsPerHost:   3,
		BreakerInterval:       2 * time.Minute,
		BreakerOpenTimeout:    40 * time.Second,
		BreakerFailureCount:   9,
		BreakerHalfOpenMax:    2,
	}

	got := withDefaultClientOptions(&want)

	if got != want {
		t.Fatalf("withDefaultClientOptions() = %#v, want %#v", got, want)
	}
}

func TestComplete(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertCompleteRequest(t, r, false)
		writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"  hello world  ","annotations":[]}]}],"usage":{"input_tokens":123,"input_tokens_details":{"cached_tokens":7},"output_tokens":45,"output_tokens_details":{"reasoning_tokens":11},"total_tokens":168}}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "low", 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: "system", Content: "instructions"},
			{Role: "user", Content: "hi"},
		},
		CacheKey: "cache-key-1",
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "hello world" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "hello world")
	}

	if got.Usage != (TokenUsage{
		InputTokens:     123,
		OutputTokens:    45,
		TotalTokens:     168,
		CachedInput:     7,
		ReasoningOutput: 11,
	}) {
		t.Fatalf("Complete().Usage = %#v", got.Usage)
	}
}

func TestGenerateImage(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != testResponsesPath {
			t.Fatalf("path = %q, want %q", r.URL.Path, testResponsesPath)
		}

		body := decodeRequestBody(t, r)
		assertImageGenerationRequestBody(t, body)

		writeTestSSE(t, w,
			"event: response.created\n"+
				"data: {\"type\":\"response.created\",\"sequence_number\":0,\"response\":{\"id\":\"resp-1\",\"model\":\"gpt-test\",\"status\":\"in_progress\",\"output\":[]}}\n\n",
			"event: response.output_item.done\n"+
				"data: {\"type\":\"response.output_item.done\",\"sequence_number\":1,\"output_index\":0,\"item\":{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"aGVsbG8=\"}}\n\n",
			"event: response.completed\n"+
				"data: {\"type\":\"response.completed\",\"sequence_number\":2,\"response\":{\"id\":\"resp-1\",\"model\":\"gpt-test\",\"status\":\"completed\",\"output\":[{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"aGVsbG8=\"},{\"id\":\"msg-1\",\"type\":\"message\",\"status\":\"completed\",\"role\":\"assistant\",\"content\":[{\"type\":\"output_text\",\"text\":\"생성 완료\",\"annotations\":[]}]}]}}\n\n",
		)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "low", 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.GenerateImage(t.Context(), &ImageGenerationRequest{
		Prompt:       "blue cube",
		Instructions: "draw safely",
		Size:         "1024x1024",
		Action:       "generate",
		OutputFormat: "png",
	})
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if got.Text != "생성 완료" {
		t.Fatalf("GenerateImage().Text = %q, want %q", got.Text, "생성 완료")
	}

	if got.MIMEType != "image/png" {
		t.Fatalf("GenerateImage().MIMEType = %q, want %q", got.MIMEType, "image/png")
	}

	if string(got.ImageData) != testGeneratedImagePayload {
		t.Fatalf("GenerateImage().ImageData = %q, want %q", string(got.ImageData), testGeneratedImagePayload)
	}

	if got.Model != "gpt-test" {
		t.Fatalf("GenerateImage().Model = %q, want %q", got.Model, "gpt-test")
	}
}

func TestGenerateImageEditIncludesInputImage(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != testResponsesPath {
			t.Fatalf("path = %q, want %q", r.URL.Path, testResponsesPath)
		}

		body := decodeRequestBody(t, r)
		assertImageGenerationEditRequestBody(t, body)
		writeGeneratedImageSSE(t, w)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "low", 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.GenerateImage(t.Context(), &ImageGenerationRequest{
		Prompt:       "make the background night sky",
		Instructions: "draw safely",
		Size:         "1024x1024",
		Action:       "edit",
		OutputFormat: "png",
		InputImages: []ImageGenerationInputImage{
			{Data: []byte("previous-image"), MIMEType: "image/png"},
		},
		InputFidelity: "high",
	})
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if string(got.ImageData) != testGeneratedImagePayload {
		t.Fatalf("GenerateImage().ImageData = %q, want %q", string(got.ImageData), testGeneratedImagePayload)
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

	if got := tool["input_fidelity"]; got != "high" {
		t.Fatalf("tool input_fidelity = %#v, want high", got)
	}
}

func writeGeneratedImageSSE(t *testing.T, w http.ResponseWriter) {
	t.Helper()

	writeTestSSE(t, w,
		"event: response.output_item.done\n"+
			"data: {\"type\":\"response.output_item.done\",\"sequence_number\":1,\"output_index\":0,\"item\":{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"aGVsbG8=\"}}\n\n",
	)
}

func TestGenerateImageIgnoresHTTPClientTimeoutWhenStreamStillProgresses(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != testResponsesPath {
			t.Fatalf("path = %q, want %q", r.URL.Path, testResponsesPath)
		}

		body := decodeRequestBody(t, r)
		assertImageGenerationRequestBody(t, body)

		writeDelayedImageGenerationEvents(t, w, 40*time.Millisecond)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "low", 0.4, &ClientOptions{
		Timeout:               20 * time.Millisecond,
		ResponseHeaderTimeout: time.Second,
	})

	ctx, cancel := context.WithTimeout(t.Context(), time.Second)
	defer cancel()

	got, err := client.GenerateImage(ctx, &ImageGenerationRequest{
		Prompt:       "blue cube",
		Instructions: "draw safely",
		Size:         "1024x1024",
		Action:       "generate",
		OutputFormat: "png",
	})
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if string(got.ImageData) != testGeneratedImagePayload {
		t.Fatalf("GenerateImage().ImageData = %q, want %q", string(got.ImageData), testGeneratedImagePayload)
	}
}

func TestGenerateImageIgnoresBlankKeepaliveFrames(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != testResponsesPath {
			t.Fatalf("path = %q, want %q", r.URL.Path, testResponsesPath)
		}

		body := decodeRequestBody(t, r)
		assertImageGenerationRequestBody(t, body)

		w.Header().Set("Content-Type", "text/event-stream")
		w.Header().Set("Cache-Control", "no-cache")

		flusher, ok := w.(http.Flusher)
		if !ok {
			t.Fatal("response writer does not implement http.Flusher")
		}

		if _, err := w.Write([]byte("\n")); err != nil {
			t.Fatalf("Write(blank keepalive) error = %v", err)
		}

		flusher.Flush()

		if _, err := w.Write([]byte(
			"event: response.output_item.done\n" +
				"data: {\"type\":\"response.output_item.done\",\"sequence_number\":1,\"output_index\":0,\"item\":{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"aGVsbG8=\"}}\n\n" +
				"event: response.completed\n" +
				"data: {\"type\":\"response.completed\",\"sequence_number\":2,\"response\":{\"id\":\"resp-1\",\"model\":\"gpt-test\",\"status\":\"completed\",\"output\":[{\"id\":\"img-1\",\"type\":\"image_generation_call\",\"status\":\"completed\",\"result\":\"aGVsbG8=\"}]}}\n\n",
		)); err != nil {
			t.Fatalf("Write(image events) error = %v", err)
		}

		flusher.Flush()
	}))
	defer server.Close()

	got, err := NewClient(server.URL, "api-key", "gpt-test", "low", 0.4, &ClientOptions{Timeout: time.Second}).GenerateImage(t.Context(), &ImageGenerationRequest{
		Prompt:       "blue cube",
		Instructions: "draw safely",
		Size:         "1024x1024",
		Action:       "generate",
		OutputFormat: "png",
	})
	if err != nil {
		t.Fatalf("GenerateImage() error = %v", err)
	}

	if string(got.ImageData) != testGeneratedImagePayload {
		t.Fatalf("GenerateImage().ImageData = %q, want %q", string(got.ImageData), testGeneratedImagePayload)
	}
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

func TestCompletePerRequestReasoningEffort(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name          string
		requestEffort string
		wantEffort    string
	}{
		{name: "override", requestEffort: " high ", wantEffort: "high"},
		{name: "fallback to client default", requestEffort: "", wantEffort: "low"},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			server := httptest.NewServer(reasoningEffortHandler(t, tc.wantEffort))
			defer server.Close()

			client := NewClient(server.URL, "api-key", "gpt-test", "low", 0.4, &ClientOptions{Timeout: time.Second})

			got, err := client.Complete(t.Context(), &CompletionRequest{
				Messages:        []Message{{Role: "user", Content: "hi"}},
				ReasoningEffort: tc.requestEffort,
			})
			if err != nil {
				t.Fatalf("Complete() error = %v", err)
			}

			if got.Text != "ok" {
				t.Fatalf("Complete().Text = %q, want %q", got.Text, "ok")
			}
		})
	}
}

func TestCompleteAttachesWebSearchToolWhenEnabled(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertCompleteRequest(t, r, true)
		writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"web result","annotations":[]}]}]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "low", 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: "system", Content: "instructions"},
			{Role: "user", Content: "hi"},
		},
		CacheKey:       "cache-key-1",
		AllowWebSearch: true,
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "web result" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "web result")
	}
}

func TestCompleteAttachesStructuredJSONSchemaFormatWhenRequested(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeRequestBody(t, r)
		assertCompleteRequestCommonBody(t, body)
		assertStructuredResponseFormat(t, body["text"])

		writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"{}","annotations":[]}]}]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "low", 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: "system", Content: "instructions"},
			{Role: "user", Content: "hi"},
		},
		CacheKey: "cache-key-1",
		ResponseFormat: &ResponseFormat{
			Name:   "assistant_response",
			Strict: true,
			Schema: map[string]any{"type": "object"},
		},
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "{}" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "{}")
	}
}

func TestCompletePrefersFinalAnswerMessageText(t *testing.T) {
	t.Parallel()

	got := completeWithRawResponse(t, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-0","type":"message","status":"completed","phase":"commentary","role":"assistant","content":[{"type":"output_text","text":"{\"tool_calls\":[{\"type\":\"function\",\"function\":{\"name\":\"web_search\",\"arguments\":{\"query\":\"닌텐도\"}}}]}","annotations":[]}]},{"id":"ws-1","type":"web_search_call","status":"completed","action":{"type":"search","query":"닌텐도","queries":["닌텐도"]}},{"id":"msg-1","type":"message","status":"completed","phase":"final_answer","role":"assistant","content":[{"type":"output_text","text":"{\"response_mode\":\"answer\",\"answer_body\":\"정답\",\"search_status\":\"web_search_used\",\"related_concepts\":[],\"sources\":[]}","annotations":[]}]}]}`)

	if got.Text != "{\"response_mode\":\"answer\",\"answer_body\":\"정답\",\"search_status\":\"web_search_used\",\"related_concepts\":[],\"sources\":[]}" {
		t.Fatalf("Complete().Text = %q", got.Text)
	}
}

func TestCompleteSkipsToolCallEnvelopeWithoutFinalAnswer(t *testing.T) {
	t.Parallel()

	got := completeWithRawResponse(t, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-0","type":"message","status":"completed","phase":"commentary","role":"assistant","content":[{"type":"output_text","text":"{\"tool_calls\":[{\"type\":\"function\",\"function\":{\"name\":\"web_search\",\"arguments\":{\"query\":\"닌텐도\"}}}]}","annotations":[]}]}]}`)

	if got.Text != "" {
		t.Fatalf("Complete().Text = %q, want empty when only tool-call envelope is present", got.Text)
	}
}

func completeWithRawResponse(t *testing.T, raw string) CompletionResult {
	t.Helper()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertCompleteRequest(t, r, true)
		writeTestJSONResponse(t, w, raw)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "low", 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: "system", Content: "instructions"},
			{Role: "user", Content: "hi"},
		},
		AllowWebSearch: true,
		CacheKey:       "cache-key-1",
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	return got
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

	if got := format["name"]; got != "assistant_response" {
		t.Fatalf("text.format.name = %#v, want %#v", got, "assistant_response")
	}

	if got := format["strict"]; got != true {
		t.Fatalf("text.format.strict = %#v, want %#v", got, true)
	}

	schema, ok := format["schema"].(map[string]any)
	if !ok {
		t.Fatalf("text.format.schema = %#v, want object", format["schema"])
	}

	if got := schema["type"]; got != "object" {
		t.Fatalf("text.format.schema.type = %#v, want %#v", got, "object")
	}
}

func TestCompletePerRequestModelOverride(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name      string
		reqModel  string
		wantModel string
	}{
		{name: "override", reqModel: " custom-model ", wantModel: "custom-model"},
		{name: "fallback to client default", reqModel: "", wantModel: "gpt-test"},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
				body := decodeRequestBody(t, r)
				if got := body["model"]; got != tc.wantModel {
					t.Fatalf("model = %#v, want %q", got, tc.wantModel)
				}

				writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"`+tc.wantModel+`","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"ok","annotations":[]}]}]}`)
			}))
			defer server.Close()

			client := NewClient(server.URL, "api-key", "gpt-test", "", 0.4, &ClientOptions{Timeout: time.Second})

			got, err := client.Complete(t.Context(), &CompletionRequest{
				Messages: []Message{{Role: "user", Content: "hi"}},
				Model:    tc.reqModel,
			})
			if err != nil {
				t.Fatalf("Complete() error = %v", err)
			}

			if got.Text != "ok" {
				t.Fatalf("Complete().Text = %q, want %q", got.Text, "ok")
			}
		})
	}
}

func TestCompleteUsesFixedTemperatureOne(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name    string
		reqTemp *float64
		want    float64
	}{
		{name: "ignores request override", want: 1},
		{name: "ignores client default", reqTemp: nil, want: 1},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			reqTemp := tc.reqTemp
			if tc.name == "ignores request override" {
				reqTemp = new(float64)
				*reqTemp = 0.9
			}

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
				body := decodeRequestBody(t, r)
				if got := body["temperature"]; got != tc.want {
					t.Fatalf("temperature = %#v, want %v", got, tc.want)
				}

				writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"ok","annotations":[]}]}]}`)
			}))
			defer server.Close()

			client := NewClient(server.URL, "api-key", "gpt-test", "", 0.4, &ClientOptions{Timeout: time.Second})

			got, err := client.Complete(t.Context(), &CompletionRequest{
				Messages:    []Message{{Role: "user", Content: "hi"}},
				Temperature: reqTemp,
			})
			if err != nil {
				t.Fatalf("Complete() error = %v", err)
			}

			if got.Text != "ok" {
				t.Fatalf("Complete().Text = %q, want %q", got.Text, "ok")
			}
		})
	}
}

func TestCompleteKimi26ResponsesForcesTemperatureOne(t *testing.T) {
	t.Parallel()

	reqTemp := 0.2

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeRequestBody(t, r)
		if got := body["model"]; got != "kimi-k2.6" {
			t.Fatalf("model = %#v, want %#v", got, "kimi-k2.6")
		}

		if got := body["temperature"]; got != float64(1) {
			t.Fatalf("temperature = %#v, want %#v", got, float64(1))
		}

		writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"kimi-k2.6","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"ok","annotations":[]}]}]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "", 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.Complete(t.Context(), &CompletionRequest{
		Messages:    []Message{{Role: "user", Content: "hi"}},
		Model:       "kimi-k2.6",
		Temperature: &reqTemp,
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "ok" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "ok")
	}
}

func TestStreamKimi26ResponsesForcesTemperatureOne(t *testing.T) {
	t.Parallel()

	reqTemp := 0.2
	client := NewClient("http://proxy.example", "api-key", "gpt-test", "", 0.4, &ClientOptions{Timeout: time.Second})

	raw, err := client.buildStreamRequestBody(&CompletionRequest{
		Messages:    []Message{{Role: "user", Content: "hi"}},
		Model:       "kimi-2.6",
		Temperature: &reqTemp,
	})
	if err != nil {
		t.Fatalf("buildStreamRequestBody() error = %v", err)
	}

	var body map[string]any
	if err := jsonx.Unmarshal(raw, &body); err != nil {
		t.Fatalf("json.Unmarshal() error = %v", err)
	}

	if got := body["temperature"]; got != float64(1) {
		t.Fatalf("temperature = %#v, want %#v", got, float64(1))
	}
}

func TestCompleteEmptyChoices(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "", 0, &ClientOptions{
		Timeout:             time.Second,
		BreakerEnabled:      true,
		BreakerFailureCount: 5,
	})

	got, err := client.Complete(t.Context(), &CompletionRequest{Messages: []Message{{Role: "user", Content: "hi"}}})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "" {
		t.Fatalf("Complete().Text = %q, want empty string", got.Text)
	}
}

func TestCompleteCircuitBreakerOpensAfterRepeatedFailures(t *testing.T) {
	t.Parallel()

	hits := 0

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		hits++

		http.Error(w, "upstream failed", http.StatusBadGateway)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "", 0, &ClientOptions{
		Timeout:             time.Second,
		BreakerEnabled:      true,
		BreakerFailureCount: 5,
	})

	for i := range 5 {
		_, err := client.Complete(t.Context(), &CompletionRequest{Messages: []Message{{Role: "user", Content: "hi"}}})
		if err == nil {
			t.Fatalf("Complete() error = nil on attempt %d", i+1)
		}
	}

	hitsAfterFailures := hits

	_, err := client.Complete(t.Context(), &CompletionRequest{Messages: []Message{{Role: "user", Content: "hi"}}})
	if !errors.Is(err, errResponseBreakerOpen) {
		t.Fatalf("Complete() error = %v, want errResponseBreakerOpen", err)
	}

	if hits != hitsAfterFailures {
		t.Fatalf("server hits after open-state call = %d, want %d", hits, hitsAfterFailures)
	}
}

func TestCompleteStreamParsesSSEResponses(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertCompleteRequest(t, r, true)
		writeTestSSE(t, w,
			"event: response.created\n"+
				"data: {\"type\":\"response.created\"}\n\n",
			"event: response.output_text.delta\n"+
				"data: {\"type\":\"response.output_text.delta\",\"delta\":\"hello\"}\n\n",
			"event: response.output_text.delta\n"+
				"data: {\"type\":\"response.output_text.delta\",\"delta\":\" world\"}\n\n",
			"event: response.completed\n"+
				"data: {\"type\":\"response.completed\",\"response\":{\"model\":\"gpt-test\",\"usage\":{\"input_tokens\":12,\"input_tokens_details\":{\"cached_tokens\":3},\"output_tokens\":5,\"output_tokens_details\":{\"reasoning_tokens\":2},\"total_tokens\":17}}}\n\n",
		)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "low", 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.CompleteStream(t.Context(), &CompletionRequest{
		Messages:       []Message{{Role: "system", Content: "instructions"}, {Role: "user", Content: "hi"}},
		CacheKey:       "cache-key-1",
		AllowWebSearch: true,
	}, nil)
	if err != nil {
		t.Fatalf("CompleteStream() error = %v", err)
	}

	if got.Text != "hello world" {
		t.Fatalf("CompleteStream().Text = %q, want %q", got.Text, "hello world")
	}

	if got.Model != "gpt-test" {
		t.Fatalf("CompleteStream().Model = %q, want %q", got.Model, "gpt-test")
	}

	if got.Usage.TotalTokens != 17 || got.Usage.CachedInput != 3 || got.Usage.ReasoningOutput != 2 {
		t.Fatalf("CompleteStream().Usage = %#v", got.Usage)
	}
}

func TestCompleteStreamFailsOnBrokenCompletedEventAfterDelta(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestSSE(t, w,
			"event: response.output_text.delta\n"+
				"data: {\"type\":\"response.output_text.delta\",\"delta\":\"partial ok\"}\n\n",
			"event: response.completed\n"+
				"data: {\"type\":\"response.completed\",\"response\":",
		)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", "low", 0.4, &ClientOptions{Timeout: time.Second})

	_, err := client.CompleteStream(t.Context(), &CompletionRequest{
		Messages: []Message{{Role: "user", Content: "hi"}},
	}, nil)
	if err == nil || !strings.Contains(err.Error(), "decode response.completed") {
		t.Fatalf("CompleteStream() error = %v, want broken completed event failure", err)
	}
}

func TestCompleteGoogleChatCompletions(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertGoogleChatRequest(t, r, false)

		body := decodeRequestBody(t, r)
		assertGoogleChatRequestBody(t, body, false)
		assertGoogleStructuredResponseFormat(t, body["response_format"])

		writeTestJSONResponse(t, w, `{"id":"chatcmpl-1","object":"chat.completion","created":1,"model":"gemini-test","choices":[{"index":0,"finish_reason":"stop","message":{"role":"assistant","content":"  hello google  "}}],"usage":{"prompt_tokens":12,"prompt_tokens_details":{"cached_tokens":2},"completion_tokens":5,"completion_tokens_details":{"reasoning_tokens":1},"total_tokens":17}}`)
	}))
	defer server.Close()

	client := NewClient(server.URL+"/v1beta/openai", "api-key", "gemini-test", "low", 0.4, &ClientOptions{
		Timeout:  time.Second,
		Provider: "google_chat_completions",
	})

	got, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: "system", Content: "instructions"},
			{Role: "user", Content: "hi"},
		},
		AllowWebSearch: true,
		CacheKey:       "cache-key-1",
		ResponseFormat: &ResponseFormat{
			Name:   "assistant_response",
			Strict: true,
			Schema: map[string]any{"type": "object"},
		},
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "hello google" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "hello google")
	}

	if got.Usage != (TokenUsage{
		InputTokens:     12,
		OutputTokens:    5,
		TotalTokens:     17,
		CachedInput:     2,
		ReasoningOutput: 1,
	}) {
		t.Fatalf("Complete().Usage = %#v", got.Usage)
	}
}

func TestCompleteMoonshotChatCompletions(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertMoonshotChatRequest(t, r, false)

		body := decodeRequestBody(t, r)
		assertMoonshotChatRequestBody(t, body)

		writeTestJSONResponse(t, w, `{"id":"chatcmpl-1","object":"chat.completion","created":1,"model":"kimi-k2.6","choices":[{"index":0,"finish_reason":"stop","message":{"role":"assistant","content":"  hello kimi  "}}],"usage":{"prompt_tokens":12,"cached_tokens":2,"completion_tokens":5,"completion_tokens_details":{"reasoning_tokens":1},"total_tokens":17}}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "kimi-k2.6", "low", 0.4, &ClientOptions{
		Timeout:  time.Second,
		Provider: "moonshot_chat_completions",
	})

	got, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: "system", Content: "instructions"},
			{Role: "user", Content: "hi"},
		},
		AllowWebSearch: true,
		CacheKey:       "cache-key-1",
		ResponseFormat: &ResponseFormat{
			Name:   "assistant_response",
			Strict: true,
			Schema: map[string]any{"type": "object"},
		},
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "hello kimi" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "hello kimi")
	}

	if got.Usage != (TokenUsage{
		InputTokens:     12,
		OutputTokens:    5,
		TotalTokens:     17,
		CachedInput:     2,
		ReasoningOutput: 1,
	}) {
		t.Fatalf("Complete().Usage = %#v", got.Usage)
	}
}

func TestCompleteStreamGoogleChatCompletions(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertGoogleChatRequest(t, r, true)

		writeTestSSE(t, w,
			"data: {\"id\":\"chatcmpl-1\",\"object\":\"chat.completion.chunk\",\"created\":1,\"model\":\"gemini-test\",\"choices\":[{\"index\":0,\"delta\":{\"role\":\"assistant\",\"content\":\"hello\"},\"finish_reason\":null}],\"usage\":null}\n\n",
			"data: {\"id\":\"chatcmpl-1\",\"object\":\"chat.completion.chunk\",\"created\":1,\"model\":\"gemini-test\",\"choices\":[{\"index\":0,\"delta\":{\"content\":\" google\"},\"finish_reason\":null}],\"usage\":null}\n\n",
			"data: {\"id\":\"chatcmpl-1\",\"object\":\"chat.completion.chunk\",\"created\":1,\"model\":\"gemini-test\",\"choices\":[],\"usage\":{\"prompt_tokens\":12,\"prompt_tokens_details\":{\"cached_tokens\":2},\"completion_tokens\":5,\"completion_tokens_details\":{\"reasoning_tokens\":1},\"total_tokens\":17}}\n\n",
			"data: {\"id\":\"chatcmpl-1\",\"object\":\"chat.completion.chunk\",\"created\":1,\"model\":\"gemini-test\",\"choices\":[{\"index\":0,\"delta\":{},\"finish_reason\":\"stop\"}],\"usage\":null}\n\n",
			"data: [DONE]\n\n",
		)
	}))
	defer server.Close()

	client := NewClient(server.URL+"/v1beta/openai", "api-key", "gemini-test", "low", 0.4, &ClientOptions{
		Timeout:  time.Second,
		Provider: "google_chat_completions",
	})

	firstTokenCalls := 0

	got, err := client.CompleteStream(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: "system", Content: "instructions"},
			{Role: "user", Content: "hi"},
		},
		AllowWebSearch: true,
		CacheKey:       "cache-key-1",
	}, func() {
		firstTokenCalls++
	})
	if err != nil {
		t.Fatalf("CompleteStream() error = %v", err)
	}

	if got.Text != "hello google" {
		t.Fatalf("CompleteStream().Text = %q, want %q", got.Text, "hello google")
	}

	if got.Model != "gemini-test" {
		t.Fatalf("CompleteStream().Model = %q, want %q", got.Model, "gemini-test")
	}

	if got.Usage != (TokenUsage{
		InputTokens:     12,
		OutputTokens:    5,
		TotalTokens:     17,
		CachedInput:     2,
		ReasoningOutput: 1,
	}) {
		t.Fatalf("CompleteStream().Usage = %#v", got.Usage)
	}

	if firstTokenCalls != 1 {
		t.Fatalf("onFirstToken calls = %d, want 1", firstTokenCalls)
	}
}
