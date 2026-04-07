package session

import (
	"errors"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

func TestSessionKey(t *testing.T) {
	t.Parallel()

	if got := sessionKey(" room ", " thread ", " user "); got != "chatbot:session:{room:thread:user}" {
		t.Fatalf("sessionKey() = %q, want %q", got, "chatbot:session:{room:thread:user}")
	}

	if got := sessionKey(" room ", "", ""); got != "chatbot:session:{room}" {
		t.Fatalf("sessionKey() = %q, want %q", got, "chatbot:session:{room}")
	}
}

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

	err = store.AppendTurnPair(t.Context(), "room", "thread", "user", "hi", "hello", cliproxy.TokenUsage{}, "")
	if !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("AppendTurnPair() error = %v, want %v", err, errStoreUnavailable)
	}

	if err := store.Reset(t.Context(), "room", "thread", "user"); !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Reset() error = %v, want %v", err, errStoreUnavailable)
	}
}

func TestNilClientBehavior(t *testing.T) {
	t.Parallel()

	store := NewStore(nil, time.Minute, 2)

	loaded, err := store.Load(t.Context(), "room", "thread", "user")
	if !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Load() error = %v, want %v", err, errStoreUnavailable)
	}

	if len(loaded.Turns) != 0 {
		t.Fatalf("Load() turns = %#v, want empty session", loaded.Turns)
	}

	err = store.AppendTurnPair(t.Context(), "room", "thread", "user", "hi", "hello", cliproxy.TokenUsage{}, "")
	if !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("AppendTurnPair() error = %v, want %v", err, errStoreUnavailable)
	}

	if err := store.Reset(t.Context(), "room", "thread", "user"); !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Reset() error = %v, want %v", err, errStoreUnavailable)
	}
}

func TestAppendTurnPairAndLoad(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	ctx := t.Context()

	if appendErr := store.AppendTurnPair(ctx, "room", "thread", "user", "p1", "a1", cliproxy.TokenUsage{}, ""); appendErr != nil {
		t.Fatalf("AppendTurnPair(first) error = %v", appendErr)
	}

	if appendErr := store.AppendTurnPair(ctx, "room", "thread", "user", "p2", "a2", cliproxy.TokenUsage{}, ""); appendErr != nil {
		t.Fatalf("AppendTurnPair(second) error = %v", appendErr)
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

	if appendErr := store.AppendTurnPair(ctx, "room", "thread", "user", "p3", "a3", cliproxy.TokenUsage{}, ""); appendErr != nil {
		t.Fatalf("AppendTurnPair(third) error = %v", appendErr)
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

func TestResetClearsOnlyMatchingScopedSession(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)
	ctx := t.Context()

	if appendErr := store.AppendTurnPair(ctx, "room", "thread-a", "user-1", "p1", "a1", cliproxy.TokenUsage{}, ""); appendErr != nil {
		t.Fatalf("AppendTurnPair(thread-a) error = %v", appendErr)
	}

	if appendErr := store.AppendTurnPair(ctx, "room", "thread-b", "user-1", "p2", "a2", cliproxy.TokenUsage{}, ""); appendErr != nil {
		t.Fatalf("AppendTurnPair(thread-b) error = %v", appendErr)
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

	server := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	t.Cleanup(client.Close)

	return NewStore(client, time.Minute, 2)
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
