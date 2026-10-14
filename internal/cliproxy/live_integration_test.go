//go:build integration

package cliproxy_test

import (
	"os"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/envutil"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/llmlive"
)

// 과금되는 OpenAI Responses 실호출 smoke다. 운영과 같은 공식 openai-go Responses 경로를 CLIPROXY_BASE_URL로 보낸다.
// https://api.openai.com/v1이면 OpenAI 직결, CLIProxy 주소면 프록시 경유 검증이다.
func TestOpenAIResponsesLiveSmoke(t *testing.T) {
	if !llmlive.Enabled("RUN_OPENAI_LIVE_SMOKE") {
		t.Skip("set RUN_OPENAI_LIVE_SMOKE=true to run billed OpenAI Responses live smoke")
	}

	apiKey, err := envutil.StringOrSecretFile("CLIPROXY_API_KEY", "")
	if err != nil {
		t.Fatalf("load CLIPROXY_API_KEY: %v", err)
	}

	baseURL := strings.TrimSpace(os.Getenv("CLIPROXY_BASE_URL"))
	model := strings.TrimSpace(os.Getenv("CHAT_MODEL"))

	if apiKey == "" || baseURL == "" || model == "" {
		t.Fatal("CLIPROXY_BASE_URL, CLIPROXY_API_KEY (or CLIPROXY_API_KEY_FILE) and CHAT_MODEL are required")
	}

	client := cliproxy.NewClient(baseURL, apiKey, model, os.Getenv("CLIPROXY_REASONING_EFFORT"), 1, &cliproxy.ClientOptions{
		Provider: "openai_responses", Timeout: 5 * time.Minute, DialTimeout: 5 * time.Second,
		ResponseHeaderTimeout: cliproxy.DefaultResponseHeaderTimeout, IdleConnTimeout: 90 * time.Second,
		MaxIdleConns: 10, MaxIdleConnsPerHost: 10, BreakerEnabled: false,
	})

	llmlive.Run(t, client, llmlive.Options{Label: "OPENAI_LIVE", Model: model, RepoRoot: "../.."})
}
