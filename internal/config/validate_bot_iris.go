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

func appendRequiredIrisBaseEndpoint(problems []string, raw string) []string {
	if strings.TrimSpace(raw) == "" {
		return append(problems, "IRIS_BASE_URL is required")
	}

	if _, err := iris.ParseBaseEndpoint(raw); err != nil {
		return append(problems, "IRIS_BASE_URL must be a valid URL with a host")
	}

	return problems
}

func validateIrisTransport(rawTransport string) []string {
	if _, err := iris.ParseTransport(rawTransport); err != nil {
		return []string{fmt.Sprintf("unsupported IRIS_TRANSPORT: %s", rawTransport)}
	}

	return nil
}
