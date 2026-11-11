package config

import (
	"os"
	"path/filepath"
	"testing"
)

const testProviderAPIKey = "test-key"

func TestApplyBotChatProviderEnvConfigLoadsAnthropicKeyFileWithoutDefaultModel(t *testing.T) {
	keyFile := filepath.Join(t.TempDir(), "anthropic.key")
	if err := os.WriteFile(keyFile, []byte("test-key\n"), 0o600); err != nil {
		t.Fatalf("write key file: %v", err)
	}

	cfg := &Config{}

	t.Setenv("CHAT_PROVIDER", " Anthropic ")
	t.Setenv("ANTHROPIC_API_KEY", "")
	t.Setenv("ANTHROPIC_API_KEY_FILE", keyFile)
	t.Setenv("ANTHROPIC_EFFORT", " HIGH ")
	t.Setenv("ANTHROPIC_WORKSPACE_ID", " wrkspc_test ")
	t.Setenv("CHAT_MODEL", "")
	t.Setenv(testOpenAIKeySetting, "key")

	if err := applyBotChatProviderEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotChatProviderEnvConfig() error = %v", err)
	}

	if err := applyBotAIEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotAIEnvConfig() error = %v", err)
	}

	if cfg.ChatProvider != ChatProviderAnthropic || cfg.AnthropicAPIKey != testProviderAPIKey || cfg.AnthropicEffort != "high" || cfg.AnthropicWorkspaceID != "wrkspc_test" {
		t.Fatalf("anthropic config = provider:%q key loaded:%t effort:%q workspace:%q", cfg.ChatProvider, cfg.AnthropicAPIKey == testProviderAPIKey, cfg.AnthropicEffort, cfg.AnthropicWorkspaceID)
	}

	if cfg.ChatModel != "" {
		t.Fatalf("CHAT_MODEL default = %q, want empty for anthropic", cfg.ChatModel)
	}
}

func TestValidateBotAnthropicRequiresKeyModelAndKnownEffort(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ChatProvider = ChatProviderAnthropic
	cfg.AnthropicAPIKey = ""
	cfg.ChatModel = ""
	cfg.AnthropicEffort = "minimal"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"ANTHROPIC_API_KEY or ANTHROPIC_API_KEY_FILE is required when CHAT_PROVIDER=anthropic",
		"CHAT_MODEL is required when CHAT_PROVIDER=anthropic",
		"ANTHROPIC_EFFORT must be low, medium, high, xhigh, or max",
	)
}

func TestValidateBotAnthropicAcceptsCompleteConfig(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ChatProvider = ChatProviderAnthropic
	cfg.AnthropicAPIKey = testProviderAPIKey
	cfg.ChatModel = "claude-opus-5-5"
	cfg.AnthropicEffort = "xhigh"
	cfg.WebSearchMode = WebSearchModeNative

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestApplyBotChatProviderEnvConfigLoadsGeminiKeyFileWithoutDefaultModel(t *testing.T) {
	keyFile := filepath.Join(t.TempDir(), "gemini.key")
	if err := os.WriteFile(keyFile, []byte("test-key\n"), 0o600); err != nil {
		t.Fatalf("write key file: %v", err)
	}

	cfg := &Config{}

	t.Setenv("CHAT_PROVIDER", " Gemini ")
	t.Setenv("GEMINI_API_KEY", "")
	t.Setenv("GEMINI_API_KEY_FILE", keyFile)
	t.Setenv("GEMINI_THINKING_LEVEL", " HIGH ")
	t.Setenv("CHAT_MODEL", "")
	t.Setenv(testOpenAIKeySetting, "key")

	if err := applyBotChatProviderEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotChatProviderEnvConfig() error = %v", err)
	}

	if err := applyBotAIEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotAIEnvConfig() error = %v", err)
	}

	if cfg.ChatProvider != ChatProviderGemini || cfg.GeminiAPIKey != testProviderAPIKey || cfg.GeminiThinkingLevel != "high" {
		t.Fatalf("gemini config = provider:%q key loaded:%t thinking:%q", cfg.ChatProvider, cfg.GeminiAPIKey == testProviderAPIKey, cfg.GeminiThinkingLevel)
	}

	if cfg.ChatModel != "" {
		t.Fatalf("CHAT_MODEL default = %q, want empty for gemini", cfg.ChatModel)
	}
}

func TestValidateBotGeminiRequiresKeyModelAndKnownThinkingLevel(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ChatProvider = ChatProviderGemini
	cfg.GeminiAPIKey = ""
	cfg.ChatModel = ""
	cfg.GeminiThinkingLevel = "max"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"GEMINI_API_KEY or GEMINI_API_KEY_FILE is required when CHAT_PROVIDER=gemini",
		"CHAT_MODEL is required when CHAT_PROVIDER=gemini",
		"GEMINI_THINKING_LEVEL must be low, medium, or high",
	)

	cfg.GeminiAPIKey = testProviderAPIKey
	cfg.ChatModel = "gemini-4-argon"
	cfg.GeminiThinkingLevel = "low"
	cfg.WebSearchMode = WebSearchModeNative

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestValidateBotRejectsChatModelFromAnotherProviderFamily(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name        string
		provider    ChatProvider
		chatModel   string
		visionModel string
		want        string
	}{
		{name: "openai default", provider: ChatProviderOpenAI, chatModel: DefaultChatModel},
		{name: "deepseek vision", provider: ChatProviderDeepSeek, chatModel: "deepseek-v4-flash-vision-exp", visionModel: "deepseek-v4-flash-vision-exp"},
		{name: "anthropic claude", provider: ChatProviderAnthropic, chatModel: "claude-opus-5-5", visionModel: "claude-sonnet-5-5"},
		{name: "vertex argon", provider: ChatProviderVertex, chatModel: DefaultVertexChatModel},
		{name: "gemini argon", provider: ChatProviderGemini, chatModel: DefaultVertexChatModel},
		{name: "openai claude chat", provider: ChatProviderOpenAI, chatModel: "claude-opus-5-5", want: "CHAT_MODEL must not be a claude-* model when CHAT_PROVIDER=openai"},
		{name: "deepseek claude chat", provider: ChatProviderDeepSeek, chatModel: " Claude-Opus-5-5 ", want: "CHAT_MODEL must not be a claude-* model when CHAT_PROVIDER=deepseek"},
		{name: "deepseek claude vision", provider: ChatProviderDeepSeek, chatModel: "deepseek-v4-pro", visionModel: "claude-sonnet-5-5", want: "IMAGE_VISION_MODEL must not be a claude-* model when CHAT_PROVIDER=deepseek"},
		{name: "anthropic gpt chat", provider: ChatProviderAnthropic, chatModel: DefaultChatModel, want: "CHAT_MODEL must be a claude-* model when CHAT_PROVIDER=anthropic"},
		{name: "anthropic gemini vision", provider: ChatProviderAnthropic, chatModel: "claude-opus-5-5", visionModel: "gemini-4-argon", want: "IMAGE_VISION_MODEL must be a claude-* model when CHAT_PROVIDER=anthropic"},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			cfg := newValidSplitBotConfig()

			cfg.ChatProvider = test.provider
			cfg.ChatModel = test.chatModel
			cfg.ImageVisionModel = test.visionModel
			cfg.DeepSeekAPIKey = testProviderAPIKey
			cfg.AnthropicAPIKey = testProviderAPIKey
			cfg.GeminiAPIKey = testProviderAPIKey
			cfg.VertexProject = "test-project"
			cfg.VertexLocation = "global"
			cfg.WebSearchMode = WebSearchModeDisabled

			err := cfg.ValidateBot()

			if test.want == "" {
				if err != nil {
					t.Fatalf("ValidateBot() error = %v, want provider/model pair accepted", err)
				}

				return
			}

			assertErrorContainsAll(t, err, test.want)
		})
	}
}
