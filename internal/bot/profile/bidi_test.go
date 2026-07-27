package profile

import (
	"context"
	"strings"
	"testing"
	"unicode"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestNicknameRenderersStripBidiControlsAndUsePlaceholders(t *testing.T) {
	const bidi = "\u202e"

	who := renderWhoNicknameHistoryMessages([]NicknameLookupResult{{
		UserID: "1", Nickname: bidi, History: []chatstats.NicknameHistoryEntry{{OldNickname: bidi, NewNickname: "새" + bidi + "닉"}},
	}}, map[string]string{"1": "고" + bidi + "정"})[0]
	nickSearch := renderNickSearchMessage("과"+bidi+"거", []NickSearchMatch{{
		UserID: "1", CurrentNick: bidi, Sources: []NickSearchSource{NickSearchSourcePast},
	}}, map[string]string{"1": "고" + bidi + "정"})
	designatedList := renderDesignatedList(map[string]string{"1": bidi}, map[string]string{"1": bidi})
	designatedSearch := renderDesignatedSearch("고"+bidi+"정", []string{"1"}, map[string]string{"1": bidi})

	for name, rendered := range map[string]string{
		"who": who, "nicksearch": nickSearch, "designated list": designatedList, "designated search": designatedSearch,
	} {
		assertNoBidiControls(t, name, rendered)
	}

	for _, want := range []string{"대상: 멘션 대상", "(이전 없음)", "새닉", "고정닉 : [고정]"} {
		if !strings.Contains(who, want) {
			t.Fatalf("who = %q, want %q", who, want)
		}
	}

	if !strings.Contains(nickSearch, "(현재 닉 불명)") || !strings.Contains(designatedList, "(이름 없음)") || !strings.Contains(designatedSearch, "(현재 닉 불명)") {
		t.Fatalf("controls-only placeholders missing: nicksearch=%q list=%q search=%q", nickSearch, designatedList, designatedSearch)
	}
}

func TestDesignatedVisibleDuplicateIsOmittedAfterSanitization(t *testing.T) {
	if got := DesignatedNameLine("1", "카푸", map[string]string{"1": "카\u202e푸"}); got != "" {
		t.Fatalf("DesignatedNameLine() = %q, want visible duplicate omitted", got)
	}

	got := renderDesignatedList(map[string]string{"1": "카\u202e푸"}, map[string]string{"1": "카푸"})
	if strings.Contains(got, "현재:") {
		t.Fatalf("renderDesignatedList() = %q, want visible duplicate omitted", got)
	}
}

func TestNickSearchSortTreatsControlsOnlyNicknameAsMissing(t *testing.T) {
	matches := []NickSearchMatch{
		{UserID: "controls", CurrentNick: "\u202e"},
		{UserID: "visible", CurrentNick: "카푸"},
	}

	sortNickSearchMatches(matches)

	if matches[0].UserID != "visible" {
		t.Fatalf("first match = %q, want visible nickname first", matches[0].UserID)
	}
}

type bidiQueryLookup struct {
	stubProfileLookup

	query string
}

func (lookup *bidiQueryLookup) SearchNicknameByExact(_ context.Context, _, query string) ([]NicknameLookupResult, error) {
	lookup.query = query

	return []NicknameLookupResult{{UserID: "1"}}, nil
}

func TestNickSearchPreservesRawExactQueryButSanitizesReply(t *testing.T) {
	const query = "과\u202e거"

	lookup := &bidiQueryLookup{stubProfileLookup: stubProfileLookup{members: []NicknameMember{{UserID: "1", Nickname: "현재"}}}}
	runtime := &stubReplyRuntime{}
	controller := Controller{Deps: Deps{
		ProfileLookup: lookup, Runtime: runtime, Messages: newNickSearchTestMessages(t), DesignatedNames: map[string]map[string]string{},
	}}

	controller.HandleNickSearchCommand(t.Context(), &types.MessageContext{RoomID: testRoomID}, parse.ParsedCommand{Prompt: query})

	if lookup.query != query {
		t.Fatalf("SearchNicknameByExact query = %q, want raw %q", lookup.query, query)
	}

	if len(runtime.messages) != 1 {
		t.Fatalf("messages = %#v, want one", runtime.messages)
	}

	assertNoBidiControls(t, "reply", runtime.messages[0])
}

func assertNoBidiControls(t *testing.T, name, value string) {
	t.Helper()

	for _, character := range value {
		if unicode.Is(unicode.Bidi_Control, character) {
			t.Fatalf("%s contains Bidi_Control %U: %q", name, character, value)
		}
	}
}
