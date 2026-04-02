//nolint:wsl_v5 // 계약 테스트는 준비·검증 단계를 인접하게 둔다.
package bot

import (
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

type pendingImageStoreHarness struct {
	store  pendingImageRepository
	setNow func(time.Time)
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
	}
}

//nolint:funlen,gocognit,gocyclo,maintidx // 저장소 계약을 한 곳에 모아 두는 편이 구현별 회귀를 보기 쉽다.
func runPendingImageStoreContract(t *testing.T, newStore func(t *testing.T) pendingImageStoreHarness) {
	t.Helper()

	t.Run("store and take", func(t *testing.T) {
		t.Parallel()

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
	})

	t.Run("take consumes once", func(t *testing.T) {
		t.Parallel()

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
	})

	t.Run("expired item not returned", func(t *testing.T) {
		t.Parallel()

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
	})

	t.Run("open chat anchor fallback", func(t *testing.T) {
		t.Parallel()

		h := newStore(t)
		commandMeta := &messageContext{
			roomID:      "room-1",
			userID:      "user-1",
			chatLogID:   "anchor-1",
			threadID:    "anchor-1",
			threadScope: 2,
			roomType:    "OD",
			roomLinkID:  "open-chat-1",
		}
		imageMeta := &messageContext{
			roomID:           "room-1",
			userID:           "user-1",
			observedThreadID: "anchor-1",
			chatLogID:        "image-log-1",
			roomType:         "OD",
			roomLinkID:       "open-chat-1",
		}

		if err := h.store.Store(t.Context(), "이 사진 뭐야?", commandMeta); err != nil {
			t.Fatalf("Store() error = %v", err)
		}

		got, ok, err := h.store.Take(t.Context(), imageMeta)
		if err != nil {
			t.Fatalf("Take() error = %v", err)
		}

		if !ok {
			t.Fatal("expected anchor fallback match")
		}

		if got.prompt != "이 사진 뭐야?" {
			t.Fatalf("prompt = %q, want %q", got.prompt, "이 사진 뭐야?")
		}
	})
}

func TestInMemoryPendingImageStoreContract(t *testing.T) {
	t.Parallel()
	runPendingImageStoreContract(t, newInMemoryPendingImageHarness)
}

func TestValkeyPendingImageStoreContract(t *testing.T) {
	t.Parallel()
	runPendingImageStoreContract(t, newValkeyPendingImageHarness)
}
