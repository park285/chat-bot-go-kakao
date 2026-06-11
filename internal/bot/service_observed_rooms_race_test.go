package bot

import (
	"context"
	"errors"
	"sync"
	"sync/atomic"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
)

func newObservedRoomTestService(store profile.ObservedRoomStore) *Service {
	return &Service{
		serviceCoreDeps:      &serviceCoreDeps{},
		serviceAsyncDeps:     &serviceAsyncDeps{},
		serviceFeatureDeps:   &serviceFeatureDeps{nicknameHistoryStore: store},
		serviceRuntimeConfig: &serviceRuntimeConfig{},
		observedRooms:        make(map[string]struct{}),
	}
}

type barrierObservedRoomStore struct {
	entered atomic.Int64
	release chan struct{}
	err     error
}

func newBarrierObservedRoomStore() *barrierObservedRoomStore {
	return &barrierObservedRoomStore{release: make(chan struct{})}
}

func (s *barrierObservedRoomStore) SaveNicknameHistory(context.Context, string, string, profile.NicknameHistoryEntry) error {
	return nil
}

func (s *barrierObservedRoomStore) ListNicknameHistory(context.Context, string, string, int) ([]profile.NicknameHistoryEntry, error) {
	return nil, nil
}

func (s *barrierObservedRoomStore) ObserveRoom(ctx context.Context, _ string) error {
	s.entered.Add(1)

	select {
	case <-s.release:
	case <-ctx.Done():
	}

	return s.err
}

func TestServiceObserveIncomingRoomSingleFlightUnderConcurrentFirstSight(t *testing.T) {
	t.Parallel()

	store := newBarrierObservedRoomStore()
	svc := newObservedRoomTestService(store)

	var wg sync.WaitGroup

	for range 2 {
		wg.Go(func() {
			svc.observeIncomingRoom(t.Context(), &IncomingMessage{RoomID: captureTestRoomID})
		})
	}

	deadline := time.After(2 * time.Second)

	for store.entered.Load() < 1 {
		select {
		case <-deadline:
			t.Fatal("no goroutine entered ObserveRoom within deadline")
		default:
			time.Sleep(time.Millisecond)
		}
	}

	time.Sleep(20 * time.Millisecond)

	if got := store.entered.Load(); got != 1 {
		close(store.release)
		wg.Wait()
		t.Fatalf("concurrent first-sight ObserveRoom entries = %d, want exactly 1 (single-flight)", got)
	}

	close(store.release)
	wg.Wait()

	if got := store.entered.Load(); got != 1 {
		t.Fatalf("total ObserveRoom entries = %d, want 1", got)
	}
}

func TestServiceObserveIncomingRoomRetriesAfterInFlightFailure(t *testing.T) {
	t.Parallel()

	store := &countingObservedRoomStore{err: errors.New("transient")}
	svc := newObservedRoomTestService(store)

	svc.observeIncomingRoom(t.Context(), &IncomingMessage{RoomID: captureTestRoomID})

	store.err = nil

	svc.observeIncomingRoom(t.Context(), &IncomingMessage{RoomID: captureTestRoomID})
	svc.observeIncomingRoom(t.Context(), &IncomingMessage{RoomID: captureTestRoomID})

	if got := store.calls.Load(); got != 2 {
		t.Fatalf("ObserveRoom calls = %d, want 2 (failure retried once, success deduplicated)", got)
	}
}

type countingObservedRoomStore struct {
	calls atomic.Int64
	err   error
}

func (s *countingObservedRoomStore) SaveNicknameHistory(context.Context, string, string, profile.NicknameHistoryEntry) error {
	return nil
}

func (s *countingObservedRoomStore) ListNicknameHistory(context.Context, string, string, int) ([]profile.NicknameHistoryEntry, error) {
	return nil, nil
}

func (s *countingObservedRoomStore) ObserveRoom(context.Context, string) error {
	s.calls.Add(1)

	return s.err
}
