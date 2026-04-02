//nolint:wsl_v5 // 키/TTL 테스트는 준비와 검증 단계를 인접하게 둔다.
package bot

import (
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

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
	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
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
