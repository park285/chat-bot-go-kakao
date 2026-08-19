package observed

import (
	"context"
	"errors"
	"fmt"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func storeURL(ctx context.Context, store Repository, meta *types.MessageContext, rawURL string) error {
	source, err := media.NewURLSource(rawURL)
	if err != nil {
		return fmt.Errorf("create observed URL source: %w", err)
	}

	if err := store.StoreSources(ctx, meta, []media.ImageSource{source}); err != nil {
		return fmt.Errorf("store observed URL source: %w", err)
	}

	return nil
}

func getURL(ctx context.Context, store Repository, meta *types.MessageContext) (string, bool, error) {
	sources, ok, err := store.GetSources(ctx, meta)
	if err != nil {
		return "", false, fmt.Errorf("get observed URL source: %w", err)
	}

	if !ok || len(sources) != 1 {
		return "", ok, nil
	}

	return sources[0].URL, true, nil
}

const (
	testImageChatLogID = "image-chat-log-1"
	captureTestRoomID  = "room-1"
)

type observedStoreHarness struct {
	store  Repository
	setNow func(time.Time)
}

func newInMemoryObservedHarness(t *testing.T) observedStoreHarness {
	t.Helper()

	store := NewInMemoryStore()
	now := time.Date(2026, time.April, 29, 0, 0, 0, 0, time.UTC)

	store.SetNow(func() time.Time { return now })

	return observedStoreHarness{
		store: store,
		setNow: func(next time.Time) {
			now = next

			store.SetNow(func() time.Time { return now })
		},
	}
}

func newValkeyObservedHarness(t *testing.T) observedStoreHarness {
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

	store := NewValkeyStore(client, TTL, nil)
	now := time.Date(2026, time.April, 29, 0, 0, 0, 0, time.UTC)

	store.SetNow(func() time.Time { return now })

	return observedStoreHarness{
		store: store,
		setNow: func(next time.Time) {
			now = next

			store.SetNow(func() time.Time { return now })
		},
	}
}

func runObservedStoreContract(t *testing.T, newStore func(t *testing.T) observedStoreHarness) {
	t.Helper()

	t.Run("thread lookup returns root image", func(t *testing.T) {
		t.Parallel()
		assertObservedThreadLookup(t, newStore)
	})

	t.Run("expired item not returned", func(t *testing.T) {
		t.Parallel()
		assertObservedExpiredItemNotReturned(t, newStore)
	})

	t.Run("delayed reply window returns root image", func(t *testing.T) {
		t.Parallel()
		assertObservedDelayedReplyWindow(t, newStore)
	})

	t.Run("invalid store meta rejected", func(t *testing.T) {
		t.Parallel()

		h := newStore(t)

		err := storeURL(t.Context(), h.store, &types.MessageContext{RoomID: captureTestRoomID}, "https://example.com/image.png")
		if !errors.Is(err, ErrAnchorKey) {
			t.Fatalf("Store() error = %v, want %v", err, ErrAnchorKey)
		}
	})

	t.Run("invalid lookup meta rejected", func(t *testing.T) {
		t.Parallel()

		h := newStore(t)

		_, _, err := getURL(t.Context(), h.store, &types.MessageContext{RoomID: captureTestRoomID})
		if !errors.Is(err, ErrAnchorKey) {
			t.Fatalf("Get() error = %v, want %v", err, ErrAnchorKey)
		}
	})
}

func assertObservedThreadLookup(t *testing.T, newStore func(t *testing.T) observedStoreHarness) {
	t.Helper()

	h := newStore(t)

	if err := storeURL(t.Context(), h.store, &types.MessageContext{
		RoomID:    captureTestRoomID,
		ChatLogID: testImageChatLogID,
		UserID:    "image-author",
	}, "https://example.com/image.png"); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	got, ok, err := getURL(t.Context(), h.store, &types.MessageContext{
		RoomID:           captureTestRoomID,
		ObservedThreadID: testImageChatLogID,
		UserID:           "asking-user",
	})
	if err != nil {
		t.Fatalf("Get() error = %v", err)
	}

	if !ok || got != "https://example.com/image.png" {
		t.Fatalf("Get() = (%q, %v), want stored image", got, ok)
	}
}

func assertObservedExpiredItemNotReturned(t *testing.T, newStore func(t *testing.T) observedStoreHarness) {
	t.Helper()

	h := newStore(t)
	base := time.Date(2026, time.April, 29, 0, 0, 0, 0, time.UTC)
	h.setNow(base)

	if err := storeURL(t.Context(), h.store, &types.MessageContext{
		RoomID:    captureTestRoomID,
		ChatLogID: testImageChatLogID,
	}, "https://example.com/image.png"); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	h.setNow(base.Add(TTL + time.Second))

	got, ok, err := getURL(t.Context(), h.store, &types.MessageContext{
		RoomID:           captureTestRoomID,
		ObservedThreadID: testImageChatLogID,
	})
	if err != nil {
		t.Fatalf("Get() error = %v", err)
	}

	if ok || got != "" {
		t.Fatalf("Get() = (%q, %v), want missing expired image", got, ok)
	}
}

func assertObservedDelayedReplyWindow(t *testing.T, newStore func(t *testing.T) observedStoreHarness) {
	t.Helper()

	h := newStore(t)
	base := time.Date(2026, time.April, 29, 0, 0, 0, 0, time.UTC)
	h.setNow(base)

	if err := storeURL(t.Context(), h.store, &types.MessageContext{
		RoomID:    captureTestRoomID,
		ChatLogID: testImageChatLogID,
	}, "https://example.com/image.png"); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	h.setNow(base.Add(30 * time.Minute))

	got, ok, err := getURL(t.Context(), h.store, &types.MessageContext{
		RoomID:           captureTestRoomID,
		ObservedThreadID: testImageChatLogID,
	})
	if err != nil {
		t.Fatalf("Get() error = %v", err)
	}

	if !ok || got != "https://example.com/image.png" {
		t.Fatalf("Get() = (%q, %v), want stored image within delayed reply window", got, ok)
	}
}

func TestInMemoryObservedStoreContract(t *testing.T) {
	t.Parallel()
	runObservedStoreContract(t, newInMemoryObservedHarness)
}

func TestValkeyObservedStoreContract(t *testing.T) {
	t.Parallel()
	runObservedStoreContract(t, newValkeyObservedHarness)
}
