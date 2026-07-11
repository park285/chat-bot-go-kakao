package memoryv2

import (
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	json "github.com/park285/shared-go/pkg/json"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

const cliproxyStructuredOutputResponse = `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"{}","annotations":[]}]}],"usage":{"input_tokens":123,"input_tokens_details":{"cached_tokens":7},"output_tokens":45,"output_tokens_details":{"reasoning_tokens":11},"total_tokens":168}}`

func TestCliproxyCompletionClientCompletePassesStructuredOutput(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertStructuredOutputRequest(t, r)

		w.Header().Set("Content-Type", "application/json")

		if _, err := w.Write([]byte(cliproxyStructuredOutputResponse)); err != nil {
			t.Fatalf("Write(response body) error = %v", err)
		}
	}))
	defer server.Close()

	client := cliproxy.NewClient(server.URL, "api-key", "gpt-test", "low", 0.4, &cliproxy.ClientOptions{Timeout: time.Second})
	adapter := NewCliproxyCompletionClient(client)

	result, err := adapter.Complete(t.Context(), CompletionRequest{
		Model: "gpt-test",
		Messages: []Message{
			{Role: "system", Content: "invariants"},
			{Role: "developer", Content: "instructions"},
			{Role: OwnerUser, Content: "hi"},
		},
		StructuredOutput: &StructuredOutput{
			Name:   "session_memory_patch",
			Schema: []byte(`{"type":"object"}`),
			Strict: true,
		},
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if result.Text != "{}" {
		t.Fatalf("Complete().Text = %q, want %q", result.Text, "{}")
	}

	if result.Usage.InputTokens != 123 || result.Usage.OutputTokens != 45 || result.Usage.CachedInput != 7 {
		t.Fatalf("Complete().Usage = %#v", result.Usage)
	}
}

func assertStructuredOutputRequest(t *testing.T, r *http.Request) {
	t.Helper()

	var body map[string]any

	if err := json.NewDecoder(r.Body).Decode(&body); err != nil {
		t.Fatalf("Decode(request body) error = %v", err)
	}

	text, ok := body["text"].(map[string]any)
	if !ok {
		t.Fatalf("text = %#v, want object", body["text"])
	}

	format, ok := text["format"].(map[string]any)
	if !ok {
		t.Fatalf("text.format = %#v, want object", text["format"])
	}

	if got := format["name"]; got != "session_memory_patch" {
		t.Fatalf("text.format.name = %#v, want %#v", got, "session_memory_patch")
	}

	if got := format["strict"]; got != true {
		t.Fatalf("text.format.strict = %#v, want %#v", got, true)
	}

	schema, ok := format["schema"].(map[string]any)
	if !ok || schema["type"] != "object" {
		t.Fatalf("text.format.schema = %#v, want object schema", format["schema"])
	}
}
