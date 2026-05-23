package bot

import (
	"strings"
	"testing"
)

func TestUserLockKey_ScopeAndEscaping(t *testing.T) {
	t.Parallel()

	drawA := userLockKey(&messageContext{roomID: "room:1", threadID: "thread/1", userID: "user 1"}, userLockScopeDraw)

	drawB := userLockKey(&messageContext{roomID: "room:2", threadID: "thread/2", userID: "user 1"}, userLockScopeDraw)
	if drawA == drawB {
		t.Fatalf("draw keys should differ by room/thread: %q vs %q", drawA, drawB)
	}

	askA := userLockKey(&messageContext{roomID: "room:1", threadID: "thread/1", userID: "user 1"}, userLockScopeAsk)

	askB := userLockKey(&messageContext{roomID: "room:1", threadID: "thread/2", userID: "user 1"}, userLockScopeAsk)
	if askA == askB {
		t.Fatalf("ask keys should differ by thread: %q vs %q", askA, askB)
	}

	for _, got := range []string{drawA, askA} {
		for _, raw := range []string{"room:1", "thread/1", "user 1"} {
			if strings.Contains(got, raw) {
				t.Fatalf("key = %q, contains raw segment %q", got, raw)
			}
		}
	}
}
