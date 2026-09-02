package bot

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestCB03gAskLockIsPerUserNotPerThread_5ba4fb31(t *testing.T) {
	t.Parallel()

	metaThreadA := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, ThreadID: "thread-a"}
	metaThreadB := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, ThreadID: "thread-b"}

	keyA := userLockKey(metaThreadA, types.LockScopeAsk)
	keyB := userLockKey(metaThreadB, types.LockScopeAsk)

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

	metaUser1 := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}
	metaUser2 := &types.MessageContext{RoomID: captureTestRoomID, UserID: "user-2"}

	if userLockKey(metaUser1, types.LockScopeAsk) == userLockKey(metaUser2, types.LockScopeAsk) {
		t.Fatal("distinct users must not share an ask lock key")
	}
}
