package app

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

func TestBuildNativeWebSearchDisabledDoesNotRequireProviderOrAssets(t *testing.T) {
	t.Parallel()

	result, err := buildNativeWebSearch(&botBuildInput{Cfg: &config.Config{
		WebSearchConfig: config.WebSearchConfig{WebSearchMode: config.WebSearchModeDisabled},
	}}, nil)
	if err != nil || result.native {
		t.Fatalf("buildNativeWebSearch() = (%#v, %v), want disabled", result, err)
	}
}

func TestBuildNativeWebSearchRequiresResponsesProviderWithoutAssets(t *testing.T) {
	t.Parallel()

	in := &botBuildInput{Cfg: &config.Config{
		WebSearchConfig: config.WebSearchConfig{WebSearchMode: config.WebSearchModeNative},
	}}
	unsupported := cliproxy.NewClient(
		"http://127.0.0.1:1", "key", "model", "", 1,
		&cliproxy.ClientOptions{Provider: "google_chat_completions"},
	)

	if _, err := buildNativeWebSearch(in, unsupported); err == nil {
		t.Fatal("buildNativeWebSearch(chat-completions) error = nil")
	}

	supported := cliproxy.NewClient(
		"http://127.0.0.1:1", "key", "model", "", 1,
		&cliproxy.ClientOptions{Provider: "openai_responses"},
	)
	result, err := buildNativeWebSearch(in, supported)

	if err != nil || !result.native {
		t.Fatalf("buildNativeWebSearch(responses) = (%#v, %v)", result, err)
	}
}
