package cliproxy

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	json "github.com/park285/shared-go/pkg/json"
	sharedllm "github.com/park285/shared-go/pkg/llm"
)

func TestStreamKimi26ResponsesForcesTemperatureOne(t *testing.T) {
	t.Parallel()

	reqTemp := 0.2
	client := NewClient("http://proxy.example", "api-key", "gpt-test", "", 0.4, &ClientOptions{Timeout: time.Second})

	raw, err := client.buildStreamRequestBody(&CompletionRequest{
		Messages:    []Message{{Role: testRoleUser, Content: "hi"}},
		Model:       "kimi-2.6",
		Temperature: &reqTemp,
	})
	if err != nil {
		t.Fatalf("buildStreamRequestBody() error = %v", err)
	}

	var body map[string]any

	if err := json.Unmarshal(raw, &body); err != nil {
		t.Fatalf("json.Unmarshal() error = %v", err)
	}

	if got := body["temperature"]; got != float64(1) {
		t.Fatalf("temperature = %#v, want %#v", got, float64(1))
	}
}

func TestCompleteRejectsEmptyChoices(t *testing.T) {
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

	_, err := client.Complete(t.Context(), &CompletionRequest{Messages: []Message{{Role: testRoleUser, Content: "hi"}}})
	if !errors.Is(err, sharedllm.ErrOpenAIEmptyOutput) {
		t.Fatalf("Complete() error = %v, want %v", err, sharedllm.ErrOpenAIEmptyOutput)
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
		_, err := client.Complete(t.Context(), &CompletionRequest{Messages: []Message{{Role: testRoleUser, Content: "hi"}}})
		if err == nil {
			t.Fatalf("Complete() error = nil on attempt %d", i+1)
		}
	}

	hitsAfterFailures := hits

	_, err := client.Complete(t.Context(), &CompletionRequest{Messages: []Message{{Role: testRoleUser, Content: "hi"}}})
	if !errors.Is(err, errResponseBreakerOpen) {
		t.Fatalf("Complete() error = %v, want errResponseBreakerOpen", err)
	}

	if hits != hitsAfterFailures {
		t.Fatalf("server hits after open-state call = %d, want %d", hits, hitsAfterFailures)
	}
}

func TestCompleteCircuitBreakerIgnoresIsolatedResearchFailures(t *testing.T) {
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
		BreakerFailureCount: 2,
	})
	isolate := &CompletionRequest{
		Messages:              []Message{{Role: testRoleUser, Content: testResearchPrompt}},
		DisableRetries:        true,
		DisableCircuitBreaker: true,
	}

	for range 3 {
		if _, err := client.Complete(t.Context(), isolate); err == nil {
			t.Fatal("isolated Complete() error = nil")
		}
	}

	hitsAfterResearch := hits
	ordinary := &CompletionRequest{Messages: []Message{{Role: testRoleUser, Content: "synthesis"}}}

	if _, err := client.Complete(t.Context(), ordinary); err == nil || errors.Is(err, errResponseBreakerOpen) {
		t.Fatalf("first synthesis Complete() error = %v, want upstream failure through closed breaker", err)
	}

	if hits <= hitsAfterResearch {
		t.Fatalf("synthesis request did not reach upstream: hits=%d research_hits=%d", hits, hitsAfterResearch)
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
				"data: {\"type\":\"response.completed\",\"response\":{\"model\":\"gpt-test\",\"status\":\"completed\",\"usage\":{\"input_tokens\":12,\"input_tokens_details\":{\"cached_tokens\":3},\"output_tokens\":5,\"output_tokens_details\":{\"reasoning_tokens\":2},\"total_tokens\":17}}}\n\n",
		)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	got, err := client.CompleteStream(t.Context(), &CompletionRequest{
		Messages:       []Message{{Role: testRoleSystem, Content: testInstructions}, {Role: testRoleUser, Content: "hi"}},
		CacheKey:       testCacheKey,
		AllowWebSearch: true,
	}, nil)
	if err != nil {
		t.Fatalf("CompleteStream() error = %v", err)
	}

	if got.Text != "hello world" {
		t.Fatalf("CompleteStream().Text = %q, want %q", got.Text, "hello world")
	}

	if got.Model != testModelName {
		t.Fatalf("CompleteStream().Model = %q, want %q", got.Model, testModelName)
	}

	if got.Usage.TotalTokens != 17 || got.Usage.CachedInput != 3 || got.Usage.ReasoningOutput != 2 {
		t.Fatalf("CompleteStream().Usage = %#v", got.Usage)
	}
}

func TestCompleteStreamRejectsEmptyOutput(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestSSE(t, w,
			"event: response.completed\n"+
				"data: {\"type\":\"response.completed\",\"response\":{\"model\":\"gpt-test\",\"usage\":{}}}\n\n",
		)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	_, err := client.CompleteStream(t.Context(), &CompletionRequest{
		Messages: []Message{{Role: testRoleUser, Content: "hi"}},
	}, nil)
	if !errors.Is(err, sharedllm.ErrOpenAIEmptyOutput) {
		t.Fatalf("CompleteStream() error = %v, want %v", err, sharedllm.ErrOpenAIEmptyOutput)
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

	client := NewClient(server.URL, "api-key", "gpt-test", reasoningEffortLow, 0.4, &ClientOptions{Timeout: time.Second})

	_, err := client.CompleteStream(t.Context(), &CompletionRequest{
		Messages: []Message{{Role: testRoleUser, Content: "hi"}},
	}, nil)
	if err == nil || !strings.Contains(err.Error(), "decode response.completed") {
		t.Fatalf("CompleteStream() error = %v, want broken completed event failure", err)
	}
}
