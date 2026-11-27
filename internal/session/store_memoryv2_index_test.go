package session

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestAppendIndexesSessionUnderOwner(t *testing.T) {
	t.Parallel()

	const sessionID = "01JQZ0R8V5N2QX8T4WYK3ZB7HD"

	store := newTestStore(t)
	seedStoreOwner(t, store, sessionID, "room-1", "user-1")

	if err := store.AppendTurnPairIdempotent(t.Context(), sessionID, "room-1", "user-1", "질문", "답변", ai.TokenUsage{}, "", "idem-managed"); err != nil {
		t.Fatalf("AppendTurnPairIdempotent() error = %v", err)
	}

	var indexed string

	err := store.db.Reader().QueryRowContext(t.Context(), "SELECT session_id FROM session_catalog_index WHERE room_id=?1 AND user_id=?2", "room-1", "user-1").Scan(&indexed)

	if err != nil || indexed != sessionID {
		t.Fatalf("index = %s, error = %v", indexed, err)
	}
}
