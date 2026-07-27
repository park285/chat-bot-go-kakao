package memoryv2

import (
	"testing"
	"time"

	memtypes "github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func TestRemoveAppliedExchangeDeletesOnlyRequestedMarker(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)
	params := AppendParams{
		SID: "sid-remove-applied", RoomID: appendTestRoomID, UserID: appendTestUserID,
		UserTurn: memtypes.Turn{Content: "질문", Role: memtypes.RoleUser}, AssistTurn: memtypes.Turn{Content: "답변", Role: memtypes.RoleAssistant},
		TTLSeconds: 120, Model: testModelGPT54,
	}

	params.IdempotencyKey = "message:keep"
	if _, err := repo.AppendExchange(t.Context(), params); err != nil {
		t.Fatalf("AppendExchange(keep) error = %v", err)
	}

	params.IdempotencyKey = "message:remove"
	if _, err := repo.AppendExchange(t.Context(), params); err != nil {
		t.Fatalf("AppendExchange(remove) error = %v", err)
	}

	if err := repo.RemoveAppliedExchange(t.Context(), params.SID, " message:remove "); err != nil {
		t.Fatalf("RemoveAppliedExchange() error = %v", err)
	}

	assertAppliedExchangeMembership(t, client, params.SID, "message:remove", false)
	assertAppliedExchangeMembership(t, client, params.SID, "message:keep", true)
}

func TestRemoveAppliedExchangeIsIdempotent(t *testing.T) {
	t.Parallel()

	repo, _, _ := newTestRepository(t)

	if err := repo.RemoveAppliedExchange(t.Context(), "sid-remove-missing", "message:missing"); err != nil {
		t.Fatalf("RemoveAppliedExchange(first) error = %v", err)
	}

	if err := repo.RemoveAppliedExchange(t.Context(), "sid-remove-missing", "message:missing"); err != nil {
		t.Fatalf("RemoveAppliedExchange(second) error = %v", err)
	}
}

func TestRemoveAppliedExchangeReturnsStorageTypeError(t *testing.T) {
	t.Parallel()

	repo, _, client := newTestRepository(t)
	sid := "sid-remove-wrong-type"

	if err := client.Do(t.Context(), client.B().Set().Key(AppliedExchangesKey(sid)).Value("not-a-set").Build()).Error(); err != nil {
		t.Fatalf("Set(applied exchanges) error = %v", err)
	}

	if err := repo.RemoveAppliedExchange(t.Context(), sid, "message:type-error"); err == nil {
		t.Fatal("RemoveAppliedExchange() error = nil, want storage type error")
	}
}

func TestRemoveAppliedExchangeWaitsForSessionLock(t *testing.T) {
	t.Parallel()

	repo, _, _ := newTestRepository(t)
	sid := "sid-remove-lock"

	repo.sessionLocks.Lock(sid)

	locked := true

	defer func() {
		if locked {
			repo.sessionLocks.Unlock(sid)
		}
	}()

	done := make(chan error, 1)

	go func() {
		done <- repo.RemoveAppliedExchange(t.Context(), sid, "message:lock")
	}()

	select {
	case err := <-done:
		t.Fatalf("RemoveAppliedExchange completed while session lock is held: %v", err)
	case <-time.After(50 * time.Millisecond):
	}

	repo.sessionLocks.Unlock(sid)

	locked = false

	select {
	case err := <-done:
		if err != nil {
			t.Fatalf("RemoveAppliedExchange() error = %v", err)
		}
	case <-time.After(time.Second):
		t.Fatal("RemoveAppliedExchange did not complete after session lock release")
	}
}
