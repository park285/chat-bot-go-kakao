package config

import (
	"testing"
	"time"
)

func TestApplyBotWebSearchEnvConfig_LoadsAnthropicMessages(t *testing.T) {
	cfg := &Config{}

	t.Setenv("WEB_SEARCH_MODE", " Anthropic_Messages ")
	t.Setenv("WEB_SEARCH_ANTHROPIC_BASE_URL", " https://api.deepseek.com/anthropic ")
	t.Setenv("WEB_SEARCH_ANTHROPIC_API_KEY", "search-key")
	t.Setenv("WEB_SEARCH_ANTHROPIC_MODEL", " deepseek-v4-flash ")
	t.Setenv("WEB_SEARCH_ANTHROPIC_MAX_USES", "2")
	t.Setenv("WEB_SEARCH_GROUNDING_TIMEOUT", "45s")

	if err := applyBotWebSearchEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotWebSearchEnvConfig() error = %v", err)
	}

	if cfg.WebSearchMode != WebSearchModeAnthropicMessages {
		t.Fatalf("WebSearchMode = %q, want %q", cfg.WebSearchMode, WebSearchModeAnthropicMessages)
	}

	if cfg.WebSearchAnthropicBaseURL != "https://api.deepseek.com/anthropic" || cfg.WebSearchAnthropicModel != "deepseek-v4-flash" {
		t.Fatalf("base/model = %q/%q, want trimmed values", cfg.WebSearchAnthropicBaseURL, cfg.WebSearchAnthropicModel)
	}

	if cfg.WebSearchAnthropicAPIKey != "search-key" || cfg.WebSearchAnthropicMaxUses != 2 || cfg.WebSearchGroundingTimeout != 45*time.Second {
		t.Fatalf("key/max_uses/timeout = %q/%d/%s", cfg.WebSearchAnthropicAPIKey, cfg.WebSearchAnthropicMaxUses, cfg.WebSearchGroundingTimeout)
	}

	if got := cfg.webSearchGroundingBudget(); got != 45*time.Second {
		t.Fatalf("webSearchGroundingBudget() = %s, want 45s", got)
	}
}

func TestApplyBotWebSearchEnvConfig_DefaultsKeepNativeWithoutGroundingBudget(t *testing.T) {
	cfg := &Config{}

	t.Setenv("WEB_SEARCH_MODE", "")
	t.Setenv("WEB_SEARCH_ANTHROPIC_MAX_USES", "")
	t.Setenv("WEB_SEARCH_GROUNDING_TIMEOUT", "")

	if err := applyBotWebSearchEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotWebSearchEnvConfig() error = %v", err)
	}

	if cfg.WebSearchAnthropicMaxUses != 3 || cfg.WebSearchGroundingTimeout != 30*time.Second {
		t.Fatalf("defaults = max_uses %d timeout %s, want 3/30s", cfg.WebSearchAnthropicMaxUses, cfg.WebSearchGroundingTimeout)
	}

	if got := cfg.webSearchGroundingBudget(); got != 0 {
		t.Fatalf("webSearchGroundingBudget() = %s, want 0 outside anthropic_messages mode", got)
	}
}

func TestValidateBotWebSearchAnthropicRequiresFields(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.WebSearchMode = WebSearchModeAnthropicMessages
	cfg.WebSearchAnthropicMaxUses = 0
	cfg.WebSearchGroundingTimeout = 0

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"WEB_SEARCH_ANTHROPIC_BASE_URL is required",
		"WEB_SEARCH_ANTHROPIC_API_KEY or WEB_SEARCH_ANTHROPIC_API_KEY_FILE is required",
		"WEB_SEARCH_ANTHROPIC_MODEL is required",
		"WEB_SEARCH_ANTHROPIC_MAX_USES must be >= 1",
		"WEB_SEARCH_GROUNDING_TIMEOUT must be > 0",
	)
}

func TestValidateBotWebSearchAnthropicRejectsMalformedURL(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.WebSearchMode = WebSearchModeAnthropicMessages
	cfg.WebSearchAnthropicBaseURL = "api.deepseek.com/anthropic"
	cfg.WebSearchAnthropicAPIKey = "k"
	cfg.WebSearchAnthropicModel = "m"
	cfg.WebSearchAnthropicMaxUses = 1
	cfg.WebSearchGroundingTimeout = time.Second

	assertErrorContainsAll(t, cfg.ValidateBot(), "WEB_SEARCH_ANTHROPIC_BASE_URL must be a valid http(s) URL")
}

func TestValidateBotWebSearchAnthropicAcceptsCompleteConfig(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.WebSearchMode = WebSearchModeAnthropicMessages
	cfg.WebSearchAnthropicBaseURL = "https://api.deepseek.com/anthropic"
	cfg.WebSearchAnthropicAPIKey = "k"
	cfg.WebSearchAnthropicModel = "deepseek-v4-flash"
	cfg.WebSearchAnthropicMaxUses = 3
	cfg.WebSearchGroundingTimeout = 30 * time.Second

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v, want anthropic_messages accepted", err)
	}
}
