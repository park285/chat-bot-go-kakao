package config

import (
	"fmt"
	"strings"

	"github.com/park285/iris-client-go/v5/iris"
)

func (c *Config) validateBotIris() []string {
	var problems []string

	problems = appendRequiredString(problems, c.IrisWebhookToken, "IRIS_WEBHOOK_TOKEN is required")

	return append(problems, c.validateIrisClient()...)
}

func (c *Config) validateIrisClient() []string {
	var problems []string

	problems = appendRequiredString(problems, c.IrisBotToken, "IRIS_BOT_TOKEN is required")

	problems = appendRequiredIrisBaseEndpoint(problems, c.IrisBaseURL)
	problems = append(problems, validateIrisTransport(c.IrisTransport)...)

	return problems
}

// Iris client(iris.NewClient)도 base URL 없이는 만들어지지 않으므로 기동 검증에서 필수로 요구한다.
func appendRequiredIrisBaseEndpoint(problems []string, raw string) []string {
	if strings.TrimSpace(raw) == "" {
		return append(problems, "IRIS_BASE_URL is required")
	}

	if _, err := iris.ParseBaseEndpoint(raw); err != nil {
		return append(problems, "IRIS_BASE_URL must be a valid URL with a host")
	}

	return problems
}

// validateIrisTransport는 IRIS_TRANSPORT를 SDK 정본 어휘(h3·http1)로만 받는다. URL scheme과 http1 loopback 제한은
// iris.NewClient가 생성 시 거절하므로 config가 다시 구현하지 않는다.
func validateIrisTransport(rawTransport string) []string {
	if _, err := iris.ParseTransport(rawTransport); err != nil {
		return []string{fmt.Sprintf("unsupported IRIS_TRANSPORT: %s", rawTransport)}
	}

	return nil
}
