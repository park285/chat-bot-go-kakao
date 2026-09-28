package config

import (
	"strings"

	"github.com/park285/iris-client-go/v3/iris"
)

func (c *Config) validateBotIris() []string {
	var problems []string

	problems = appendRequiredString(problems, c.IrisWebhookToken, "IRIS_WEBHOOK_TOKEN is required")
	problems = appendRequiredString(problems, c.IrisBotToken, "IRIS_BOT_TOKEN is required")

	problems = appendRequiredIrisBaseEndpoint(problems, c.IrisBaseURL)
	problems = append(problems, validateIrisTransport(c.IrisTransport, c.IrisBaseURL)...)

	problems = appendMinInt(problems, c.IrisMaxIdleConns, 1, "IRIS_MAX_IDLE_CONNS must be >= 1")

	problems = appendMinInt(problems, c.IrisMaxIdleConnsPerHost, 1, "IRIS_MAX_IDLE_CONNS_PER_HOST must be >= 1")
	if c.IrisMaxIdleConnsPerHost > c.IrisMaxIdleConns {
		problems = append(problems, "IRIS_MAX_IDLE_CONNS_PER_HOST must be <= IRIS_MAX_IDLE_CONNS")
	}

	problems = appendPositiveDuration(problems, int64(c.IrisIdleConnTimeout), "IRIS_IDLE_CONN_TIMEOUT must be > 0")

	return problems
}

// appendRequiredIrisBaseEndpoint는 IRIS_BASE_URL을 필수로 검사한다. Iris client(iris.NewClient)도 base URL 없이는
// 만들어지지 않으므로 bot은 이 값 없이 기동한 적이 없다. 값이 비면 이미지 전송 확인을 끄던 degraded 분기 대신
// 설정 오류로 드러낸다.
func appendRequiredIrisBaseEndpoint(problems []string, raw string) []string {
	if strings.TrimSpace(raw) == "" {
		return append(problems, "IRIS_BASE_URL is required")
	}

	if _, err := iris.ParseBaseEndpoint(raw); err != nil {
		return append(problems, "IRIS_BASE_URL must be a valid URL with a host")
	}

	return problems
}
