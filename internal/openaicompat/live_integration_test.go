//go:build integration

package openaicompat_test

import (
	"os"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/envutil"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/llmlive"
	"github.com/kapu/chat-bot-go-kakao/internal/openaicompat"
)

// 과금되는 OpenAI Responses 실호출 smoke다. 앱과 같은 공식 endpoint에 직접 요청한다.
func TestOpenAIResponsesLiveSmoke(t *testing.T) {
	if !llmlive.Enabled("RUN_OPENAI_LIVE_SMOKE") {
		t.Skip("set RUN_OPENAI_LIVE_SMOKE=true to run billed OpenAI Responses live smoke")
	}

	apiKey, err := envutil.StringOrSecretFile("OPENAI_API_KEY")
	if err != nil {
		t.Fatalf("load OPENAI_API_KEY: %v", err)
	}

	model := strings.TrimSpace(os.Getenv("CHAT_MODEL"))

	if apiKey == "" || model == "" {
		t.Fatal("OPENAI_API_KEY (or OPENAI_API_KEY_FILE) and CHAT_MODEL are required")
	}

	client, err := openaicompat.NewClient(openaicompat.OpenAIBaseURL, apiKey, model, os.Getenv("CHAT_REASONING_EFFORT"), &openaicompat.ClientOptions{
		Provider: "openai_responses", Timeout: 5 * time.Minute, DialTimeout: 5 * time.Second,
		ResponseHeaderTimeout: config.DefaultAIResponseHeaderTimeout, IdleConnTimeout: 90 * time.Second,
		MaxIdleConns: 10, MaxIdleConnsPerHost: 10, BreakerEnabled: false,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	llmlive.Run(t, client, llmlive.Options{Label: "OPENAI_LIVE", Model: model, RepoRoot: "../.."})
}
