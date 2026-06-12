package image

import (
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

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

	if err := h.store.Store(t.Context(), testPromptWhatImage, commandMeta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	got, ok, err := h.store.Take(t.Context(), imageMeta)
	if err != nil {
		t.Fatalf("Take() error = %v", err)
	}

	if !ok {
		t.Fatal(missingMessage)
	}

	if got.Prompt != testPromptWhatImage {
		t.Fatalf("prompt = %q, want %q", got.Prompt, testPromptWhatImage)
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

func openChatAnchorMetaPair() (*MessageMeta, *MessageMeta) {
	return chatAnchorMetaPair("OD", "open-chat-1")
}
