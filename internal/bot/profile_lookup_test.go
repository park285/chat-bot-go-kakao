package bot

import (
	"context"
	"testing"

	iris "github.com/park285/iris-client-go/iris"
)

type stubIrisRoomClient struct {
	members *iris.MemberListResponse
	err     error
}

func (s *stubIrisRoomClient) GetMembers(context.Context, int64) (*iris.MemberListResponse, error) {
	if s.err != nil {
		return nil, s.err
	}

	return s.members, nil
}

func (s *stubIrisRoomClient) GetRoomEvents(context.Context, int64, int, int64) ([]iris.RoomEventRecord, error) {
	return nil, nil
}

func TestIrisProfileLookupMatchesNumericUserID(t *testing.T) {
	t.Parallel()

	profileURL, lookup := newTestIrisProfileLookup()

	got, err := lookup.LookupProfileImage(t.Context(), "18478615493603057", "6729110572752592365")
	if err != nil {
		t.Fatalf("LookupProfileImage() error = %v", err)
	}

	if got != profileURL {
		t.Fatalf("LookupProfileImage() = %q, want %q", got, profileURL)
	}
}

func TestIrisProfileLookupMatchesNicknameTarget(t *testing.T) {
	t.Parallel()

	profileURL, lookup := newTestIrisProfileLookup()

	got, err := lookup.LookupProfileImage(t.Context(), "18478615493603057", "카푸")
	if err != nil {
		t.Fatalf("LookupProfileImage() error = %v", err)
	}

	if got != profileURL {
		t.Fatalf("LookupProfileImage() = %q, want %q", got, profileURL)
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
