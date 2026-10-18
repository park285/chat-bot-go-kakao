package session

import (
	"context"
	"errors"
	"testing"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestNilReceiverBehavior(t *testing.T) {
	t.Parallel()

	var store *Store

	loaded, err := store.Load(t.Context(), "room", "thread", "user")
	if !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Load() error = %v, want %v", err, errStoreUnavailable)
	}

	if len(loaded.Turns) != 0 {
		t.Fatalf("Load() turns = %#v, want empty session", loaded.Turns)
	}

	err = store.AppendTurnPairIdempotent(t.Context(), "room", "thread", "user", "hi", "hello", cliproxy.TokenUsage{}, "", "message:nil-receiver")
	if !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("AppendTurnPairIdempotent() error = %v, want %v", err, errStoreUnavailable)
	}

	if err := store.Reset(t.Context(), "room", "thread", "user"); !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Reset() error = %v, want %v", err, errStoreUnavailable)
	}
}

func TestNilClientBehavior(t *testing.T) {
	t.Parallel()

	store := NewStore(nil, time.Minute)

	loaded, err := store.Load(t.Context(), "room", "thread", "user")
	if !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Load() error = %v, want %v", err, errStoreUnavailable)
	}

	if len(loaded.Turns) != 0 {
		t.Fatalf("Load() turns = %#v, want empty session", loaded.Turns)
	}

	err = store.AppendTurnPairIdempotent(t.Context(), "room", "thread", "user", "hi", "hello", cliproxy.TokenUsage{}, "", "message:nil-client")
	if !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("AppendTurnPairIdempotent() error = %v, want %v", err, errStoreUnavailable)
	}

	if err := store.Reset(t.Context(), "room", "thread", "user"); !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Reset() error = %v, want %v", err, errStoreUnavailable)
	}
}

func TestAppendTurnPairIdempotentAndLoad(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	ctx := t.Context()

	if appendErr := store.AppendTurnPairIdempotent(ctx, "room", "thread", "user", "p1", "a1", cliproxy.TokenUsage{}, "", "message:1"); appendErr != nil {
		t.Fatalf("AppendTurnPairIdempotent(first) error = %v", appendErr)
	}

	if appendErr := store.AppendTurnPairIdempotent(ctx, "room", "thread", "user", "p2", "a2", cliproxy.TokenUsage{}, "", "message:2"); appendErr != nil {
		t.Fatalf("AppendTurnPairIdempotent(second) error = %v", appendErr)
	}

	loaded, err := store.Load(ctx, "room", "thread", "user")
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if len(loaded.Turns) != 4 {
		t.Fatalf("len(loaded.Turns) = %d, want %d", len(loaded.Turns), 4)
	}

	assertTurnsMatch(t, loaded.Turns, []expectedTurn{
		{role: "user", content: "p1"},
		{role: "assistant", content: "a1"},
		{role: "user", content: "p2"},
		{role: "assistant", content: "a2"},
	})

	if appendErr := store.AppendTurnPairIdempotent(ctx, "room", "thread", "user", "p3", "a3", cliproxy.TokenUsage{}, "", "message:3"); appendErr != nil {
		t.Fatalf("AppendTurnPairIdempotent(third) error = %v", appendErr)
	}

	loadedAfterThirdAppend, err := store.Load(ctx, "room", "thread", "user")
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
	ctx := t.Context()

	if err := store.AppendTurnPairIdempotent(ctx, "room", "thread", "user", "p1", "a1", cliproxy.TokenUsage{}, "", "message:1"); err != nil {
		t.Fatalf("AppendTurnPairIdempotent(first) error = %v", err)
	}

	if err := store.AppendTurnPairIdempotent(ctx, "room", "thread", "user", "changed", "changed", cliproxy.TokenUsage{}, "", "message:1"); err != nil {
		t.Fatalf("AppendTurnPairIdempotent(retry) error = %v", err)
	}

	loaded, err := store.Load(ctx, "room", "thread", "user")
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

	for name, appendTurn := range map[string]func() error{
		"scoped": func() error {
			return store.AppendTurnPairIdempotent(t.Context(), "room", "thread", "user", "prompt", "answer", cliproxy.TokenUsage{}, "model", "  ")
		},
		"managed": func() error {
			return store.AppendTurnPairManagedIdempotent(t.Context(), "session", "room", "user", "prompt", "answer", cliproxy.TokenUsage{}, "model", "")
		},
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			if err := appendTurn(); !errors.Is(err, errIdempotencyKeyRequired) {
				t.Fatalf("append error = %v, want %v", err, errIdempotencyKeyRequired)
			}
		})
	}
}

func TestRemoveAppliedExchangeWrappersUseMatchingSessionScope(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	ctx := t.Context()

	if err := store.AppendTurnPairIdempotent(ctx, "room", "thread", "user", "p1", "a1", cliproxy.TokenUsage{}, "", "message:scoped"); err != nil {
		t.Fatalf("AppendTurnPairIdempotent() error = %v", err)
	}

	if err := store.AppendTurnPairManagedIdempotent(ctx, "managed-session", "room", "user", "p2", "a2", cliproxy.TokenUsage{}, "", "message:managed"); err != nil {
		t.Fatalf("AppendTurnPairManagedIdempotent() error = %v", err)
	}

	if err := store.RemoveAppliedExchange(ctx, "room", "thread", "user", "message:scoped"); err != nil {
		t.Fatalf("RemoveAppliedExchange() error = %v", err)
	}

	assertStoreAppliedExchangeMembership(t, store, sessionScopeID("room", "thread", "user"), "message:scoped", false)
	assertStoreAppliedExchangeMembership(t, store, sessionScopeID("managed-session", "", ""), "message:managed", true)

	if err := store.RemoveManagedAppliedExchange(ctx, "managed-session", "message:managed"); err != nil {
		t.Fatalf("RemoveManagedAppliedExchange() error = %v", err)
	}

	assertStoreAppliedExchangeMembership(t, store, sessionScopeID("managed-session", "", ""), "message:managed", false)
}

func assertStoreAppliedExchangeMembership(t *testing.T, store *Store, sid, idempotencyKey string, want bool) {
	t.Helper()

	got, err := store.client.Do(t.Context(), store.client.B().Sismember().Key(memoryv2.AppliedExchangesKey(sid)).Member(idempotencyKey).Build()).AsBool()
	if err != nil {
		t.Fatalf("Sismember(%q) error = %v", idempotencyKey, err)
	}

	if got != want {
		t.Fatalf("Sismember(%q) = %v, want %v", idempotencyKey, got, want)
	}
}

func TestResetClearsOnlyMatchingScopedSession(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	ctx := t.Context()

	if appendErr := store.AppendTurnPairIdempotent(ctx, "room", "thread-a", "user-1", "p1", "a1", cliproxy.TokenUsage{}, "", "message:thread-a"); appendErr != nil {
		t.Fatalf("AppendTurnPairIdempotent(thread-a) error = %v", appendErr)
	}

	if appendErr := store.AppendTurnPairIdempotent(ctx, "room", "thread-b", "user-1", "p2", "a2", cliproxy.TokenUsage{}, "", "message:thread-b"); appendErr != nil {
		t.Fatalf("AppendTurnPairIdempotent(thread-b) error = %v", appendErr)
	}

	if resetErr := store.Reset(ctx, "room", " thread-a ", "user-1"); resetErr != nil {
		t.Fatalf("Reset() error = %v", resetErr)
	}

	if resetErr := store.Reset(ctx, "room", " thread-a ", "user-1"); resetErr != nil {
		t.Fatalf("Reset(second) error = %v", resetErr)
	}

	cleared, err := store.Load(ctx, "room", "thread-a", "user-1")
	if err != nil {
		t.Fatalf("Load(cleared) error = %v", err)
	}

	if len(cleared.Turns) != 0 {
		t.Fatalf("len(cleared.Turns) = %d, want 0", len(cleared.Turns))
	}

	kept, err := store.Load(ctx, "room", "thread-b", "user-1")
	if err != nil {
		t.Fatalf("Load(kept) error = %v", err)
	}

	if len(kept.Turns) != 2 {
		t.Fatalf("len(kept.Turns) = %d, want 2", len(kept.Turns))
	}
}

func newTestStore(t *testing.T) *Store {
	t.Helper()

	store := NewStore(testutil.NewValkeyClient(t), time.Minute)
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
	store.memoryV2.contextWindows = memoryv2.NewContextWindowResolver(nil, 32000)

	return store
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
