package profile

import (
	"context"
	"strconv"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	testConsecutiveChange = "하지만 3연속 바꾸기는"
	testFullNickname      = "배부른 춘식이"
	testWhy               = "왜 되냐"
	testRoomID            = "18219201472247343"
	testPastNickname      = "거쳐간닉"
	testCurrentNick       = "현재닉"
	testInitialNick       = "초기닉"
	testMissingNick       = "없는닉"
)

func TestIrisProfileLookupListsMembers(t *testing.T) {
	t.Parallel()

	nickname := testConsecutiveChange
	otherNickname := "다른 닉네임"
	lookup := requireIrisProfileLookup(t, &stubIrisRoomClient{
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
	lookup := requireIrisProfileLookup(t, client)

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
	lookup := requireIrisProfileLookup(t, client)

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
	lookup := requireIrisProfileLookup(t, client)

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
	lookup := requireIrisProfileLookup(t, client)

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

	irisHistory := []chatstats.NicknameHistoryEntry{
		{OldNickname: "안영", NewNickname: testFullNickname, Timestamp: 2},
		{OldNickname: "그전", NewNickname: "안영", Timestamp: 1},
	}
	ctrl := Controller{Deps: Deps{
		ProfileLookup: &stubProfileLookup{history: irisHistory},
	}}

	got, err := ctrl.lookupNicknameHistory(t.Context(), &types.MessageContext{RoomID: testRoomID}, "user-1")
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

	irisHistory := []chatstats.NicknameHistoryEntry{
		{OldNickname: "안영", NewNickname: testFullNickname, Timestamp: 2},
	}
	ctrl := Controller{Deps: Deps{
		ProfileLookup: &stubProfileLookup{history: irisHistory},
	}}

	got, err := ctrl.lookupNicknameHistory(t.Context(), &types.MessageContext{RoomID: testRoomID}, "user-1")
	if err != nil {
		t.Fatalf("lookupNicknameHistory() error = %v", err)
	}

	if len(got) != len(irisHistory) {
		t.Fatalf("lookupNicknameHistory() = %#v, want Iris history %#v", got, irisHistory)
	}
}

func TestControllerLookupNicknameHistoryAppliesRoomUserDisplayLimit(t *testing.T) {
	t.Parallel()

	lookup := &stubProfileLookup{history: []chatstats.NicknameHistoryEntry{
		{OldNickname: "닉4", NewNickname: "닉5", Timestamp: 5},
	}}
	ctrl := Controller{Deps: Deps{
		ProfileLookup: lookup,
		NicknameHistoryDisplayLimits: map[string]map[string]int{
			testRoomID: {"5011091868391606111": 5},
		},
	}}

	if _, err := ctrl.lookupNicknameHistory(t.Context(), &types.MessageContext{RoomID: testRoomID}, "5011091868391606111"); err != nil {
		t.Fatalf("lookupNicknameHistory() error = %v", err)
	}

	if lookup.lastHistoryLimit != 5 {
		t.Fatalf("ListNicknameHistory limit = %d, want 5", lookup.lastHistoryLimit)
	}

	if _, err := ctrl.lookupNicknameHistory(t.Context(), &types.MessageContext{RoomID: testRoomID}, "other-user"); err != nil {
		t.Fatalf("lookupNicknameHistory(other) error = %v", err)
	}

	if lookup.lastHistoryLimit != defaultNicknameHistoryDisplayLimit {
		t.Fatalf("ListNicknameHistory other limit = %d, want %d (bounded default, CB-03a)", lookup.lastHistoryLimit, defaultNicknameHistoryDisplayLimit)
	}
}

type stubProfileLookup struct {
	history            []chatstats.NicknameHistoryEntry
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

	return append([]chatstats.NicknameHistoryEntry(nil), s.history...), nil
}

func (s *stubProfileLookup) SearchNicknameByExact(context.Context, string, string) ([]NicknameLookupResult, error) {
	if s.searchErr != nil {
		return nil, s.searchErr
	}

	return append([]NicknameLookupResult(nil), s.searchResults...), nil
}
