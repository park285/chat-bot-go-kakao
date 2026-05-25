package profile

import (
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"
)

const (
	testConsecutiveChange = "하지만 3연속 바꾸기는"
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

	if client.eventLimit < 1000 {
		t.Fatalf("GetRoomEvents limit = %d, want at least 1000 for full history", client.eventLimit)
	}

	if len(got) != 3 {
		t.Fatalf("ListNicknameHistory() len = %d, want 3 (%#v)", len(got), got)
	}
}

func TestIrisProfileLookupListNicknameHistoryZeroLimitPaginatesAllEvents(t *testing.T) {
	t.Parallel()

	firstPage := make([]iris.RoomEventRecord, 0, 1000)

	firstPage = append(firstPage,
		nicknameChangeRoomEvent(1, 123, "처음", "중간", time.Date(2026, time.April, 24, 23, 34, 0, 0, nicknameHistoryTimeZone).Unix()),
		nicknameChangeRoomEvent(2, 123, "중간", "다음", time.Date(2026, time.April, 24, 23, 35, 0, 0, nicknameHistoryTimeZone).Unix()),
	)

	for id := int64(3); id <= 1000; id++ {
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
			1000: {
				nicknameChangeRoomEvent(1001, 123, "다음", "마지막", time.Date(2026, time.April, 24, 23, 36, 0, 0, nicknameHistoryTimeZone).Unix()),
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

	wantAfter := []int64{0, 1000}
	if len(client.eventAfter) != len(wantAfter) {
		t.Fatalf("GetRoomEvents after calls = %#v, want %#v", client.eventAfter, wantAfter)
	}

	for i := range wantAfter {
		if client.eventAfter[i] != wantAfter[i] {
			t.Fatalf("GetRoomEvents after calls = %#v, want %#v", client.eventAfter, wantAfter)
		}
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
