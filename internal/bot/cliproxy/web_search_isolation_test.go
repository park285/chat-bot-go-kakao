package cliproxy

import (
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"time"
)

func TestIsolatedResearchPayloadCombinesWebSearchAndStrictSchema(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body := decodeRequestBody(t, r)
		if body["model"] != testModelName || body["temperature"] != float64(1) {
			t.Fatalf("model/temperature = %#v/%#v", body["model"], body["temperature"])
		}

		if _, exists := body["prompt_cache_key"]; exists {
			t.Fatalf("research prompt_cache_key = %#v, want omitted", body["prompt_cache_key"])
		}

		if got := body["tool_choice"]; got != toolChoiceAuto {
			t.Fatalf("tool_choice = %#v, want auto", got)
		}

		tools, ok := body["tools"].([]any)
		if !ok || len(tools) != 1 {
			t.Fatalf("tools = %#v", body["tools"])
		}

		tool, ok := tools[0].(map[string]any)
		if !ok || tool["type"] != "web_search" {
			t.Fatalf("tool = %#v", tools[0])
		}

		assertStructuredResponseFormat(t, body["text"])

		writeTestJSONResponse(t, w, `{"id":"resp-1","object":"response","created_at":1,"status":"completed","model":"gpt-test","output":[{"id":"msg-1","type":"message","status":"completed","role":"assistant","content":[{"type":"output_text","text":"{}","annotations":[]}]}]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 1, &ClientOptions{Timeout: time.Second})

	_, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "research"},
		},
		AllowWebSearch: true,
		DisableRetries: true,
		ResponseFormat: &ResponseFormat{
			Name: testAssistantResponse, Strict: true,
			Schema: map[string]any{payloadFieldType: testSchemaTypeObject},
		},
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}
}

func TestDisableRetriesMakesOneHTTPAttempt(t *testing.T) {
	t.Parallel()

	var calls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		calls.Add(1)
		http.Error(w, "transient failure", http.StatusInternalServerError)
	}))

	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 1, &ClientOptions{Timeout: time.Second})

	_, err := client.Complete(t.Context(), &CompletionRequest{
		Messages:       []Message{{Role: testRoleUser, Content: "research"}},
		AllowWebSearch: true,
		DisableRetries: true,
	})
	if err == nil {
		t.Fatal("Complete() error = nil")
	}

	if got := calls.Load(); got != 1 {
		t.Fatalf("HTTP attempts = %d, want 1", got)
	}
}

func TestSupportsIsolatedWebSearchOnlyForResponsesProvider(t *testing.T) {
	t.Parallel()

	responses := NewClient("http://example.com", "key", "model", "", 1, &ClientOptions{Provider: "openai_responses"})
	if !responses.SupportsIsolatedWebSearch() {
		t.Fatal("responses provider does not report isolated web search support")
	}

	chat := NewClient("http://example.com", "key", "model", "", 1, &ClientOptions{Provider: string(providerGoogleChatCompletions)})
	if chat.SupportsIsolatedWebSearch() {
		t.Fatal("chat-completions provider reports isolated web search support")
	}
}
