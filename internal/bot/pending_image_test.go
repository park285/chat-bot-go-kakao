package bot

import (
	"testing"
	"time"
)

func TestPendingImageStore_StoreAndTake(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	meta := &messageContext{roomID: "room-1", userID: "user-1"}

	store.Store("user-1", "test prompt", meta)

	got, ok := store.Take("user-1")
	if !ok {
		t.Fatal("expected pending to be found")
	}

	if got.prompt != "test prompt" {
		t.Errorf("prompt = %q, want %q", got.prompt, "test prompt")
	}

	if got.meta.roomID != "room-1" {
		t.Errorf("roomID = %q, want %q", got.meta.roomID, "room-1")
	}
}

func TestPendingImageStore_TakeRemoves(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	store.Store("user-1", "prompt", &messageContext{})

	_, ok := store.Take("user-1")
	if !ok {
		t.Fatal("first take should succeed")
	}

	_, ok = store.Take("user-1")
	if ok {
		t.Fatal("second take should fail")
	}
}

func TestPendingImageStore_TakeExpired(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	store.Store("user-1", "prompt", &messageContext{})

	// 강제로 storedAt을 과거로 설정
	store.mu.Lock()
	store.items["user-1"].storedAt = time.Now().Add(-31 * time.Second)
	store.mu.Unlock()

	_, ok := store.Take("user-1")
	if ok {
		t.Fatal("expired pending should not be returned")
	}
}

func TestPendingImageStore_TakeUnknownUser(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()

	_, ok := store.Take("unknown")
	if ok {
		t.Fatal("unknown user should return false")
	}
}

func TestPendingImageStore_OverwritesPrevious(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	store.Store("user-1", "first", &messageContext{})
	store.Store("user-1", "second", &messageContext{})

	got, ok := store.Take("user-1")
	if !ok {
		t.Fatal("expected pending to be found")
	}

	if got.prompt != "second" {
		t.Errorf("prompt = %q, want %q", got.prompt, "second")
	}
}

func TestPendingImageStore_StoreSweepsExpired(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	store.Store("user-old", "old prompt", &messageContext{})

	store.mu.Lock()
	store.items["user-old"].storedAt = time.Now().Add(-31 * time.Second)
	store.mu.Unlock()

	store.Store("user-new", "new prompt", &messageContext{})

	store.mu.Lock()
	_, oldExists := store.items["user-old"]
	_, newExists := store.items["user-new"]
	store.mu.Unlock()

	if oldExists {
		t.Fatal("expired entry should be swept on Store")
	}

	if !newExists {
		t.Fatal("new entry should exist after Store")
	}
}
