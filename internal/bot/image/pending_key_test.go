package image

import (
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

func mustPendingStoreKeys(t *testing.T, meta *MessageMeta) []string {
	t.Helper()

	keys, err := PendingStoreKeys(meta)
	if err != nil {
		t.Fatalf("PendingStoreKeys() error = %v", err)
	}

	return keys
}

func assertValkeyKeyExists(t *testing.T, client valkey.Client, key string, want bool) {
	t.Helper()

	resp := client.Do(t.Context(), client.B().Exists().Key(key).Build())

	n, err := resp.AsInt64()
	if err != nil {
		t.Fatalf("Exists(%q) error = %v", key, err)
	}

	if got := n > 0; got != want {
		t.Fatalf("Exists(%q) = %v, want %v", key, got, want)
	}
}

func TestPendingLookupScopes_PrefixesAndEscapesKeys(t *testing.T) {
	t.Parallel()

	keys := PendingLookupScopes(&MessageMeta{
		RoomID:           "room:1",
		UserID:           "user 1",
		ObservedThreadID: "thread/1",
	})

	if len(keys) != 2 {
		t.Fatalf("len(keys) = %d, want thread + anchor scopes", len(keys))
	}

	got := keys[0]
	if !strings.HasPrefix(got, PendingKeyPrefix) {
		t.Fatalf("key = %q, want prefix %q", got, PendingKeyPrefix)
	}

	for _, raw := range []string{"room:1", "thread/1", "user 1"} {
		if strings.Contains(got, raw) {
			t.Fatalf("key = %q, contains raw segment %q", got, raw)
		}
	}

	for _, want := range []string{"room%3A1", "thread%2F1", "user+1"} {
		if !strings.Contains(got, want) {
			t.Fatalf("key = %q, want encoded segment %q", got, want)
		}
	}
}

func TestValkeyPendingStore_UsesConfiguredTTLForLogicalExpiry(t *testing.T) {
	t.Parallel()

	server := miniredis.RunT(t)

	client, clientErr := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if clientErr != nil {
		t.Fatalf("NewClient() error = %v", clientErr)
	}

	t.Cleanup(func() {
		client.Close()
		server.Close()
	})

	store := NewValkeyPendingStore(client, 5*time.Second, nil)
	base := time.Date(2026, time.April, 2, 12, 0, 0, 0, time.UTC)

	store.SetNow(func() time.Time { return base })

	meta := &MessageMeta{RoomID: captureTestRoomID, UserID: "user-1"}
	if err := store.Store(t.Context(), "prompt", meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	store.SetNow(func() time.Time { return base.Add(6 * time.Second) })

	if got, ok, err := store.Take(t.Context(), meta); err != nil {
		t.Fatalf("Take() error = %v", err)
	} else if ok || got != nil {
		t.Fatalf("Take() = (%#v, %v), want (nil, false)", got, ok)
	}
}

func TestValkeyPendingStore_LuaAtomicTakeMultiScope(t *testing.T) {
	t.Parallel()

	server := miniredis.RunT(t)

	client, clientErr := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if clientErr != nil {
		t.Fatalf("NewClient() error = %v", clientErr)
	}

	t.Cleanup(func() {
		client.Close()
		server.Close()
	})

	store := NewValkeyPendingStore(client, PendingTTL, nil)
	base := time.Date(2026, time.April, 2, 12, 0, 0, 0, time.UTC)

	store.SetNow(func() time.Time { return base })

	meta := &MessageMeta{
		RoomID:           "room:1",
		UserID:           "user 1",
		ObservedThreadID: "thread/1",
		RoomType:         "OD",
		RoomLinkID:       "open-chat-1",
	}

	if err := store.Store(t.Context(), "multi-scope prompt", meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	storeKeys := mustPendingStoreKeys(t, meta)
	if len(storeKeys) < 2 {
		t.Fatalf("expected >= 2 store keys, got %d", len(storeKeys))
	}

	for _, key := range storeKeys {
		assertValkeyKeyExists(t, client, key, true)
	}

	got, ok, err := store.Take(t.Context(), meta)
	if err != nil {
		t.Fatalf("Take() error = %v", err)
	}

	if !ok || got.Prompt != "multi-scope prompt" {
		t.Fatalf("Take() = (%v, %q), want (true, %q)", ok, got.Prompt, "multi-scope prompt")
	}

	for _, key := range storeKeys {
		assertValkeyKeyExists(t, client, key, false)
	}
}
