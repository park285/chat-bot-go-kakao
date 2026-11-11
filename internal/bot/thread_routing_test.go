package bot

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestThreadRepliesOffChangesOnlyOutboundReplyFields(t *testing.T) {
	meta := &types.MessageContext{
		RoomID:                captureTestRoomID,
		ThreadID:              captureTestThreadID,
		ThreadScope:           2,
		ObservedThreadID:      captureTestThreadID,
		SessionOriginThreadID: "active-thread",
		ActiveSessionID:       "active-session",
		UserID:                "123",
		SenderName:            "sender",
		RoomType:              "OM",
		ThreadRepliesKnown:    true,
		ThreadRepliesEnabled:  false,
	}

	text := replyCommand(meta, "text")
	mention, ok := mentionReplyCommand(meta, "sender")
	image := irisreply.ImageReplyCommand(meta, []byte("image"), "image/png")
	markdown := &stubMarkdownReplier{}
	svc := &Service{markdownReplier: markdown}

	if err := svc.sendMarkdownReply(t.Context(), meta, "markdown"); err != nil {
		t.Fatalf("sendMarkdownReply() error = %v", err)
	}

	if !ok {
		t.Fatal("mentionReplyCommand() = false")
	}

	if !markdown.commands[0].OpenChat {
		t.Fatal("markdown command OpenChat = false, want true for open chat context")
	}

	for name, thread := range map[string]string{
		"text":     text.ThreadID,
		"mention":  mention.ThreadID,
		"image":    image.ThreadID,
		"markdown": markdown.commands[0].ThreadID,
	} {
		if thread != "" {
			t.Fatalf("%s outbound route = %q, want root", name, thread)
		}
	}

	keys := meta.SessionKeyArgs()
	if keys.RoomID != "active-session" || keys.ThreadID != "" || meta.ObservedThreadID != captureTestThreadID {
		t.Fatalf("inbound identities changed: keys=%#v observed=%q", keys, meta.ObservedThreadID)
	}
}

func TestThreadRepliesOnPreservesOutboundThread(t *testing.T) {
	meta := &types.MessageContext{ThreadID: captureTestThreadID, ThreadScope: 2, ThreadRepliesKnown: true, ThreadRepliesEnabled: true}
	command := replyCommand(meta, "text")

	if command.ThreadID != captureTestThreadID {
		t.Fatalf("reply route = %q, want inbound thread", command.ThreadID)
	}
}
