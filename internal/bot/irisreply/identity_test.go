package irisreply

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestReplyIdentityRequiresCanonicalMessageID(t *testing.T) {
	t.Parallel()

	withoutCanonical := &bottypes.MessageContext{
		RoomID:      captureTestRoomID,
		ChatLogID:   "3796822474849894401",
		UserID:      "user-1",
		ThreadID:    "3796822474849894400",
		ThreadScope: 2,
	}
	prepared := &artifact.Prepared{Format: "md", FileName: "answer.md", Content: []byte("body")}

	if got := ClientRequestID(withoutCanonical, "reply", 0); got != "" {
		t.Fatalf("ClientRequestID() = %q without canonical message ID, want empty", got)
	}

	if got := ContentReplyIdentity(withoutCanonical); got != "" {
		t.Fatalf("ContentReplyIdentity() = %q without canonical message ID, want empty", got)
	}

	if got := ArtifactClientRequestID(withoutCanonical, prepared); got != "" {
		t.Fatalf("ArtifactClientRequestID() = %q without canonical message ID, want empty", got)
	}
}

func TestReplyIdentityIgnoresTransportFieldsWhenCanonicalPresent(t *testing.T) {
	t.Parallel()

	first := &bottypes.MessageContext{CanonicalMessageID: "message-123", RoomID: captureTestRoomID, ChatLogID: "1"}
	redelivered := &bottypes.MessageContext{CanonicalMessageID: "message-123", RoomID: "room-2", ChatLogID: "2"}

	if got, want := ClientRequestID(redelivered, "reply", 0), ClientRequestID(first, "reply", 0); got != want || got == "" {
		t.Fatalf("ClientRequestID() = %q, want canonical-only stable %q", got, want)
	}

	if got, want := ContentReplyIdentity(redelivered), ContentReplyIdentity(first); got != want || got != "canonical\x1fmessage-123" {
		t.Fatalf("ContentReplyIdentity() = %q, want %q", got, want)
	}
}
