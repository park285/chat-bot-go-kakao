package session

import (
	"slices"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func TestAppendIndexesSessionUnderOwner(t *testing.T) {
	t.Parallel()

	const sessionID = "01JQZ0R8V5N2QX8T4WYK3ZB7HD"

	store := newTestStore(t)
	if err := store.AppendTurnPairIdempotent(t.Context(), sessionID, "room-1", "user-1", "질문", "답변", ai.TokenUsage{}, "", "idem-managed"); err != nil {
		t.Fatalf("AppendTurnPairIdempotent() error = %v", err)
	}

	index, err := store.client.Do(
		t.Context(),
		store.client.B().Zrange().Key(memoryv2.SessionIndexKey("room-1", "user-1")).Min("0").Max("-1").Build(),
	).AsStrSlice()
	if err != nil {
		t.Fatalf("Zrange(index) error = %v", err)
	}

	if want := []string{sessionID}; !slices.Equal(index, want) {
		t.Fatalf("index = %#v, want %#v", index, want)
	}
}
