// Package openaicompattest는 openaicompat 밖의 테스트가 쓰는 client 생성 helper다.
package openaicompattest

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/openaicompat"
)

// NewClient는 테스트 client를 만들고 생성 오류에서 테스트를 멈춘다. 공급자(provider)를 비운 option은 Responses provider로 명시한다.
func NewClient(tb testing.TB, baseURL, apiKey, model, reasoningEffort string, opt *openaicompat.ClientOptions) *openaicompat.Client {
	tb.Helper()

	options := openaicompat.ClientOptions{}

	if opt != nil {
		options = *opt
	}

	if options.Provider == "" {
		options.Provider = "openai_responses"
	}

	client, err := openaicompat.NewClient(baseURL, apiKey, model, reasoningEffort, &options)
	if err != nil {
		tb.Fatalf("openaicompat.NewClient() error = %v", err)
	}

	return client
}
