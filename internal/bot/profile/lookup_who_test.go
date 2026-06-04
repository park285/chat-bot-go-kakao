package profile

import (
	"context"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

const (
	testConsecutiveChange = "하지만 3연속 바꾸기는"
	testFullNickname      = "배부른 춘식이"
	testWhy               = "왜 되냐"
)

func TestIrisProfileLookupListsMembersByNickname(t *testing.T) {
	t.Parallel()

	nickname := testConsecutiveChange
	otherNickname := "다른 닉네임"
	lookup := NewIrisProfileLookup(&stubIrisRoomClient{
		members: &iris.MemberListResponse{
			Members: []iris.MemberInfo{
				{UserID: 111, Nickname: &nickname},
				{UserID: 222, Nickname: &otherNickname},
				{UserID: 333, Nickname: &nickname},
			},
		},
	})

	got, err := lookup.ListMembersByNickname(t.Context(), "18478615493603057", nickname)
	if err != nil {
		t.Fatalf("ListMembersByNickname() error = %v", err)
	}

	want := []NicknameMember{
		{UserID: "111", Nickname: nickname},
		{UserID: "333", Nickname: nickname},
	}
	if len(got) != len(want) {
		t.Fatalf("ListMembersByNickname() = %#v, want %#v", got, want)
	}

	for i := range want {
		if got[i] != want[i] {
			t.Fatalf("ListMembersByNickname()[%d] = %#v, want %#v", i, got[i], want[i])
		}
	}
}

func TestIrisProfileLookupListNicknameHistoryZeroLimitKeepsAllReturnedEvents(t *testing.T) {
	t.Parallel()

	oldA, newA := testWhy, testConsecutiveChange
	oldB, newB := "왜됨", testWhy
	oldC, newC := "그전", "왜됨"
	client := &stubIrisRoomClient{
		events: []iris.RoomEventRecord{
			nicknameChangeRoomEvent(1, 123, oldA, newA, time.Date(2026, time.April, 24, 23, 36, 0, 0, nicknameHistoryTimeZone).Unix()),
			nicknameChangeRoomEvent(2, 123, oldB, newB, time.Date(2026, time.April, 24, 23, 35, 0, 0, nicknameHistoryTimeZone).Unix()),
			nicknameChangeRoomEvent(3, 123, oldC, newC, time.Date(2026, time.April, 24, 23, 34, 0, 0, nicknameHistoryTimeZone).Unix()),
		},
	}
	lookup := NewIrisProfileLookup(client)

	got, err := lookup.ListNicknameHistory(t.Context(), "18478615493603057", "123", 0)
	if err != nil {
		t.Fatalf("ListNicknameHistory() error = %v", err)
	}

	if client.eventLimit != irisRoomEventsPageLimit {
		t.Fatalf("GetRoomEvents limit = %d, want %d", client.eventLimit, irisRoomEventsPageLimit)
	}

	if len(got) != 3 {
		t.Fatalf("ListNicknameHistory() len = %d, want 3 (%#v)", len(got), got)
	}
}

func TestIrisProfileLookupListNicknameHistoryZeroLimitHandlesServerClamp(t *testing.T) {
	t.Parallel()

	firstPage := make([]iris.RoomEventRecord, 0, irisRoomEventsPageLimit)
	for id := int64(1); id <= int64(irisRoomEventsPageLimit); id++ {
		firstPage = append(firstPage, nicknameChangeRoomEvent(id, 123, "이전", "중간", time.Date(2026, time.April, 24, 23, 34, 0, 0, nicknameHistoryTimeZone).Unix()+id))
	}

	secondPage := make([]iris.RoomEventRecord, 0, 100)

	for id := int64(irisRoomEventsPageLimit + 1); id <= int64(irisRoomEventsPageLimit+100); id++ {
		secondPage = append(secondPage, nicknameChangeRoomEvent(id, 123, "중간", "이후", time.Date(2026, time.April, 24, 23, 34, 0, 0, nicknameHistoryTimeZone).Unix()+id))
	}

	client := &stubIrisRoomClient{
		eventPages: map[int64][]iris.RoomEventRecord{
			0:                              firstPage,
			int64(irisRoomEventsPageLimit): secondPage,
		},
	}
	lookup := NewIrisProfileLookup(client)

	got, err := lookup.ListNicknameHistory(t.Context(), "18478615493603057", "123", 0)
	if err != nil {
		t.Fatalf("ListNicknameHistory() error = %v", err)
	}

	if len(got) != irisRoomEventsPageLimit+100 {
		t.Fatalf("ListNicknameHistory() len = %d, want %d", len(got), irisRoomEventsPageLimit+100)
	}

	wantAfter := []int64{0, int64(irisRoomEventsPageLimit)}
	if len(client.eventAfter) != len(wantAfter) {
		t.Fatalf("GetRoomEvents after calls = %#v, want %#v", client.eventAfter, wantAfter)
	}

	for i := range wantAfter {
		if client.eventAfter[i] != wantAfter[i] {
			t.Fatalf("GetRoomEvents after calls = %#v, want %#v", client.eventAfter, wantAfter)
		}
	}
}

func TestIrisProfileLookupFetchAllStopsOnNonAdvancingPageID(t *testing.T) {
	t.Parallel()

	firstPage := make([]iris.RoomEventRecord, 0, irisRoomEventsPageLimit)
	for id := int64(1); id <= int64(irisRoomEventsPageLimit); id++ {
		firstPage = append(firstPage, iris.RoomEventRecord{ID: id, ChatID: 18478615493603057, EventType: "member_event", UserID: 999, Payload: "{}", CreatedAt: id})
	}

	regressingPage := make([]iris.RoomEventRecord, 0, irisRoomEventsPageLimit)

	regressingPage = append(regressingPage, nicknameChangeRoomEvent(499, 123, "처음", "마지막", time.Date(2026, time.April, 24, 23, 36, 0, 0, nicknameHistoryTimeZone).Unix()))

	for range irisRoomEventsPageLimit - 1 {
		regressingPage = append(regressingPage, iris.RoomEventRecord{
			ID:        498,
			ChatID:    18478615493603057,
			EventType: "member_event",
			UserID:    999,
			Payload:   "{}",
			CreatedAt: 498,
		})
	}

	client := &stubIrisRoomClient{
		eventPages: map[int64][]iris.RoomEventRecord{
			0:                              firstPage,
			int64(irisRoomEventsPageLimit): regressingPage,
		},
	}
	lookup := NewIrisProfileLookup(client)

	got, err := lookup.ListNicknameHistory(t.Context(), "18478615493603057", "123", 0)
	if err != nil {
		t.Fatalf("ListNicknameHistory() error = %v", err)
	}

	if len(got) != 1 {
		t.Fatalf("ListNicknameHistory() len = %d, want 1 (%#v)", len(got), got)
	}

	if len(client.eventAfter) != 2 {
		t.Fatalf("GetRoomEvents after calls = %#v, want two calls", client.eventAfter)
	}
}

func TestIrisProfileLookupListNicknameHistoryZeroLimitPaginatesAllEvents(t *testing.T) {
	t.Parallel()

	firstPage := make([]iris.RoomEventRecord, 0, irisRoomEventsPageLimit)

	firstPage = append(firstPage,
		nicknameChangeRoomEvent(1, 123, "처음", "중간", time.Date(2026, time.April, 24, 23, 34, 0, 0, nicknameHistoryTimeZone).Unix()),
		nicknameChangeRoomEvent(2, 123, "중간", "다음", time.Date(2026, time.April, 24, 23, 35, 0, 0, nicknameHistoryTimeZone).Unix()),
	)

	for id := int64(3); id <= int64(irisRoomEventsPageLimit); id++ {
		firstPage = append(firstPage, iris.RoomEventRecord{
			ID:        id,
			ChatID:    18478615493603057,
			EventType: "member_event",
			UserID:    999,
			Payload:   "{}",
			CreatedAt: id,
		})
	}

	client := &stubIrisRoomClient{
		eventPages: map[int64][]iris.RoomEventRecord{
			0: firstPage,
			int64(irisRoomEventsPageLimit): {
				nicknameChangeRoomEvent(int64(irisRoomEventsPageLimit+1), 123, "다음", "마지막", time.Date(2026, time.April, 24, 23, 36, 0, 0, nicknameHistoryTimeZone).Unix()),
			},
		},
	}
	lookup := NewIrisProfileLookup(client)

	got, err := lookup.ListNicknameHistory(t.Context(), "18478615493603057", "123", 0)
	if err != nil {
		t.Fatalf("ListNicknameHistory() error = %v", err)
	}

	if len(got) != 3 {
		t.Fatalf("ListNicknameHistory() len = %d, want 3 (%#v)", len(got), got)
	}

	wantAfter := []int64{0, int64(irisRoomEventsPageLimit)}
	if len(client.eventAfter) != len(wantAfter) {
		t.Fatalf("GetRoomEvents after calls = %#v, want %#v", client.eventAfter, wantAfter)
	}

	for i := range wantAfter {
		if client.eventAfter[i] != wantAfter[i] {
			t.Fatalf("GetRoomEvents after calls = %#v, want %#v", client.eventAfter, wantAfter)
		}
	}
}

func TestControllerLookupNicknameHistoryUsesIrisAsSSOTEvenWhenLocalStoreExists(t *testing.T) {
	t.Parallel()

	irisHistory := []NicknameHistoryEntry{
		{OldNickname: "안영", NewNickname: testFullNickname, Timestamp: 2},
		{OldNickname: "그전", NewNickname: "안영", Timestamp: 1},
	}
	localStore := &stubNicknameHistoryStore{}
	ctrl := Controller{Deps: Deps{
		NicknameHistoryCache: localStore,
		ProfileLookup:        &stubProfileLookup{history: irisHistory},
	}}

	got, err := ctrl.lookupNicknameHistory(t.Context(), &messageContext{RoomID: testRoomID}, "user-1")
	if err != nil {
		t.Fatalf("lookupNicknameHistory() error = %v", err)
	}

	if len(got) != len(irisHistory) {
		t.Fatalf("lookupNicknameHistory() = %#v, want Iris history %#v", got, irisHistory)
	}

	for i := range irisHistory {
		if got[i] != irisHistory[i] {
			t.Fatalf("lookupNicknameHistory()[%d] = %#v, want %#v", i, got[i], irisHistory[i])
		}
	}
}

func TestControllerLookupNicknameHistoryUsesIrisWhenLocalStoreIsMissing(t *testing.T) {
	t.Parallel()

	irisHistory := []NicknameHistoryEntry{
		{OldNickname: "안영", NewNickname: testFullNickname, Timestamp: 2},
	}
	ctrl := Controller{Deps: Deps{
		ProfileLookup: &stubProfileLookup{history: irisHistory},
	}}

	got, err := ctrl.lookupNicknameHistory(t.Context(), &messageContext{RoomID: testRoomID}, "user-1")
	if err != nil {
		t.Fatalf("lookupNicknameHistory() error = %v", err)
	}

	if len(got) != len(irisHistory) {
		t.Fatalf("lookupNicknameHistory() = %#v, want Iris history %#v", got, irisHistory)
	}
}

func TestIrisProfileLookupListNicknameHistoriesByNicknameMatchesOnlyLatestNickname(t *testing.T) {
	t.Parallel()

	client := &stubIrisRoomClient{
		events: []iris.RoomEventRecord{
			nicknameChangeRoomEvent(1, 123, "초기닉", "거쳐간닉", time.Date(2026, time.April, 24, 23, 34, 0, 0, nicknameHistoryTimeZone).Unix()),
			nicknameChangeRoomEvent(2, 123, "거쳐간닉", "현재닉", time.Date(2026, time.April, 24, 23, 35, 0, 0, nicknameHistoryTimeZone).Unix()),
		},
	}
	lookup := NewIrisProfileLookup(client).(*irisProfileLookup)

	past, err := lookup.listNicknameHistoriesByNickname(t.Context(), "18478615493603057", "거쳐간닉", 0)
	if err != nil {
		t.Fatalf("listNicknameHistoriesByNickname(past) error = %v", err)
	}

	if len(past) != 0 {
		t.Fatalf("listNicknameHistoriesByNickname(past) = %#v, want none", past)
	}

	current, err := lookup.listNicknameHistoriesByNickname(t.Context(), "18478615493603057", "현재닉", 0)
	if err != nil {
		t.Fatalf("listNicknameHistoriesByNickname(current) error = %v", err)
	}

	if len(current) != 1 || current[0].UserID != "123" {
		t.Fatalf("listNicknameHistoriesByNickname(current) = %#v, want user 123", current)
	}
}

type stubNicknameHistoryStore struct {
	history []NicknameHistoryEntry
	err     error
}

func (s *stubNicknameHistoryStore) SaveNicknameHistory(context.Context, string, string, NicknameHistoryEntry) error {
	return nil
}

func (s *stubNicknameHistoryStore) ListNicknameHistory(context.Context, string, string, int) ([]NicknameHistoryEntry, error) {
	return append([]NicknameHistoryEntry(nil), s.history...), s.err
}

type stubProfileLookup struct {
	history []NicknameHistoryEntry
}

func (s *stubProfileLookup) LookupProfileImages(context.Context, string, string) ([]string, error) {
	return nil, nil
}

func (s *stubProfileLookup) ListMembersByNickname(context.Context, string, string) ([]NicknameMember, error) {
	return nil, nil
}

func (s *stubProfileLookup) ListMembersByUserID(context.Context, string, []string) ([]NicknameMember, error) {
	return nil, nil
}

func (s *stubProfileLookup) ListNicknameHistory(context.Context, string, string, int) ([]chatstats.NicknameHistoryEntry, error) {
	return append([]NicknameHistoryEntry(nil), s.history...), nil
}
