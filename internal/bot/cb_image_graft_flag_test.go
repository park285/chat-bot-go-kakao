package bot

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestImageGraftFlag_Preserved_6c348df6(t *testing.T) {
	t.Parallel()

	meta := &messageContext{
		RoomID:    captureTestRoomID,
		UserID:    captureTestUserID,
		ChatLogID: "per-message-12345",
		RoomType:  "OM",
	}

	normalizeMessageThreadContext(meta)

	if !meta.ThreadFromChatLogGraft {
		t.Fatal("precondition: open-chat ChatLogID graft must be flagged on direct dispatch")
	}

	wantKey := meta.SessionThreadKey()
	if wantKey != "" {
		t.Fatalf("precondition: open-chat session thread key = %q, want empty", wantKey)
	}

	imageMeta := imageMetaFromMessageContext(meta)

	if !imageMeta.ThreadFromChatLogGraft {
		t.Fatal("imageMetaFromMessageContext dropped ThreadFromChatLogGraft; image path loses session isolation")
	}

	if got := imageMeta.SessionThreadKey(); got != wantKey {
		t.Fatalf("image meta SessionThreadKey() = %q, want %q (must match direct dispatch)", got, wantKey)
	}

	record := image.NewPendingRecord("prompt", parse.CommandAskImage, imageMeta, time.Now())
	question := record.ToQuestion()

	if question == nil {
		t.Fatal("pending record ToQuestion() returned nil")
	}

	if !question.Meta.ThreadFromChatLogGraft {
		t.Fatal("pending (de)serialize dropped ThreadFromChatLogGraft; image path loses session isolation across the pending store")
	}

	if got := question.Meta.SessionThreadKey(); got != wantKey {
		t.Fatalf("pending meta SessionThreadKey() = %q, want %q (must match direct dispatch)", got, wantKey)
	}
}
