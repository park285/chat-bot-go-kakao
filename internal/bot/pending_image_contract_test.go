package bot

import (
	"errors"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

type pendingImageStoreHarness struct {
	store  pendingImageRepository
	setNow func(time.Time)
	hasKey func(key string) bool
}

func newInMemoryPendingImageHarness(t *testing.T) pendingImageStoreHarness {
	t.Helper()

	store := newInMemoryPendingImageStore()
	now := time.Date(2026, time.April, 2, 12, 0, 0, 0, time.UTC)

	store.now = func() time.Time { return now }

	return pendingImageStoreHarness{
		store: store,
		setNow: func(next time.Time) {
			now = next
		},
		hasKey: func(key string) bool {
			store.mu.Lock()
			defer store.mu.Unlock()

			_, ok := store.items[key]

			return ok
		},
	}
}

func newValkeyPendingImageHarness(t *testing.T) pendingImageStoreHarness {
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

	store := NewValkeyPendingImageStore(client, pendingImageTTL, nil)
	now := time.Date(2026, time.April, 2, 12, 0, 0, 0, time.UTC)

	store.now = func() time.Time { return now }

	return pendingImageStoreHarness{
		store: store,
		setNow: func(next time.Time) {
			now = next
		},
		hasKey: func(key string) bool {
			resp := client.Do(t.Context(), client.B().Exists().Key(key).Build())
			n, err := resp.AsInt64()

			return err == nil && n > 0
		},
	}
}

func runPendingImageStoreContract(t *testing.T, newStore func(t *testing.T) pendingImageStoreHarness) {
	t.Helper()

	t.Run("store and take", func(t *testing.T) {
		t.Parallel()
		assertPendingImageStoreAndTake(t, newStore)
	})
	t.Run("take consumes once", func(t *testing.T) {
		t.Parallel()
		assertPendingImageTakeConsumesOnce(t, newStore)
	})
	t.Run("expired item not returned", func(t *testing.T) {
		t.Parallel()
		assertPendingImageExpiredItemNotReturned(t, newStore)
	})
	t.Run("open chat anchor fallback", func(t *testing.T) {
		t.Parallel()
		assertPendingImageOpenChatAnchorFallback(t, newStore)
	})
	t.Run("direct chat anchor fallback", func(t *testing.T) {
		t.Parallel()
		assertPendingImageDirectChatAnchorFallback(t, newStore)
	})
	t.Run("store rejects invalid coordination meta", func(t *testing.T) {
		t.Parallel()
		assertPendingImageStoreRejectsInvalidMeta(t, newStore)
	})
	t.Run("take rejects invalid coordination meta", func(t *testing.T) {
		t.Parallel()
		assertPendingImageTakeRejectsInvalidMeta(t, newStore)
	})
	t.Run("store writes all scoped keys", func(t *testing.T) {
		t.Parallel()
		assertPendingImageStoreWritesScopedKeys(t, newStore)
	})
	t.Run("store with kind preserves draw edit", func(t *testing.T) {
		t.Parallel()
		assertPendingImageStoreWithKindPreservesDrawEdit(t, newStore)
	})
	t.Run("take cleans all scope keys", func(t *testing.T) {
		t.Parallel()
		assertPendingImageTakeCleansScopedKeys(t, newStore)
	})
	t.Run("open chat anchor scope cleanup", func(t *testing.T) {
		t.Parallel()
		assertPendingImageOpenChatAnchorScopeCleanup(t, newStore)
	})
}

func assertPendingImageStoreAndTake(t *testing.T, newStore func(t *testing.T) pendingImageStoreHarness) {
	t.Helper()

	h := newStore(t)

	meta := &messageContext{roomID: captureTestRoomID, userID: captureTestUserID}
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

	if got.prompt != "test prompt" {
		t.Fatalf("prompt = %q, want %q", got.prompt, "test prompt")
	}

	if got.meta.roomID != captureTestRoomID {
		t.Fatalf("roomID = %q, want %q", got.meta.roomID, captureTestRoomID)
	}
}

func assertPendingImageTakeConsumesOnce(t *testing.T, newStore func(t *testing.T) pendingImageStoreHarness) {
	t.Helper()

	h := newStore(t)

	meta := &messageContext{roomID: captureTestRoomID, userID: captureTestUserID}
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

func assertPendingImageExpiredItemNotReturned(t *testing.T, newStore func(t *testing.T) pendingImageStoreHarness) {
	t.Helper()

	h := newStore(t)
	meta := &messageContext{roomID: captureTestRoomID, userID: captureTestUserID}
	base := time.Date(2026, time.April, 2, 12, 0, 0, 0, time.UTC)
	h.setNow(base)

	if err := h.store.Store(t.Context(), "prompt", meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	h.setNow(base.Add(pendingImageTTL + time.Second))

	if _, ok, err := h.store.Take(t.Context(), meta); err != nil {
		t.Fatalf("Take() error = %v", err)
	} else if ok {
		t.Fatal("expired pending should not be returned")
	}
}

func assertPendingImageOpenChatAnchorFallback(t *testing.T, newStore func(t *testing.T) pendingImageStoreHarness) {
	t.Helper()

	commandMeta, imageMeta := openChatAnchorMetaPair()
	assertPendingImageAnchorFallback(t, newStore, commandMeta, imageMeta, "expected anchor fallback match")
}

func assertPendingImageDirectChatAnchorFallback(t *testing.T, newStore func(t *testing.T) pendingImageStoreHarness) {
	t.Helper()

	commandMeta, imageMeta := directChatAnchorMetaPair()
	assertPendingImageAnchorFallback(t, newStore, commandMeta, imageMeta, "expected direct chat anchor fallback match")
}

func assertPendingImageAnchorFallback(t *testing.T, newStore func(t *testing.T) pendingImageStoreHarness, commandMeta, imageMeta *messageContext, missingMessage string) {
	t.Helper()

	h := newStore(t)

	if err := h.store.Store(t.Context(), "이 사진 뭐야?", commandMeta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	got, ok, err := h.store.Take(t.Context(), imageMeta)
	if err != nil {
		t.Fatalf("Take() error = %v", err)
	}

	if !ok {
		t.Fatal(missingMessage)
	}

	if got.prompt != "이 사진 뭐야?" {
		t.Fatalf("prompt = %q, want %q", got.prompt, "이 사진 뭐야?")
	}
}

func assertPendingImageStoreRejectsInvalidMeta(t *testing.T, newStore func(t *testing.T) pendingImageStoreHarness) {
	t.Helper()

	h := newStore(t)

	err := h.store.Store(t.Context(), "prompt", &messageContext{roomID: captureTestRoomID})
	if !errors.Is(err, ErrPendingImageCoordinationKey) {
		t.Fatalf("Store() error = %v, want %v", err, ErrPendingImageCoordinationKey)
	}
}

func assertPendingImageTakeRejectsInvalidMeta(t *testing.T, newStore func(t *testing.T) pendingImageStoreHarness) {
	t.Helper()

	h := newStore(t)

	_, _, err := h.store.Take(t.Context(), &messageContext{roomID: captureTestRoomID})
	if !errors.Is(err, ErrPendingImageCoordinationKey) {
		t.Fatalf("Take() error = %v, want %v", err, ErrPendingImageCoordinationKey)
	}
}

func assertPendingImageStoreWritesScopedKeys(t *testing.T, newStore func(t *testing.T) pendingImageStoreHarness) {
	t.Helper()

	h := newStore(t)
	meta := &messageContext{roomID: captureTestRoomID, userID: captureTestUserID}

	if err := h.store.Store(t.Context(), "scoped prompt", meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	allKeys, err := pendingImageStoreKeys(meta)
	if err != nil {
		t.Fatalf("pendingImageStoreKeys() error = %v", err)
	}

	for _, key := range allKeys {
		if !h.hasKey(key) {
			t.Fatalf("key %q not found after Store", key)
		}
	}
}

func assertPendingImageStoreWithKindPreservesDrawEdit(t *testing.T, newStore func(t *testing.T) pendingImageStoreHarness) {
	t.Helper()

	h := newStore(t)
	meta := &messageContext{roomID: captureTestRoomID, userID: captureTestUserID}

	if err := h.store.StoreWithKind(t.Context(), "밝게 수정해줘", CommandDrawImageEdit, meta); err != nil {
		t.Fatalf("StoreWithKind() error = %v", err)
	}

	got, ok, err := h.store.Take(t.Context(), meta)
	if err != nil {
		t.Fatalf("Take() error = %v", err)
	}

	if !ok {
		t.Fatal("expected pending draw edit to be found")
	}

	if got.kind != CommandDrawImageEdit {
		t.Fatalf("kind = %q, want %q", got.kind, CommandDrawImageEdit)
	}
}

func assertPendingImageTakeCleansScopedKeys(t *testing.T, newStore func(t *testing.T) pendingImageStoreHarness) {
	t.Helper()

	h := newStore(t)
	meta := &messageContext{roomID: captureTestRoomID, userID: captureTestUserID}

	if err := h.store.Store(t.Context(), "cleanup prompt", meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	allStoreKeys, err := pendingImageStoreKeys(meta)
	if err != nil {
		t.Fatalf("pendingImageStoreKeys() error = %v", err)
	}

	for _, key := range allStoreKeys {
		if !h.hasKey(key) {
			t.Fatalf("key %q should exist after Store", key)
		}
	}

	got, ok, takeErr := h.store.Take(t.Context(), meta)
	if takeErr != nil {
		t.Fatalf("Take() error = %v", takeErr)
	}

	if !ok || got.prompt != "cleanup prompt" {
		t.Fatalf("first Take: ok=%v, prompt=%q, want ok=true, prompt=%q", ok, got.prompt, "cleanup prompt")
	}

	for _, key := range allStoreKeys {
		if h.hasKey(key) {
			t.Fatalf("key %q still exists after Take — scope key cleanup incomplete", key)
		}
	}
}

func assertPendingImageOpenChatAnchorScopeCleanup(t *testing.T, newStore func(t *testing.T) pendingImageStoreHarness) {
	t.Helper()

	h := newStore(t)
	commandMeta, imageMeta := openChatAnchorMetaPair()

	if err := h.store.Store(t.Context(), "오픈채팅 롤아웃", commandMeta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	got, ok, err := h.store.Take(t.Context(), imageMeta)
	if err != nil {
		t.Fatalf("Take() error = %v", err)
	}

	if !ok {
		t.Fatal("expected open chat anchor take to succeed")
	}

	if got.prompt != "오픈채팅 롤아웃" {
		t.Fatalf("prompt = %q, want %q", got.prompt, "오픈채팅 롤아웃")
	}

	if _, ok, err := h.store.Take(t.Context(), imageMeta); err != nil {
		t.Fatalf("second Take() error = %v", err)
	} else if ok {
		t.Fatal("second take should fail after scope key cleanup")
	}
}

//nolint:gocritic // 두 메타 쌍 반환 헬퍼라 이름 없는 반환형이 더 간결하다.
func openChatAnchorMetaPair() (*messageContext, *messageContext) {
	return chatAnchorMetaPair("OD", "open-chat-1")
}

//nolint:gocritic // 두 메타 쌍 반환 헬퍼라 이름 없는 반환형이 더 간결하다.
func directChatAnchorMetaPair() (*messageContext, *messageContext) {
	return chatAnchorMetaPair("DirectChat", "")
}

//nolint:gocritic // 두 메타 쌍 반환 헬퍼라 이름 없는 반환형이 더 간결하다.
func chatAnchorMetaPair(roomType, roomLinkID string) (*messageContext, *messageContext) {
	commandMeta := &messageContext{
		roomID:      "room-1",
		userID:      "user-1",
		chatLogID:   "anchor-1",
		threadID:    "anchor-1",
		threadScope: 2,
		roomType:    roomType,
		roomLinkID:  roomLinkID,
	}
	imageMeta := &messageContext{
		roomID:           "room-1",
		userID:           "user-1",
		observedThreadID: "anchor-1",
		chatLogID:        "image-log-1",
		roomType:         roomType,
		roomLinkID:       roomLinkID,
	}

	return commandMeta, imageMeta
}

func TestInMemoryPendingImageStoreContract(t *testing.T) {
	t.Parallel()
	runPendingImageStoreContract(t, newInMemoryPendingImageHarness)
}

func TestValkeyPendingImageStoreContract(t *testing.T) {
	t.Parallel()
	runPendingImageStoreContract(t, newValkeyPendingImageHarness)
}
