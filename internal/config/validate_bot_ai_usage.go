package config

func (c *Config) validateBotAIUsage() []string {
	var problems []string

	if !c.aiUsageConfigLoaded && c.AIUsageRetentionDays == 0 && c.QuestionStatusLookupTimeout == 0 && c.AIUsageWriteTimeout == 0 && c.AIUsagePruneTimeout == 0 {
		return problems
	}

	problems = appendMinInt(problems, c.AIUsageRetentionDays, 7, "AI_USAGE_RETENTION_DAYS must be >= 7 to cover the durable inbox retry/idempotency horizon")
	problems = appendPositiveDuration(problems, int64(c.QuestionStatusLookupTimeout), "QUESTION_STATUS_LOOKUP_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.AIUsageWriteTimeout), "AI_USAGE_WRITE_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.AIUsagePruneTimeout), "AI_USAGE_PRUNE_TIMEOUT must be > 0")

	return problems
}
