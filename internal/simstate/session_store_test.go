package simstate

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestSessionKey(t *testing.T) {
	t.Parallel()

	if got := sessionKey(" room ", " thread ", " user "); got != "chatbot:sim:session:{room:user}" {
		t.Fatalf("sessionKey() = %q, want %q", got, "chatbot:sim:session:{room:user}")
	}

	if got := sessionKey(" room ", "", " user "); got != "chatbot:sim:session:{room:user}" {
		t.Fatalf("sessionKey() = %q, want %q", got, "chatbot:sim:session:{room:user}")
	}
}

func TestSessionStoreNilReceiverBehavior(t *testing.T) {
	t.Parallel()

	var store *SessionStore

	loaded, err := store.Load(t.Context(), "room", "thread", "user")
	if !errors.Is(err, errSessionStoreUnavailable) {
		t.Fatalf("Load() error = %v, want %v", err, errSessionStoreUnavailable)
	}

	if len(loaded.Turns) != 0 {
		t.Fatalf("Load() turns = %#v, want empty session", loaded.Turns)
	}

	if err := store.AppendTurnPair(t.Context(), "room", "thread", "user", "hi", "hello", cliproxy.TokenUsage{}, ""); !errors.Is(err, errSessionStoreUnavailable) {
		t.Fatalf("AppendTurnPair() error = %v, want %v", err, errSessionStoreUnavailable)
	}

	if err := store.Reset(t.Context(), "room", "thread", "user"); !errors.Is(err, errSessionStoreUnavailable) {
		t.Fatalf("Reset() error = %v, want %v", err, errSessionStoreUnavailable)
	}
}

func TestSessionStoreAppendLoadReset(t *testing.T) {
	t.Parallel()

	store := newTestSessionStore(t)
	ctx := t.Context()
	wantTurns := []expectedTurn{
		{role: "user", content: "p1"},
		{role: "assistant", content: "a1"},
		{role: "user", content: "p2"},
		{role: "assistant", content: "a2"},
	}

	if err := store.AppendTurnPair(ctx, "room", "thread", "user", "p1", "a1", cliproxy.TokenUsage{}, ""); err != nil {
		t.Fatalf("AppendTurnPair(first) error = %v", err)
	}

	if err := store.AppendTurnPair(ctx, "room", "thread", "user", "p2", "a2", cliproxy.TokenUsage{}, ""); err != nil {
		t.Fatalf("AppendTurnPair(second) error = %v", err)
	}

	assertSessionTurns(ctx, t, store, "thread", wantTurns)
	assertSessionTurns(ctx, t, store, "other-thread", wantTurns)

	if appendErr := store.AppendTurnPair(ctx, "room", "thread", "user", "p3", "a3", cliproxy.TokenUsage{}, ""); appendErr != nil {
		t.Fatalf("AppendTurnPair(third) error = %v", appendErr)
	}

	trimmed, err := store.Load(ctx, "room", "thread", "user")
	if err != nil {
		t.Fatalf("Load(trimmed) error = %v", err)
	}

	if len(trimmed.Turns) != 4 {
		t.Fatalf("len(trimmed.Turns) = %d, want 4", len(trimmed.Turns))
	}

	if trimmed.Turns[0].Content != "p2" || trimmed.Turns[3].Content != "a3" {
		t.Fatalf("trimmed turns = %#v, want recent turn pairs only", trimmed.Turns)
	}

	if resetErr := store.Reset(ctx, "room", " thread ", "user"); resetErr != nil {
		t.Fatalf("Reset() error = %v", resetErr)
	}

	assertSessionEmpty(ctx, t, store, "other-thread")
}

//nolint:dupl // Session/state tests intentionally use the same miniredis bootstrap pattern.
func newTestSessionStore(t *testing.T) *SessionStore {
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

	return NewSessionStore(client, time.Minute, 2)
}

type expectedTurn struct {
	role    string
	content string
}

func assertTurnsMatch(t *testing.T, turns []session.Turn, want []expectedTurn) {
	t.Helper()

	if len(turns) != len(want) {
		t.Fatalf("len(turns) = %d, want %d; turns=%#v", len(turns), len(want), turns)
	}

	for i, tt := range want {
		if turns[i].Role != tt.role || turns[i].Content != tt.content {
			t.Fatalf("turns[%d] = %#v, want role=%q content=%q", i, turns[i], tt.role, tt.content)
		}

		if turns[i].CreatedAt.IsZero() {
			t.Fatalf("turns[%d].CreatedAt is zero", i)
		}
	}
}

func assertSessionTurns(ctx context.Context, t *testing.T, store *SessionStore, threadID string, want []expectedTurn) {
	t.Helper()

	loaded, err := store.Load(ctx, "room", threadID, "user")
	if err != nil {
		t.Fatalf("Load(%s) error = %v", threadID, err)
	}

	assertTurnsMatch(t, loaded.Turns, want)
}

func assertSessionEmpty(ctx context.Context, t *testing.T, store *SessionStore, threadID string) {
	t.Helper()

	loaded, err := store.Load(ctx, "room", threadID, "user")
	if err != nil {
		t.Fatalf("Load(%s after reset) error = %v", threadID, err)
	}

	if len(loaded.Turns) != 0 {
		t.Fatalf("len(%s turns after reset) = %d, want 0", threadID, len(loaded.Turns))
	}
}
