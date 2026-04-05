package cliproxy

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

func writeTestJSONResponse(t *testing.T, w http.ResponseWriter, body string) {
	t.Helper()

	w.Header().Set("Content-Type", "application/json")

	if _, err := w.Write([]byte(body)); err != nil {
		t.Fatalf("Write(response body) error = %v", err)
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

	if r.URL.Path != "/v1/responses" {
		t.Fatalf("path = %q, want %q", r.URL.Path, "/v1/responses")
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

func assertCompleteRequestCommonBody(t *testing.T, body map[string]any) {
	t.Helper()

	if got := body["model"]; got != "gpt-test" {
		t.Fatalf("model = %#v, want %#v", got, "gpt-test")
	}

	if got := body["temperature"]; got != float64(0.4) {
		t.Fatalf("temperature = %#v, want %#v", got, 0.4)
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

	if client.temperature != 0.2 {
		t.Fatalf("temperature = %v, want %v", client.temperature, 0.2)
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

func TestCompletePerRequestTemperatureOverride(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name    string
		reqTemp *float64
		want    float64
	}{
		{name: "override", want: 0.9},
		{name: "fallback to client default", reqTemp: nil, want: 0.4},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			reqTemp := tc.reqTemp
			if tc.name == "override" {
				reqTemp = new(float64)
				*reqTemp = tc.want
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
