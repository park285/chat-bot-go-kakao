package observed

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestPendingMetaPreservesThreadReplyPreference(t *testing.T) {
	meta := &types.MessageContext{ThreadID: testImageChatLogID, CanonicalMessageID: "message:image-1", ThreadRepliesKnown: true, ThreadRepliesEnabled: false}
	pending := SnapshotMessage(meta)
	restored := pending.ToMessageMeta()

	if !restored.ThreadRepliesKnown || restored.ThreadRepliesEnabled {
		t.Fatalf("restored preference = known %v enabled %v, want known OFF", restored.ThreadRepliesKnown, restored.ThreadRepliesEnabled)
	}

	if restored.ThreadID != testImageChatLogID {
		t.Fatalf("restored ThreadID = %q, want inbound identity", restored.ThreadID)
	}

	if restored.CanonicalMessageID != "message:image-1" {
		t.Fatalf("restored CanonicalMessageID = %q, want stable ledger identity", restored.CanonicalMessageID)
	}
}
