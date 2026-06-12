package image

import (
	"testing"
	"time"
)

const (
	captureTestRoomID = "room-1"
	captureTestUserID = "user-1"
)

type pendingStoreHarness struct {
	store     PendingRepository
	setNow    func(time.Time)
	hasKey    func(key string) bool
	runExpiry func()
}

func newInMemoryPendingHarness(t *testing.T) pendingStoreHarness {
	t.Helper()

	store := NewInMemoryPendingStore()

	t.Cleanup(func() {
		_ = store.Close()
	})

	now := time.Date(2026, time.April, 2, 12, 0, 0, 0, time.UTC)

	var expirations []func()

	store.SetNow(func() time.Time { return now })
	store.SetExpirySchedulerForTest(func(_ time.Duration, fn func()) expiryTimer {
		timer := &manualExpiryTimer{}

		expirations = append(expirations, func() {
			if !timer.stopped {
				fn()
			}
		})

		return timer
	})

	return pendingStoreHarness{
		store: store,
		setNow: func(next time.Time) {
			now = next

			store.SetNow(func() time.Time { return now })
		},
		hasKey: store.HasKey,
		runExpiry: func() {
			pending := append([]func(){}, expirations...)

			expirations = nil

			for _, expire := range pending {
				expire()
			}
		},
	}
}

type manualExpiryTimer struct {
	stopped bool
}

func (t *manualExpiryTimer) Stop() bool {
	if t.stopped {
		return false
	}

	t.stopped = true

	return true
}

func runPendingStoreContract(t *testing.T, newStore func(t *testing.T) pendingStoreHarness) {
	t.Helper()

	t.Run("store and take", func(t *testing.T) {
		t.Parallel()
		assertPendingStoreAndTake(t, newStore)
	})
	t.Run("take consumes once", func(t *testing.T) {
		t.Parallel()
		assertPendingTakeConsumesOnce(t, newStore)
	})
	t.Run("expired item not returned", func(t *testing.T) {
		t.Parallel()
		assertPendingExpiredItemNotReturned(t, newStore)
	})
	t.Run("expired item pruned from memory", func(t *testing.T) {
		t.Parallel()
		assertPendingExpiredItemPrunedFromMemory(t, newStore)
	})
	t.Run("expired item automatically pruned while idle", func(t *testing.T) {
		t.Parallel()
		assertPendingExpiredItemAutomaticallyPrunedWhileIdle(t, newStore)
	})
	t.Run("open chat anchor fallback", func(t *testing.T) {
		t.Parallel()
		assertPendingOpenChatAnchorFallback(t, newStore)
	})
	t.Run("direct chat anchor fallback", func(t *testing.T) {
		t.Parallel()
		assertPendingDirectChatAnchorFallback(t, newStore)
	})
	t.Run("store rejects invalid coordination meta", func(t *testing.T) {
		t.Parallel()
		assertPendingStoreRejectsInvalidMeta(t, newStore)
	})
	t.Run("take rejects invalid coordination meta", func(t *testing.T) {
		t.Parallel()
		assertPendingTakeRejectsInvalidMeta(t, newStore)
	})
	t.Run("store writes all scoped keys", func(t *testing.T) {
		t.Parallel()
		assertPendingStoreWritesScopedKeys(t, newStore)
	})
	t.Run("store with kind preserves draw edit", func(t *testing.T) {
		t.Parallel()
		assertPendingStoreWithKindPreservesDrawEdit(t, newStore)
	})
	t.Run("take cleans all scope keys", func(t *testing.T) {
		t.Parallel()
		assertPendingTakeCleansScopedKeys(t, newStore)
	})
	t.Run("open chat anchor scope cleanup", func(t *testing.T) {
		t.Parallel()
		assertPendingOpenChatAnchorScopeCleanup(t, newStore)
	})
}

func assertPendingStoreAndTake(t *testing.T, newStore func(t *testing.T) pendingStoreHarness) {
	t.Helper()

	h := newStore(t)

	meta := &MessageMeta{RoomID: captureTestRoomID, UserID: captureTestUserID}
	if err := h.store.Store(t.Context(), "test prompt", meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	got, ok, err := h.store.Take(t.Context(), meta)
	if err != nil {
		t.Fatalf("Take() error = %v", err)
	}

	if !ok {
		t.Fatal("expected pending to be found")
	}

	if got.Prompt != "test prompt" {
		t.Fatalf("prompt = %q, want %q", got.Prompt, "test prompt")
	}

	if got.Meta.RoomID != captureTestRoomID {
		t.Fatalf("roomID = %q, want %q", got.Meta.RoomID, captureTestRoomID)
	}
}

func assertPendingTakeConsumesOnce(t *testing.T, newStore func(t *testing.T) pendingStoreHarness) {
	t.Helper()

	h := newStore(t)

	meta := &MessageMeta{RoomID: captureTestRoomID, UserID: captureTestUserID}
	if err := h.store.Store(t.Context(), "prompt", meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	if _, ok, err := h.store.Take(t.Context(), meta); err != nil {
		t.Fatalf("Take() error = %v", err)
	} else if !ok {
		t.Fatal("first take should succeed")
	}

	if _, ok, err := h.store.Take(t.Context(), meta); err != nil {
		t.Fatalf("Take() error = %v", err)
	} else if ok {
		t.Fatal("second take should fail")
	}
}

func assertPendingExpiredItemNotReturned(t *testing.T, newStore func(t *testing.T) pendingStoreHarness) {
	t.Helper()

	h := newStore(t)
	meta := &MessageMeta{RoomID: captureTestRoomID, UserID: captureTestUserID}
	base := time.Date(2026, time.April, 2, 12, 0, 0, 0, time.UTC)
	h.setNow(base)

	if err := h.store.Store(t.Context(), "prompt", meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	h.setNow(base.Add(PendingTTL + time.Second))

	if _, ok, err := h.store.Take(t.Context(), meta); err != nil {
		t.Fatalf("Take() error = %v", err)
	} else if ok {
		t.Fatal("expired pending should not be returned")
	}
}

func assertPendingExpiredItemPrunedFromMemory(t *testing.T, newStore func(t *testing.T) pendingStoreHarness) {
	t.Helper()

	h := newStore(t)
	commandMeta, _ := openChatAnchorMetaPair()
	unrelatedMeta := &MessageMeta{RoomID: "room-2", UserID: "user-2"}
	base := time.Date(2026, time.April, 2, 12, 0, 0, 0, time.UTC)
	h.setNow(base)

	if err := h.store.Store(t.Context(), "expired prompt", commandMeta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	allKeys, err := PendingStoreKeys(commandMeta)
	if err != nil {
		t.Fatalf("PendingStoreKeys() error = %v", err)
	}

	for _, key := range allKeys {
		if !h.hasKey(key) {
			t.Fatalf("key %q should exist after Store", key)
		}
	}

	h.setNow(base.Add(PendingTTL + time.Second))

	if _, ok, err := h.store.Take(t.Context(), unrelatedMeta); err != nil {
		t.Fatalf("Take() error = %v", err)
	} else if ok {
		t.Fatal("unrelated Take should not return expired pending")
	}

	for _, key := range allKeys {
		if h.hasKey(key) {
			t.Fatalf("expired key %q still exists after Take", key)
		}
	}
}

func assertPendingExpiredItemAutomaticallyPrunedWhileIdle(t *testing.T, newStore func(t *testing.T) pendingStoreHarness) {
	t.Helper()

	h := newStore(t)
	meta := &MessageMeta{RoomID: captureTestRoomID, UserID: captureTestUserID}

	if err := h.store.Store(t.Context(), "idle prompt", meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	allKeys, err := PendingStoreKeys(meta)
	if err != nil {
		t.Fatalf("PendingStoreKeys() error = %v", err)
	}

	for _, key := range allKeys {
		if !h.hasKey(key) {
			t.Fatalf("key %q should exist after Store", key)
		}
	}

	h.runExpiry()

	for _, key := range allKeys {
		if h.hasKey(key) {
			t.Fatalf("expired key %q still exists after scheduled expiry", key)
		}
	}
}

func TestInMemoryPendingStoreContract(t *testing.T) {
	t.Parallel()
	runPendingStoreContract(t, newInMemoryPendingHarness)
}
