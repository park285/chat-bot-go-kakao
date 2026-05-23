package image

import (
	"errors"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const (
	captureTestRoomID = "room-1"
	captureTestUserID = "user-1"
)

type pendingStoreHarness struct {
	store  PendingRepository
	setNow func(time.Time)
	hasKey func(key string) bool
}

func newInMemoryPendingHarness(t *testing.T) pendingStoreHarness {
	t.Helper()

	store := NewInMemoryPendingStore()
	now := time.Date(2026, time.April, 2, 12, 0, 0, 0, time.UTC)

	store.SetNow(func() time.Time { return now })

	return pendingStoreHarness{
		store: store,
		setNow: func(next time.Time) {
			now = next
			store.SetNow(func() time.Time { return now })
		},
		hasKey: store.HasKey,
	}
}

func newValkeyPendingHarness(t *testing.T) pendingStoreHarness {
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

	store := NewValkeyPendingStore(client, PendingTTL, nil)
	now := time.Date(2026, time.April, 2, 12, 0, 0, 0, time.UTC)

	store.SetNow(func() time.Time { return now })

	return pendingStoreHarness{
		store: store,
		setNow: func(next time.Time) {
			now = next
			store.SetNow(func() time.Time { return now })
		},
		hasKey: func(key string) bool {
			resp := client.Do(t.Context(), client.B().Exists().Key(key).Build())
			n, err := resp.AsInt64()

			return err == nil && n > 0
		},
	}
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

func assertPendingOpenChatAnchorFallback(t *testing.T, newStore func(t *testing.T) pendingStoreHarness) {
	t.Helper()

	commandMeta, imageMeta := openChatAnchorMetaPair()
	assertPendingAnchorFallback(t, newStore, commandMeta, imageMeta, "expected anchor fallback match")
}

func assertPendingDirectChatAnchorFallback(t *testing.T, newStore func(t *testing.T) pendingStoreHarness) {
	t.Helper()

	commandMeta, imageMeta := directChatAnchorMetaPair()
	assertPendingAnchorFallback(t, newStore, commandMeta, imageMeta, "expected direct chat anchor fallback match")
}

func assertPendingAnchorFallback(t *testing.T, newStore func(t *testing.T) pendingStoreHarness, commandMeta, imageMeta *MessageMeta, missingMessage string) {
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

	if got.Prompt != "이 사진 뭐야?" {
		t.Fatalf("prompt = %q, want %q", got.Prompt, "이 사진 뭐야?")
	}
}

func assertPendingStoreRejectsInvalidMeta(t *testing.T, newStore func(t *testing.T) pendingStoreHarness) {
	t.Helper()

	h := newStore(t)

	err := h.store.Store(t.Context(), "prompt", &MessageMeta{RoomID: captureTestRoomID})
	if !errors.Is(err, ErrPendingCoordinationKey) {
		t.Fatalf("Store() error = %v, want %v", err, ErrPendingCoordinationKey)
	}
}

func assertPendingTakeRejectsInvalidMeta(t *testing.T, newStore func(t *testing.T) pendingStoreHarness) {
	t.Helper()

	h := newStore(t)

	_, _, err := h.store.Take(t.Context(), &MessageMeta{RoomID: captureTestRoomID})
	if !errors.Is(err, ErrPendingCoordinationKey) {
		t.Fatalf("Take() error = %v, want %v", err, ErrPendingCoordinationKey)
	}
}

func assertPendingStoreWritesScopedKeys(t *testing.T, newStore func(t *testing.T) pendingStoreHarness) {
	t.Helper()

	h := newStore(t)
	meta := &MessageMeta{RoomID: captureTestRoomID, UserID: captureTestUserID}

	if err := h.store.Store(t.Context(), "scoped prompt", meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	allKeys, err := PendingStoreKeys(meta)
	if err != nil {
		t.Fatalf("PendingStoreKeys() error = %v", err)
	}

	for _, key := range allKeys {
		if !h.hasKey(key) {
			t.Fatalf("key %q not found after Store", key)
		}
	}
}

func assertPendingStoreWithKindPreservesDrawEdit(t *testing.T, newStore func(t *testing.T) pendingStoreHarness) {
	t.Helper()

	h := newStore(t)
	meta := &MessageMeta{RoomID: captureTestRoomID, UserID: captureTestUserID}

	if err := h.store.StoreWithKind(t.Context(), "밝게 수정해줘", parse.CommandDrawImageEdit, meta); err != nil {
		t.Fatalf("StoreWithKind() error = %v", err)
	}

	got, ok, err := h.store.Take(t.Context(), meta)
	if err != nil {
		t.Fatalf("Take() error = %v", err)
	}

	if !ok {
		t.Fatal("expected pending draw edit to be found")
	}

	if got.Kind != parse.CommandDrawImageEdit {
		t.Fatalf("kind = %q, want %q", got.Kind, parse.CommandDrawImageEdit)
	}
}

func assertPendingTakeCleansScopedKeys(t *testing.T, newStore func(t *testing.T) pendingStoreHarness) {
	t.Helper()

	h := newStore(t)
	meta := &MessageMeta{RoomID: captureTestRoomID, UserID: captureTestUserID}

	if err := h.store.Store(t.Context(), "cleanup prompt", meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	allStoreKeys, err := PendingStoreKeys(meta)
	if err != nil {
		t.Fatalf("PendingStoreKeys() error = %v", err)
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

	if !ok || got.Prompt != "cleanup prompt" {
		t.Fatalf("first Take: ok=%v, prompt=%q, want ok=true, prompt=%q", ok, got.Prompt, "cleanup prompt")
	}

	for _, key := range allStoreKeys {
		if h.hasKey(key) {
			t.Fatalf("key %q still exists after Take — scope key cleanup incomplete", key)
		}
	}
}

func assertPendingOpenChatAnchorScopeCleanup(t *testing.T, newStore func(t *testing.T) pendingStoreHarness) {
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

	if got.Prompt != "오픈채팅 롤아웃" {
		t.Fatalf("prompt = %q, want %q", got.Prompt, "오픈채팅 롤아웃")
	}

	if _, ok, err := h.store.Take(t.Context(), imageMeta); err != nil {
		t.Fatalf("second Take() error = %v", err)
	} else if ok {
		t.Fatal("second take should fail after scope key cleanup")
	}
}

//nolint:gocritic // 두 메타 쌍 반환 헬퍼라 이름 없는 반환형이 더 간결하다.
func openChatAnchorMetaPair() (*MessageMeta, *MessageMeta) {
	return chatAnchorMetaPair("OD", "open-chat-1")
}

func TestInMemoryPendingStoreContract(t *testing.T) {
	t.Parallel()
	runPendingStoreContract(t, newInMemoryPendingHarness)
}

func TestValkeyPendingStoreContract(t *testing.T) {
	t.Parallel()
	runPendingStoreContract(t, newValkeyPendingHarness)
}
