package bot

import (
	jsonv2 "encoding/json/v2"
	"strings"
	"testing"
	"time"

	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestImageGraftFlag_Preserved_6c348df6(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{
		RoomID:             captureTestRoomID,
		UserID:             captureTestUserID,
		ChatLogID:          "per-message-12345",
		RoomType:           "OM",
		CanonicalMessageID: "message:image-stable",
	}

	normalizeMessageThreadContext(meta)

	if !meta.ThreadFromChatLogGraft {
		t.Fatal("precondition: open-chat ChatLogID graft must be flagged on direct dispatch")
	}

	wantKey := meta.SessionThreadKey()
	if wantKey != "" {
		t.Fatalf("precondition: open-chat session thread key = %q, want room/user root", wantKey)
	}

	imageMeta := imageMetaFromMessageContext(meta)

	if !imageMeta.ThreadFromChatLogGraft {
		t.Fatal("imageMetaFromMessageContext dropped ThreadFromChatLogGraft; image path loses session isolation")
	}

	if imageMeta.CanonicalMessageID != "message:image-stable" {
		t.Fatalf("image meta canonical identity = %q, want stable message identity", imageMeta.CanonicalMessageID)
	}

	if got := imageMeta.SessionThreadKey(); got != wantKey {
		t.Fatalf("image meta SessionThreadKey() = %q, want %q (must match direct dispatch)", got, wantKey)
	}

	raw, decoded := roundTripObservedRecord(t, imageMeta)

	if !strings.Contains(string(raw), `"threadFromChatLogGraft":true`) {
		t.Fatalf("persisted record missing camelCase graft flag: %s", raw)
	}

	if !strings.Contains(string(raw), `"threadIdentityKnown":true`) {
		t.Fatalf("persisted record missing thread identity provenance: %s", raw)
	}

	if !strings.Contains(string(raw), `"canonicalMessageId":"message:image-stable"`) {
		t.Fatalf("persisted record missing canonical message identity: %s", raw)
	}

	restored := decoded.Meta.ToMessageMeta()

	if !restored.ThreadFromChatLogGraft {
		t.Fatal("pending (de)serialize dropped ThreadFromChatLogGraft; image path loses session isolation across the pending store")
	}

	if got := restored.SessionThreadKey(); got != wantKey {
		t.Fatalf("pending meta SessionThreadKey() = %q, want %q (must match direct dispatch)", got, wantKey)
	}
}

func roundTripObservedRecord(t *testing.T, meta *types.MessageContext) ([]byte, imageobserved.Record) {
	t.Helper()

	source, err := media.NewURLSource("https://example.test/observed.png")
	if err != nil {
		t.Fatalf("create observed source: %v", err)
	}

	record, err := imageobserved.NewSourceRecord([]media.ImageSource{source}, meta, time.Now())
	if err != nil {
		t.Fatalf("create observed record: %v", err)
	}

	raw, err := jsonv2.Marshal(record)
	if err != nil {
		t.Fatalf("marshal observed record: %v", err)
	}

	var decoded imageobserved.Record

	if err := jsonv2.Unmarshal(raw, &decoded); err != nil {
		t.Fatalf("unmarshal observed record: %v", err)
	}

	return raw, decoded
}

func TestImageGraftFlag_RecordWithoutProvenanceFailsClosedToRoomUserRoot_6c348df6(t *testing.T) {
	t.Parallel()

	const recordWithoutFlag = `{"sources":[{"url":"https://example.test/image.png"}],"meta":{"roomId":"room-1","threadId":"3796822474849894401","chatLogId":"3796822474849894401","userId":"user-1"},"storedAt":"2026-04-29T00:00:00Z"}`

	var decoded imageobserved.Record

	if err := jsonv2.Unmarshal([]byte(recordWithoutFlag), &decoded); err != nil {
		t.Fatalf("unmarshal record without graft flag: %v", err)
	}

	restored := decoded.Meta.ToMessageMeta()

	if !restored.ThreadFromChatLogGraft {
		t.Fatal("record without thread identity provenance must fail closed as a graft")
	}

	if got := restored.SessionThreadKey(); got != "" {
		t.Fatalf("session thread key = %q, want room/user root", got)
	}
}
