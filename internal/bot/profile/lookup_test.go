package profile

import (
	"context"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"strconv"
	"testing"

	iris "github.com/park285/iris-client-go/v2/iris"
)

type stubIrisRoomClient struct {
	members         *iris.MemberListResponse
	events          []iris.RoomEventRecord
	eventPages      map[int64][]iris.RoomEventRecord
	eventAfter      []int64
	err             error
	eventsErr       error
	eventLimit      int
	genericCalls    int
	byTypeEventType []string
	latestCalls     int
	latestUserID    int64
	latestEventType string
	latestLimit     int
}

func (s *stubIrisRoomClient) GetMembers(context.Context, int64) (*iris.MemberListResponse, error) {
	if s.err != nil {
		return nil, s.err
	}

	return s.members, nil
}

type stubIrisProfileRefreshRoomClient struct {
	stubIrisRoomClient

	refreshMembers *iris.MemberListResponse
	refreshChatID  int64
	refreshUserID  int64
	refreshCalls   int
}

func (s *stubIrisProfileRefreshRoomClient) GetMembersWithProfileRefresh(_ context.Context, chatID, profileUserID int64) (*iris.MemberListResponse, error) {
	s.refreshChatID = chatID
	s.refreshUserID = profileUserID
	s.refreshCalls++

	return s.refreshMembers, nil
}

func (s *stubIrisRoomClient) GetRoomEvents(_ context.Context, _ int64, limit int, after int64) ([]iris.RoomEventRecord, error) {
	s.genericCalls++

	events, err := s.serveRoomEvents(limit, after)
	if err != nil {
		return nil, fmt.Errorf("serve room events: %w", err)
	}

	return events, nil
}

func (s *stubIrisRoomClient) GetRoomEventsByType(_ context.Context, _ int64, eventType string, limit int, after int64) ([]iris.RoomEventRecord, error) {
	s.byTypeEventType = append(s.byTypeEventType, eventType)

	events, err := s.serveRoomEvents(limit, after)
	if err != nil {
		return nil, fmt.Errorf("serve room events: %w", err)
	}

	return events, nil
}

func (s *stubIrisRoomClient) GetLatestRoomUserEventsByType(_ context.Context, _, userID int64, eventType string, limit int) ([]iris.RoomEventRecord, error) {
	s.latestCalls++

	s.latestUserID = userID
	s.latestEventType = eventType
	s.latestLimit = limit

	events, err := s.serveRoomEvents(limit, 0)
	if err != nil {
		return nil, fmt.Errorf("serve latest room user events: %w", err)
	}

	return events, nil
}

func (s *stubIrisRoomClient) serveRoomEvents(limit int, after int64) ([]iris.RoomEventRecord, error) {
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

	profileURL, lookup := newTestIrisProfileLookup(t)

	got, err := lookup.LookupProfileImages(t.Context(), "18478615493603057", "6729110572752592365")
	if err != nil {
		t.Fatalf("LookupProfileImages() error = %v", err)
	}

	if len(got) != 1 || got[0] != profileURL {
		t.Fatalf("LookupProfileImages() = %#v, want [%q]", got, profileURL)
	}
}

func TestNewIrisProfileLookupReturnsNilForNilClient(t *testing.T) {
	t.Parallel()

	if lookup := NewIrisProfileLookup(nil); lookup != nil {
		t.Fatalf("NewIrisProfileLookup(nil) = %T, want nil", lookup)
	}
}

func TestIrisProfileLookupReturnsNotFoundForNonNumericTarget(t *testing.T) {
	t.Parallel()

	_, lookup := newTestIrisProfileLookup(t)

	got, err := lookup.LookupProfileImages(t.Context(), "18478615493603057", "카푸")
	if !errors.Is(err, ErrProfileImageNotFound) {
		t.Fatalf("LookupProfileImages() error = %v, want %v", err, ErrProfileImageNotFound)
	}

	if got != nil {
		t.Fatalf("LookupProfileImages() = %#v, want nil", got)
	}
}

func TestIrisProfileLookupReturnsNotFoundForMissingUserID(t *testing.T) {
	t.Parallel()

	lookup := requireIrisProfileLookup(t, &stubIrisRoomClient{
		members: &iris.MemberListResponse{
			Members: []iris.MemberInfo{{UserID: 111}},
		},
	})

	got, err := lookup.LookupProfileImages(t.Context(), "18478615493603057", "222")
	if !errors.Is(err, ErrProfileImageNotFound) {
		t.Fatalf("LookupProfileImages() error = %v, want %v", err, ErrProfileImageNotFound)
	}

	if got != nil {
		t.Fatalf("LookupProfileImages() = %#v, want nil", got)
	}
}

func TestIrisProfileLookupRequestsProfileRefreshForNumericTarget(t *testing.T) {
	t.Parallel()

	refreshedURL := "https://example.com/original.gif"
	stub := &stubIrisProfileRefreshRoomClient{
		refreshMembers: &iris.MemberListResponse{
			Members: []iris.MemberInfo{{
				UserID:          777,
				ProfileImageURL: &refreshedURL,
			}},
		},
	}
	lookup := requireIrisProfileLookup(t, stub)

	got, err := lookup.LookupProfileImages(t.Context(), "100", "777")
	if err != nil {
		t.Fatalf("LookupProfileImages() error = %v", err)
	}

	if len(got) != 1 || got[0] != refreshedURL {
		t.Fatalf("LookupProfileImages() = %#v, want [%q]", got, refreshedURL)
	}

	if stub.refreshCalls != 1 {
		t.Fatalf("refreshCalls = %d, want 1", stub.refreshCalls)
	}

	if stub.refreshChatID != 100 || stub.refreshUserID != 777 {
		t.Fatalf("refresh args = (%d, %d), want (100, 777)", stub.refreshChatID, stub.refreshUserID)
	}
}

func newTestIrisProfileLookup(t *testing.T) (string, LookupClient) {
	t.Helper()

	nickname := "카푸"
	profileURL := "https://example.com/profile.png"
	lookup := requireIrisProfileLookup(t, &stubIrisRoomClient{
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

func TestNicknameChangeRoomEventUsesCurrentRoomEventContract(t *testing.T) {
	t.Parallel()

	timestamp := int64(1778226335)
	record := nicknameChangeRoomEvent(165595, 123, "카푸치노", "카푸카푸", timestamp)

	if record.EventType != iris.EventTypeMemberNicknameUpdated {
		t.Fatalf("EventType = %q, want %q", record.EventType, iris.EventTypeMemberNicknameUpdated)
	}

	if record.CreatedAtMs != timestamp*1000 {
		t.Fatalf("CreatedAtMs = %d, want %d", record.CreatedAtMs, timestamp*1000)
	}

	var payload iris.MemberNicknameUpdatedEvent

	if err := jsonv2.Unmarshal([]byte(record.Payload), &payload); err != nil {
		t.Fatalf("payload decode error = %v", err)
	}

	if payload.Type != iris.EventTypeMemberNicknameUpdated {
		t.Fatalf("payload.Type = %q, want %q", payload.Type, iris.EventTypeMemberNicknameUpdated)
	}

	if payload.CreatedAtMs != timestamp*1000 {
		t.Fatalf("payload.CreatedAtMs = %d, want %d", payload.CreatedAtMs, timestamp*1000)
	}
}

func nicknameChangeRoomEvent(id, userID int64, previousDisplayName, currentDisplayName string, timestamp int64) iris.RoomEventRecord {
	return iris.RoomEventRecord{
		ID:          id,
		ChatID:      18478615493603057,
		EventType:   iris.EventTypeMemberNicknameUpdated,
		UserID:      userID,
		Payload:     `{"type":"` + iris.EventTypeMemberNicknameUpdated + `","sourceLogId":` + strconv.FormatInt(id, 10) + `,"chatId":18478615493603057,"userId":` + strconv.FormatInt(userID, 10) + `,"previousDisplayName":"` + previousDisplayName + `","currentDisplayName":"` + currentDisplayName + `","createdAtMs":` + strconv.FormatInt(timestamp*1000, 10) + `}`,
		CreatedAtMs: timestamp * 1000,
	}
}
