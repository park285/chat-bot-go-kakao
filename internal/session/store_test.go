package session

import (
	"context"
	"errors"
	"testing"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestNilReceiverBehavior(t *testing.T) {
	t.Parallel()

	var store *Store

	loaded, err := store.Load(t.Context(), "session")
	if !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Load() error = %v, want %v", err, errStoreUnavailable)
	}

	if len(loaded.Turns) != 0 {
		t.Fatalf("Load() turns = %#v, want empty session", loaded.Turns)
	}

	err = store.AppendTurnPairIdempotent(t.Context(), "session", "room", "user", "hi", "hello", ai.TokenUsage{}, "", "message:nil-receiver")
	if !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("AppendTurnPairIdempotent() error = %v, want %v", err, errStoreUnavailable)
	}

	if err := store.Reset(t.Context(), "session"); !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Reset() error = %v, want %v", err, errStoreUnavailable)
	}
}

func TestNilClientBehavior(t *testing.T) {
	t.Parallel()

	store := NewStore(nil, time.Minute)

	loaded, err := store.Load(t.Context(), "session")
	if !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Load() error = %v, want %v", err, errStoreUnavailable)
	}

	if len(loaded.Turns) != 0 {
		t.Fatalf("Load() turns = %#v, want empty session", loaded.Turns)
	}

	err = store.AppendTurnPairIdempotent(t.Context(), "session", "room", "user", "hi", "hello", ai.TokenUsage{}, "", "message:nil-client")
	if !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("AppendTurnPairIdempotent() error = %v, want %v", err, errStoreUnavailable)
	}

	if err := store.Reset(t.Context(), "session"); !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Reset() error = %v, want %v", err, errStoreUnavailable)
	}
}

func TestAppendTurnPairIdempotentAndLoad(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	seedStoreOwner(t, store, "session", "room", "user")

	ctx := t.Context()

	if appendErr := store.AppendTurnPairIdempotent(ctx, "session", "room", "user", "p1", "a1", ai.TokenUsage{}, "", "message:1"); appendErr != nil {
		t.Fatalf("AppendTurnPairIdempotent(first) error = %v", appendErr)
	}

	if appendErr := store.AppendTurnPairIdempotent(ctx, "session", "room", "user", "p2", "a2", ai.TokenUsage{}, "", "message:2"); appendErr != nil {
		t.Fatalf("AppendTurnPairIdempotent(second) error = %v", appendErr)
	}

	loaded, err := store.Load(ctx, "session")
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if len(loaded.Turns) != 4 {
		t.Fatalf("len(loaded.Turns) = %d, want %d", len(loaded.Turns), 4)
	}

	assertTurnsMatch(t, loaded.Turns, []expectedTurn{
		{role: ai.MessageRoleUser, content: "p1"},
		{role: ai.MessageRoleAssistant, content: "a1"},
		{role: ai.MessageRoleUser, content: "p2"},
		{role: ai.MessageRoleAssistant, content: "a2"},
	})

	if appendErr := store.AppendTurnPairIdempotent(ctx, "session", "room", "user", "p3", "a3", ai.TokenUsage{}, "", "message:3"); appendErr != nil {
		t.Fatalf("AppendTurnPairIdempotent(third) error = %v", appendErr)
	}

	loadedAfterThirdAppend, err := store.Load(ctx, "session")
	if err != nil {
		t.Fatalf("Load(after third append) error = %v", err)
	}

	if len(loadedAfterThirdAppend.Turns) != 6 {
		t.Fatalf("len(loadedAfterThirdAppend.Turns) = %d, want %d", len(loadedAfterThirdAppend.Turns), 6)
	}

	if loadedAfterThirdAppend.Turns[0].Content != "p1" || loadedAfterThirdAppend.Turns[5].Content != "a3" {
		t.Fatalf("loaded turns = %#v, want append-only recent raw", loadedAfterThirdAppend.Turns)
	}
}

func TestAppendTurnPairIdempotentUsesCanonicalKey(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	seedStoreOwner(t, store, "session", "room", "user")

	ctx := t.Context()

	if err := store.AppendTurnPairIdempotent(ctx, "session", "room", "user", "p1", "a1", ai.TokenUsage{}, "", "message:1"); err != nil {
		t.Fatalf("AppendTurnPairIdempotent(first) error = %v", err)
	}

	if err := store.AppendTurnPairIdempotent(ctx, "session", "room", "user", "changed", "changed", ai.TokenUsage{}, "", "message:1"); err != nil {
		t.Fatalf("AppendTurnPairIdempotent(retry) error = %v", err)
	}

	loaded, err := store.Load(ctx, "session")
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if len(loaded.Turns) != 2 || loaded.Turns[0].Content != "p1" || loaded.Turns[1].Content != "a1" {
		t.Fatalf("loaded turns = %#v, want first exchange exactly once", loaded.Turns)
	}
}

func TestIdempotentAppendRejectsEmptyKey(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	for _, key := range []string{"", "  "} {
		if err := store.AppendTurnPairIdempotent(t.Context(), "session", "room", "user", "prompt", "answer", ai.TokenUsage{}, "model", key); !errors.Is(err, errIdempotencyKeyRequired) {
			t.Fatalf("AppendTurnPairIdempotent(key=%q) error = %v, want %v", key, err, errIdempotencyKeyRequired)
		}
	}
}

func TestRemoveAppliedExchangeRemovesOnlyMatchingSessionMarker(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	seedStoreOwner(t, store, "session-a", "room", "user")
	seedStoreOwner(t, store, "session-b", "room", "user")

	ctx := t.Context()

	if err := store.AppendTurnPairIdempotent(ctx, "session-a", "room", "user", "p1", "a1", ai.TokenUsage{}, "", "message:shared"); err != nil {
		t.Fatalf("AppendTurnPairIdempotent(session-a) error = %v", err)
	}

	if err := store.AppendTurnPairIdempotent(ctx, "session-b", "room", "user", "p2", "a2", ai.TokenUsage{}, "", "message:shared"); err != nil {
		t.Fatalf("AppendTurnPairIdempotent(session-b) error = %v", err)
	}

	if err := store.RemoveAppliedExchange(ctx, " session-a ", "message:shared"); err != nil {
		t.Fatalf("RemoveAppliedExchange() error = %v", err)
	}

	assertStoreAppliedExchangeMembership(t, store, "session-a", "message:shared", false)
	assertStoreAppliedExchangeMembership(t, store, "session-b", "message:shared", true)
}

func TestStoreRejectsEmptySessionID(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	seedStoreOwner(t, store, "session", "room", "user")

	ctx := t.Context()

	if err := store.AppendTurnPairIdempotent(ctx, "session", "room", "user", "p1", "a1", ai.TokenUsage{}, "", "message:1"); err != nil {
		t.Fatalf("AppendTurnPairIdempotent(session) error = %v", err)
	}

	for _, sessionID := range []string{"", "  "} {
		if _, err := store.Load(ctx, sessionID); !errors.Is(err, errSessionIDRequired) {
			t.Fatalf("Load(%q) error = %v, want %v", sessionID, err, errSessionIDRequired)
		}

		if err := store.AppendTurnPairIdempotent(ctx, sessionID, "room", "user", "p", "a", ai.TokenUsage{}, "", "message:empty"); !errors.Is(err, errSessionIDRequired) {
			t.Fatalf("AppendTurnPairIdempotent(%q) error = %v, want %v", sessionID, err, errSessionIDRequired)
		}

		if err := store.Reset(ctx, sessionID); !errors.Is(err, errSessionIDRequired) {
			t.Fatalf("Reset(%q) error = %v, want %v", sessionID, err, errSessionIDRequired)
		}

		if err := store.RemoveAppliedExchange(ctx, sessionID, "message:1"); !errors.Is(err, errSessionIDRequired) {
			t.Fatalf("RemoveAppliedExchange(%q) error = %v, want %v", sessionID, err, errSessionIDRequired)
		}

		if _, err := store.CompactBeforeGeneration(ctx, sessionID, "", 1, false); !errors.Is(err, errSessionIDRequired) {
			t.Fatalf("CompactBeforeGeneration(%q) error = %v, want %v", sessionID, err, errSessionIDRequired)
		}
	}

	assertStoreAppliedExchangeMembership(t, store, "", "message:empty", false)

	loaded, err := store.Load(ctx, "session")
	if err != nil {
		t.Fatalf("Load(session) error = %v", err)
	}

	if len(loaded.Turns) != 2 {
		t.Fatalf("len(loaded.Turns) = %d, want the session untouched by rejected calls", len(loaded.Turns))
	}
}

func assertStoreAppliedExchangeMembership(t *testing.T, store *Store, sid, idempotencyKey string, want bool) {
	t.Helper()

	var got bool

	err := store.db.Reader().QueryRowContext(t.Context(), "SELECT EXISTS(SELECT 1 FROM session_context_items WHERE session_id=?1 AND part='applied_exchanges' AND item_key=?2)", sid, idempotencyKey).Scan(&got)
	if err != nil {
		t.Fatalf("Sismember(%q) error = %v", idempotencyKey, err)
	}

	if got != want {
		t.Fatalf("Sismember(%q) = %v, want %v", idempotencyKey, got, want)
	}
}

func TestResetClearsOnlyMatchingSession(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	seedStoreOwner(t, store, "session-a", "room", "user-1")
	seedStoreOwner(t, store, "session-b", "room", "user-1")

	ctx := t.Context()

	if appendErr := store.AppendTurnPairIdempotent(ctx, "session-a", "room", "user-1", "p1", "a1", ai.TokenUsage{}, "", "message:session-a"); appendErr != nil {
		t.Fatalf("AppendTurnPairIdempotent(session-a) error = %v", appendErr)
	}

	if appendErr := store.AppendTurnPairIdempotent(ctx, "session-b", "room", "user-1", "p2", "a2", ai.TokenUsage{}, "", "message:session-b"); appendErr != nil {
		t.Fatalf("AppendTurnPairIdempotent(session-b) error = %v", appendErr)
	}

	if resetErr := store.Reset(ctx, " session-a "); resetErr != nil {
		t.Fatalf("Reset() error = %v", resetErr)
	}

	if resetErr := store.Reset(ctx, " session-a "); resetErr != nil {
		t.Fatalf("Reset(second) error = %v", resetErr)
	}

	cleared, err := store.Load(ctx, "session-a")
	if err != nil {
		t.Fatalf("Load(cleared) error = %v", err)
	}

	if len(cleared.Turns) != 0 {
		t.Fatalf("len(cleared.Turns) = %d, want 0", len(cleared.Turns))
	}

	kept, err := store.Load(ctx, "session-b")
	if err != nil {
		t.Fatalf("Load(kept) error = %v", err)
	}

	if len(kept.Turns) != 2 {
		t.Fatalf("len(kept.Turns) = %d, want 2", len(kept.Turns))
	}
}

func newTestStore(t *testing.T) *Store {
	t.Helper()

	store := NewStore(statedbtest.Open(t), time.Minute)

	t.Cleanup(func() {
		//nolint:usetesting // Cleanup은 t.Context가 취소된 뒤 실행되므로 독립된 bounded context가 필요하다.
		ctx, cancel := context.WithTimeout(context.Background(), time.Second)
		defer cancel()

		if err := store.CloseContext(ctx); err != nil {
			t.Errorf("CloseContext() error = %v", err)
		}
	})

	store.memoryV2.guard = allowMemoryV2Guard{}
	store.memoryV2.compactTimeout = 5 * time.Second
	store.memoryV2.contextWindows = ai.NewContextWindowResolver(nil, 32000)

	return store
}

func seedStoreOwner(t *testing.T, store *Store, sid, room, user string) {
	t.Helper()

	statedbtest.Exec(t, store.db, "INSERT INTO session_metadata(session_id,room_id,user_id,seq,created_at,updated_at) SELECT ?1,?2,?3,coalesce(max(seq),0)+1,0,0 FROM session_metadata WHERE room_id=?2 AND user_id=?3 ON CONFLICT(session_id) DO NOTHING", sid, room, user)
}

type allowMemoryV2Guard struct{}

func (allowMemoryV2Guard) Check(promptguard.CheckRequest) (promptguard.Evaluation, error) {
	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

type expectedTurn struct {
	role    string
	content string
}

func assertTurnsMatch(t *testing.T, turns []Turn, want []expectedTurn) {
	t.Helper()

	for i, tt := range want {
		if turns[i].Role != tt.role || turns[i].Content != tt.content {
			t.Fatalf("loaded.Turns[%d] = %#v, want role=%q content=%q", i, turns[i], tt.role, tt.content)
		}

		if turns[i].CreatedAt.IsZero() {
			t.Fatalf("loaded.Turns[%d].CreatedAt is zero", i)
		}
	}
}
