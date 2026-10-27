package app

import (
	"context"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/openaicompat"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/openaicompattest"
)

type stubVertexChatGenerator struct{}

func (*stubVertexChatGenerator) Complete(context.Context, *ai.CompletionRequest) (ai.CompletionResult, error) {
	return ai.CompletionResult{}, nil
}

func TestBuildWebSearchDisabledDoesNotRequireProviderOrAssets(t *testing.T) {
	t.Parallel()

	result, err := buildWebSearch(&botBuildInput{Cfg: &config.Config{
		WebSearchMode: config.WebSearchModeDisabled,
	}}, nil)
	if err != nil || result.native || result.grounder != nil {
		t.Fatalf("buildWebSearch() = (%#v, %v), want disabled", result, err)
	}
}

func TestBuildWebSearchNativeRequiresResponsesProviderWithoutAssets(t *testing.T) {
	t.Parallel()

	in := &botBuildInput{Cfg: &config.Config{
		WebSearchMode: config.WebSearchModeNative,
	}}
	unsupported := openaicompattest.NewClient(t,
		"http://127.0.0.1:1/v1", "key", "model", "",
		&openaicompat.ClientOptions{Provider: "deepseek_chat_completions"},
	)

	if _, err := buildWebSearch(in, unsupported); err == nil {
		t.Fatal("buildWebSearch(chat-completions) error = nil")
	}

	supported := openaicompattest.NewClient(t,
		"http://127.0.0.1:1/v1", "key", "model", "",
		&openaicompat.ClientOptions{Provider: "openai_responses"},
	)
	result, err := buildWebSearch(in, supported)

	if err != nil || !result.native || result.grounder != nil {
		t.Fatalf("buildWebSearch(responses) = (%#v, %v)", result, err)
	}

	in.Cfg.ChatProvider = config.ChatProviderDeepSeek
	if _, err := buildWebSearch(in, supported); err == nil {
		t.Fatal("DeepSeek chat borrowed the OpenAI draw client's native search capability")
	}
}

func TestBuildWebSearchAnthropicMessagesReturnsGrounderWithoutNativeProvider(t *testing.T) {
	t.Parallel()

	result, err := buildWebSearch(&botBuildInput{Cfg: &config.Config{
		WebSearchConfig: anthropicWebSearchConfig("https://127.0.0.1:1"),
	}}, nil)
	if err != nil || result.native || result.grounder == nil {
		t.Fatalf("buildWebSearch(anthropic_messages) = (%#v, %v), want grounder", result, err)
	}
}

func TestBuildWebSearchAnthropicMessagesRejectsInvalidBaseURL(t *testing.T) {
	t.Parallel()

	result, err := buildWebSearch(&botBuildInput{Cfg: &config.Config{
		WebSearchConfig: anthropicWebSearchConfig("not-a-url"),
	}}, nil)
	if err == nil || result.grounder != nil {
		t.Fatalf("buildWebSearch(invalid base url) = (%#v, %v), want error", result, err)
	}
}

func anthropicWebSearchConfig(baseURL string) config.WebSearchConfig {
	return config.WebSearchConfig{
		WebSearchMode:             config.WebSearchModeAnthropicMessages,
		WebSearchAnthropicBaseURL: baseURL,
		WebSearchAnthropicAPIKey:  "key",
		WebSearchAnthropicModel:   "model",
		WebSearchAnthropicMaxUses: 3,
		WebSearchGroundingTimeout: time.Second,
	}
}
