package profile

import (
	"context"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"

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
