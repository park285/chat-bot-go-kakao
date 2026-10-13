package config

import (
	"testing"
	"time"
)

func TestApplyBotChatProviderEnvConfigLoadsVertexDefaults(t *testing.T) {
	cfg := &Config{}

	t.Setenv("CHAT_PROVIDER", " VeRtEx ")
	t.Setenv("GOOGLE_CLOUD_PROJECT", " project-123 ")
	t.Setenv("GOOGLE_CLOUD_LOCATION", " GLOBAL ")
	t.Setenv("CHAT_MODEL", "")
	t.Setenv("CLIPROXY_API_KEY", "key")

	applyBotChatProviderEnvConfig(cfg)

	if err := applyBotCLIProxyEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotCLIProxyEnvConfig() error = %v", err)
	}

	if cfg.ChatProvider != ChatProviderVertex || cfg.VertexProject != "project-123" || cfg.VertexLocation != "global" {
		t.Fatalf("vertex config = provider:%q project:%q location:%q", cfg.ChatProvider, cfg.VertexProject, cfg.VertexLocation)
	}

	if cfg.CLIProxyModel != DefaultVertexChatModel {
		t.Fatalf("CHAT_MODEL default = %q, want %q", cfg.CLIProxyModel, DefaultVertexChatModel)
	}
}

func TestValidateBotVertexRequiresProjectAndGlobalLocation(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ChatProvider = ChatProviderVertex
	cfg.VertexProject = ""
	cfg.VertexLocation = "us-central1"

	assertErrorContainsAll(t, cfg.ValidateBot(),
		"GOOGLE_CLOUD_PROJECT is required when CHAT_PROVIDER=vertex",
		"GOOGLE_CLOUD_LOCATION must be global when CHAT_PROVIDER=vertex",
	)
}

func TestValidateBotVertexAcceptsCompleteConfig(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ChatProvider = ChatProviderVertex
	cfg.VertexProject = "project-123"
	cfg.VertexLocation = "global"
	cfg.WebSearchMode = WebSearchModeDisabled

	if err := cfg.ValidateBot(); err != nil {
		t.Fatalf("ValidateBot() error = %v", err)
	}
}

func TestVertexNativeSearchAddsGroundingBudget(t *testing.T) {
	t.Parallel()

	cfg := &Config{
		ChatProvider:              ChatProviderVertex,
		WebSearchMode:             WebSearchModeNative,
		WebSearchGroundingTimeout: 45 * time.Second,
	}

	if got := cfg.webSearchGroundingBudget(); got != 45*time.Second {
		t.Fatalf("webSearchGroundingBudget() = %s, want 45s", got)
	}
}

func TestValidateBotRejectsUnknownChatProvider(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ChatProvider = "unknown"

	assertErrorContainsAll(t, cfg.ValidateBot(), "CHAT_PROVIDER must be cliproxy or vertex")
}

func TestVertexThinkingLevelRejectsUnsupportedConfiguration(t *testing.T) {
	for _, level := range []string{"minimal", "off", "unbounded"} {
		t.Run(level, func(t *testing.T) {
			cfg := newValidSplitBotConfig()

			t.Setenv("CHAT_PROVIDER", ChatProviderVertex)
			t.Setenv("GOOGLE_CLOUD_PROJECT", "project-123")
			t.Setenv("GOOGLE_CLOUD_LOCATION", "global")
			t.Setenv("VERTEX_THINKING_LEVEL", level)
			applyBotChatProviderEnvConfig(cfg)

			assertErrorContainsAll(t, cfg.ValidateBot(), "VERTEX_THINKING_LEVEL must be low, medium, or high")
		})
	}
}
