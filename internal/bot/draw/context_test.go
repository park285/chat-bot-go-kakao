package draw

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestReplyClientRequestIDFallbackWhenNoChatLogID(t *testing.T) {
	t.Parallel()

	base := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID}

	first := imageReplyRequestID(base, "payload-a")
	if first == "" {
		t.Fatal("fallback clientRequestID is empty, want dedup id when chatLogId absent")
	}

	if second := imageReplyRequestID(base, "payload-a"); second != first {
		t.Fatalf("clientRequestID = %q then %q, want retry-stable id", first, second)
	}

	if changed := imageReplyRequestID(base, "payload-b"); changed == first {
		t.Fatalf("clientRequestID = %q, want payload-sensitive id", first)
	}

	otherUser := &types.MessageContext{RoomID: testRoomID, UserID: "user-2", ThreadID: testThreadID}
	if imageReplyRequestID(otherUser, "payload-a") == first {
		t.Fatal("distinct user produced same dedup id, want user-distinct fallback")
	}

	withChatLog := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ChatLogID: "3796822474849894401"}
	if imageReplyRequestID(withChatLog, "payload-a") == first {
		t.Fatal("fallback id collided with chatLogId-based id, want namespace separation")
	}

	noRoom := &types.MessageContext{UserID: testUserID}
	if id := imageReplyRequestID(noRoom, "payload-a"); id != "" {
		t.Fatalf("clientRequestID = %q with no room/chatLogId, want empty (no-dedup)", id)
	}
}
