package session

import (
	"slices"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func TestSessionLifecycleKeysMatchBundleKeys(t *testing.T) {
	t.Parallel()

	sessionID := "sess-lifecycle"
	got := sessionLifecycleKeys(sessionID)

	if want := memoryv2.SessionBundleKeys(sessionID); !slices.Equal(got, want) {
		t.Fatalf("sessionLifecycleKeys = %v, want bundle keys %v", got, want)
	}
}
