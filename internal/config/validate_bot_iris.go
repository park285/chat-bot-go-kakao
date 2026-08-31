package config

import (
	"strings"

	"github.com/park285/iris-client-go/v2/iris"
)

func (c *Config) validateBotIris() []string {
	var problems []string

	problems = appendRequiredString(problems, c.IrisWebhookToken, "IRIS_WEBHOOK_TOKEN is required")
	problems = appendRequiredString(problems, c.IrisBotToken, "IRIS_BOT_TOKEN is required")

	if !c.IrisWebhookRequireHMAC {
		problems = append(problems, "IRIS_WEBHOOK_REQUIRE_HMAC=false is unsupported; Iris webhook HMAC is mandatory")
	}

	problems = appendOptionalIrisBaseEndpoint(problems, c.IrisBaseURL)
	problems = append(problems, validateIrisTransport(c.IrisTransport, c.IrisBaseURL)...)

	problems = appendMinInt(problems, c.IrisMaxIdleConns, 1, "IRIS_MAX_IDLE_CONNS must be >= 1")

	problems = appendMinInt(problems, c.IrisMaxIdleConnsPerHost, 1, "IRIS_MAX_IDLE_CONNS_PER_HOST must be >= 1")
	if c.IrisMaxIdleConnsPerHost > c.IrisMaxIdleConns {
		problems = append(problems, "IRIS_MAX_IDLE_CONNS_PER_HOST must be <= IRIS_MAX_IDLE_CONNS")
	}

	problems = appendPositiveDuration(problems, int64(c.IrisIdleConnTimeout), "IRIS_IDLE_CONN_TIMEOUT must be > 0")

	return problems
}

func appendOptionalIrisBaseEndpoint(problems []string, raw string) []string {
	if strings.TrimSpace(raw) == "" {
		return problems
	}

	if _, err := iris.ParseBaseEndpoint(raw); err != nil {
		return append(problems, "IRIS_BASE_URL must be a valid URL with a host when set")
	}

	return problems
}
