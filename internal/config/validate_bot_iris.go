package config

func (c *Config) validateBotIris() []string {
	var problems []string

	problems = appendRequiredString(problems, c.IrisWebhookToken, "IRIS_WEBHOOK_TOKEN is required")
	problems = appendRequiredString(problems, c.IrisBotToken, "IRIS_BOT_TOKEN is required")

	if !c.IrisWebhookRequireHMAC {
		problems = append(problems, "IRIS_WEBHOOK_REQUIRE_HMAC=false is unsupported; Iris webhook HMAC is mandatory")
	}

	problems = appendOptionalURL(problems, c.IrisBaseURL, "IRIS_BASE_URL must be a valid URL with a host when set")
	problems = append(problems, validateIrisTransport(c.IrisTransport, c.IrisBaseURL)...)

	problems = appendMinInt(problems, c.IrisMaxIdleConns, 1, "IRIS_MAX_IDLE_CONNS must be >= 1")

	problems = appendMinInt(problems, c.IrisMaxIdleConnsPerHost, 1, "IRIS_MAX_IDLE_CONNS_PER_HOST must be >= 1")
	if c.IrisMaxIdleConnsPerHost > c.IrisMaxIdleConns {
		problems = append(problems, "IRIS_MAX_IDLE_CONNS_PER_HOST must be <= IRIS_MAX_IDLE_CONNS")
	}

	problems = appendPositiveDuration(problems, int64(c.IrisIdleConnTimeout), "IRIS_IDLE_CONN_TIMEOUT must be > 0")

	return problems
}
