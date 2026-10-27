package config

// RequiresOpenAIClient는 OpenAI chat이나 켜진 draw 때문에 OpenAI client가 필요한지 알린다.
func (c *Config) RequiresOpenAIClient() bool {
	return c.ChatProvider.UsesOpenAIChat() || c.DrawEnabled
}

func (c *Config) validateBotAI() []string {
	var problems []string

	if c.RequiresOpenAIClient() {
		problems = appendRequiredString(problems, c.OpenAIAPIKey, "OPENAI_API_KEY or OPENAI_API_KEY_FILE is required for openai chat or enabled draw")
	}

	problems = appendRequiredString(problems, c.ChatModel, "CHAT_MODEL is required")

	problems = appendPositiveDuration(problems, int64(c.AITimeout), "AI_TIMEOUT must be > 0")
	problems = appendMinInt(problems, c.AIMaxIdleConns, 1, "AI_MAX_IDLE_CONNS must be >= 1")
	problems = appendMinInt(problems, c.AIMaxIdleConnsPerHost, 1, "AI_MAX_IDLE_CONNS_PER_HOST must be >= 1")

	if c.AIMaxIdleConnsPerHost > c.AIMaxIdleConns {
		problems = append(problems, "AI_MAX_IDLE_CONNS_PER_HOST must be <= AI_MAX_IDLE_CONNS")
	}

	if c.AIBreakerEnabled {
		problems = appendPositiveDuration(problems, int64(c.AIBreakerInterval), "AI_BREAKER_INTERVAL must be > 0 when breaker is enabled")
		problems = appendPositiveDuration(problems, int64(c.AIBreakerOpenTimeout), "AI_BREAKER_OPEN_TIMEOUT must be > 0 when breaker is enabled")

		if c.AIBreakerFailureCount < 1 {
			problems = append(problems, "AI_BREAKER_FAILURE_COUNT must be >= 1 when breaker is enabled")
		}

		if c.AIBreakerHalfOpenMax < 1 {
			problems = append(problems, "AI_BREAKER_HALF_OPEN_MAX_REQUESTS must be >= 1 when breaker is enabled")
		}
	}

	problems = appendPositiveDuration(problems, int64(c.ImageVisionTimeout), "IMAGE_VISION_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.ImageVisionMinBudget), "IMAGE_VISION_MIN_BUDGET must be > 0")
	problems = appendPositiveDuration(problems, int64(c.AIDialTimeout), "AI_DIAL_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.AIResponseHeaderTimeout), "AI_RESPONSE_HEADER_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.AIIdleConnTimeout), "AI_IDLE_CONN_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.AIStreamTimeout), "AI_STREAM_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.StreamNotifyFirstDelay), "STREAM_NOTIFY_FIRST_DELAY must be > 0")
	problems = appendPositiveDuration(problems, int64(c.StreamNotifySecondDelay), "STREAM_NOTIFY_SECOND_DELAY must be > 0")

	if c.StreamNotifySecondDelay > 0 && c.StreamNotifyFirstDelay > 0 && c.StreamNotifySecondDelay <= c.StreamNotifyFirstDelay {
		problems = append(problems, "STREAM_NOTIFY_SECOND_DELAY must be greater than STREAM_NOTIFY_FIRST_DELAY")
	}

	return problems
}
