package app

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/claude"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/vertexai"
)

func TestBuildChatGeneratorSelectsClaude(t *testing.T) {
	t.Parallel()

	in := &botBuildInput{Cfg: &config.Config{
		ChatProvider:    config.ChatProviderAnthropic,
		AnthropicAPIKey: "test-key",
		AnthropicEffort: "high",
		ChatModel:       "claude-opus-5-5",
	}}

	got, err := buildChatGeneratorWithVertexFactory(t.Context(), in, nil, nil)
	if err != nil {
		t.Fatalf("buildChatGeneratorWithVertexFactory() error = %v", err)
	}

	if _, ok := got.(*claude.Client); !ok {
		t.Fatalf("generator = %T, want *claude.Client", got)
	}
}

func TestBuildChatGeneratorRejectsClaudeWithoutKey(t *testing.T) {
	t.Parallel()

	in := &botBuildInput{Cfg: &config.Config{
		ChatProvider: config.ChatProviderAnthropic,
		ChatModel:    "claude-opus-5-5",
	}}

	if _, err := buildChatGeneratorWithVertexFactory(t.Context(), in, nil, nil); err == nil || !strings.Contains(err.Error(), "claude api key is required") {
		t.Fatalf("buildChatGeneratorWithVertexFactory() error = %v", err)
	}
}

func TestBuildChatGeneratorSelectsGeminiAPI(t *testing.T) {
	t.Parallel()

	in := &botBuildInput{Cfg: &config.Config{
		ChatProvider:        config.ChatProviderGemini,
		GeminiAPIKey:        "test-key",
		GeminiThinkingLevel: "low",
		ChatModel:           "gemini-4-argon",
	}}

	got, err := buildChatGeneratorWithVertexFactory(t.Context(), in, nil, nil)
	if err != nil {
		t.Fatalf("buildChatGeneratorWithVertexFactory() error = %v", err)
	}

	if _, ok := got.(*vertexai.Client); !ok {
		t.Fatalf("generator = %T, want *vertexai.Client", got)
	}
}
