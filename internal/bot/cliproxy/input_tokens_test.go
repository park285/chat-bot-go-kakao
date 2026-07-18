package cliproxy

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"
)

func TestCountInputTokens(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != "/v1/responses/input_tokens" {
			t.Fatalf("path = %q, want %q", r.URL.Path, "/v1/responses/input_tokens")
		}

		if got := r.Header.Get("Authorization"); !strings.HasPrefix(got, "Bearer ") {
			t.Fatalf("authorization = %q", got)
		}

		body := decodeRequestBody(t, r)
		assertCompleteRequestBody(t, body, true)

		if _, ok := body["stream"]; ok {
			t.Fatalf("stream = %#v, want omitted", body["stream"])
		}

		writeTestJSONResponse(t, w, `{"object":"response.input_tokens","input_tokens":456}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.CountInputTokens(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "hi"},
		},
		CacheKey:       testCacheKey,
		AllowWebSearch: true,
	})
	if err != nil {
		t.Fatalf("CountInputTokens() error = %v", err)
	}

	if got != 456 {
		t.Fatalf("CountInputTokens() = %d, want %d", got, 456)
	}
}

func TestCountInputTokensEstimatesChatCompletionsProvider(t *testing.T) {
	t.Parallel()

	hits := 0
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		hits++

		writeTestJSONResponse(t, w, `{"input_tokens":456}`)
	}))

	defer server.Close()

	client := NewClient(server.URL, "api-key", "gemini-test", reasoningEffortLow, 0.4, &ClientOptions{
		Timeout:  time.Second,
		Provider: string(providerGoogleChatCompletions),
	})

	got, err := client.CountInputTokens(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: testRoleSystem, Content: "시스템"},
			{Role: testRoleUser, Content: "hello"},
		},
		ResponseFormat: &ResponseFormat{
			Name:   "answer",
			Schema: map[string]any{payloadFieldType: "object"},
			Strict: true,
		},
	})
	if err != nil {
		t.Fatalf("CountInputTokens() error = %v", err)
	}

	if got < 64+8+len("시스템")+8+len("hello")+128 {
		t.Fatalf("CountInputTokens() = %d, want conservative estimate", got)
	}

	if hits != 0 {
		t.Fatalf("server hits = %d, want 0", hits)
	}
}
