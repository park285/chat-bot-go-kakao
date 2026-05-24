package profile

import (
	"context"
	"errors"
	"strconv"
	"testing"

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
