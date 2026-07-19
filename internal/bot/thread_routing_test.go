package bot

import (
	"testing"
)

func TestThreadRepliesOffChangesOnlyOutboundReplyFields(t *testing.T) {
	meta := &messageContext{
		RoomID:               captureTestRoomID,
		ThreadID:             captureTestThreadID,
		ThreadScope:          2,
		ObservedThreadID:     captureTestThreadID,
		ActiveThreadID:       "active-thread",
		UserID:               "123",
		SenderName:           "sender",
		ThreadRepliesKnown:   true,
		ThreadRepliesEnabled: false,
	}

	text := replyCommand(meta, "text")
	mention, ok := mentionReplyCommand(meta, "sender")
	image := imageReplyCommandWithMIME(meta, []byte("image"), "image/png")
	markdown := &stubMarkdownReplier{}
	svc := &Service{serviceFeatureDeps: &serviceFeatureDeps{markdownReplier: markdown}}

	if err := svc.sendMarkdownReply(t.Context(), meta, "markdown"); err != nil {
		t.Fatalf("sendMarkdownReply() error = %v", err)
	}

	if !ok {
		t.Fatal("mentionReplyCommand() = false")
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
	if keys.ThreadID != captureTestThreadID || meta.CaptureThreadID() != "active-thread" || meta.ObservedThreadID != captureTestThreadID {
		t.Fatalf("inbound identities changed: keys=%#v capture=%q observed=%q", keys, meta.CaptureThreadID(), meta.ObservedThreadID)
	}
}

func TestThreadRepliesOnPreservesOutboundThread(t *testing.T) {
	meta := &messageContext{ThreadID: captureTestThreadID, ThreadScope: 2, ThreadRepliesKnown: true, ThreadRepliesEnabled: true}
	command := replyCommand(meta, "text")

	if command.ThreadID != captureTestThreadID || command.ThreadScope != 2 {
		t.Fatalf("reply route = (%q,%d), want inbound thread", command.ThreadID, command.ThreadScope)
	}
}
