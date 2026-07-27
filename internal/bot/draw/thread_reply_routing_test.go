package draw

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestDrawImageReplyUsesOutboundThreadPolicy(t *testing.T) {
	meta := &types.MessageContext{ThreadID: testThreadID, ThreadScope: 2, ThreadRepliesKnown: true, ThreadRepliesEnabled: false}
	command := imageReplyCommand(meta, []byte("image"))

	if command.ThreadID != "" || command.ThreadScope != 0 {
		t.Fatalf("image reply route = (%q,%d), want root", command.ThreadID, command.ThreadScope)
	}

	if meta.ThreadID != testThreadID {
		t.Fatalf("inbound ThreadID = %q, want preserved", meta.ThreadID)
	}
}
