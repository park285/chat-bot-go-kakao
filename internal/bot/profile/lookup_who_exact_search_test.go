package profile

import (
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v3/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestSearchNicknameByExactMatchesPastAndCurrentNicknames(t *testing.T) {
	t.Parallel()

	matchingResp := &iris.NicknameHistorySearchResponse{
		Complete: true,
		Matches: []iris.NicknameHistorySearchMatch{{
			UserID:         123,
			LatestNickname: testCurrentNick,
			History: []iris.NicknameHistoryEntry{
				{PreviousDisplayName: testInitialNick, CurrentDisplayName: testPastNickname, CreatedAtMs: time.Date(2026, time.April, 24, 23, 34, 0, 0, types.KSTZone).UnixMilli()},
				{PreviousDisplayName: testPastNickname, CurrentDisplayName: testCurrentNick, CreatedAtMs: time.Date(2026, time.April, 24, 23, 35, 0, 0, types.KSTZone).UnixMilli()},
			},
		}},
	}
	client := &stubNicknameHistorySearchClient{
		respByName: map[string]*iris.NicknameHistorySearchResponse{
			testPastNickname: matchingResp,
			testCurrentNick:  matchingResp,
			testInitialNick:  matchingResp,
			testMissingNick:  {Complete: true},
		},
	}
	lookup := requireConcreteIrisProfileLookup(t, client)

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
	initial, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testInitialNick)
	if err != nil {
		t.Fatalf("SearchNicknameByExact(initial) error = %v", err)
	}

	if len(initial) != 1 || initial[0].UserID != "123" {
		t.Fatalf("SearchNicknameByExact(initial) = %#v, want user 123", initial)
	}

	// 어디에도 없는 닉은 매칭되지 않는다.
	none, err := lookup.SearchNicknameByExact(t.Context(), "18478615493603057", testMissingNick)
	if err != nil {
		t.Fatalf("SearchNicknameByExact(none) error = %v", err)
	}

	if len(none) != 0 {
		t.Fatalf("SearchNicknameByExact(none) = %#v, want none", none)
	}
}
