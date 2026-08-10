package bot

import (
	"fmt"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestPromptCacheKeyFitsUpstreamLengthLimit(t *testing.T) {
	t.Parallel()

	threadID := captureTestThreadID
	key := promptCacheKey(&types.MessageContext{
		RoomID:   "451788135895779",
		ThreadID: threadID,
		UserID:   "267947734",
	})

	if len(key) > 64 {
		t.Fatalf("cache key length = %d, want <= 64 (key=%q)", len(key), key)
	}
}

func TestPromptCacheKeyReusesSharedKeyAcrossConversations(t *testing.T) {
	t.Parallel()

	keys := make(map[string]struct{})

	for index := range 512 {
		meta := &types.MessageContext{
			RoomID:   fmt.Sprintf("room-%d", index),
			ThreadID: fmt.Sprintf("thread-%d", index),
			UserID:   fmt.Sprintf("user-%d", index),
		}

		got := promptCacheKey(meta)
		if got != sharedPromptCacheKey {
			t.Fatalf("promptCacheKey() = %q, want %q", got, sharedPromptCacheKey)
		}

		if strings.Contains(got, meta.RoomID) || strings.Contains(got, meta.ThreadID) || strings.Contains(got, meta.UserID) {
			t.Fatalf("promptCacheKey() = %q, want no raw conversation identifiers", got)
		}

		keys[got] = struct{}{}
	}

	if len(keys) != 1 {
		t.Fatalf("prompt cache keys = %d, want one shared key", len(keys))
	}
}

func TestPromptCacheKeyUsesSharedKeyForActiveSessions(t *testing.T) {
	t.Parallel()

	first := promptCacheKey(&types.MessageContext{
		ActiveSessionID: " SID-ABC ",
	})
	second := promptCacheKey(&types.MessageContext{
		ActiveSessionID: "SID-XYZ",
	})

	if first != sharedPromptCacheKey || second != first {
		t.Fatalf("active-session cache keys = %q/%q, want shared %q", first, second, sharedPromptCacheKey)
	}
}

func TestPromptCacheKeyHandlesMissingScope(t *testing.T) {
	t.Parallel()

	if got := promptCacheKey(nil); got != "" {
		t.Fatalf("promptCacheKey(nil) = %q, want empty", got)
	}

	if got := promptCacheKey(&types.MessageContext{}); got != "" {
		t.Fatalf("promptCacheKey(empty) = %q, want empty", got)
	}
}
