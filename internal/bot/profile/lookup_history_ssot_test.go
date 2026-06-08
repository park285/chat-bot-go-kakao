package profile

import (
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"
)

func TestListNicknameHistoryUsesLedgerBackedByTypeAPIFetchAll(t *testing.T) {
	t.Parallel()

	client := &stubIrisRoomClient{
		events: []iris.RoomEventRecord{
			nicknameChangeRoomEvent(1, 123, "초기닉", "현재닉", time.Date(2026, time.April, 24, 23, 34, 0, 0, nicknameHistoryTimeZone).Unix()),
		},
	}
	lookup := NewIrisProfileLookup(client)

	if _, err := lookup.ListNicknameHistory(t.Context(), "18478615493603057", "123", 0); err != nil {
		t.Fatalf("ListNicknameHistory() error = %v", err)
	}

	assertByTypeOnlyForNicknameUpdated(t, client)
}

func TestListNicknameHistoryUsesLedgerBackedByTypeAPIBounded(t *testing.T) {
	t.Parallel()

	client := &stubIrisRoomClient{
		events: []iris.RoomEventRecord{
			nicknameChangeRoomEvent(1, 123, "초기닉", "현재닉", time.Date(2026, time.April, 24, 23, 34, 0, 0, nicknameHistoryTimeZone).Unix()),
		},
	}
	lookup := NewIrisProfileLookup(client)

	if _, err := lookup.ListNicknameHistory(t.Context(), "18478615493603057", "123", 5); err != nil {
		t.Fatalf("ListNicknameHistory() error = %v", err)
	}

	assertByTypeOnlyForNicknameUpdated(t, client)
}

func TestListNicknameHistoriesByNicknameUsesLedgerBackedByTypeAPI(t *testing.T) {
	t.Parallel()

	client := &stubIrisRoomClient{
		events: []iris.RoomEventRecord{
			nicknameChangeRoomEvent(1, 123, "초기닉", "현재닉", time.Date(2026, time.April, 24, 23, 34, 0, 0, nicknameHistoryTimeZone).Unix()),
		},
	}
	lookup := NewIrisProfileLookup(client).(*irisProfileLookup)

	if _, err := lookup.listNicknameHistoriesByNickname(t.Context(), "18478615493603057", "현재닉", 0); err != nil {
		t.Fatalf("listNicknameHistoriesByNickname() error = %v", err)
	}

	assertByTypeOnlyForNicknameUpdated(t, client)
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
