package bot

import (
	"testing"
	"time"
)

func TestPendingImageStore_StoreAndTake(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	meta := &messageContext{roomID: captureTestRoomID, userID: captureTestUserID}

	store.Store("test prompt", meta)

	got, ok := store.Take(meta)
	if !ok {
		t.Fatal("expected pending to be found")
	}

	if got.prompt != "test prompt" {
		t.Errorf("prompt = %q, want %q", got.prompt, "test prompt")
	}

	if got.meta.roomID != captureTestRoomID {
		t.Errorf("roomID = %q, want %q", got.meta.roomID, captureTestRoomID)
	}
}

func TestPendingImageStore_TakeRemoves(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	meta := &messageContext{roomID: captureTestRoomID, userID: captureTestUserID}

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
	meta := &messageContext{roomID: captureTestRoomID, userID: captureTestUserID}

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
	meta := &messageContext{roomID: captureTestRoomID, userID: "unknown"}

	_, ok := store.Take(meta)
	if ok {
		t.Fatal("unknown user should return false")
	}
}

func TestPendingImageStore_OverwritesPrevious(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	meta := &messageContext{roomID: captureTestRoomID, userID: captureTestUserID}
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
	oldMeta := &messageContext{roomID: captureTestRoomID, userID: "user-old"}
	newMeta := &messageContext{roomID: captureTestRoomID, userID: "user-new"}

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

func TestPendingImageStore_DifferentObservedThreadDoesNotMatch(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	commandMeta := &messageContext{roomID: "room-1", userID: "user-1", observedThreadID: "thread-1"}
	imageMeta := &messageContext{roomID: "room-1", userID: "user-1", observedThreadID: "thread-2"}

	store.Store("이 사진 뭐야?", commandMeta)

	if _, ok := store.Take(imageMeta); ok {
		t.Fatal("different observed thread should not match")
	}
}

func TestPendingImageStore_OpenChatRootUsesChatLogAnchor(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	commandMeta := &messageContext{
		roomID:     "room-1",
		userID:     "user-1",
		chatLogID:  "anchor-1",
		roomType:   "OD",
		roomLinkID: "open-chat-1",
	}
	imageMeta := &messageContext{
		roomID:           "room-1",
		userID:           "user-1",
		observedThreadID: "anchor-1",
		chatLogID:        "image-log-1",
		roomType:         "OD",
		roomLinkID:       "open-chat-1",
	}

	store.Store("이 사진 뭐야?", commandMeta)

	got, ok := store.Take(imageMeta)
	if !ok {
		t.Fatal("observed thread matching stored open-chat anchor should succeed")
	}

	if got.prompt != "이 사진 뭐야?" {
		t.Fatalf("prompt = %q, want %q", got.prompt, "이 사진 뭐야?")
	}
}

func TestPendingImageStore_OpenChatRootDifferentAnchorDoesNotMatch(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	commandMeta := &messageContext{
		roomID:     "room-1",
		userID:     "user-1",
		chatLogID:  "anchor-1",
		roomType:   "OD",
		roomLinkID: "open-chat-1",
	}
	imageMeta := &messageContext{
		roomID:     "room-1",
		userID:     "user-1",
		chatLogID:  "image-log-1",
		roomType:   "OD",
		roomLinkID: "open-chat-1",
	}

	store.Store("이 사진 뭐야?", commandMeta)

	if _, ok := store.Take(imageMeta); ok {
		t.Fatal("different open-chat anchor should not match")
	}
}

func TestPendingImageStore_DifferentUserSameRoomDoesNotMatch(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	store.Store("prompt", &messageContext{roomID: "room-1", userID: "user-1"})

	_, ok := store.Take(&messageContext{roomID: "room-1", userID: "user-2"})
	if ok {
		t.Fatal("different user in same room should not match")
	}
}

func TestPendingImageStore_DifferentRoomSameUserDoesNotMatch(t *testing.T) {
	t.Parallel()

	store := newPendingImageStore()
	store.Store("prompt", &messageContext{roomID: "room-1", userID: "user-1"})

	_, ok := store.Take(&messageContext{roomID: "room-2", userID: "user-1"})
	if ok {
		t.Fatal("different room with same user should not match")
	}
}
