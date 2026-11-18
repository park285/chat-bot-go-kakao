package profile

import (
	"errors"
	"slices"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile/designated"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

const nickSearchMessageTemplates = `
bot:
  nicksearch:
    lookup_failed: "닉 검색 중 오류가 발생했습니다."
    not_found: "일치하는 유저를 찾지 못했습니다."
`

func newNickSearchTestMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	messages, err := messageprovider.NewFromYAML(nickSearchMessageTemplates)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	return messages
}

func TestHandleNickSearchCommandSearchErrorIsLookupFailedNotNotFound(t *testing.T) {
	t.Parallel()

	stub := &stubProfileLookup{
		members:   []NicknameMember{{UserID: "111", Nickname: testCurrentNick}},
		searchErr: errors.New("iris unavailable"),
	}
	runtime := &stubReplyRuntime{}
	messages := newNickSearchTestMessages(t)
	ctrl := Controller{Deps: Deps{
		ProfileLookup:   stub,
		Runtime:         runtime,
		Messages:        messages,
		DesignatedNames: map[string]map[string]string{},
	}}

	ctrl.HandleNickSearchCommand(t.Context(), &types.MessageContext{RoomID: testRoomID}, parse.ParsedCommand{Prompt: testPastNickname})

	lookupFailed := messages.Get("bot.nicksearch.lookup_failed")
	notFound := messages.Get("bot.nicksearch.not_found")

	if len(runtime.messages) != 1 {
		t.Fatalf("messages = %#v, want exactly 1 reply", runtime.messages)
	}

	if runtime.messages[0] == notFound {
		t.Fatal("search error collapsed into not_found; fail-closed requires lookup_failed")
	}

	if runtime.messages[0] != lookupFailed {
		t.Fatalf("messages[0] = %q, want lookup_failed %q", runtime.messages[0], lookupFailed)
	}
}

func TestConfirmedCurrentNicknameFromHistoryIgnoresOldOnlyLatest(t *testing.T) {
	t.Parallel()

	oldOnlyLatest := []NicknameHistoryEntry{
		{OldNickname: testPastNickname, NewNickname: "", Timestamp: 200},
		{OldNickname: "더과거", NewNickname: testPastNickname, Timestamp: 100},
	}
	if got := confirmedCurrentNicknameFromHistory(oldOnlyLatest); got != "" {
		t.Fatalf("confirmedCurrentNicknameFromHistory(old-only latest) = %q, want empty", got)
	}

	withCurrent := []NicknameHistoryEntry{
		{OldNickname: testPastNickname, NewNickname: testCurrentNick, Timestamp: 200},
	}
	if got := confirmedCurrentNicknameFromHistory(withCurrent); got != testCurrentNick {
		t.Fatalf("confirmedCurrentNicknameFromHistory = %q, want 현재닉", got)
	}

	if got := confirmedCurrentNicknameFromHistory(nil); got != "" {
		t.Fatalf("confirmedCurrentNicknameFromHistory(nil) = %q, want empty", got)
	}
}

func TestResolveNickSearchCurrentNicknamesIgnoresMissingMatch(t *testing.T) {
	t.Parallel()

	match := &NickSearchMatch{UserID: "present"}
	matchByID := map[string]*NickSearchMatch{"present": match}

	resolveNickSearchCurrentNicknames(matchByID, []string{"missing", "present"}, map[string]string{"present": testCurrentNick})

	if match.CurrentNick != testCurrentNick {
		t.Fatalf("CurrentNick = %q, want %q", match.CurrentNick, testCurrentNick)
	}
}

func TestNickSearchSourceLabelOmitsPastWhenCurrent(t *testing.T) {
	t.Parallel()

	if got := nickSearchSourceLabel([]NickSearchSource{NickSearchSourceCurrent, NickSearchSourcePast}, testCurrentNick); got != "현재 닉" {
		t.Fatalf("label(current+past) = %q, want '현재 닉'", got)
	}

	if got := nickSearchSourceLabel([]NickSearchSource{NickSearchSourcePast}, testPastNickname); got != "이전 닉 '"+testPastNickname+"'" {
		t.Fatalf("label(past) = %q, want past label", got)
	}

	if got := nickSearchSourceLabel([]NickSearchSource{NickSearchSourceCurrent, NickSearchSourceDesignated}, "카푸치노"); got != "현재 닉, 고정닉 '카푸치노'" {
		t.Fatalf("label(current+designated) = %q", got)
	}
}

func TestCollectNickSearchMatchesFetchesMembersOnce(t *testing.T) {
	t.Parallel()

	stub := &stubProfileLookup{
		members: []NicknameMember{{UserID: "111", Nickname: testCurrentNick}},
		searchResults: []NicknameLookupResult{
			{UserID: "222", Nickname: "딴사람", History: []NicknameHistoryEntry{
				{OldNickname: testPastNickname, NewNickname: "딴사람", Timestamp: 100},
			}},
		},
	}
	ctrl := Controller{Deps: Deps{ProfileLookup: stub, DesignatedNames: map[string]map[string]string{}}}

	matches, ok := ctrl.collectNickSearchMatches(t.Context(), &types.MessageContext{RoomID: testRoomID}, testPastNickname)
	if !ok {
		t.Fatal("collectNickSearchMatches() ok = false, want true")
	}

	if len(matches) != 1 || matches[0].UserID != "222" || matches[0].CurrentNick != "딴사람" {
		t.Fatalf("matches = %#v, want user 222 with current 딴사람", matches)
	}

	if stub.listMembersCalls != 1 {
		t.Fatalf("ListMembers calls = %d, want 1", stub.listMembersCalls)
	}

	if stub.listByUserIDCalls != 0 {
		t.Fatalf("ListMembersByUserID calls = %d, want 0", stub.listByUserIDCalls)
	}
}

func TestCollectNickSearchMatchesDesignatedIsolatedByRoom(t *testing.T) {
	t.Parallel()

	ctrl := Controller{Deps: Deps{
		ProfileLookup: &stubProfileLookup{},
		DesignatedNames: map[string]map[string]string{
			testRoomID:  {"777": testDesignatedName},
			"otherroom": {"888": "남의방고정닉"},
		},
	}}

	matches, ok := ctrl.collectNickSearchMatches(t.Context(), &types.MessageContext{RoomID: testRoomID}, testDesignatedName)
	if !ok {
		t.Fatal("collectNickSearchMatches() ok = false, want true")
	}

	if len(matches) != 1 || matches[0].UserID != "777" {
		t.Fatalf("matches = %#v, want single user 777", matches)
	}

	leaked, ok := ctrl.collectNickSearchMatches(t.Context(), &types.MessageContext{RoomID: testRoomID}, "남의방고정닉")
	if !ok {
		t.Fatal("collectNickSearchMatches() ok = false, want true")
	}

	if len(leaked) != 0 {
		t.Fatalf("matches = %#v, want 0 — designated name from another room must not leak", leaked)
	}
}

func TestCollectNickSearchMatchesDesignatedIgnoresWhitespace(t *testing.T) {
	t.Parallel()

	designatedNames := map[string]map[string]string{
		testRoomID: {"777": "수달 본캐"},
	}
	designatedIndex, _ := designated.Build(designatedNames)

	ctrl := Controller{Deps: Deps{
		ProfileLookup:   &stubProfileLookup{},
		DesignatedNames: designatedNames,
		DesignatedIndex: designatedIndex,
	}}

	matches, ok := ctrl.collectNickSearchMatches(t.Context(), &types.MessageContext{RoomID: testRoomID}, "수달본캐")
	if !ok {
		t.Fatal("collectNickSearchMatches() ok = false, want true")
	}

	if len(matches) != 1 || matches[0].UserID != "777" || !slices.Contains(matches[0].Sources, NickSearchSourceDesignated) {
		t.Fatalf("matches = %#v, want single designated match for user 777", matches)
	}
}

func TestCollectNickSearchMatchesOldOnlyLatestLeavesCurrentUnknown(t *testing.T) {
	t.Parallel()

	stub := &stubProfileLookup{
		members: nil,
		searchResults: []NicknameLookupResult{
			{UserID: "222", History: []NicknameHistoryEntry{
				{OldNickname: testPastNickname, NewNickname: "", Timestamp: 200},
				{OldNickname: "더과거", NewNickname: testPastNickname, Timestamp: 100},
			}},
		},
	}
	ctrl := Controller{Deps: Deps{ProfileLookup: stub, DesignatedNames: map[string]map[string]string{}}}

	matches, ok := ctrl.collectNickSearchMatches(t.Context(), &types.MessageContext{RoomID: testRoomID}, testPastNickname)
	if !ok {
		t.Fatal("collectNickSearchMatches() ok = false, want true")
	}

	if len(matches) != 1 || matches[0].CurrentNick != "" {
		t.Fatalf("matches = %#v, want user 222 with empty CurrentNick", matches)
	}
}
