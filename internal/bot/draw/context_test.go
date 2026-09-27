package draw

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestImageReplyRequestIDUsesCanonicalMessageIDOnly(t *testing.T) {
	t.Parallel()

	base := &types.MessageContext{CanonicalMessageID: "canonical-draw-1", RoomID: testRoomID, UserID: testUserID, ChatLogID: "3796822474849894401"}

	first := imageReplyRequestID(base, "payload-a")
	if first == "" {
		t.Fatal("clientRequestID is empty, want canonical-message dedup id")
	}

	if second := imageReplyRequestID(base, "payload-a"); second != first {
		t.Fatalf("clientRequestID = %q then %q, want retry-stable id", first, second)
	}

	if changed := imageReplyRequestID(base, "payload-b"); changed == first {
		t.Fatalf("clientRequestID = %q, want payload-sensitive id", first)
	}

	redelivered := &types.MessageContext{CanonicalMessageID: "canonical-draw-1", RoomID: testRoomID, UserID: testUserID, ChatLogID: "3796822474849894999"}
	if got := imageReplyRequestID(redelivered, "payload-a"); got != first {
		t.Fatalf("clientRequestID = %q, want canonical-only %q regardless of chatLogId", got, first)
	}

	other := &types.MessageContext{CanonicalMessageID: "canonical-draw-2", RoomID: testRoomID, UserID: testUserID, ChatLogID: "3796822474849894401"}
	if imageReplyRequestID(other, "payload-a") == first {
		t.Fatal("distinct canonical messages produced the same dedup id")
	}
}

// TestImageReplyRequestIDRequiresCanonicalMessageID는 chatLogID 또는 room·user·thread 합성 seed로
// 식별자를 만들던 폴백이 없어졌는지 고정한다. 빈 식별자는 전송 경계에서 거절된다.
func TestImageReplyRequestIDRequiresCanonicalMessageID(t *testing.T) {
	t.Parallel()

	for name, meta := range map[string]*types.MessageContext{
		"chat log only":        {RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ChatLogID: "3796822474849894401"},
		"room user and thread": {RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID},
	} {
		if id := imageReplyRequestID(meta, "payload-a"); id != "" {
			t.Fatalf("%s: clientRequestID = %q without canonical message ID, want empty", name, id)
		}
	}
}

func TestBatchClientRequestIDRequiresEveryCommandIdentity(t *testing.T) {
	t.Parallel()

	complete := []types.ImageReplyCommand{{ClientRequestID: "chatbotgo:a:image:1"}, {ClientRequestID: "chatbotgo:a:image:2"}}
	if BatchClientRequestID(complete) == "" {
		t.Fatal("BatchClientRequestID() is empty for commands that all carry identity")
	}

	partial := []types.ImageReplyCommand{{ClientRequestID: "chatbotgo:a:image:1"}, {}}
	if got := BatchClientRequestID(partial); got != "" {
		t.Fatalf("BatchClientRequestID() = %q with a command missing identity, want empty", got)
	}
}
