package config

import (
	"testing"
)

func TestApplyBotChatProviderEnvConfigLoadsVertexDefaults(t *testing.T) {
	cfg := &Config{}

	t.Setenv("CHAT_PROVIDER", " VeRtEx ")
	t.Setenv("GOOGLE_CLOUD_PROJECT", " project-123 ")
	t.Setenv("GOOGLE_CLOUD_LOCATION", " GLOBAL ")
	t.Setenv("CHAT_MODEL", "")
	t.Setenv(testOpenAIKeySetting, "key")

	if err := applyBotChatProviderEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotChatProviderEnvConfig() error = %v", err)
	}

	if err := applyBotAIEnvConfig(cfg); err != nil {
		t.Fatalf("applyBotAIEnvConfig() error = %v", err)
	}

	if cfg.ChatProvider != ChatProviderVertex || cfg.VertexProject != "project-123" || cfg.VertexLocation != "global" || cfg.VertexServiceTier != "standard" {
		t.Fatalf("vertex config = provider:%q project:%q location:%q tier:%q", cfg.ChatProvider, cfg.VertexProject, cfg.VertexLocation, cfg.VertexServiceTier)
	}

	if cfg.ChatModel != DefaultVertexChatModel {
		t.Fatalf("CHAT_MODEL default = %q, want %q", cfg.ChatModel, DefaultVertexChatModel)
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

func TestValidateBotRejectsUnknownChatProvider(t *testing.T) {
	t.Parallel()

	cfg := newValidSplitBotConfig()

	cfg.ChatProvider = "unknown"

	assertErrorContainsAll(t, cfg.ValidateBot(), "CHAT_PROVIDER")
}

func TestVertexThinkingLevelRejectsUnsupportedConfiguration(t *testing.T) {
	for _, level := range []string{"minimal", "off", "unbounded"} {
		t.Run(level, func(t *testing.T) {
			cfg := newValidSplitBotConfig()

			t.Setenv("CHAT_PROVIDER", string(ChatProviderVertex))
			t.Setenv("GOOGLE_CLOUD_PROJECT", "project-123")
			t.Setenv("GOOGLE_CLOUD_LOCATION", "global")
			t.Setenv("VERTEX_THINKING_LEVEL", level)

			if err := applyBotChatProviderEnvConfig(cfg); err != nil {
				t.Fatalf("applyBotChatProviderEnvConfig() error = %v", err)
			}

			assertErrorContainsAll(t, cfg.ValidateBot(), "VERTEX_THINKING_LEVEL must be low, medium, or high")
		})
	}
}

func TestVertexServiceTierConfiguration(t *testing.T) {
	for _, tc := range []struct {
		tier      string
		wantError bool
	}{
		{tier: " Priority "},
		{tier: "standard"},
		{tier: "flex", wantError: true},
		{tier: "provisioned", wantError: true},
	} {
		t.Run(tc.tier, func(t *testing.T) {
			cfg := newValidSplitBotConfig()

			t.Setenv("CHAT_PROVIDER", string(ChatProviderVertex))
			t.Setenv("GOOGLE_CLOUD_PROJECT", "project-123")
			t.Setenv("GOOGLE_CLOUD_LOCATION", "global")
			t.Setenv("VERTEX_SERVICE_TIER", tc.tier)

			if err := applyBotChatProviderEnvConfig(cfg); err != nil {
				t.Fatalf("applyBotChatProviderEnvConfig() error = %v", err)
			}

			if !tc.wantError {
				if err := cfg.ValidateBot(); err != nil {
					t.Fatalf("ValidateBot() error = %v", err)
				}

				return
			}

			assertErrorContainsAll(t, cfg.ValidateBot(), "VERTEX_SERVICE_TIER must be standard or priority")
		})
	}
}
