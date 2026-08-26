package config

import "strings"

func (c *Config) validateBotCLIProxy() []string {
	var problems []string

	problems = appendRequiredString(problems, c.CLIProxyAPIKey, "CLIPROXY_API_KEY is required")
	problems = appendRequiredString(problems, c.CLIProxyBaseURL, "CLIPROXY_BASE_URL is required")
	problems = appendRequiredString(problems, c.CLIProxyModel, "CHAT_MODEL is required")

	if strings.TrimSpace(c.FallbackChatModel) != "" {
		problems = append(problems, "FALLBACK_CHAT_MODEL is not supported")
	}

	if strings.TrimSpace(c.FallbackChatProvider) != "" {
		problems = append(problems, "FALLBACK_CHAT_PROVIDER is not supported")
	}

	problems = appendCLIProxyProvider(problems, c.CLIProxyProvider)
	problems = appendPositiveDuration(problems, int64(c.CLIProxyTimeout), "CLIPROXY_TIMEOUT must be > 0")
	problems = appendMinInt(problems, c.CLIProxyMaxIdleConns, 1, "CLIPROXY_MAX_IDLE_CONNS must be >= 1")
	problems = appendMinInt(problems, c.CLIProxyMaxIdleConnsPerHost, 1, "CLIPROXY_MAX_IDLE_CONNS_PER_HOST must be >= 1")

	if c.CLIProxyMaxIdleConnsPerHost > c.CLIProxyMaxIdleConns {
		problems = append(problems, "CLIPROXY_MAX_IDLE_CONNS_PER_HOST must be <= CLIPROXY_MAX_IDLE_CONNS")
	}

	if c.CLIProxyBreakerEnabled {
		problems = appendPositiveDuration(problems, int64(c.CLIProxyBreakerInterval), "CLIPROXY_BREAKER_INTERVAL must be > 0 when breaker is enabled")
		problems = appendPositiveDuration(problems, int64(c.CLIProxyBreakerOpenTimeout), "CLIPROXY_BREAKER_OPEN_TIMEOUT must be > 0 when breaker is enabled")

		if c.CLIProxyBreakerFailureCount < 1 {
			problems = append(problems, "CLIPROXY_BREAKER_FAILURE_COUNT must be >= 1 when breaker is enabled")
		}

		if c.CLIProxyBreakerHalfOpenMax < 1 {
			problems = append(problems, "CLIPROXY_BREAKER_HALF_OPEN_MAX_REQUESTS must be >= 1 when breaker is enabled")
		}
	}

	problems = appendPositiveDuration(problems, int64(c.LawKeywordExtractionTimeout), "LAW_KEYWORD_EXTRACTION_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.ImageVisionTimeout), "IMAGE_VISION_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.ImageVisionMinBudget), "IMAGE_VISION_MIN_BUDGET must be > 0")
	problems = appendPositiveDuration(problems, int64(c.CLIProxyDialTimeout), "CLIPROXY_DIAL_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.CLIProxyResponseHeaderTimeout), "CLIPROXY_RESPONSE_HEADER_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.CLIProxyIdleConnTimeout), "CLIPROXY_IDLE_CONN_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.CLIProxyStreamTimeout), "CLIPROXY_STREAM_TIMEOUT must be > 0")
	problems = appendPositiveDuration(problems, int64(c.StreamNotifyFirstDelay), "STREAM_NOTIFY_FIRST_DELAY must be > 0")
	problems = appendPositiveDuration(problems, int64(c.StreamNotifySecondDelay), "STREAM_NOTIFY_SECOND_DELAY must be > 0")

	minimumAskTimeout := minimumCommandAskJobTimeout(c.CLIProxyStreamTimeout, c.CommandCleanupTimeout, c.webSearchGroundingBudget())
	if c.CommandAskJobTimeout > 0 && minimumAskTimeout > 0 && c.CommandAskJobTimeout < minimumAskTimeout {
		problems = append(problems, "command.ask_timeout_ms must be >= CLIPROXY_STREAM_TIMEOUT + command.cleanup_timeout_ms (+ WEB_SEARCH_GROUNDING_TIMEOUT when search uses a separate grounding request)")
	}

	if c.StreamNotifySecondDelay > 0 && c.StreamNotifyFirstDelay > 0 && c.StreamNotifySecondDelay <= c.StreamNotifyFirstDelay {
		problems = append(problems, "STREAM_NOTIFY_SECOND_DELAY must be greater than STREAM_NOTIFY_FIRST_DELAY")
	}

	return problems
}
