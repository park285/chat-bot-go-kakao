package agentmemory

import (
	"testing"
	"time"
)

func TestCB03dUserScopedMemoryDoesNotLeakAcrossRooms_9f8fea04(t *testing.T) {
	env := newIntegrationStore(t, "roomleak")
	ctx := t.Context()

	roomA := env.roomID + "-A"
	roomB := env.roomID + "-B"
	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)

	scopeA := Scope{RoomID: roomA, UserID: env.userID}
	record := Record{
		ID:         env.recordID("roomA-secret"),
		ScopeKey:   scopeA.Key(),
		RoomID:     roomA,
		UserID:     env.userID,
		Title:      "room A secret",
		Summary:    "context that belongs to room A only",
		Body:       "sensitive room A content",
		Tags:       []string{"roomA"},
		Importance: 0.5,
		SourceKind: testSourceKindChatTurn,
		CreatedAt:  now,
	}

	if err := env.store.Upsert(ctx, record); err != nil {
		t.Fatalf("Upsert() error = %v", err)
	}

	fromA, err := env.store.List(ctx, scopeA, 10)
	if err != nil {
		t.Fatalf("List(roomA) error = %v", err)
	}

	if len(fromA) != 1 {
		t.Fatalf("List(roomA) len = %d, want 1 (own room must see its memory)", len(fromA))
	}

	scopeB := Scope{RoomID: roomB, UserID: env.userID}

	fromB, err := env.store.List(ctx, scopeB, 10)
	if err != nil {
		t.Fatalf("List(roomB) error = %v", err)
	}

	if len(fromB) != 0 {
		t.Fatalf("List(roomB) len = %d, want 0 (room A memory must not leak into room B)", len(fromB))
	}

	recalledB, err := env.store.Recall(ctx, scopeB, "room", 10)
	if err != nil {
		t.Fatalf("Recall(roomB) error = %v", err)
	}

	if len(recalledB) != 0 {
		t.Fatalf("Recall(roomB) len = %d, want 0 (room A memory must not be recalled in room B)", len(recalledB))
	}
}

func TestResetInOneRoomPreservesOtherRoomMemories(t *testing.T) {
	env := newIntegrationStore(t, "resetscope")
	ctx := t.Context()

	roomA := env.roomID + "-A"
	roomB := env.roomID + "-B"
	now := time.Date(2026, time.June, 3, 12, 0, 0, 0, time.UTC)

	scopeA := Scope{RoomID: roomA, UserID: env.userID}
	scopeB := Scope{RoomID: roomB, UserID: env.userID}

	records := []Record{
		{
			ID:         env.recordID("roomA-target"),
			ScopeKey:   scopeA.Key(),
			RoomID:     roomA,
			UserID:     env.userID,
			Title:      "room A memory",
			Summary:    "memory captured in room A",
			Body:       "room A body",
			Importance: 0.5,
			SourceKind: testSourceKindChatTurn,
			CreatedAt:  now,
		},
		{
			ID:         env.recordID("roomB-survivor"),
			ScopeKey:   scopeB.Key(),
			RoomID:     roomB,
			UserID:     env.userID,
			Title:      "room B memory",
			Summary:    "memory captured in room B",
			Body:       "room B body",
			Importance: 0.5,
			SourceKind: testSourceKindChatTurn,
			CreatedAt:  now,
		},
	}

	for _, record := range records {
		if err := env.store.Upsert(ctx, record); err != nil {
			t.Fatalf("Upsert(%s) error = %v", record.ID, err)
		}
	}

	if err := env.store.Reset(ctx, roomA, env.userID); err != nil {
		t.Fatalf("Reset(roomA) error = %v", err)
	}

	fromA, err := env.store.List(ctx, scopeA, 10)
	if err != nil {
		t.Fatalf("List(roomA) error = %v", err)
	}

	if len(fromA) != 0 {
		t.Fatalf("List(roomA) len = %d, want 0 (reset must clear the reset room)", len(fromA))
	}

	fromB, err := env.store.List(ctx, scopeB, 10)
	if err != nil {
		t.Fatalf("List(roomB) error = %v", err)
	}

	if len(fromB) != 1 {
		t.Fatalf("List(roomB) len = %d, want 1 (reset in room A must not delete room B memories)", len(fromB))
	}
}
