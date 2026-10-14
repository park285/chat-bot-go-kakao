package claude

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"io"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync/atomic"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

const (
	testModel = "claude-test-model"
	// 테스트 스키마·이벤트 map에서 쓰는 JSON "type" 키다.
	typeKey = "type"
)

type capturedRequest struct {
	path      string
	apiKey    string
	workspace string
	body      map[string]any
}

func newTestServer(t *testing.T, status int, contentType, body string) (*Client, *capturedRequest, *atomic.Int32) {
	t.Helper()

	captured := &capturedRequest{}
	hits := &atomic.Int32{}

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		hits.Add(1)

		raw, err := io.ReadAll(r.Body)
		if err != nil {
			t.Errorf("read request body: %v", err)
		}

		captured.path = r.URL.Path
		captured.apiKey = r.Header.Get("X-Api-Key")
		captured.workspace = r.Header.Get("Anthropic-Workspace-Id")
		captured.body = map[string]any{}

		if err := jsonv2.Unmarshal(raw, &captured.body); err != nil {
			t.Errorf("decode request body: %v", err)
		}

		w.Header().Set("Content-Type", contentType)
		w.WriteHeader(status)

		if _, err := io.WriteString(w, body); err != nil {
			t.Errorf("write response body: %v", err)
		}
	}))
	t.Cleanup(server.Close)

	client, err := NewClient(Config{APIKey: "test-key", WorkspaceID: "wrkspc_test", Model: testModel, Effort: "medium", BaseURL: server.URL})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	return client, captured, hits
}

func structuredRequest() *cliproxy.CompletionRequest {
	return &cliproxy.CompletionRequest{
		Messages: []cliproxy.Message{
			{Role: cliproxy.MessageRoleSystem, Content: "system rules", CacheBreakpoint: true},
			{Role: cliproxy.MessageRoleDeveloper, Content: "developer rules"},
			{Role: cliproxy.MessageRoleUser, Content: "earlier question", CacheBreakpoint: true},
			{Role: "assistant", Content: "earlier answer"},
			{Role: cliproxy.MessageRoleUser, Content: "current question"},
		},
		InputImages:    []cliproxy.ImageGenerationInputImage{{Data: []byte("png-bytes"), MIMEType: "image/png"}},
		AllowWebSearch: true,
		MaxToolCalls:   2,
		ResponseFormat: &cliproxy.ResponseFormat{Name: "answer", Schema: map[string]any{
			typeKey: "object", "required": []any{"items"},
			"properties": map[string]any{"items": map[string]any{typeKey: "array", "items": map[string]any{typeKey: "string"}, "maxItems": 4}},
		}},
	}
}

const searchedMessage = `{
  "id": "msg_1", "type": "message", "role": "assistant", "model": "claude-test-model-served",
  "content": [
    {"type": "thinking", "thinking": "", "signature": "sig"},
    {"type": "server_tool_use", "id": "srv_1", "name": "web_search", "input": {"query": "q"}},
    {"type": "web_search_tool_result", "tool_use_id": "srv_1", "content": [
      {"type": "web_search_result", "title": " Source ", "url": "https://example.com/a", "encrypted_content": "secret", "page_age": ""},
      {"type": "web_search_result", "title": "Plain", "url": "http://example.com/insecure", "encrypted_content": "secret", "page_age": ""}
    ]},
    {"type": "text", "text": "{\"answer\":"},
    {"type": "text", "text": "\"ok\"}"}
  ],
  "stop_reason": "end_turn", "stop_sequence": null,
  "usage": {"input_tokens": 100, "output_tokens": 40, "cache_read_input_tokens": 30, "cache_creation_input_tokens": 20,
    "server_tool_use": {"web_search_requests": 1, "web_fetch_requests": 0}}
}`

func TestCompleteSendsStructuredClaudeRequest(t *testing.T) {
	t.Parallel()

	client, captured, _ := newTestServer(t, http.StatusOK, "text/event-stream", messageSSE(t, searchedMessage))

	if _, err := client.Complete(t.Context(), structuredRequest()); err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if captured.path != "/v1/messages" || captured.apiKey != "test-key" || captured.workspace != "wrkspc_test" {
		t.Fatalf("request path/key/workspace = %q/%t/%q", captured.path, captured.apiKey == "test-key", captured.workspace)
	}

	for _, field := range []string{"temperature", "thinking", "tool_choice"} {
		if value, ok := captured.body[field]; ok {
			t.Fatalf("request must not send %s: %v", field, value)
		}
	}

	messages, ok := captured.body["messages"].([]any)
	if !ok || len(messages) != 3 {
		t.Fatalf("messages = %v", messages)
	}

	// 공급자 wire 형식을 렌더링한 문자열로 비교해 SDK 직렬화 변경을 잡는다.
	exact := map[string]string{
		"model":      testModel,
		"max_tokens": fmt.Sprint(maxOutputTokens),
		"stream":     "true",
		"tools":      "[map[max_uses:2 name:web_search type:web_search_20260209]]",
	}
	for field, want := range exact {
		if got := fmt.Sprint(captured.body[field]); got != want {
			t.Errorf("%s = %s, want %s", field, got, want)
		}
	}

	contains := map[string][]string{
		"system":            {"system rules", "developer rules", "cache_control:map[type:ephemeral]"},
		"output_config":     {"effort:medium", "type:json_schema", "additionalProperties:false", "description:{maxItems: 4}"},
		"history message":   {"earlier question", "cache_control:map[type:ephemeral]"},
		"current message":   {"current question", "media_type:image/png"},
		"assistant message": {"role:assistant", "earlier answer"},
	}
	rendered := map[string]string{
		"system":            fmt.Sprint(captured.body["system"]),
		"output_config":     fmt.Sprint(captured.body["output_config"]),
		"history message":   fmt.Sprint(messages[0]),
		"assistant message": fmt.Sprint(messages[1]),
		"current message":   fmt.Sprint(messages[2]),
	}

	for name, parts := range contains {
		for _, part := range parts {
			if !strings.Contains(rendered[name], part) {
				t.Errorf("%s = %s, want containing %q", name, rendered[name], part)
			}
		}
	}
}

func TestCompleteParsesSearchUsageAndCitations(t *testing.T) {
	t.Parallel()

	client, _, _ := newTestServer(t, http.StatusOK, "text/event-stream", messageSSE(t, searchedMessage))

	result, err := client.Complete(t.Context(), structuredRequest())
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if result.Text != `{"answer":"ok"}` || result.Model != "claude-test-model-served" {
		t.Fatalf("result text/model = %q/%q", result.Text, result.Model)
	}

	wantUsage := cliproxy.TokenUsage{InputTokens: 150, OutputTokens: 40, TotalTokens: 190, CachedInput: 30, CacheWrite: 20}
	if result.Usage != wantUsage || !result.UsageReported {
		t.Fatalf("usage = %#v reported:%t", result.Usage, result.UsageReported)
	}

	if result.WebSearchCalls != 1 || !result.AdditionalCostUnknown {
		t.Fatalf("search calls = %d additionalCostUnknown:%t", result.WebSearchCalls, result.AdditionalCostUnknown)
	}

	// http 출처는 기존 정규화 계약에 따라 제외된다.
	if len(result.Citations) != 1 || result.Citations[0].URL != "https://example.com/a" || result.Citations[0].Title != "Source" {
		t.Fatalf("citations = %#v", result.Citations)
	}
}

func TestCompleteRejectsUnsuccessfulTerminalStates(t *testing.T) {
	t.Parallel()

	tests := map[string]struct {
		body    string
		req     *cliproxy.CompletionRequest
		wantErr error
	}{
		"refusal": {
			body:    `{"id":"m","type":"message","role":"assistant","model":"m","content":[],"stop_reason":"refusal","stop_details":{"type":"refusal","category":"cyber","explanation":"x"},"usage":{"input_tokens":1,"output_tokens":0}}`,
			req:     &cliproxy.CompletionRequest{Messages: []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "q"}}},
			wantErr: ErrRefused,
		},
		"max tokens": {
			body:    `{"id":"m","type":"message","role":"assistant","model":"m","content":[{"type":"text","text":"cut"}],"stop_reason":"max_tokens","usage":{"input_tokens":1,"output_tokens":1}}`,
			req:     &cliproxy.CompletionRequest{Messages: []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "q"}}},
			wantErr: ErrInvalidResponse,
		},
		"required search missing": {
			body:    `{"id":"m","type":"message","role":"assistant","model":"m","content":[{"type":"text","text":"ok"}],"stop_reason":"end_turn","usage":{"input_tokens":1,"output_tokens":1}}`,
			req:     &cliproxy.CompletionRequest{Messages: []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "q"}}, RequireWebSearch: true},
			wantErr: ErrInvalidResponse,
		},
	}

	for name, tt := range tests {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			client, _, _ := newTestServer(t, http.StatusOK, "text/event-stream", messageSSE(t, tt.body))

			if _, err := client.Complete(t.Context(), tt.req); !errors.Is(err, tt.wantErr) {
				t.Fatalf("Complete() error = %v, want %v", err, tt.wantErr)
			}
		})
	}
}

func TestCompleteDoesNotRetryOrExposeProviderErrorBody(t *testing.T) {
	t.Parallel()

	client, _, hits := newTestServer(t, http.StatusTooManyRequests, "application/json",
		`{"type":"error","error":{"type":"rate_limit_error","message":"echo user prompt secret"}}`)

	_, err := client.Complete(t.Context(), &cliproxy.CompletionRequest{Messages: []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "q"}}})
	if !errors.Is(err, ErrProviderRequest) || !strings.Contains(err.Error(), "HTTP 429") {
		t.Fatalf("Complete() error = %v", err)
	}

	if strings.Contains(err.Error(), "secret") {
		t.Fatalf("provider error body leaked: %v", err)
	}

	if hits.Load() != 1 {
		t.Fatalf("provider hits = %d, want 1 (no SDK retry)", hits.Load())
	}
}

const streamBody = "event: message_start\n" +
	`data: {"type":"message_start","message":{"id":"m","type":"message","role":"assistant","model":"claude-test-model","content":[],"stop_reason":null,"usage":{"input_tokens":10,"output_tokens":1}}}` + "\n\n" +
	"event: content_block_start\n" +
	`data: {"type":"content_block_start","index":0,"content_block":{"type":"text","text":""}}` + "\n\n" +
	"event: content_block_delta\n" +
	`data: {"type":"content_block_delta","index":0,"delta":{"type":"text_delta","text":"hel"}}` + "\n\n" +
	"event: content_block_delta\n" +
	`data: {"type":"content_block_delta","index":0,"delta":{"type":"text_delta","text":"lo"}}` + "\n\n" +
	"event: content_block_stop\n" +
	`data: {"type":"content_block_stop","index":0}` + "\n\n" +
	"event: message_delta\n" +
	`data: {"type":"message_delta","delta":{"stop_reason":"end_turn","stop_sequence":null},"usage":{"output_tokens":5}}` + "\n\n" +
	"event: message_stop\n" +
	`data: {"type":"message_stop"}` + "\n\n"

func TestCompleteStreamAccumulatesTextAndSignalsFirstTokenOnce(t *testing.T) {
	t.Parallel()

	client, captured, _ := newTestServer(t, http.StatusOK, "text/event-stream", streamBody)

	var firstTokens int

	result, err := client.CompleteStream(t.Context(),
		&cliproxy.CompletionRequest{Messages: []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "q"}}, ReasoningEffort: "LOW"},
		func() { firstTokens++ })
	if err != nil {
		t.Fatalf("CompleteStream() error = %v", err)
	}

	if captured.body["stream"] != true || fmt.Sprint(captured.body["output_config"]) != "map[effort:low]" {
		t.Fatalf("stream/output_config = %v/%v", captured.body["stream"], captured.body["output_config"])
	}

	if result.Text != "hello" || firstTokens != 1 {
		t.Fatalf("text/firstTokens = %q/%d", result.Text, firstTokens)
	}

	if result.Usage.InputTokens != 10 || result.Usage.OutputTokens != 5 {
		t.Fatalf("usage = %#v", result.Usage)
	}
}

func TestCountInputTokensUsesCountEndpoint(t *testing.T) {
	t.Parallel()

	client, captured, _ := newTestServer(t, http.StatusOK, "application/json", `{"input_tokens": 321}`)

	got, err := client.CountInputTokens(t.Context(), structuredRequest())
	if err != nil {
		t.Fatalf("CountInputTokens() error = %v", err)
	}

	if got != 321 || captured.path != "/v1/messages/count_tokens" {
		t.Fatalf("count/path = %d/%q", got, captured.path)
	}

	if _, ok := captured.body["max_tokens"]; ok {
		t.Fatal("count_tokens request must not send max_tokens")
	}

	if fmt.Sprint(captured.body["tools"]) != "[map[max_uses:2 name:web_search type:web_search_20260209]]" {
		t.Fatalf("count tools = %v", captured.body["tools"])
	}
}

func TestBuildRequestRejectsUnsupportedInputs(t *testing.T) {
	t.Parallel()

	client, _, hits := newTestServer(t, http.StatusOK, "text/event-stream", messageSSE(t, searchedMessage))

	tests := map[string]struct {
		req     *cliproxy.CompletionRequest
		wantErr string
	}{
		"video": {
			req:     &cliproxy.CompletionRequest{Messages: []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "q"}}, InputVideoURLs: []string{"https://youtu.be/x"}},
			wantErr: cliproxy.ErrVideoInputUnsupported.Error(),
		},
		"unknown effort": {
			req:     &cliproxy.CompletionRequest{Messages: []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "q"}}, ReasoningEffort: "minimal"},
			wantErr: "claude effort must be",
		},
		"assistant last": {
			req:     &cliproxy.CompletionRequest{Messages: []cliproxy.Message{{Role: cliproxy.MessageRoleUser, Content: "q"}, {Role: "assistant", Content: "a"}}},
			wantErr: "must end with a user message",
		},
		"too many cache breakpoints": {
			req: &cliproxy.CompletionRequest{Messages: []cliproxy.Message{
				{Role: cliproxy.MessageRoleSystem, Content: "s", CacheBreakpoint: true},
				{Role: cliproxy.MessageRoleUser, Content: "1", CacheBreakpoint: true},
				{Role: "assistant", Content: "2", CacheBreakpoint: true},
				{Role: cliproxy.MessageRoleUser, Content: "3", CacheBreakpoint: true},
				{Role: "assistant", Content: "4", CacheBreakpoint: true},
				{Role: cliproxy.MessageRoleUser, Content: "5"},
			}},
			wantErr: "5 cache breakpoints",
		},
	}

	// 부모 Cleanup은 병렬 subtest가 모두 끝난 뒤 실행된다.
	t.Cleanup(func() {
		if hits.Load() != 0 {
			t.Errorf("provider hits = %d, want 0 for rejected requests", hits.Load())
		}
	})

	for name, tt := range tests {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			if _, err := client.Complete(t.Context(), tt.req); err == nil || !strings.Contains(err.Error(), tt.wantErr) {
				t.Fatalf("Complete() error = %v, want containing %q", err, tt.wantErr)
			}
		})
	}
}

func TestCompleteMovesUnsupportedSchemaConstraintsOffTheWire(t *testing.T) {
	t.Parallel()

	client, captured, _ := newTestServer(t, http.StatusOK, "text/event-stream", messageSSE(t, searchedMessage))

	if _, err := client.Complete(t.Context(), structuredRequest()); err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got := fmt.Sprint(captured.body["output_config"]); strings.Contains(got, "maxItems:4") {
		t.Fatalf("output_config still sends unsupported maxItems: %s", got)
	}
}

// messageSSE는 완성된 Message JSON을 Messages API 스트림 이벤트(message_start → message_delta → message_stop)로 바꾼다.
func messageSSE(t *testing.T, messageJSON string) string {
	t.Helper()

	var message map[string]any

	if err := jsonv2.Unmarshal([]byte(messageJSON), &message); err != nil {
		t.Fatalf("decode message fixture: %v", err)
	}

	delta := map[string]any{"stop_reason": message["stop_reason"], "stop_sequence": nil, "stop_details": message["stop_details"]}
	usage := message["usage"]

	message["stop_reason"] = nil

	var builder strings.Builder

	for _, event := range []map[string]any{
		{typeKey: "message_start", "message": message},
		{typeKey: "message_delta", "delta": delta, "usage": usage},
		{typeKey: "message_stop"},
	} {
		encoded, err := jsonv2.Marshal(event)
		if err != nil {
			t.Fatalf("encode stream event: %v", err)
		}

		fmt.Fprintf(&builder, "event: %s\ndata: %s\n\n", event[typeKey], encoded)
	}

	return builder.String()
}
