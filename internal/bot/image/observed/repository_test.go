package observed

import (
	"context"
	"errors"
	"fmt"
	"slices"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func storeURL(ctx context.Context, store Repository, meta *types.MessageContext) error {
	source, err := media.NewURLSource("https://example.com/image.png")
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
	store       Repository
	setNow      func(time.Time)
	setCapacity func(int)
}

func newStateObservedHarness(t *testing.T) observedStoreHarness {
	t.Helper()

	store := NewStateStore(statedbtest.Open(t), TTL)
	now := time.Date(2026, time.April, 29, 0, 0, 0, 0, time.UTC)

	store.SetNow(func() time.Time { return now })

	return observedStoreHarness{
		store: store,
		setNow: func(next time.Time) {
			now = next

			store.SetNow(func() time.Time { return now })
		},
		setCapacity: func(capacity int) { store.maxRecords = capacity },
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

		err := storeURL(t.Context(), h.store, &types.MessageContext{RoomID: captureTestRoomID})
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

	t.Run("capacity evicts oldest anchor", func(t *testing.T) {
		t.Parallel()
		assertObservedCapacity(t, newStore)
	})

	t.Run("capacity breaks timestamp ties by key", func(t *testing.T) {
		t.Parallel()
		assertObservedCapacityTieBreak(t, newStore)
	})

	t.Run("expired items do not count toward capacity", func(t *testing.T) {
		t.Parallel()
		assertObservedCapacityIgnoresExpired(t, newStore)
	})
}

func assertObservedCapacity(t *testing.T, newStore func(t *testing.T) observedStoreHarness) {
	t.Helper()

	h := newStore(t)
	h.setCapacity(2)

	base := time.Date(2026, time.April, 29, 0, 0, 0, 0, time.UTC)

	for i, anchor := range []string{"oldest", "middle", "newest"} {
		h.setNow(base.Add(time.Duration(i) * time.Second))

		if err := storeURL(t.Context(), h.store, &types.MessageContext{RoomID: captureTestRoomID, ChatLogID: anchor}); err != nil {
			t.Fatalf("Store(%q) error = %v", anchor, err)
		}
	}

	for _, testCase := range []struct {
		anchor string
		want   bool
	}{
		{anchor: "oldest", want: false},
		{anchor: "middle", want: true},
		{anchor: "newest", want: true},
	} {
		_, ok, err := getURL(t.Context(), h.store, &types.MessageContext{RoomID: captureTestRoomID, ObservedThreadID: testCase.anchor})
		if err != nil {
			t.Fatalf("Get(%q) error = %v", testCase.anchor, err)
		}

		if ok != testCase.want {
			t.Fatalf("Get(%q) ok = %v, want %v", testCase.anchor, ok, testCase.want)
		}
	}
}

func assertObservedCapacityTieBreak(t *testing.T, newStore func(t *testing.T) observedStoreHarness) {
	t.Helper()

	h := newStore(t)
	h.setCapacity(2)

	anchors := []string{"tie-b", "tie-c", "tie-a"}
	keys := make(map[string]string, len(anchors))

	for _, anchor := range anchors {
		meta := &types.MessageContext{RoomID: captureTestRoomID, ChatLogID: anchor}

		key, err := StoreKey(meta)
		if err != nil {
			t.Fatalf("StoreKey(%q) error = %v", anchor, err)
		}

		keys[anchor] = key

		if err := storeURL(t.Context(), h.store, meta); err != nil {
			t.Fatalf("Store(%q) error = %v", anchor, err)
		}
	}

	evicted := slices.MinFunc(anchors, func(a, b string) int { return strings.Compare(keys[a], keys[b]) })

	for _, anchor := range anchors {
		_, ok, err := getURL(t.Context(), h.store, &types.MessageContext{RoomID: captureTestRoomID, ObservedThreadID: anchor})
		if err != nil {
			t.Fatalf("Get(%q) error = %v", anchor, err)
		}

		if want := anchor != evicted; ok != want {
			t.Fatalf("Get(%q) ok = %v, want %v", anchor, ok, want)
		}
	}
}

func assertObservedCapacityIgnoresExpired(t *testing.T, newStore func(t *testing.T) observedStoreHarness) {
	t.Helper()

	h := newStore(t)
	h.setCapacity(2)

	base := time.Date(2026, time.April, 29, 0, 0, 0, 0, time.UTC)

	for i, anchor := range []string{"expired", "older", "newer"} {
		h.setNow(base.Add(time.Duration(min(i, 1))*TTL + time.Duration(i)*time.Second))

		if err := storeURL(t.Context(), h.store, &types.MessageContext{RoomID: captureTestRoomID, ChatLogID: anchor}); err != nil {
			t.Fatalf("Store(%q) error = %v", anchor, err)
		}
	}

	for _, anchor := range []string{"older", "newer"} {
		_, ok, err := getURL(t.Context(), h.store, &types.MessageContext{RoomID: captureTestRoomID, ObservedThreadID: anchor})
		if err != nil {
			t.Fatalf("Get(%q) error = %v", anchor, err)
		}

		if !ok {
			t.Fatalf("Get(%q) ok = false, want live image kept within capacity", anchor)
		}
	}
}

func assertObservedThreadLookup(t *testing.T, newStore func(t *testing.T) observedStoreHarness) {
	t.Helper()

	h := newStore(t)

	if err := storeURL(t.Context(), h.store, &types.MessageContext{
		RoomID:    captureTestRoomID,
		ChatLogID: testImageChatLogID,
		UserID:    "image-author",
	}); err != nil {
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
	}); err != nil {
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
	}); err != nil {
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

func TestStateObservedStoreContract(t *testing.T) {
	t.Parallel()
	runObservedStoreContract(t, newStateObservedHarness)
}
