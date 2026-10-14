package app

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/claude"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/vertexai"
)

func TestBuildChatGeneratorSelectsClaudeWithStructuredOutputs(t *testing.T) {
	t.Parallel()

	in := &botBuildInput{Cfg: &config.Config{
		ChatProvider:    config.ChatProviderAnthropic,
		AnthropicAPIKey: "test-key",
		AnthropicEffort: "high",
		CLIProxyModel:   "claude-opus-5-5",
	}}

	got, err := buildChatGeneratorWithVertexFactory(t.Context(), in, nil, nil)
	if err != nil {
		t.Fatalf("buildChatGeneratorWithVertexFactory() error = %v", err)
	}

	if _, ok := got.(*claude.Client); !ok {
		t.Fatalf("generator = %T, want *claude.Client", got)
	}

	if err := requireStructuredOutputProvider(got); err != nil {
		t.Fatalf("requireStructuredOutputProvider() error = %v", err)
	}
}

func TestBuildChatGeneratorRejectsClaudeWithoutKey(t *testing.T) {
	t.Parallel()

	in := &botBuildInput{Cfg: &config.Config{
		ChatProvider:  config.ChatProviderAnthropic,
		CLIProxyModel: "claude-opus-5-5",
	}}

	if _, err := buildChatGeneratorWithVertexFactory(t.Context(), in, nil, nil); err == nil || !strings.Contains(err.Error(), "claude api key is required") {
		t.Fatalf("buildChatGeneratorWithVertexFactory() error = %v", err)
	}
}

func TestBuildChatGeneratorSelectsGeminiAPIWithStructuredOutputs(t *testing.T) {
	t.Parallel()

	in := &botBuildInput{Cfg: &config.Config{
		ChatProvider:        config.ChatProviderGemini,
		GeminiAPIKey:        "test-key",
		GeminiThinkingLevel: "low",
		CLIProxyModel:       "gemini-4-argon",
	}}

	got, err := buildChatGeneratorWithVertexFactory(t.Context(), in, nil, nil)
	if err != nil {
		t.Fatalf("buildChatGeneratorWithVertexFactory() error = %v", err)
	}

	if _, ok := got.(*vertexai.Client); !ok {
		t.Fatalf("generator = %T, want *vertexai.Client", got)
	}

	if err := requireStructuredOutputProvider(got); err != nil {
		t.Fatalf("requireStructuredOutputProvider() error = %v", err)
	}
}
