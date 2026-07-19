package config

import "time"

func (c *Config) validateBotAIUsage() []string {
	var problems []string

	if !c.aiUsageConfigLoaded && c.AICreditTokensPerCredit == 0 && c.AIUsageRetentionDays == 0 && c.QuestionStatusLookupTimeout == 0 && c.AIUsageWriteTimeout == 0 && c.AIUsagePruneTimeout == 0 {
		return problems
	}

	problems = appendMinInt(problems, c.AICreditTokensPerCredit, 1, "AI_CREDIT_TOKENS_PER_CREDIT must be > 0")
	problems = appendMinInt(problems, c.AIUsageRetentionDays, 7, "AI_USAGE_RETENTION_DAYS must be >= 7 to cover the durable inbox retry/idempotency horizon")
	problems = appendPositiveDuration(problems, int64(c.QuestionStatusLookupTimeout), "QUESTION_STATUS_LOOKUP_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.AIUsageWriteTimeout), "AI_USAGE_WRITE_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.AIUsagePruneTimeout), "AI_USAGE_PRUNE_TIMEOUT must be > 0")

	requiredDays := int(c.WebhookDedupTTL / (24 * time.Hour))
	if c.WebhookDedupTTL%(24*time.Hour) != 0 {
		requiredDays++
	}

	if c.WebhookDedupTTL > 0 && c.AIUsageRetentionDays < requiredDays {
		problems = append(problems, "AI_USAGE_RETENTION_DAYS must cover receive.dedup_ttl_ms")
	}

	return problems
}
