package ttlwindow_test

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/ttlwindow"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/valkeytest"
)

// 실제 Valkey로 SET NX PX와 DELIFEQ의 창 의미를 확인한다.
func TestValkeyStoreReserveOnceAndReleaseOnlyOwnToken(t *testing.T) {
	t.Parallel()

	client := valkeytest.NewClient(t)
	store := ttlwindow.NewValkeyStore(client)
	key := valkeytest.Key(t, "chatbot:ttl-window")

	if ok, err := store.Reserve(t.Context(), key, "first", time.Minute); err != nil || !ok {
		t.Fatalf("Reserve(first) = %v, %v; want true", ok, err)
	}

	if ok, err := store.Reserve(t.Context(), key, "second", time.Minute); err != nil || ok {
		t.Fatalf("Reserve(second) in open window = %v, %v; want false", ok, err)
	}

	ttl, err := client.Do(t.Context(), client.B().Pttl().Key(key).Build()).AsInt64()
	if err != nil || ttl <= 0 || ttl > time.Minute.Milliseconds() {
		t.Fatalf("PTTL = %d, %v; want (0, 60000]", ttl, err)
	}

	if releaseErr := store.Release(t.Context(), key, "first"); releaseErr != nil {
		t.Fatalf("Release(first) error = %v", releaseErr)
	}

	if ok, reserveErr := store.Reserve(t.Context(), key, "third", time.Minute); reserveErr != nil || !ok {
		t.Fatalf("Reserve(third) after release = %v, %v; want true", ok, reserveErr)
	}

	if releaseErr := store.Release(t.Context(), key, "first"); releaseErr != nil {
		t.Fatalf("Release(stale first) error = %v", releaseErr)
	}

	value, err := client.Do(t.Context(), client.B().Get().Key(key).Build()).ToString()
	if err != nil || value != "third" {
		t.Fatalf("Get after stale release = %q, %v; want third kept", value, err)
	}
}
