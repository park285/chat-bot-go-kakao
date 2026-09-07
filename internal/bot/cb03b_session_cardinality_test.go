package bot

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestOpenChatGraftPreservesNonQuestionGenericScope(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{
		RoomID:    captureTestRoomID,
		UserID:    captureTestUserID,
		ChatLogID: "per-message-99887766",
		RoomType:  "OM",
	}

	normalizeMessageThreadContext(meta)

	if meta.ThreadID != "per-message-99887766" {
		t.Fatalf("reply ThreadID = %q, want ChatLogID graft preserved for reply targeting", meta.ThreadID)
	}

	if !meta.ThreadFromChatLogGraft {
		t.Fatal("open-chat ChatLogID graft must be flagged")
	}

	if got := meta.SessionThreadKey(); got != "" {
		t.Fatalf("session thread key = %q, want unchanged non-question scope", got)
	}
}

func TestDirectChatGraftPreservesNonQuestionGenericScope(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{
		RoomID:    captureTestRoomID,
		UserID:    captureTestUserID,
		ChatLogID: "3796822474849894401",
		RoomType:  "DirectChat",
	}

	normalizeMessageThreadContext(meta)

	if !meta.ThreadFromChatLogGraft {
		t.Fatal("DirectChat ChatLogID-derived thread must be flagged as a graft")
	}

	if got := meta.SessionThreadKey(); got != "" {
		t.Fatalf("DirectChat session thread key = %q, want unchanged non-question scope", got)
	}
}

func TestDistinctRootsPreserveGenericScopeForNonQuestionCallers(t *testing.T) {
	t.Parallel()

	makeMeta := func(chatLogID string) *types.MessageContext {
		meta := &types.MessageContext{
			RoomID:    captureTestRoomID,
			UserID:    captureTestUserID,
			ChatLogID: chatLogID,
			RoomType:  "OM",
		}
		normalizeMessageThreadContext(meta)

		return meta
	}

	first := makeMeta("chatlog-aaaa")
	second := makeMeta("chatlog-bbbb")

	if first.SessionThreadKey() != second.SessionThreadKey() || first.SessionThreadKey() != "" {
		t.Fatalf("distinct ChatLogIDs changed the non-question generic scope (%q vs %q)",
			first.SessionThreadKey(), second.SessionThreadKey())
	}
}
