package bot

import (
	"strings"
	"testing"
)

func TestUserLockKey_ScopeAndEscaping(t *testing.T) {
	t.Parallel()

	drawA := userLockKey(&messageContext{RoomID: "room:1", ThreadID: "thread/1", UserID: testUserLockUser1}, userLockScopeDraw)

	drawB := userLockKey(&messageContext{RoomID: "room:2", ThreadID: "thread/2", UserID: testUserLockUser1}, userLockScopeDraw)
	if drawA == drawB {
		t.Fatalf("draw keys should differ by room/thread: %q vs %q", drawA, drawB)
	}

	askA := userLockKey(&messageContext{RoomID: "room:1", ThreadID: "thread/1", UserID: testUserLockUser1}, userLockScopeAsk)

	askB := userLockKey(&messageContext{RoomID: "room:1", ThreadID: "thread/2", UserID: testUserLockUser1}, userLockScopeAsk)
	if askA == askB {
		t.Fatalf("ask keys should differ by thread: %q vs %q", askA, askB)
	}

	for _, got := range []string{drawA, askA} {
		for _, raw := range []string{"room:1", "thread/1", testUserLockUser1} {
			if strings.Contains(got, raw) {
				t.Fatalf("key = %q, contains raw segment %q", got, raw)
			}
		}
	}
}
