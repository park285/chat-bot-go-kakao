package profile

import (
	"context"
	"strconv"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

const (
	testConsecutiveChange = "하지만 3연속 바꾸기는"
	testFullNickname      = "배부른 춘식이"
	testWhy               = "왜 되냐"
	testRoomID            = "18219201472247343"
	testPastNickname      = "거쳐간닉"
	testCurrentNick       = "현재닉"
)

func TestIrisProfileLookupListsMembers(t *testing.T) {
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

	got, err := lookup.ListMembers(t.Context(), "18478615493603057")
	if err != nil {
		t.Fatalf("ListMembers() error = %v", err)
	}

	want := []NicknameMember{
		{UserID: "111", Nickname: nickname},
		{UserID: "222", Nickname: otherNickname},
		{UserID: "333", Nickname: nickname},
	}
	if len(got) != len(want) {
		t.Fatalf("ListMembers() = %#v, want %#v", got, want)
	}

	for i := range want {
		if got[i] != want[i] {
			t.Fatalf("ListMembers()[%d] = %#v, want %#v", i, got[i], want[i])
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
		firstPage = append(firstPage, nonMatchingNicknameRoomEvent(id, 999))
	}

	regressingPage := make([]iris.RoomEventRecord, 0, irisRoomEventsPageLimit)

	regressingPage = append(regressingPage, nicknameChangeRoomEvent(499, 123, "처음", "마지막", time.Date(2026, time.April, 24, 23, 36, 0, 0, nicknameHistoryTimeZone).Unix()))

	for range irisRoomEventsPageLimit - 1 {
		regressingPage = append(regressingPage, nonMatchingNicknameRoomEvent(498, 999))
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
		firstPage = append(firstPage, nonMatchingNicknameRoomEvent(id, 999))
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

func nonMatchingNicknameRoomEvent(id, userID int64) iris.RoomEventRecord {
	return iris.RoomEventRecord{
		ID:          id,
		ChatID:      18478615493603057,
		EventType:   iris.EventTypeMemberNicknameUpdated,
		UserID:      userID,
		Payload:     `{"type":"` + iris.EventTypeMemberNicknameUpdated + `","sourceLogId":` + strconv.FormatInt(id, 10) + `,"chatId":18478615493603057,"userId":` + strconv.FormatInt(userID, 10) + `,"previousDisplayName":"","currentDisplayName":"","createdAtMs":` + strconv.FormatInt(id*1000, 10) + `}`,
		CreatedAtMs: id * 1000,
	}
}

func TestControllerLookupNicknameHistoryUsesIrisAsSSOT(t *testing.T) {
	t.Parallel()

	irisHistory := []NicknameHistoryEntry{
		{OldNickname: "안영", NewNickname: testFullNickname, Timestamp: 2},
		{OldNickname: "그전", NewNickname: "안영", Timestamp: 1},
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

func TestControllerLookupNicknameHistoryAppliesRoomUserDisplayLimit(t *testing.T) {
	t.Parallel()

	lookup := &stubProfileLookup{history: []NicknameHistoryEntry{
		{OldNickname: "닉4", NewNickname: "닉5", Timestamp: 5},
	}}
	ctrl := Controller{Deps: Deps{
		ProfileLookup: lookup,
		NicknameHistoryDisplayLimits: map[string]map[string]int{
			testRoomID: {"5011091868391606111": 5},
		},
	}}

	if _, err := ctrl.lookupNicknameHistory(t.Context(), &messageContext{RoomID: testRoomID}, "5011091868391606111"); err != nil {
		t.Fatalf("lookupNicknameHistory() error = %v", err)
	}

	if lookup.lastHistoryLimit != 5 {
		t.Fatalf("ListNicknameHistory limit = %d, want 5", lookup.lastHistoryLimit)
	}

	if _, err := ctrl.lookupNicknameHistory(t.Context(), &messageContext{RoomID: testRoomID}, "other-user"); err != nil {
		t.Fatalf("lookupNicknameHistory(other) error = %v", err)
	}

	if lookup.lastHistoryLimit != defaultNicknameHistoryDisplayLimit {
		t.Fatalf("ListNicknameHistory other limit = %d, want %d (bounded default, CB-03a)", lookup.lastHistoryLimit, defaultNicknameHistoryDisplayLimit)
	}
}

func TestSearchNicknameByExactMatchesPastAndCurrentNicknames(t *testing.T) {
	t.Parallel()

	matchingResp := &iris.NicknameHistorySearchResponse{
		Complete: true,
		Matches: []iris.NicknameHistorySearchMatch{{
			UserID:         123,
			LatestNickname: testCurrentNick,
			History: []iris.NicknameHistoryEntry{
				{PreviousDisplayName: "초기닉", CurrentDisplayName: testPastNickname, CreatedAtMs: time.Date(2026, time.April, 24, 23, 34, 0, 0, nicknameHistoryTimeZone).UnixMilli()},
				{PreviousDisplayName: testPastNickname, CurrentDisplayName: testCurrentNick, CreatedAtMs: time.Date(2026, time.April, 24, 23, 35, 0, 0, nicknameHistoryTimeZone).UnixMilli()},
			},
		}},
	}
	client := &stubNicknameHistorySearchClient{
		respByName: map[string]*iris.NicknameHistorySearchResponse{
			testPastNickname: matchingResp,
			testCurrentNick:  matchingResp,
			"초기닉":            matchingResp,
			"없는닉":            {Complete: true},
		},
	}
	lookup := NewIrisProfileLookup(client).(*irisProfileLookup)

	// 과거 닉으로도 매칭되어야 한다 (이전 동작은 latest만 매칭해 0건이었음).
	past, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testPastNickname)
	if err != nil {
		t.Fatalf("SearchNicknameByExact(past) error = %v", err)
	}

	if len(past) != 1 || past[0].UserID != "123" || past[0].Nickname != testCurrentNick {
		t.Fatalf("SearchNicknameByExact(past) = %#v, want user 123 with current 현재닉", past)
	}

	// 현재 닉으로도 매칭된다.
	current, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testCurrentNick)
	if err != nil {
		t.Fatalf("SearchNicknameByExact(current) error = %v", err)
	}

	if len(current) != 1 || current[0].UserID != "123" {
		t.Fatalf("SearchNicknameByExact(current) = %#v, want user 123", current)
	}

	// 최초 닉(초기닉)도 이력에 남아 있으므로 매칭된다.
	initial, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", "초기닉")
	if err != nil {
		t.Fatalf("SearchNicknameByExact(initial) error = %v", err)
	}

	if len(initial) != 1 || initial[0].UserID != "123" {
		t.Fatalf("SearchNicknameByExact(initial) = %#v, want user 123", initial)
	}

	// 어디에도 없는 닉은 매칭되지 않는다.
	none, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", "없는닉")
	if err != nil {
		t.Fatalf("SearchNicknameByExact(none) error = %v", err)
	}

	if len(none) != 0 {
		t.Fatalf("SearchNicknameByExact(none) = %#v, want none", none)
	}
}

type stubProfileLookup struct {
	history            []NicknameHistoryEntry
	members            []NicknameMember
	membersByUserID    []NicknameMember
	searchResults      []NicknameLookupResult
	searchErr          error
	listMembersCalls   int
	listByUserIDCalls  int
	lastHistoryLimit   int
	historyLookupUsers []string
}

func (s *stubProfileLookup) LookupProfileImages(context.Context, string, string) ([]string, error) {
	return nil, nil
}

func (s *stubProfileLookup) ListMembers(context.Context, string) ([]NicknameMember, error) {
	s.listMembersCalls++

	return append([]NicknameMember(nil), s.members...), nil
}

func (s *stubProfileLookup) ListMembersByUserID(context.Context, string, []string) ([]NicknameMember, error) {
	s.listByUserIDCalls++

	return append([]NicknameMember(nil), s.membersByUserID...), nil
}

func (s *stubProfileLookup) ListNicknameHistory(_ context.Context, _, userID string, limit int) ([]chatstats.NicknameHistoryEntry, error) {
	s.lastHistoryLimit = limit
	s.historyLookupUsers = append(s.historyLookupUsers, userID)

	return append([]NicknameHistoryEntry(nil), s.history...), nil
}

func (s *stubProfileLookup) SearchNicknameByExact(context.Context, string, string) ([]NicknameLookupResult, error) {
	if s.searchErr != nil {
		return nil, s.searchErr
	}

	return append([]NicknameLookupResult(nil), s.searchResults...), nil
}
