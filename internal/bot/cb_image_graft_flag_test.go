package bot

import (
	"strings"
	"testing"
	"time"

	json "github.com/park285/shared-go/pkg/json"

	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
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
	if wantKey != "per-message-12345" {
		t.Fatalf("precondition: open-chat session thread key = %q, want grafted ChatLogID", wantKey)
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

	record := imageobserved.NewRecord("https://example.test/observed.png", imageMeta, time.Now())

	raw, err := json.Marshal(record)
	if err != nil {
		t.Fatalf("marshal observed record: %v", err)
	}

	if !strings.Contains(string(raw), `"threadFromChatLogGraft":true`) {
		t.Fatalf("persisted record missing camelCase graft flag: %s", raw)
	}

	if !strings.Contains(string(raw), `"canonicalMessageId":"message:image-stable"`) {
		t.Fatalf("persisted record missing canonical message identity: %s", raw)
	}

	var decoded imageobserved.Record

	if err := json.Unmarshal(raw, &decoded); err != nil {
		t.Fatalf("unmarshal observed record: %v", err)
	}

	restored := decoded.Meta.ToMessageMeta()

	if !restored.ThreadFromChatLogGraft {
		t.Fatal("pending (de)serialize dropped ThreadFromChatLogGraft; image path loses session isolation across the pending store")
	}

	if got := restored.SessionThreadKey(); got != wantKey {
		t.Fatalf("pending meta SessionThreadKey() = %q, want %q (must match direct dispatch)", got, wantKey)
	}
}

func TestImageGraftFlag_LegacyRecordDecodesToZeroValue_6c348df6(t *testing.T) {
	t.Parallel()

	const legacyRecord = `{"imageUrl":"https://example.test/legacy.png","meta":{"roomId":"room-1","threadId":"3796822474849894401","chatLogId":"3796822474849894401","userId":"user-1"},"storedAt":"2026-04-29T00:00:00Z"}`

	var decoded imageobserved.Record

	if err := json.Unmarshal([]byte(legacyRecord), &decoded); err != nil {
		t.Fatalf("unmarshal legacy record: %v", err)
	}

	restored := decoded.Meta.ToMessageMeta()

	if restored.ThreadFromChatLogGraft {
		t.Fatal("legacy record without graft key must decode to false (pre-rollout behavior)")
	}

	if got := restored.SessionThreadKey(); got != "3796822474849894401" {
		t.Fatalf("legacy session thread key = %q, want ThreadID preserved", got)
	}
}
