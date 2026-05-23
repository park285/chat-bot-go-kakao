package profile

import (
	"context"
	"errors"
	"strconv"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"
)

const testOpenLinkProfileURL = "https://example.com/open-link.png"

type stubIrisRoomClient struct {
	members    *iris.MemberListResponse
	roomInfo   *iris.RoomInfoResponse
	events     []iris.RoomEventRecord
	eventPages map[int64][]iris.RoomEventRecord
	eventAfter []int64
	err        error
	roomErr    error
	eventsErr  error
	eventLimit int
	roomCalls  int
}

func (s *stubIrisRoomClient) GetMembers(context.Context, int64) (*iris.MemberListResponse, error) {
	if s.err != nil {
		return nil, s.err
	}

	return s.members, nil
}

func (s *stubIrisRoomClient) GetRoomInfo(context.Context, int64) (*iris.RoomInfoResponse, error) {
	s.roomCalls++
	if s.roomErr != nil {
		return nil, s.roomErr
	}

	return s.roomInfo, nil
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

func newOpenLinkProfileFallbackTestClient(openLinkName string, members []iris.MemberInfo) *stubIrisRoomClient {
	openLinkProfileURL := testOpenLinkProfileURL

	return &stubIrisRoomClient{
		members: &iris.MemberListResponse{Members: members},
		roomInfo: &iris.RoomInfoResponse{
			OpenLink: &iris.OpenLinkInfo{
				Name:            &openLinkName,
				ProfileImageURL: &openLinkProfileURL,
			},
		},
	}
}

func assertProfileImageNotFoundWithoutRoomInfo(t *testing.T, lookup LookupClient, client *stubIrisRoomClient, target string) {
	t.Helper()

	got, err := lookup.LookupProfileImages(t.Context(), "18478615493603057", target)
	if !errors.Is(err, ErrProfileImageNotFound) {
		t.Fatalf("LookupProfileImages() error = %v, want %v", err, ErrProfileImageNotFound)
	}

	if got != nil {
		t.Fatalf("LookupProfileImages() = %#v, want nil", got)
	}

	if client.roomCalls != 0 {
		t.Fatalf("GetRoomInfo calls = %d, want 0", client.roomCalls)
	}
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

func TestIrisProfileLookupFallsBackToOpenLinkProfileImage(t *testing.T) {
	t.Parallel()

	openLinkName := "오픈채팅봇"
	memberNickname := "다른 닉네임"
	lookup := NewIrisProfileLookup(newOpenLinkProfileFallbackTestClient(
		openLinkName,
		[]iris.MemberInfo{{UserID: 111, Nickname: &memberNickname}},
	))

	got, err := lookup.LookupProfileImages(t.Context(), "18478615493603057", openLinkName)
	if err != nil {
		t.Fatalf("LookupProfileImages() error = %v", err)
	}

	if len(got) != 1 || got[0] != testOpenLinkProfileURL {
		t.Fatalf("LookupProfileImages() = %#v, want [%q]", got, testOpenLinkProfileURL)
	}
}

func TestIrisProfileLookupDoesNotFallBackToNonmatchingOpenLinkProfileImage(t *testing.T) {
	t.Parallel()

	openLinkName := "오픈채팅봇"
	lookup := NewIrisProfileLookup(newOpenLinkProfileFallbackTestClient(openLinkName, nil))

	got, err := lookup.LookupProfileImages(t.Context(), "18478615493603057", "다른 대상")
	if !errors.Is(err, ErrProfileImageNotFound) {
		t.Fatalf("LookupProfileImages() error = %v, want %v", err, ErrProfileImageNotFound)
	}

	if got != nil {
		t.Fatalf("LookupProfileImages() = %#v, want nil", got)
	}
}

func TestIrisProfileLookupDoesNotFallBackWhenNumericUserIDHasNoProfileImage(t *testing.T) {
	t.Parallel()

	openLinkName := "111"
	client := newOpenLinkProfileFallbackTestClient(openLinkName, []iris.MemberInfo{{UserID: 111}})
	lookup := NewIrisProfileLookup(client)

	assertProfileImageNotFoundWithoutRoomInfo(t, lookup, client, "111")
}

func TestIrisProfileLookupDoesNotFallBackWhenNumericUserIDIsMissing(t *testing.T) {
	t.Parallel()

	openLinkName := "111"
	client := newOpenLinkProfileFallbackTestClient(openLinkName, []iris.MemberInfo{{UserID: 222}})
	lookup := NewIrisProfileLookup(client)

	assertProfileImageNotFoundWithoutRoomInfo(t, lookup, client, "111")
}

func TestIrisProfileLookupMatchesNumericNicknameWhenUserIDIsMissing(t *testing.T) {
	t.Parallel()

	numericNickname := "111"
	profileURL := "https://example.com/numeric-nickname.png"
	client := newOpenLinkProfileFallbackTestClient(
		numericNickname,
		[]iris.MemberInfo{
			{UserID: 222, Nickname: &numericNickname, ProfileImageURL: &profileURL},
		},
	)
	lookup := NewIrisProfileLookup(client)

	got, err := lookup.LookupProfileImages(t.Context(), "18478615493603057", numericNickname)
	if err != nil {
		t.Fatalf("LookupProfileImages() error = %v", err)
	}

	if len(got) != 1 || got[0] != profileURL {
		t.Fatalf("LookupProfileImages() = %#v, want [%q]", got, profileURL)
	}

	if client.roomCalls != 0 {
		t.Fatalf("GetRoomInfo calls = %d, want 0", client.roomCalls)
	}
}

func TestIrisProfileLookupDoesNotFallBackWhenNicknameHasNoProfileImage(t *testing.T) {
	t.Parallel()

	openLinkName := "카푸"
	client := newOpenLinkProfileFallbackTestClient(
		openLinkName,
		[]iris.MemberInfo{{UserID: 111, Nickname: &openLinkName}},
	)
	lookup := NewIrisProfileLookup(client)

	assertProfileImageNotFoundWithoutRoomInfo(t, lookup, client, openLinkName)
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

func newTestIrisProfileLookup() (string, LookupClient) {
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

func nicknameChangeRoomEvent(id, userID int64, previousDisplayName, currentDisplayName string, timestamp int64) iris.RoomEventRecord {
	return iris.RoomEventRecord{
		ID:        id,
		ChatID:    18478615493603057,
		EventType: memberNicknameUpdatedEventType,
		UserID:    userID,
		Payload:   `{"type":"member_nickname_updated","sourceLogId":` + strconv.FormatInt(id, 10) + `,"chatId":18478615493603057,"userId":` + strconv.FormatInt(userID, 10) + `,"previousDisplayName":"` + previousDisplayName + `","currentDisplayName":"` + currentDisplayName + `","createdAtMs":` + strconv.FormatInt(timestamp*1000, 10) + `}`,
		CreatedAt: timestamp,
	}
}
