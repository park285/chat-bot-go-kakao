//go:build integration

package claude

import (
	"os"
	"strings"
	"testing"

	"github.com/park285/shared-go/v2/pkg/envutil"

	"github.com/kapu/chat-bot-go-kakao/internal/llmlive"
)

// 과금되는 실호출 smoke다. Claude는 명시 cache_control을 쓰므로 같은 요청의 두 번째 호출에서 캐시 읽기를 요구한다.
func TestClaudeLiveSmoke(t *testing.T) {
	if !llmlive.Enabled("RUN_CLAUDE_LIVE_SMOKE") {
		t.Skip("set RUN_CLAUDE_LIVE_SMOKE=true to run billed Claude live smoke")
	}

	client, model := newLiveClient(t)

	llmlive.Run(t, client, llmlive.Options{Label: "CLAUDE_LIVE", Model: model, RepoRoot: "../..", RequireCacheRead: true})
}

func newLiveClient(t *testing.T) (*Client, string) {
	t.Helper()

	apiKey, err := envutil.StringOrSecretFile("ANTHROPIC_API_KEY", "")
	if err != nil {
		t.Fatalf("load ANTHROPIC_API_KEY: %v", err)
	}

	model := strings.TrimSpace(os.Getenv("CHAT_MODEL"))
	if apiKey == "" || model == "" {
		t.Fatal("ANTHROPIC_API_KEY (or ANTHROPIC_API_KEY_FILE) and CHAT_MODEL are required")
	}

	client, err := NewClient(Config{
		APIKey: apiKey, WorkspaceID: os.Getenv("ANTHROPIC_WORKSPACE_ID"), Model: model, Effort: os.Getenv("ANTHROPIC_EFFORT"),
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	return client, model
}
