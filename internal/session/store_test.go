package session

import (
	"context"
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
	if got := preferencesKey(" room ", " user "); got != "chatbot:preferences:{user:user}" {
		t.Fatalf("preferencesKey() = %q, want %q", got, "chatbot:preferences:{user:user}")
	}
	if got := preferencesKey(" room ", ""); got != "chatbot:preferences:{room:room}" {
		t.Fatalf("preferencesKey() fallback = %q, want %q", got, "chatbot:preferences:{room:room}")
	}
	if got := legacyPreferencesKey(" room ", " user "); got != "chatbot:preferences:{room:user}" {
		t.Fatalf("legacyPreferencesKey() = %q, want %q", got, "chatbot:preferences:{room:user}")
	}
}

func TestNilClientBehavior(t *testing.T) {
	t.Parallel()

	store := NewStore(nil, time.Minute, 2)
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
	if prefs, err := store.LoadPreferences(context.Background(), "room", "user"); err != nil {
		t.Fatalf("LoadPreferences() error = %v", err)
	} else if prefs.CustomPrompt != "" {
		t.Fatalf("LoadPreferences() = %#v, want empty", prefs)
	}
	if prefs, err := store.SaveCustomPrompt(context.Background(), "room", "user", "짧게 답해줘"); err != nil {
		t.Fatalf("SaveCustomPrompt() error = %v", err)
	} else if prefs.CustomPrompt != "" {
		t.Fatalf("SaveCustomPrompt() = %#v, want zero prefs for nil client", prefs)
	}
	if err := store.ClearCustomPrompt(context.Background(), "room", "user"); err != nil {
		t.Fatalf("ClearCustomPrompt() error = %v", err)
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

func TestPreferencesRoundTrip(t *testing.T) {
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

	saved, err := store.SaveCustomPrompt(ctx, "room-1", " user-1 ", "  존댓말로 짧게 답해줘  ")
	if err != nil {
		t.Fatalf("SaveCustomPrompt() error = %v", err)
	}
	if saved.CustomPrompt != "존댓말로 짧게 답해줘" {
		t.Fatalf("saved.CustomPrompt = %q", saved.CustomPrompt)
	}
	if saved.UpdatedAt.IsZero() {
		t.Fatalf("saved.UpdatedAt is zero")
	}

	loaded, err := store.LoadPreferences(ctx, "room-1", "user-1")
	if err != nil {
		t.Fatalf("LoadPreferences() error = %v", err)
	}
	if loaded.CustomPrompt != "존댓말로 짧게 답해줘" {
		t.Fatalf("loaded.CustomPrompt = %q", loaded.CustomPrompt)
	}
	if loaded.UpdatedAt.IsZero() {
		t.Fatalf("loaded.UpdatedAt is zero")
	}

	if err := store.ClearCustomPrompt(ctx, "room-1", "user-1"); err != nil {
		t.Fatalf("ClearCustomPrompt() error = %v", err)
	}
	empty, err := store.LoadPreferences(ctx, "room-1", "user-1")
	if err != nil {
		t.Fatalf("LoadPreferences(empty) error = %v", err)
	}
	if empty.CustomPrompt != "" {
		t.Fatalf("empty = %#v, want empty prefs", empty)
	}
}

func TestLoadPreferencesFallsBackToLegacyKey(t *testing.T) {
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

	raw := `{"customPrompt":"기존 설정","updatedAt":"2026-03-13T00:00:00Z"}`
	if err := client.Do(ctx, client.B().Set().Key(legacyPreferencesKey("room-1", "user-1")).Value(raw).Build()).Error(); err != nil {
		t.Fatalf("Set(legacy) error = %v", err)
	}

	prefs, err := store.LoadPreferences(ctx, "room-1", "user-1")
	if err != nil {
		t.Fatalf("LoadPreferences() error = %v", err)
	}
	if prefs.CustomPrompt != "기존 설정" {
		t.Fatalf("prefs.CustomPrompt = %q", prefs.CustomPrompt)
	}
}
