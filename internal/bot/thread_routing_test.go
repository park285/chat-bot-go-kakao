package bot

import (
	"testing"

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
	image := imageReplyCommandWithMIME(meta, []byte("image"), "image/png")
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

	for name, route := range map[string]struct {
		thread string
		scope  int
	}{
		"text":     {text.ThreadID, text.ThreadScope},
		"mention":  {mention.ThreadID, mention.ThreadScope},
		"image":    {image.ThreadID, image.ThreadScope},
		"markdown": {markdown.commands[0].ThreadID, markdown.commands[0].ThreadScope},
	} {
		if route.thread != "" || route.scope != 0 {
			t.Fatalf("%s outbound route = (%q,%d), want root", name, route.thread, route.scope)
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

	if command.ThreadID != captureTestThreadID || command.ThreadScope != 2 {
		t.Fatalf("reply route = (%q,%d), want inbound thread", command.ThreadID, command.ThreadScope)
	}
}
