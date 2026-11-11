package memoryv2

import (
	jsonv2 "encoding/json/v2"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/claude"
	"github.com/kapu/chat-bot-go-kakao/internal/openaicompat"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/openaicompattest"
)

type patchProviderClientFactory func(t *testing.T, baseURL, model string) ProviderCompletionClient

// patch 생성기의 최저 reasoning effort 요청이 공급자 경계에서 실제로 전송하는 값을 모델별로 고정한다.
func TestStructuredPatchGeneratorTransmitsLowestSupportedEffort(t *testing.T) {
	t.Parallel()

	responsesEffort := []string{"reasoning", "effort"}

	tests := []struct {
		name       string
		model      string
		newClient  patchProviderClientFactory
		effortPath []string
		want       string
	}{
		{name: "openai default model", model: "gpt-5.4-nano", newClient: openAIPatchClient("openai_responses"), effortPath: responsesEffort, want: "none"},
		{name: "openai test model", model: "gpt-test", newClient: openAIPatchClient("openai_responses"), effortPath: responsesEffort, want: "none"},
		{name: "openai sol", model: "gpt-6.1-sol", newClient: openAIPatchClient("openai_responses"), effortPath: responsesEffort, want: "low"},
		{name: "deepseek chat completions", model: "deepseek-v4-flash", newClient: openAIPatchClient("deepseek_chat_completions"), effortPath: []string{"reasoning_effort"}, want: "none"},
		{name: "claude", model: "claude-opus-5-5", newClient: claudePatchClient, effortPath: []string{"output_config", "effort"}, want: "low"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			efforts := make(chan any, 4)
			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
				efforts <- requestJSONValue(t, r, tt.effortPath)

				w.Header().Set("Content-Type", "application/json")
				w.WriteHeader(http.StatusBadRequest)
			}))

			defer server.Close()

			generator := newTestPatchGenerator(t, tt.newClient(t, server.URL, tt.model), EmbeddedPromptRenderer{}, tt.model, PatchSchemaJSON)
			if _, err := generator.GeneratePatch(t.Context(), PatchGenInput{}); err == nil {
				t.Fatal("GeneratePatch() error = nil, want stub provider rejection")
			}

			if got := len(efforts); got != 1 {
				t.Fatalf("provider requests = %d, want 1", got)
			}

			if got := <-efforts; got != tt.want {
				t.Fatalf("transmitted effort = %#v, want %q", got, tt.want)
			}
		})
	}
}

func openAIPatchClient(provider string) patchProviderClientFactory {
	return func(t *testing.T, baseURL, model string) ProviderCompletionClient {
		t.Helper()

		return openaicompattest.NewClient(t, baseURL+"/v1", "api-key", model, "low",
			&openaicompat.ClientOptions{Timeout: time.Second, Provider: provider})
	}
}

func claudePatchClient(t *testing.T, baseURL, model string) ProviderCompletionClient {
	t.Helper()

	client, err := claude.NewClient(claude.Config{APIKey: "test-key", Model: model, Effort: "medium", BaseURL: baseURL})
	if err != nil {
		t.Fatalf("claude.NewClient() error = %v", err)
	}

	return client
}

func requestJSONValue(t *testing.T, r *http.Request, path []string) any {
	t.Helper()

	var value any

	if err := jsonv2.UnmarshalRead(r.Body, &value); err != nil {
		t.Errorf("decode request body: %v", err)

		return nil
	}

	for _, key := range path {
		object, ok := value.(map[string]any)
		if !ok {
			t.Errorf("request JSON at %q = %#v, want object", key, value)

			return nil
		}

		value = object[key]
	}

	return value
}
