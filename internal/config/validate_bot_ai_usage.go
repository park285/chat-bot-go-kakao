package config

func (c *Config) validateBotAIUsage() []string {
	var problems []string

	problems = appendMinInt(problems, c.AIUsageRetentionDays, 7, "AI_USAGE_RETENTION_DAYS must be >= 7 to cover the durable inbox retry/idempotency horizon")
	problems = appendPositiveDuration(problems, int64(c.QuestionStatusLookupTimeout), "QUESTION_STATUS_LOOKUP_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.AIUsageWriteTimeout), "AI_USAGE_WRITE_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.AIUsagePruneTimeout), "AI_USAGE_PRUNE_TIMEOUT must be > 0")

	return problems
}
