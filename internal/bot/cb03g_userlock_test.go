package bot

import (
	"strings"
	"testing"
)

func TestCB03gAskLockIsPerUserNotPerThread_5ba4fb31(t *testing.T) {
	t.Parallel()

	metaThreadA := &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, ThreadID: "thread-a"}
	metaThreadB := &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, ThreadID: "thread-b"}

	keyA := userLockKey(metaThreadA, userLockScopeAsk)
	keyB := userLockKey(metaThreadB, userLockScopeAsk)

	if keyA == "" || keyB == "" {
		t.Fatalf("ask lock key empty: %q %q", keyA, keyB)
	}

	if keyA != keyB {
		t.Fatalf("ask lock keys differ across threads (%q vs %q); per-thread lock permits concurrent LLM cost amplification", keyA, keyB)
	}

	if strings.Contains(keyA, "thread-a") {
		t.Fatalf("ask lock key %q contains the thread component; must be per-user", keyA)
	}
}

func TestCB03gAskLockStillPerUser_5ba4fb31(t *testing.T) {
	t.Parallel()

	metaUser1 := &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}
	metaUser2 := &messageContext{RoomID: captureTestRoomID, UserID: "user-2"}

	if userLockKey(metaUser1, userLockScopeAsk) == userLockKey(metaUser2, userLockScopeAsk) {
		t.Fatal("distinct users must not share an ask lock key")
	}
}
