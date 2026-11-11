package irisreply

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const identityTestUserID = "user-1"

func TestReplyIdentityRequiresCanonicalMessageID(t *testing.T) {
	t.Parallel()

	withoutCanonical := &bottypes.MessageContext{
		RoomID:      captureTestRoomID,
		ChatLogID:   "3796822474849894401",
		UserID:      identityTestUserID,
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

func TestReplyClientRequestIDsKeepWireFormat(t *testing.T) {
	t.Parallel()

	meta := &bottypes.MessageContext{CanonicalMessageID: "message-123"}
	long := &bottypes.MessageContext{CanonicalMessageID: strings.Repeat("m", 200)}
	prepared := &artifact.Prepared{Format: "md", FileName: "answer.md", Content: []byte("body")}

	tests := []struct {
		name string
		got  string
		want string
	}{
		{name: "answer", got: AnswerClientRequestID(meta), want: "chatbotgo:v1:message-123:answer:0"},
		{name: "phase ordinal", got: ClientRequestID(meta, "progress", 2), want: "chatbotgo:v1:message-123:progress:2"},
		{name: "hashed long candidate", got: ClientRequestID(long, "answer", 0), want: "568074a85615e0afa879a92eec1d8a37f4068a4dbeeb58c2838410308eac97da"},
		{name: "artifact", got: ArtifactClientRequestID(meta, prepared), want: "chatbotgo:c1b0e50cc3124a2b2508da70590a3844:artifact:182a53c96c82125e"},
		{
			name: "batch of trimmed ids",
			got:  BatchClientRequestID([]bottypes.ImageReplyCommand{{ClientRequestID: "chatbotgo:a:image:1"}, {ClientRequestID: " chatbotgo:a:image:2 "}}),
			want: "batch-605b1ef6cc1eac1d860b5004936995107ce907a3eb44fc0cb24e1976e5397496",
		},
	}

	for _, tt := range tests {
		if tt.got != tt.want {
			t.Errorf("%s: id = %q, want %q", tt.name, tt.got, tt.want)
		}
	}
}

func TestBatchClientRequestIDRequiresEveryCommandIdentity(t *testing.T) {
	t.Parallel()

	complete := []bottypes.ImageReplyCommand{{ClientRequestID: "chatbotgo:a:image:1"}, {ClientRequestID: "chatbotgo:a:image:2"}}
	if BatchClientRequestID(complete) == "" {
		t.Fatal("BatchClientRequestID() is empty for commands that all carry identity")
	}

	partial := []bottypes.ImageReplyCommand{{ClientRequestID: "chatbotgo:a:image:1"}, {}}
	if got := BatchClientRequestID(partial); got != "" {
		t.Fatalf("BatchClientRequestID() = %q with a command missing identity, want empty", got)
	}
}

func TestDrawImageClientRequestIDUsesCanonicalMessageIDOnly(t *testing.T) {
	t.Parallel()

	base := &bottypes.MessageContext{CanonicalMessageID: "canonical-draw-1", RoomID: captureTestRoomID, UserID: identityTestUserID, ChatLogID: "3796822474849894401"}

	first := DrawImageClientRequestID(base, "payload-a")
	if first == "" {
		t.Fatal("clientRequestID is empty, want canonical-message dedup id")
	}

	if second := DrawImageClientRequestID(base, "payload-a"); second != first {
		t.Fatalf("clientRequestID = %q then %q, want retry-stable id", first, second)
	}

	if changed := DrawImageClientRequestID(base, "payload-b"); changed == first {
		t.Fatalf("clientRequestID = %q, want payload-sensitive id", first)
	}

	redelivered := &bottypes.MessageContext{CanonicalMessageID: "canonical-draw-1", RoomID: captureTestRoomID, UserID: identityTestUserID, ChatLogID: "3796822474849894999"}
	if got := DrawImageClientRequestID(redelivered, "payload-a"); got != first {
		t.Fatalf("clientRequestID = %q, want canonical-only %q regardless of chatLogId", got, first)
	}

	other := &bottypes.MessageContext{CanonicalMessageID: "canonical-draw-2", RoomID: captureTestRoomID, UserID: identityTestUserID, ChatLogID: "3796822474849894401"}
	if DrawImageClientRequestID(other, "payload-a") == first {
		t.Fatal("distinct canonical messages produced the same dedup id")
	}
}

// TestDrawImageClientRequestIDRequiresCanonicalMessageID는 chatLogID 또는 room·user·thread 합성 seed로
// 식별자를 만들던 폴백이 없어졌는지 고정한다. 빈 식별자는 전송 경계에서 거절된다.
func TestDrawImageClientRequestIDRequiresCanonicalMessageID(t *testing.T) {
	t.Parallel()

	for name, meta := range map[string]*bottypes.MessageContext{
		"chat log only":        {RoomID: captureTestRoomID, UserID: identityTestUserID, ThreadID: "3796822474849894400", ChatLogID: "3796822474849894401"},
		"room user and thread": {RoomID: captureTestRoomID, UserID: identityTestUserID, ThreadID: "3796822474849894400"},
	} {
		if id := DrawImageClientRequestID(meta, "payload-a"); id != "" {
			t.Fatalf("%s: clientRequestID = %q without canonical message ID, want empty", name, id)
		}
	}
}

func TestDrawImageClientRequestIDKeepsWireFormat(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		got  string
		want string
	}{
		{
			name: "draw result",
			got:  DrawImageClientRequestID(&bottypes.MessageContext{CanonicalMessageID: "canonical-draw-1"}, "draw-result"),
			want: "chatbotgo:52f5fc4881c71753de0ce5b5889319be:image:6473e83c6fee1b928c5f9bd9d9798dbc",
		},
		{
			name: "trimmed canonical id",
			got:  DrawImageClientRequestID(&bottypes.MessageContext{CanonicalMessageID: "  canonical-draw-1 "}, "draw-result"),
			want: "chatbotgo:52f5fc4881c71753de0ce5b5889319be:image:6473e83c6fee1b928c5f9bd9d9798dbc",
		},
	}

	for _, tt := range tests {
		if tt.got != tt.want {
			t.Errorf("%s: id = %q, want %q", tt.name, tt.got, tt.want)
		}
	}
}

func TestImageClientRequestIDKeepsWireFormat(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		meta *bottypes.MessageContext
		data []byte
		want string
	}{
		{name: "png bytes", meta: &bottypes.MessageContext{CanonicalMessageID: "canonical-card-1"}, data: []byte("image"), want: "chatbotgo:d26f2f33d98c910d85845df90f6a2823:image:eec46eb66f98f04678401ceabf1a4aa0"},
		{name: "empty bytes", meta: &bottypes.MessageContext{CanonicalMessageID: " canonical-card-1 "}, data: nil, want: "chatbotgo:d26f2f33d98c910d85845df90f6a2823:image:cd372fb85148700fa88095e3492d3f9f"},
		{name: "missing canonical id", meta: &bottypes.MessageContext{RoomID: captureTestRoomID}, data: []byte("image"), want: ""},
	}

	for _, tt := range tests {
		if got := ImageClientRequestID(tt.meta, tt.data); got != tt.want {
			t.Errorf("%s: id = %q, want %q", tt.name, got, tt.want)
		}
	}
}
