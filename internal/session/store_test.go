package session

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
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
	loaded, err := store.Load(context.Background(), "room", "thread", "user")
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}
	if len(loaded.Turns) != 0 {
		t.Fatalf("Load() turns = %#v, want empty session", loaded.Turns)
	}

	err = store.AppendTurnPair(context.Background(), "room", "thread", "user", "hi", "hello")
	if err != nil {
		t.Fatalf("AppendTurnPair() error = %v", err)
	}
	if err := store.Reset(context.Background(), "room", "thread", "user"); err != nil {
		t.Fatalf("Reset() error = %v", err)
	}
}

func TestNilClientBehavior(t *testing.T) {
	t.Parallel()

	store := NewStore(nil, time.Minute, 2)
	loaded, err := store.Load(context.Background(), "room", "thread", "user")
	if !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Load() error = %v, want %v", err, errStoreUnavailable)
	}
	if len(loaded.Turns) != 0 {
		t.Fatalf("Load() turns = %#v, want empty session", loaded.Turns)
	}

	err = store.AppendTurnPair(context.Background(), "room", "thread", "user", "hi", "hello")
	if !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("AppendTurnPair() error = %v, want %v", err, errStoreUnavailable)
	}
	if err := store.Reset(context.Background(), "room", "thread", "user"); !errors.Is(err, errStoreUnavailable) {
		t.Fatalf("Reset() error = %v, want %v", err, errStoreUnavailable)
	}
}

func TestAppendTurnPairAndLoad(t *testing.T) {
	t.Parallel()

	server := miniredis.RunT(t)
	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}
	defer client.Close()

	store := NewStore(client, time.Minute, 2)
	ctx := context.Background()

	if err := store.AppendTurnPair(ctx, "room", "thread", "user", "p1", "a1"); err != nil {
		t.Fatalf("AppendTurnPair(first) error = %v", err)
	}
	if err := store.AppendTurnPair(ctx, "room", "thread", "user", "p2", "a2"); err != nil {
		t.Fatalf("AppendTurnPair(second) error = %v", err)
	}
	loaded, err := store.Load(ctx, "room", "thread", "user")
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if len(loaded.Turns) != 4 {
		t.Fatalf("len(loaded.Turns) = %d, want %d", len(loaded.Turns), 4)
	}
	want := []struct {
		role    string
		content string
	}{
		{role: "user", content: "p1"},
		{role: "assistant", content: "a1"},
		{role: "user", content: "p2"},
		{role: "assistant", content: "a2"},
	}
	for i, tt := range want {
		if loaded.Turns[i].Role != tt.role || loaded.Turns[i].Content != tt.content {
			t.Fatalf("loaded.Turns[%d] = %#v, want role=%q content=%q", i, loaded.Turns[i], tt.role, tt.content)
		}
		if loaded.Turns[i].CreatedAt.IsZero() {
			t.Fatalf("loaded.Turns[%d].CreatedAt is zero", i)
		}
	}

	if err := store.AppendTurnPair(ctx, "room", "thread", "user", "p3", "a3"); err != nil {
		t.Fatalf("AppendTurnPair(third) error = %v", err)
	}
	trimmed, err := store.Load(ctx, "room", "thread", "user")
	if err != nil {
		t.Fatalf("Load(trimmed) error = %v", err)
	}
	if len(trimmed.Turns) != 4 {
		t.Fatalf("len(trimmed.Turns) = %d, want %d", len(trimmed.Turns), 4)
	}
	if trimmed.Turns[0].Content != "p2" || trimmed.Turns[3].Content != "a3" {
		t.Fatalf("trimmed turns = %#v, want recent turn pairs only", trimmed.Turns)
	}
}

func TestResetClearsOnlyMatchingScopedSession(t *testing.T) {
	t.Parallel()

	server := miniredis.RunT(t)
	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}
	defer client.Close()

	store := NewStore(client, time.Minute, 2)
	ctx := context.Background()

	if err := store.AppendTurnPair(ctx, "room", "thread-a", "user-1", "p1", "a1"); err != nil {
		t.Fatalf("AppendTurnPair(thread-a) error = %v", err)
	}
	if err := store.AppendTurnPair(ctx, "room", "thread-b", "user-1", "p2", "a2"); err != nil {
		t.Fatalf("AppendTurnPair(thread-b) error = %v", err)
	}
	if err := store.Reset(ctx, "room", " thread-a ", "user-1"); err != nil {
		t.Fatalf("Reset() error = %v", err)
	}
	if err := store.Reset(ctx, "room", " thread-a ", "user-1"); err != nil {
		t.Fatalf("Reset(second) error = %v", err)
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
