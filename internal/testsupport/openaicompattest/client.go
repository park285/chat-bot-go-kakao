// Package openaicompattest는 openaicompat 밖의 테스트가 쓰는 client 생성 helper다.
package openaicompattest

import (
	"cmp"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/openaicompat"
)

// NewClient는 테스트 client를 만들고 생성 오류에서 테스트를 멈춘다. 비운 provider는 Responses provider로,
// 비운 timeout·연결 수·breaker 값은 시험용 값으로 채운다.
func NewClient(tb testing.TB, baseURL, apiKey, model, reasoningEffort string, opt *openaicompat.ClientOptions) *openaicompat.Client {
	tb.Helper()

	options := openaicompat.ClientOptions{}

	if opt != nil {
		options = *opt
	}

	options.Provider = cmp.Or(options.Provider, "openai_responses")
	options.Timeout = cmp.Or(options.Timeout, time.Minute)
	options.DialTimeout = cmp.Or(options.DialTimeout, 3*time.Second)
	options.ResponseHeaderTimeout = cmp.Or(options.ResponseHeaderTimeout, 2*time.Minute)
	options.IdleConnTimeout = cmp.Or(options.IdleConnTimeout, 90*time.Second)
	options.MaxIdleConns = cmp.Or(options.MaxIdleConns, 20)
	options.MaxIdleConnsPerHost = cmp.Or(options.MaxIdleConnsPerHost, 20)
	options.BreakerInterval = cmp.Or(options.BreakerInterval, time.Minute)
	options.BreakerOpenTimeout = cmp.Or(options.BreakerOpenTimeout, 30*time.Second)
	options.BreakerFailureCount = cmp.Or(options.BreakerFailureCount, 5)
	options.BreakerHalfOpenMax = cmp.Or(options.BreakerHalfOpenMax, 1)

	client, err := openaicompat.NewClient(baseURL, apiKey, model, reasoningEffort, &options)
	if err != nil {
		tb.Fatalf("openaicompat.NewClient() error = %v", err)
	}

	return client
}
