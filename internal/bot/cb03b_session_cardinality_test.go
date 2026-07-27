package bot

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestCB03bOpenChatChatLogThreadExcludedFromSessionScope_50117172(t *testing.T) {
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
		t.Fatalf("session thread key = %q, want empty (per-message ChatLogID must not scope sessions/locks)", got)
	}
}

func TestCB03bDirectChatChatLogThreadKeepsSessionScope_50117172(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{
		RoomID:    captureTestRoomID,
		UserID:    captureTestUserID,
		ChatLogID: "3796822474849894401",
		RoomType:  "DirectChat",
	}

	normalizeMessageThreadContext(meta)

	if meta.ThreadFromChatLogGraft {
		t.Fatal("DirectChat graft must not be flagged (1:1 thread continuity is intended)")
	}

	if got := meta.SessionThreadKey(); got != "3796822474849894401" {
		t.Fatalf("DirectChat session thread key = %q, want preserved", got)
	}
}

func TestCB03bChatLogFallbackDoesNotBypassPerUserThrottle_7e157924(t *testing.T) {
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

	if first.SessionThreadKey() != second.SessionThreadKey() {
		t.Fatalf("distinct ChatLogIDs produced distinct session scopes (%q vs %q); throttle bypass not closed",
			first.SessionThreadKey(), second.SessionThreadKey())
	}
}
