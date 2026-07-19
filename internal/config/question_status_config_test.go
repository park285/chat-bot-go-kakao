package config

import (
	"testing"
	"time"
)

func TestQuestionStatusConfigDefaultsAndOverrides(t *testing.T) {
	t.Run("defaults", func(t *testing.T) {
		t.Setenv("AI_CREDIT_TOKENS_PER_CREDIT", "")
		t.Setenv("AI_USAGE_RETENTION_DAYS", "")
		t.Setenv("QUESTION_STATUS_LOOKUP_TIMEOUT", "")
		t.Setenv("AI_USAGE_WRITE_TIMEOUT", "")
		t.Setenv("AI_USAGE_PRUNE_TIMEOUT", "")

		cfg := &Config{}
		applyBotAIUsageEnvConfig(cfg)

		if cfg.AICreditTokensPerCredit != 1000 || cfg.AIUsageRetentionDays != 30 || cfg.QuestionStatusLookupTimeout != 2*time.Second || cfg.AIUsageWriteTimeout != 2*time.Second || cfg.AIUsagePruneTimeout != 5*time.Second {
			t.Fatalf("AI usage defaults = (%d, %d, %v, %v, %v)", cfg.AICreditTokensPerCredit, cfg.AIUsageRetentionDays, cfg.QuestionStatusLookupTimeout, cfg.AIUsageWriteTimeout, cfg.AIUsagePruneTimeout)
		}
	})

	t.Run("overrides", func(t *testing.T) {
		t.Setenv("AI_CREDIT_TOKENS_PER_CREDIT", "2500")
		t.Setenv("AI_USAGE_RETENTION_DAYS", "45")
		t.Setenv("QUESTION_STATUS_LOOKUP_TIMEOUT", "750ms")
		t.Setenv("AI_USAGE_WRITE_TIMEOUT", "900ms")
		t.Setenv("AI_USAGE_PRUNE_TIMEOUT", "3s")

		cfg := &Config{}
		applyBotAIUsageEnvConfig(cfg)

		if cfg.AICreditTokensPerCredit != 2500 || cfg.AIUsageRetentionDays != 45 || cfg.QuestionStatusLookupTimeout != 750*time.Millisecond || cfg.AIUsageWriteTimeout != 900*time.Millisecond || cfg.AIUsagePruneTimeout != 3*time.Second {
			t.Fatalf("AI usage overrides = (%d, %d, %v, %v, %v)", cfg.AICreditTokensPerCredit, cfg.AIUsageRetentionDays, cfg.QuestionStatusLookupTimeout, cfg.AIUsageWriteTimeout, cfg.AIUsagePruneTimeout)
		}
	})
}

func TestQuestionStatusConfigRejectsInvalidValuesAndShortRetention(t *testing.T) {
	tests := []struct {
		name   string
		mutate func(*Config)
	}{
		{name: "zero divisor", mutate: func(cfg *Config) { cfg.AICreditTokensPerCredit = 0 }},
		{name: "short retention", mutate: func(cfg *Config) { cfg.AIUsageRetentionDays = 6 }},
		{name: "zero timeout", mutate: func(cfg *Config) { cfg.QuestionStatusLookupTimeout = 0 }},
		{name: "zero write timeout", mutate: func(cfg *Config) { cfg.AIUsageWriteTimeout = 0 }},
		{name: "zero prune timeout", mutate: func(cfg *Config) { cfg.AIUsagePruneTimeout = 0 }},
		{name: "shorter than dedup", mutate: func(cfg *Config) { cfg.AIUsageRetentionDays = 7; cfg.WebhookDedupTTL = 8 * 24 * time.Hour }},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			cfg := &Config{AIUsageConfig: AIUsageConfig{
				AICreditTokensPerCredit:     1000,
				AIUsageRetentionDays:        30,
				QuestionStatusLookupTimeout: 2 * time.Second,
				AIUsageWriteTimeout:         2 * time.Second,
				AIUsagePruneTimeout:         5 * time.Second,
				aiUsageConfigLoaded:         true,
			}}
			test.mutate(cfg)

			if problems := cfg.validateBotAIUsage(); len(problems) == 0 {
				t.Fatal("validateBotAIUsage() returned no problems")
			}
		})
	}
}

func TestQuestionStatusConfigAcceptsRetentionEqualToDedupHorizon(t *testing.T) {
	cfg := &Config{AIUsageConfig: AIUsageConfig{
		AICreditTokensPerCredit:     1000,
		AIUsageRetentionDays:        8,
		QuestionStatusLookupTimeout: 2 * time.Second,
		AIUsageWriteTimeout:         2 * time.Second,
		AIUsagePruneTimeout:         5 * time.Second,
		aiUsageConfigLoaded:         true,
	}}

	cfg.WebhookDedupTTL = 8 * 24 * time.Hour

	if problems := cfg.validateBotAIUsage(); len(problems) != 0 {
		t.Fatalf("validateBotAIUsage() problems = %v, want retention equal to dedup horizon accepted", problems)
	}
}
