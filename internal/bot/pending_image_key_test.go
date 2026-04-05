//nolint:wsl_v5 // 키/TTL 테스트는 준비와 검증 단계를 인접하게 둔다.
package bot

import (
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

func mustPendingImageStoreKeys(t *testing.T, meta *messageContext) []string {
	t.Helper()

	keys, err := pendingImageStoreKeys(meta)
	if err != nil {
		t.Fatalf("pendingImageStoreKeys() error = %v", err)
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

func TestPendingImageLookupScopes_PrefixesAndEscapesKeys(t *testing.T) {
	t.Parallel()

	keys := pendingImageLookupScopes(&messageContext{
		roomID:           "room:1",
		userID:           "user 1",
		observedThreadID: "thread/1",
	})

	if len(keys) != 1 {
		t.Fatalf("len(keys) = %d, want 1", len(keys))
	}

	got := keys[0]
	if !strings.HasPrefix(got, pendingImageKeyPrefix) {
		t.Fatalf("key = %q, want prefix %q", got, pendingImageKeyPrefix)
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

func TestValkeyPendingImageStore_UsesConfiguredTTLForLogicalExpiry(t *testing.T) {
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

	store := NewValkeyPendingImageStore(client, 5*time.Second, nil)
	base := time.Date(2026, time.April, 2, 12, 0, 0, 0, time.UTC)
	store.now = func() time.Time { return base }

	meta := &messageContext{roomID: "room-1", userID: "user-1"}
	if err := store.Store(t.Context(), "prompt", meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	store.now = func() time.Time { return base.Add(6 * time.Second) }

	if got, ok, err := store.Take(t.Context(), meta); err != nil {
		t.Fatalf("Take() error = %v", err)
	} else if ok || got != nil {
		t.Fatalf("Take() = (%#v, %v), want (nil, false)", got, ok)
	}
}

func TestValkeyPendingImageStore_LuaAtomicTakeMultiScope(t *testing.T) {
	t.Parallel()

	// open chat thread 시나리오: thread + anchor 두 scope 키가 생성된다.
	// Lua EVAL이 cross-slot 키에 대해 원자적으로 동작하는지 검증한다.
	// (standalone Valkey에서는 cross-slot 제약이 없다.)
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

	store := NewValkeyPendingImageStore(client, pendingImageTTL, nil)
	base := time.Date(2026, time.April, 2, 12, 0, 0, 0, time.UTC)
	store.now = func() time.Time { return base }

	meta := &messageContext{
		roomID:           "room:1",
		userID:           "user 1",
		observedThreadID: "thread/1",
		roomType:         "OD",
		roomLinkID:       "open-chat-1",
	}

	if err := store.Store(t.Context(), "multi-scope prompt", meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	storeKeys := mustPendingImageStoreKeys(t, meta)
	if len(storeKeys) < 2 {
		t.Fatalf("expected >= 2 store keys, got %d", len(storeKeys))
	}

	for _, key := range storeKeys {
		assertValkeyKeyExists(t, client, key, true)
	}

	// Lua atomic Take: 값을 반환하고 모든 키를 삭제해야 한다.
	got, ok, err := store.Take(t.Context(), meta)
	if err != nil {
		t.Fatalf("Take() error = %v", err)
	}

	if !ok || got.prompt != "multi-scope prompt" {
		t.Fatalf("Take() = (%v, %q), want (true, %q)", ok, got.prompt, "multi-scope prompt")
	}

	// Take 후 모든 키가 삭제되었는지 확인
	for _, key := range storeKeys {
		assertValkeyKeyExists(t, client, key, false)
	}
}
