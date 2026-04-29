package bot

import (
	"errors"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

type observedImageStoreHarness struct {
	store  observedImageRepository
	setNow func(time.Time)
}

func newInMemoryObservedImageHarness(t *testing.T) observedImageStoreHarness {
	t.Helper()

	store := newInMemoryObservedImageStore()
	now := time.Date(2026, time.April, 29, 0, 0, 0, 0, time.UTC)

	store.now = func() time.Time { return now }

	return observedImageStoreHarness{
		store: store,
		setNow: func(next time.Time) {
			now = next
		},
	}
}

func newValkeyObservedImageHarness(t *testing.T) observedImageStoreHarness {
	t.Helper()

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

	store := NewValkeyObservedImageStore(client, observedImageTTL, nil)
	now := time.Date(2026, time.April, 29, 0, 0, 0, 0, time.UTC)

	store.now = func() time.Time { return now }

	return observedImageStoreHarness{
		store: store,
		setNow: func(next time.Time) {
			now = next
		},
	}
}

func runObservedImageStoreContract(t *testing.T, newStore func(t *testing.T) observedImageStoreHarness) {
	t.Helper()

	t.Run("thread lookup returns root image", func(t *testing.T) {
		t.Parallel()
		assertObservedImageThreadLookup(t, newStore)
	})

	t.Run("expired item not returned", func(t *testing.T) {
		t.Parallel()
		assertObservedImageExpiredItemNotReturned(t, newStore)
	})

	t.Run("delayed reply window returns root image", func(t *testing.T) {
		t.Parallel()
		assertObservedImageDelayedReplyWindow(t, newStore)
	})

	t.Run("invalid store meta rejected", func(t *testing.T) {
		t.Parallel()

		h := newStore(t)

		err := h.store.Store(t.Context(), &messageContext{roomID: "room-1"}, "https://example.com/image.png")
		if !errors.Is(err, ErrObservedImageAnchorKey) {
			t.Fatalf("Store() error = %v, want %v", err, ErrObservedImageAnchorKey)
		}
	})

	t.Run("invalid lookup meta rejected", func(t *testing.T) {
		t.Parallel()

		h := newStore(t)

		_, _, err := h.store.Get(t.Context(), &messageContext{roomID: "room-1"})
		if !errors.Is(err, ErrObservedImageAnchorKey) {
			t.Fatalf("Get() error = %v, want %v", err, ErrObservedImageAnchorKey)
		}
	})
}

func assertObservedImageThreadLookup(t *testing.T, newStore func(t *testing.T) observedImageStoreHarness) {
	t.Helper()

	h := newStore(t)

	if err := h.store.Store(t.Context(), &messageContext{
		roomID:    "room-1",
		chatLogID: "image-chat-log-1",
		userID:    "image-author",
	}, "https://example.com/image.png"); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	got, ok, err := h.store.Get(t.Context(), &messageContext{
		roomID:           "room-1",
		observedThreadID: "image-chat-log-1",
		userID:           "asking-user",
	})
	if err != nil {
		t.Fatalf("Get() error = %v", err)
	}

	if !ok || got != "https://example.com/image.png" {
		t.Fatalf("Get() = (%q, %v), want stored image", got, ok)
	}
}

func assertObservedImageExpiredItemNotReturned(t *testing.T, newStore func(t *testing.T) observedImageStoreHarness) {
	t.Helper()

	h := newStore(t)
	base := time.Date(2026, time.April, 29, 0, 0, 0, 0, time.UTC)
	h.setNow(base)

	if err := h.store.Store(t.Context(), &messageContext{
		roomID:    "room-1",
		chatLogID: "image-chat-log-1",
	}, "https://example.com/image.png"); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	h.setNow(base.Add(observedImageTTL + time.Second))

	got, ok, err := h.store.Get(t.Context(), &messageContext{
		roomID:           "room-1",
		observedThreadID: "image-chat-log-1",
	})
	if err != nil {
		t.Fatalf("Get() error = %v", err)
	}

	if ok || got != "" {
		t.Fatalf("Get() = (%q, %v), want missing expired image", got, ok)
	}
}

func assertObservedImageDelayedReplyWindow(t *testing.T, newStore func(t *testing.T) observedImageStoreHarness) {
	t.Helper()

	h := newStore(t)
	base := time.Date(2026, time.April, 29, 0, 0, 0, 0, time.UTC)
	h.setNow(base)

	if err := h.store.Store(t.Context(), &messageContext{
		roomID:    "room-1",
		chatLogID: "image-chat-log-1",
	}, "https://example.com/image.png"); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	h.setNow(base.Add(30 * time.Minute))

	got, ok, err := h.store.Get(t.Context(), &messageContext{
		roomID:           "room-1",
		observedThreadID: "image-chat-log-1",
	})
	if err != nil {
		t.Fatalf("Get() error = %v", err)
	}

	if !ok || got != "https://example.com/image.png" {
		t.Fatalf("Get() = (%q, %v), want stored image within delayed reply window", got, ok)
	}
}

func TestInMemoryObservedImageStoreContract(t *testing.T) {
	t.Parallel()
	runObservedImageStoreContract(t, newInMemoryObservedImageHarness)
}

func TestValkeyObservedImageStoreContract(t *testing.T) {
	t.Parallel()
	runObservedImageStoreContract(t, newValkeyObservedImageHarness)
}
