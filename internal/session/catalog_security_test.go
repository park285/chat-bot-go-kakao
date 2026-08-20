package session

import (
	"fmt"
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

	if bare := fmt.Sprintf("chatbot:session:{%s}", sessionID); slices.Contains(got, bare) {
		t.Fatalf("sessionLifecycleKeys includes retired bare transcript key %q", bare)
	}
}
