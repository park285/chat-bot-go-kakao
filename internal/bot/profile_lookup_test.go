package bot

import (
	"context"
	"strconv"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"
)

type stubIrisRoomClient struct {
	members    *iris.MemberListResponse
	events     []iris.RoomEventRecord
	eventPages map[int64][]iris.RoomEventRecord
	eventAfter []int64
	err        error
	eventsErr  error
	eventLimit int
}

func (s *stubIrisRoomClient) GetMembers(context.Context, int64) (*iris.MemberListResponse, error) {
	if s.err != nil {
		return nil, s.err
	}

	return s.members, nil
}

func (s *stubIrisRoomClient) GetRoomEvents(_ context.Context, _ int64, limit int, after int64) ([]iris.RoomEventRecord, error) {
	s.eventLimit = limit

	s.eventAfter = append(s.eventAfter, after)
	if s.eventsErr != nil {
		return nil, s.eventsErr
	}

	if s.eventPages != nil {
		return append([]iris.RoomEventRecord(nil), s.eventPages[after]...), nil
	}

	return append([]iris.RoomEventRecord(nil), s.events...), nil
}

func TestIrisProfileLookupMatchesNumericUserID(t *testing.T) {
	t.Parallel()

	profileURL, lookup := newTestIrisProfileLookup()

	got, err := lookup.LookupProfileImages(t.Context(), "18478615493603057", "6729110572752592365")
	if err != nil {
		t.Fatalf("LookupProfileImages() error = %v", err)
	}

	if len(got) != 1 || got[0] != profileURL {
		t.Fatalf("LookupProfileImages() = %#v, want [%q]", got, profileURL)
	}
}

func TestIrisProfileLookupMatchesNicknameTarget(t *testing.T) {
	t.Parallel()

	profileURL, lookup := newTestIrisProfileLookup()

	got, err := lookup.LookupProfileImages(t.Context(), "18478615493603057", "카푸")
	if err != nil {
		t.Fatalf("LookupProfileImages() error = %v", err)
	}

	if len(got) != 1 || got[0] != profileURL {
		t.Fatalf("LookupProfileImages() = %#v, want [%q]", got, profileURL)
	}
}

func TestIrisProfileLookupReturnsDuplicateNicknameTargets(t *testing.T) {
	t.Parallel()

	nickname := "카푸"
	firstProfileURL := "https://example.com/first.png"
	secondProfileURL := "https://example.com/second.png"
	lookup := NewIrisProfileLookup(&stubIrisRoomClient{
		members: &iris.MemberListResponse{
			Members: []iris.MemberInfo{
				{UserID: 111, Nickname: &nickname, ProfileImageURL: &firstProfileURL},
				{UserID: 222, Nickname: &nickname, ProfileImageURL: &secondProfileURL},
			},
		},
	})

	got, err := lookup.LookupProfileImages(t.Context(), "18478615493603057", nickname)
	if err != nil {
		t.Fatalf("LookupProfileImages() error = %v", err)
	}

	want := []string{firstProfileURL, secondProfileURL}
	if len(got) != len(want) {
		t.Fatalf("LookupProfileImages() = %#v, want %#v", got, want)
	}

	for i := range want {
		if got[i] != want[i] {
			t.Fatalf("LookupProfileImages()[%d] = %q, want %q", i, got[i], want[i])
		}
	}
}

func TestIrisProfileLookupListsMembersByNickname(t *testing.T) {
	t.Parallel()

	nickname := "하지만 3연속 바꾸기는"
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

	want := []nicknameMember{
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

	oldA, newA := "왜 되냐", "하지만 3연속 바꾸기는"
	oldB, newB := "왜됨", "왜 되냐"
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

func newTestIrisProfileLookup() (string, profileLookupClient) {
	nickname := "카푸"
	profileURL := "https://example.com/profile.png"
	lookup := NewIrisProfileLookup(&stubIrisRoomClient{
		members: &iris.MemberListResponse{
			Members: []iris.MemberInfo{{
				UserID:          6729110572752592365,
				Nickname:        &nickname,
				ProfileImageURL: &profileURL,
			}},
		},
	})

	return profileURL, lookup
}

func nicknameChangeRoomEvent(id, userID int64, oldNickname, newNickname string, timestamp int64) iris.RoomEventRecord {
	return iris.RoomEventRecord{
		ID:        id,
		ChatID:    18478615493603057,
		EventType: memberIdentityEventNicknameChange,
		UserID:    userID,
		Payload:   `{"oldNickname":"` + oldNickname + `","newNickname":"` + newNickname + `","timestamp":` + strconv.FormatInt(timestamp, 10) + `}`,
		CreatedAt: timestamp,
	}
}
