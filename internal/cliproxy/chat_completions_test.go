package cliproxy

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"time"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"
)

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

	client := NewClient(server.URL+"/v1beta/openai", "api-key", "gemini-test", reasoningEffortLow, 0.4, &ClientOptions{
		Timeout:  time.Second,
		Provider: string(providerGoogleChatCompletions),
	})

	got, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "hi"},
		},
		AllowWebSearch: true,
		CacheKey:       testCacheKey,
		ResponseFormat: &ResponseFormat{
			Name:   testAssistantResponse,
			Strict: true,
			Schema: map[string]any{payloadFieldType: testSchemaTypeObject},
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

	client := NewClient(server.URL, "api-key", "kimi-k2.6", reasoningEffortLow, 0.4, &ClientOptions{
		Timeout:  time.Second,
		Provider: "moonshot_chat_completions",
	})

	got, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "hi"},
		},
		AllowWebSearch: true,
		CacheKey:       testCacheKey,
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

// TestCompleteMoonshotRejectsStructuredResponseFormat는 strict·prompt-schema 구조화 출력을 모두 지원하지 않는
// provider가 응답 형식을 json_object로 조용히 낮추지 않고 전송 전에 거절하는지 고정한다
// (DEC-20260926-chatbotgo-rollout-flags-retirement: 구조화 출력이 질문 답변의 유일한 경로다).
func TestCompleteMoonshotRejectsStructuredResponseFormat(t *testing.T) {
	t.Parallel()

	var calls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		calls.Add(1)
		writeTestJSONResponse(t, w, `{"id":"chatcmpl-1","object":"chat.completion","created":1,"model":"kimi-k2.6","choices":[{"index":0,"finish_reason":"stop","message":{"role":"assistant","content":"{}"}}]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL, "api-key", "kimi-k2.6", reasoningEffortLow, 0.4, &ClientOptions{
		Timeout:  time.Second,
		Provider: "moonshot_chat_completions",
	})

	_, err := client.Complete(t.Context(), &CompletionRequest{
		Messages: []Message{{Role: testRoleUser, Content: "hi"}},
		ResponseFormat: &ResponseFormat{
			Name:   testAssistantResponse,
			Strict: true,
			Schema: map[string]any{payloadFieldType: testSchemaTypeObject},
		},
	})
	if !errors.Is(err, ErrStructuredOutputsUnsupported) {
		t.Fatalf("Complete() error = %v, want %v", err, ErrStructuredOutputsUnsupported)
	}

	if got := calls.Load(); got != 0 {
		t.Fatalf("HTTP calls = %d, want 0", got)
	}
}

func TestCompleteRejectsEmptyChatCompletion(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestJSONResponse(t, w, `{"id":"chatcmpl-1","object":"chat.completion","created":1,"model":"gemini-test","choices":[]}`)
	}))
	defer server.Close()

	client := NewClient(server.URL+"/v1beta/openai", "api-key", "gemini-test", "", 0, &ClientOptions{
		Timeout:  time.Second,
		Provider: string(providerGoogleChatCompletions),
	})

	_, err := client.Complete(t.Context(), &CompletionRequest{Messages: []Message{{Role: testRoleUser, Content: "hi"}}})
	if !errors.Is(err, sharedllm.ErrOpenAIEmptyOutput) {
		t.Fatalf("Complete() error = %v, want %v", err, sharedllm.ErrOpenAIEmptyOutput)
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

	client := NewClient(server.URL+"/v1beta/openai", "api-key", "gemini-test", reasoningEffortLow, 0.4, &ClientOptions{
		Timeout:  time.Second,
		Provider: string(providerGoogleChatCompletions),
	})

	firstTokenCalls := 0

	got, err := client.CompleteStream(t.Context(), &CompletionRequest{
		Messages: []Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "hi"},
		},
		AllowWebSearch: true,
		CacheKey:       testCacheKey,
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

func TestCompleteStreamRejectsEmptyChatCompletion(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestSSE(t, w,
			"data: {\"id\":\"chatcmpl-1\",\"object\":\"chat.completion.chunk\",\"created\":1,\"model\":\"gemini-test\",\"choices\":[{\"index\":0,\"delta\":{},\"finish_reason\":\"stop\"}]}\n\n",
			"data: [DONE]\n\n",
		)
	}))
	defer server.Close()

	client := NewClient(server.URL+"/v1beta/openai", "api-key", "gemini-test", "", 0, &ClientOptions{
		Timeout:  time.Second,
		Provider: string(providerGoogleChatCompletions),
	})

	_, err := client.CompleteStream(t.Context(), &CompletionRequest{Messages: []Message{{Role: testRoleUser, Content: "hi"}}}, nil)
	if !errors.Is(err, sharedllm.ErrOpenAIEmptyOutput) {
		t.Fatalf("CompleteStream() error = %v, want %v", err, sharedllm.ErrOpenAIEmptyOutput)
	}
}
