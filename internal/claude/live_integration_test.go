//go:build integration

package claude

import (
	"os"
	"strings"
	"testing"

	"github.com/park285/shared-go/core/envutil"

	"github.com/kapu/chat-bot-go-kakao/internal/llmlive"
)

func TestClaudeLiveSmoke(t *testing.T) {
	if !llmlive.Enabled("RUN_CLAUDE_LIVE_SMOKE") {
		t.Skip("set RUN_CLAUDE_LIVE_SMOKE=true to run billed Claude live smoke")
	}

	client, model := newLiveClient(t)

	llmlive.Run(t, client, llmlive.Options{Label: "CLAUDE_LIVE", Model: model, RepoRoot: "../..", RequireCacheRead: true})
}

func newLiveClient(t *testing.T) (*Client, string) {
	t.Helper()

	apiKey, err := envutil.StringOrSecretFile("ANTHROPIC_API_KEY")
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
