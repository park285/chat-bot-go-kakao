package profile

import (
	"errors"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestListNicknameHistoryUsesLedgerBackedByTypeAPIFetchAll(t *testing.T) {
	t.Parallel()

	client := &stubIrisRoomClient{
		events: []iris.RoomEventRecord{
			nicknameChangeRoomEvent(1, testInitialNick, testCurrentNick, time.Date(2026, time.April, 24, 23, 34, 0, 0, types.KSTZone).Unix()),
		},
	}
	lookup := requireIrisProfileLookup(t, client)

	if _, err := lookup.ListNicknameHistory(t.Context(), "18478615493603057", "123", 0); err != nil {
		t.Fatalf("ListNicknameHistory() error = %v", err)
	}

	assertByTypeOnlyForNicknameUpdated(t, client)
}

func TestListNicknameHistoryUsesLedgerBackedByTypeAPIBounded(t *testing.T) {
	t.Parallel()

	client := &stubIrisRoomClient{
		events: []iris.RoomEventRecord{
			nicknameChangeRoomEvent(1, testInitialNick, testCurrentNick, time.Date(2026, time.April, 24, 23, 34, 0, 0, types.KSTZone).Unix()),
		},
	}
	lookup := requireIrisProfileLookup(t, client)

	if _, err := lookup.ListNicknameHistory(t.Context(), "18478615493603057", "123", 5); err != nil {
		t.Fatalf("ListNicknameHistory() error = %v", err)
	}

	if client.latestCalls != 1 {
		t.Fatalf("latest nickname history calls = %d, want 1", client.latestCalls)
	}

	if client.latestUserID != 123 {
		t.Fatalf("latest userID = %d, want 123", client.latestUserID)
	}

	if client.latestEventType != iris.EventTypeMemberNicknameUpdated {
		t.Fatalf("latest eventType = %q, want %q", client.latestEventType, iris.EventTypeMemberNicknameUpdated)
	}

	if client.latestLimit != 5 {
		t.Fatalf("latest limit = %d, want 5", client.latestLimit)
	}

	if len(client.byTypeEventType) != 0 {
		t.Fatalf("bounded nickname history used GetRoomEventsByType = %#v, want latest user/type API", client.byTypeEventType)
	}
}

func TestSearchNicknameByExactDoesNotUseLegacyEventScan(t *testing.T) {
	t.Parallel()

	client := &stubIrisRoomClient{
		events: []iris.RoomEventRecord{
			nicknameChangeRoomEvent(1, testInitialNick, testCurrentNick, time.Date(2026, time.April, 24, 23, 34, 0, 0, types.KSTZone).Unix()),
		},
	}
	lookup := requireConcreteIrisProfileLookup(t, client)

	if _, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testCurrentNick); !errors.Is(err, ErrProfileLookupUnavailable) {
		t.Fatalf("SearchNicknameByExact() error = %v, want ErrProfileLookupUnavailable", err)
	}

	if len(client.byTypeEventType) != 0 {
		t.Fatalf("SearchNicknameByExact used legacy GetRoomEventsByType fallback: %#v", client.byTypeEventType)
	}
}

func assertByTypeOnlyForNicknameUpdated(t *testing.T, client *stubIrisRoomClient) {
	t.Helper()

	if client.genericCalls != 0 {
		t.Fatalf("nickname history used generic GetRoomEvents %d time(s); want 0", client.genericCalls)
	}

	if len(client.byTypeEventType) == 0 {
		t.Fatalf("nickname history never called GetRoomEventsByType; want at least one call with eventType=%q", iris.EventTypeMemberNicknameUpdated)
	}

	for i, eventType := range client.byTypeEventType {
		if eventType != iris.EventTypeMemberNicknameUpdated {
			t.Fatalf("GetRoomEventsByType call[%d] eventType = %q, want %q", i, eventType, iris.EventTypeMemberNicknameUpdated)
		}
	}
}
