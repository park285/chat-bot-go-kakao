package bot

import (
	"testing"
	"time"
)

func TestPendingImageStore_StoreAndTake(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	meta := &messageContext{roomID: "room-1", userID: "user-1"}

	store.Store("test prompt", meta)

	got, ok := store.Take(meta)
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
	meta := &messageContext{roomID: "room-1", userID: "user-1"}

	store.Store("prompt", meta)

	_, ok := store.Take(meta)
	if !ok {
		t.Fatal("first take should succeed")
	}

	_, ok = store.Take(meta)
	if ok {
		t.Fatal("second take should fail")
	}
}

func TestPendingImageStore_TakeExpired(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	meta := &messageContext{roomID: "room-1", userID: "user-1"}

	store.Store("prompt", meta)

	// 강제로 storedAt을 과거로 설정
	key := pendingImageKey(meta)

	store.mu.Lock()
	store.items[key].storedAt = time.Now().Add(-31 * time.Second)
	store.mu.Unlock()

	_, ok := store.Take(meta)
	if ok {
		t.Fatal("expired pending should not be returned")
	}
}

func TestPendingImageStore_TakeUnknownUser(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	meta := &messageContext{roomID: "room-1", userID: "unknown"}

	_, ok := store.Take(meta)
	if ok {
		t.Fatal("unknown user should return false")
	}
}

func TestPendingImageStore_OverwritesPrevious(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	meta := &messageContext{roomID: "room-1", userID: "user-1"}
	store.Store("first", meta)
	store.Store("second", meta)

	got, ok := store.Take(meta)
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
	oldMeta := &messageContext{roomID: "room-1", userID: "user-old"}
	newMeta := &messageContext{roomID: "room-1", userID: "user-new"}

	store.Store("old prompt", oldMeta)

	oldKey := pendingImageKey(oldMeta)
	newKey := pendingImageKey(newMeta)

	store.mu.Lock()
	store.items[oldKey].storedAt = time.Now().Add(-31 * time.Second)
	store.mu.Unlock()

	store.Store("new prompt", newMeta)

	store.mu.Lock()
	_, oldExists := store.items[oldKey]
	_, newExists := store.items[newKey]
	store.mu.Unlock()

	if oldExists {
		t.Fatal("expired entry should be swept on Store")
	}

	if !newExists {
		t.Fatal("new entry should exist after Store")
	}
}

func TestPendingImageStore_OpenChatScopesByThread(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	storedMeta := &messageContext{roomID: "room-1", userID: "user-1", threadID: "thread-1"}
	mismatchedMeta := &messageContext{roomID: "room-1", userID: "user-1", threadID: "thread-2"}

	store.Store("prompt", storedMeta)

	if _, ok := store.Take(mismatchedMeta); ok {
		t.Fatal("different thread should not consume pending image")
	}

	got, ok := store.Take(storedMeta)
	if !ok {
		t.Fatal("matching thread should consume pending image")
	}

	if got.prompt != "prompt" {
		t.Fatalf("prompt = %q, want %q", got.prompt, "prompt")
	}
}
