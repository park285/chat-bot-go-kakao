package bot

import (
	"testing"

	"github.com/park285/iris-client-go/v2/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestIncomingMessagePreservesOuterMediaIdentityDistinctFromCanonicalID(t *testing.T) {
	generation := int64(0)
	rawSourceLogID := int64(101)
	sourceLogID := int64(202)
	incoming := incomingMessageFromIris(&webhook.Message{
		Room: "fallback-room",
		JSON: &webhook.MessageJSON{
			MessageID:          "outer-message-id",
			SourceGenerationID: &generation,
			RawSourceLogID:     &rawSourceLogID,
			SourceLogID:        &sourceLogID,
			ChatID:             "9223372036854775806",
			ChatLogID:          "9223372036854775805",
			Type:               media.MessageTypeImage,
			Attachment:         `{"media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`,
		},
	})

	incoming.CanonicalMessageID = "claimed-inbox-identity"
	assertIncomingMediaIdentity(t, incoming, rawSourceLogID, sourceLogID)
	assertDirectCapabilityUsesOuterMessageID(t, incoming)

	generation = 9
	rawSourceLogID = 999
	sourceLogID = 999

	assertIncomingIdentityPointersDetached(t, incoming)
}

func assertIncomingMediaIdentity(t *testing.T, incoming types.IncomingMessage, rawSourceLogID, sourceLogID int64) {
	t.Helper()

	if incoming.MessageID != "outer-message-id" || incoming.CanonicalMessageID != "claimed-inbox-identity" ||
		incoming.SourceGenerationID == nil || *incoming.SourceGenerationID != 0 ||
		incoming.RawSourceLogID == nil || *incoming.RawSourceLogID != rawSourceLogID ||
		incoming.SourceLogID == nil || *incoming.SourceLogID != sourceLogID ||
		incoming.RoomID != "9223372036854775806" || incoming.ChatLogID != "9223372036854775805" {
		t.Fatalf("incoming media identity = %#v", incoming)
	}
}

func assertDirectCapabilityUsesOuterMessageID(t *testing.T, incoming types.IncomingMessage) {
	t.Helper()

	sources, declared, err := media.ParseDirectSources(incoming.Type, incoming.Attachment, mediaCapabilityIdentity(&incoming))
	if err != nil || !declared || len(sources) != 1 || sources[0].MediaRef == nil {
		t.Fatalf("ParseDirectSources() = (%#v, %t, %v)", sources, declared, err)
	}

	if sources[0].MediaRef.MessageID != incoming.MessageID || sources[0].MediaRef.MessageID == incoming.CanonicalMessageID {
		t.Fatalf("capability MessageID = %q, canonical = %q", sources[0].MediaRef.MessageID, incoming.CanonicalMessageID)
	}
}

func assertIncomingIdentityPointersDetached(t *testing.T, incoming types.IncomingMessage) {
	t.Helper()

	if *incoming.SourceGenerationID != 0 || *incoming.RawSourceLogID != 101 || *incoming.SourceLogID != 202 {
		t.Fatal("incoming source identity pointers alias webhook input")
	}
}

func TestReferencedType27CapabilityKeepsOuterIdentityAndMatchesSignedThreadSelector(t *testing.T) {
	generation := int64(4)
	rawSourceLogID := int64(501)
	sourceLogID := int64(502)
	msg := &types.IncomingMessage{
		Type:               "1",
		ThreadID:           "700",
		ThreadScope:        3,
		RoomID:             "600",
		ChatLogID:          "601",
		MessageID:          "outer-message",
		SourceGenerationID: &generation,
		RawSourceLogID:     &rawSourceLogID,
		SourceLogID:        &sourceLogID,
		Attachment:         `{"src_type":"27","srcLogId":"700","src_media":{"version":1,"type":"27","count":2,"items":[{"index":0},{"index":1}]}}`,
	}

	context := parseReferencedReplyContext(msg)
	if !context.MediaDeclared || len(context.ImageSources) != 2 || !context.matchesThreadSourceImage(msg.ThreadID) {
		t.Fatalf("referenced context = %#v, want authenticated type-27 thread source", context)
	}

	for _, source := range context.ImageSources {
		ref := source.MediaRef
		if ref == nil || ref.MessageID != msg.MessageID || ref.RawSourceLogID != rawSourceLogID ||
			ref.SourceLogID != sourceLogID || ref.ChatLogID != msg.ChatLogID {
			t.Fatalf("referenced capability identity = %+v, want outer webhook identity", ref)
		}
	}
}
