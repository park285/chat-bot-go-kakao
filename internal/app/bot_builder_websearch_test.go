package app

import (
	"context"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/websearch"
)

type stubVertexChatGenerator struct{}

func (*stubVertexChatGenerator) Complete(context.Context, *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	return cliproxy.CompletionResult{}, nil
}

func (*stubVertexChatGenerator) CompleteStream(context.Context, *cliproxy.CompletionRequest, cliproxy.FirstTokenFunc) (cliproxy.CompletionResult, error) {
	return cliproxy.CompletionResult{}, nil
}

func (*stubVertexChatGenerator) Ground(context.Context, string) (websearch.Result, error) {
	return websearch.Result{}, nil
}

func TestBuildWebSearchDisabledDoesNotRequireProviderOrAssets(t *testing.T) {
	t.Parallel()

	result, err := buildWebSearch(&botBuildInput{Cfg: &config.Config{
		WebSearchMode: config.WebSearchModeDisabled,
	}}, nil, nil)
	if err != nil || result.native || result.grounder != nil {
		t.Fatalf("buildWebSearch() = (%#v, %v), want disabled", result, err)
	}
}

func TestBuildWebSearchNativeRequiresResponsesProviderWithoutAssets(t *testing.T) {
	t.Parallel()

	in := &botBuildInput{Cfg: &config.Config{
		WebSearchMode: config.WebSearchModeNative,
	}}
	unsupported := cliproxy.NewClient(
		"http://127.0.0.1:1", "key", "model", "", 1,
		&cliproxy.ClientOptions{Provider: "google_chat_completions"},
	)

	if _, err := buildWebSearch(in, unsupported, nil); err == nil {
		t.Fatal("buildWebSearch(chat-completions) error = nil")
	}

	supported := cliproxy.NewClient(
		"http://127.0.0.1:1", "key", "model", "", 1,
		&cliproxy.ClientOptions{Provider: "openai_responses"},
	)
	result, err := buildWebSearch(in, supported, nil)

	if err != nil || !result.native || result.grounder != nil {
		t.Fatalf("buildWebSearch(responses) = (%#v, %v)", result, err)
	}
}

func TestBuildWebSearchVertexNativeUsesSeparateGrounder(t *testing.T) {
	t.Parallel()

	generator := &stubVertexChatGenerator{}
	result, err := buildWebSearch(&botBuildInput{Cfg: &config.Config{
		ChatProvider:  config.ChatProviderVertex,
		WebSearchMode: config.WebSearchModeNative,
	}}, nil, generator)

	if err != nil || result.native || result.grounder != generator {
		t.Fatalf("buildWebSearch(vertex) = (%#v, %v)", result, err)
	}
}

func TestBuildWebSearchAnthropicMessagesReturnsGrounderWithoutNativeProvider(t *testing.T) {
	t.Parallel()

	result, err := buildWebSearch(&botBuildInput{Cfg: &config.Config{
		WebSearchConfig: anthropicWebSearchConfig("https://127.0.0.1:1"),
	}}, nil, nil)
	if err != nil || result.native || result.grounder == nil {
		t.Fatalf("buildWebSearch(anthropic_messages) = (%#v, %v), want grounder", result, err)
	}
}

func TestBuildWebSearchAnthropicMessagesRejectsInvalidBaseURL(t *testing.T) {
	t.Parallel()

	result, err := buildWebSearch(&botBuildInput{Cfg: &config.Config{
		WebSearchConfig: anthropicWebSearchConfig("not-a-url"),
	}}, nil, nil)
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
