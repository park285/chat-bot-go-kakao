package bot

import (
	"testing"

	"github.com/park285/iris-client-go/v2/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func TestCanonicalMessageIDFromIrisContextPrefersRuntimeIdentity(t *testing.T) {
	message := &webhook.Message{Room: captureTestRoomID, JSON: &webhook.MessageJSON{MessageID: "payload-id"}}
	ctx := webhookinbox.WithCanonicalMessageID(t.Context(), "source:account:3:4")

	if got := canonicalMessageIDFromIrisContext(ctx, message); got != "source:account:3:4" {
		t.Fatalf("canonicalMessageIDFromIrisContext() = %q, want runtime identity", got)
	}
}

func TestCanonicalMessageIDFromIrisContextFallsBackAcrossStableBranches(t *testing.T) {
	sourceLogID := int64(9)
	generationID := int64(2)
	tests := []struct {
		name    string
		message *webhook.Message
		want    string
	}{
		{name: "message", message: &webhook.Message{Room: captureTestRoomID, JSON: &webhook.MessageJSON{MessageID: "mid-1"}}, want: "message:mid-1"},
		{name: "chatlog", message: &webhook.Message{Room: captureTestRoomID, JSON: &webhook.MessageJSON{ChatLogID: "log-1"}}, want: "chatlog:room-1:log-1"},
		{name: "source account", message: &webhook.Message{Room: captureTestRoomID, JSON: &webhook.MessageJSON{SourceLogID: &sourceLogID, SourceGenerationID: &generationID, SourceAccountID: "account-1"}}, want: "source:account-1:2:9"},
		{name: "source room", message: &webhook.Message{Room: captureTestRoomID, JSON: &webhook.MessageJSON{SourceLogID: &sourceLogID, SourceGenerationID: &generationID}}, want: "source-room:room-1:2:9"},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			if got := canonicalMessageIDFromIrisContext(t.Context(), test.message); got != test.want {
				t.Fatalf("canonicalMessageIDFromIrisContext() = %q, want %q", got, test.want)
			}
		})
	}
}

func TestCanonicalMessageIDPropagatesIntoMessageContext(t *testing.T) {
	incoming := &types.IncomingMessage{CanonicalMessageID: " message:1 "}
	if got := messageContextFromIncoming(incoming).CanonicalMessageID; got != "message:1" {
		t.Fatalf("MessageContext.CanonicalMessageID = %q, want message:1", got)
	}
}
