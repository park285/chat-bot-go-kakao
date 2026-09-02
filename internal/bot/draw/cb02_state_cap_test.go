package draw

import (
	"errors"
	"strconv"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestCB02DrawStateStoreTTLAndPerUserCap_487d4414(t *testing.T) {
	t.Parallel()

	now := time.Now()
	store := &inMemoryDrawStateStore{
		items: make(map[string]*drawStateRecord),
		now:   func() time.Time { return now },
	}

	for i := range drawStateMaxRecords + 500 {
		meta := &types.MessageContext{
			RoomID: "room-" + strconv.Itoa(i),
			UserID: "user-" + strconv.Itoa(i),
		}

		state := &ImageState{Prompt: "p" + strconv.Itoa(i), Image: types.ImageDownloadResult{Data: []byte("x")}}
		if err := store.Store(t.Context(), state, meta); err != nil {
			if errors.Is(err, ErrDrawStateLimitExceeded) {
				break
			}

			t.Fatalf("Store() error = %v", err)
		}

		now = now.Add(time.Millisecond)
	}

	store.mu.Lock()

	size := len(store.items)
	store.mu.Unlock()

	if size > drawStateMaxRecords {
		t.Fatalf("store size = %d, want <= %d (per-store cap not enforced)", size, drawStateMaxRecords)
	}
}

func TestCB02DrawStateExpiresAfterTTL_487d4414(t *testing.T) {
	t.Parallel()

	now := time.Now()
	store := &inMemoryDrawStateStore{
		items: make(map[string]*drawStateRecord),
		now:   func() time.Time { return now },
	}

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	if err := store.Store(t.Context(), &ImageState{Prompt: "p", Image: types.ImageDownloadResult{Data: []byte("x")}}, meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	if _, ok, err := store.Get(t.Context(), meta); err != nil {
		t.Fatalf("Get() error = %v", err)
	} else if !ok {
		t.Fatal("state missing immediately after store")
	}

	now = now.Add(drawStateTTL + time.Second)

	if _, ok, err := store.Get(t.Context(), meta); err != nil {
		t.Fatalf("Get() error = %v", err)
	} else if ok {
		t.Fatal("state survived past TTL")
	}
}
