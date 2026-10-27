package openaicompat

import (
	"errors"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	sharedllm "github.com/park285/shared-go/v2/pkg/llm"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestCompleteDirectChatCompletions(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertDirectChatRequest(t, r, false)

		body := decodeRequestBody(t, r)
		assertDirectChatRequestBody(t, body)

		writeTestChatCompletionStream(t, w, `{"id":"chatcmpl-1","object":"chat.completion","created":1,"model":"deepseek-test","choices":[{"index":0,"finish_reason":"stop","message":{"role":"assistant","content":"  hello deepseek  "}}],"usage":{"prompt_tokens":12,"prompt_tokens_details":{"cached_tokens":2},"completion_tokens":5,"completion_tokens_details":{"reasoning_tokens":1},"total_tokens":17}}`)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "deepseek-test", reasoningEffortLow, &ClientOptions{
		Timeout:  time.Second,
		Provider: string(providerDeepSeekChatCompletions),
	})

	got, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "hi"},
		},
		AllowWebSearch: true,
		CacheKey:       testCacheKey,
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "hello deepseek" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "hello deepseek")
	}

	if got.Usage != (ai.TokenUsage{
		InputTokens:     12,
		OutputTokens:    5,
		TotalTokens:     17,
		CachedInput:     2,
		ReasoningOutput: 1,
	}) {
		t.Fatalf("Complete().Usage = %#v", got.Usage)
	}
}

func TestCompleteRejectsEmptyChatCompletion(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestChatCompletionStream(t, w, `{"id":"chatcmpl-1","object":"chat.completion","created":1,"model":"deepseek-test","choices":[]}`)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "deepseek-test", "", &ClientOptions{
		Timeout:  time.Second,
		Provider: string(providerDeepSeekChatCompletions),
	})

	_, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}}})
	if !errors.Is(err, sharedllm.ErrOpenAIEmptyOutput) {
		t.Fatalf("Complete() error = %v, want %v", err, sharedllm.ErrOpenAIEmptyOutput)
	}
}

func TestCompleteDirectChatCompletionsAccumulatesChunks(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assertDirectChatRequest(t, r, true)

		writeTestSSE(t, w,
			"data: {\"id\":\"chatcmpl-1\",\"object\":\"chat.completion.chunk\",\"created\":1,\"model\":\"deepseek-test\",\"choices\":[{\"index\":0,\"delta\":{\"role\":\"assistant\",\"content\":\"hello\"},\"finish_reason\":null}],\"usage\":null}\n\n",
			"data: {\"id\":\"chatcmpl-1\",\"object\":\"chat.completion.chunk\",\"created\":1,\"model\":\"deepseek-test\",\"choices\":[{\"index\":0,\"delta\":{\"content\":\" deepseek\"},\"finish_reason\":null}],\"usage\":null}\n\n",
			"data: {\"id\":\"chatcmpl-1\",\"object\":\"chat.completion.chunk\",\"created\":1,\"model\":\"deepseek-test\",\"choices\":[],\"usage\":{\"prompt_tokens\":12,\"prompt_tokens_details\":{\"cached_tokens\":2},\"completion_tokens\":5,\"completion_tokens_details\":{\"reasoning_tokens\":1},\"total_tokens\":17}}\n\n",
			"data: {\"id\":\"chatcmpl-1\",\"object\":\"chat.completion.chunk\",\"created\":1,\"model\":\"deepseek-test\",\"choices\":[{\"index\":0,\"delta\":{},\"finish_reason\":\"stop\"}],\"usage\":null}\n\n",
			"data: [DONE]\n\n",
		)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "deepseek-test", reasoningEffortLow, &ClientOptions{
		Timeout:  time.Second,
		Provider: string(providerDeepSeekChatCompletions),
	})

	got, err := client.Complete(t.Context(), &ai.CompletionRequest{
		Messages: []ai.Message{
			{Role: testRoleSystem, Content: testInstructions},
			{Role: testRoleUser, Content: "hi"},
		},
		AllowWebSearch: true,
		CacheKey:       testCacheKey,
	})
	if err != nil {
		t.Fatalf("Complete() error = %v", err)
	}

	if got.Text != "hello deepseek" {
		t.Fatalf("Complete().Text = %q, want %q", got.Text, "hello deepseek")
	}

	if got.Model != "deepseek-test" {
		t.Fatalf("Complete().Model = %q, want %q", got.Model, "deepseek-test")
	}

	if got.Usage != (ai.TokenUsage{
		InputTokens:     12,
		OutputTokens:    5,
		TotalTokens:     17,
		CachedInput:     2,
		ReasoningOutput: 1,
	}) {
		t.Fatalf("Complete().Usage = %#v", got.Usage)
	}
}

func TestCompleteRejectsEmptyChatCompletionStream(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		writeTestSSE(t, w,
			"data: {\"id\":\"chatcmpl-1\",\"object\":\"chat.completion.chunk\",\"created\":1,\"model\":\"deepseek-test\",\"choices\":[{\"index\":0,\"delta\":{},\"finish_reason\":\"stop\"}]}\n\n",
			"data: [DONE]\n\n",
		)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL+"/v1", "api-key", "deepseek-test", "", &ClientOptions{
		Timeout:  time.Second,
		Provider: string(providerDeepSeekChatCompletions),
	})

	_, err := client.Complete(t.Context(), &ai.CompletionRequest{Messages: []ai.Message{{Role: testRoleUser, Content: "hi"}}})
	if !errors.Is(err, sharedllm.ErrOpenAIEmptyOutput) {
		t.Fatalf("Complete() error = %v, want %v", err, sharedllm.ErrOpenAIEmptyOutput)
	}
}
