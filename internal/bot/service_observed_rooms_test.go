package bot

import (
	"context"
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
)

func TestServiceObserveIncomingRoomDeduplicatesDBCalls(t *testing.T) {
	t.Parallel()

	const roomTwo = "room-2"

	store := &stubObservedRoomStore{}
	svc := &Service{
		serviceCoreDeps:    &serviceCoreDeps{},
		serviceFeatureDeps: &serviceFeatureDeps{nicknameHistoryStore: store},
		observedRooms:      make(map[string]struct{}),
	}

	svc.observeIncomingRoom(t.Context(), &IncomingMessage{RoomID: " " + captureTestRoomID + " "})
	svc.observeIncomingRoom(t.Context(), &IncomingMessage{RoomID: captureTestRoomID})
	svc.observeIncomingRoom(t.Context(), &IncomingMessage{RoomID: roomTwo})

	if got, want := len(store.rooms), 2; got != want {
		t.Fatalf("ObserveRoom call count = %d, want %d (%#v)", got, want, store.rooms)
	}

	if store.rooms[0] != captureTestRoomID || store.rooms[1] != roomTwo {
		t.Fatalf("ObserveRoom rooms = %#v, want [room-1 room-2]", store.rooms)
	}
}

func TestServiceObserveIncomingRoomRetriesAfterStoreFailure(t *testing.T) {
	t.Parallel()

	store := &stubObservedRoomStore{err: errors.New("temporary store failure")}
	svc := &Service{
		serviceCoreDeps:    &serviceCoreDeps{},
		serviceFeatureDeps: &serviceFeatureDeps{nicknameHistoryStore: store},
		observedRooms:      make(map[string]struct{}),
	}

	svc.observeIncomingRoom(t.Context(), &IncomingMessage{RoomID: captureTestRoomID})

	store.err = nil

	svc.observeIncomingRoom(t.Context(), &IncomingMessage{RoomID: captureTestRoomID})

	if got, want := len(store.rooms), 2; got != want {
		t.Fatalf("ObserveRoom call count = %d, want %d (%#v)", got, want, store.rooms)
	}

	if store.rooms[0] != captureTestRoomID || store.rooms[1] != captureTestRoomID {
		t.Fatalf("ObserveRoom rooms = %#v, want [room-1 room-1]", store.rooms)
	}
}

type stubObservedRoomStore struct {
	rooms []string
	err   error
}

func (s *stubObservedRoomStore) SaveNicknameHistory(context.Context, string, string, profile.NicknameHistoryEntry) error {
	return nil
}

func (s *stubObservedRoomStore) ListNicknameHistory(context.Context, string, string, int) ([]profile.NicknameHistoryEntry, error) {
	return nil, nil
}

func (s *stubObservedRoomStore) ObserveRoom(_ context.Context, roomID string) error {
	s.rooms = append(s.rooms, roomID)

	return s.err
}
