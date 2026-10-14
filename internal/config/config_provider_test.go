package config

import (
	"os"
	"path/filepath"
	"testing"
)

// testProviderAPIKey는 키 파일 로딩·검증만 확인하는 가짜 키다.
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
	t.Setenv("CLIPROXY_API_KEY", "key")

	if err := applyBotChatProviderEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotChatProviderEnvConfig() error = %v", err)
	}

	if err := applyBotCLIProxyEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotCLIProxyEnvConfig() error = %v", err)
	}

	if cfg.ChatProvider != ChatProviderAnthropic || cfg.AnthropicAPIKey != testProviderAPIKey || cfg.AnthropicEffort != "high" || cfg.AnthropicWorkspaceID != "wrkspc_test" {
		t.Fatalf("anthropic config = provider:%q key loaded:%t effort:%q workspace:%q", cfg.ChatProvider, cfg.AnthropicAPIKey == testProviderAPIKey, cfg.AnthropicEffort, cfg.AnthropicWorkspaceID)
	}

	if cfg.CLIProxyModel != "" {
		t.Fatalf("CHAT_MODEL default = %q, want empty for anthropic", cfg.CLIProxyModel)
	}
}

func TestValidateBotAnthropicRequiresKeyModelAndKnownEffort(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ChatProvider = ChatProviderAnthropic
	cfg.AnthropicAPIKey = ""
	cfg.CLIProxyModel = ""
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
	cfg.CLIProxyModel = "claude-opus-5-5"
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
	t.Setenv("CLIPROXY_API_KEY", "key")

	if err := applyBotChatProviderEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotChatProviderEnvConfig() error = %v", err)
	}

	if err := applyBotCLIProxyEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotCLIProxyEnvConfig() error = %v", err)
	}

	if cfg.ChatProvider != ChatProviderGemini || cfg.GeminiAPIKey != testProviderAPIKey || cfg.GeminiThinkingLevel != "high" {
		t.Fatalf("gemini config = provider:%q key loaded:%t thinking:%q", cfg.ChatProvider, cfg.GeminiAPIKey == testProviderAPIKey, cfg.GeminiThinkingLevel)
	}

	if cfg.CLIProxyModel != "" {
		t.Fatalf("CHAT_MODEL default = %q, want empty for gemini", cfg.CLIProxyModel)
	}
}

func TestValidateBotGeminiRequiresKeyModelAndKnownThinkingLevel(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ChatProvider = ChatProviderGemini
	cfg.GeminiAPIKey = ""
	cfg.CLIProxyModel = ""
	cfg.GeminiThinkingLevel = "max"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"GEMINI_API_KEY or GEMINI_API_KEY_FILE is required when CHAT_PROVIDER=gemini",
		"CHAT_MODEL is required when CHAT_PROVIDER=gemini",
		"GEMINI_THINKING_LEVEL must be low, medium, or high",
	)

	cfg.GeminiAPIKey = testProviderAPIKey
	cfg.CLIProxyModel = "gemini-4-argon"
	cfg.GeminiThinkingLevel = "low"
	cfg.WebSearchMode = WebSearchModeNative

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}
