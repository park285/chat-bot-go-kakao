package bot

import (
	"context"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
)

func TestChatstatsProfileHistoryAdapterAppliesNicknameHistoryDisplayLimit(t *testing.T) {
	t.Parallel()

	lookup := &limitRecordingProfileLookup{}
	svc := &Service{
		serviceFeatureDeps: &serviceFeatureDeps{profileLookup: lookup},
		serviceRuntimeConfig: &serviceRuntimeConfig{
			nicknameHistoryDisplayLimits: map[string]map[string]int{
				"room-1": {"user-1": 5},
			},
		},
	}
	adapter := chatstatsProfileHistoryAdapter{s: svc}

	if _, err := adapter.ListNicknameHistory(t.Context(), "room-1", "user-1", 0); err != nil {
		t.Fatalf("ListNicknameHistory() error = %v", err)
	}

	if lookup.lastLimit != 5 {
		t.Fatalf("configured limit = %d, want 5", lookup.lastLimit)
	}

	if _, err := adapter.ListNicknameHistory(t.Context(), "room-1", "other-user", 0); err != nil {
		t.Fatalf("ListNicknameHistory(other) error = %v", err)
	}

	if lookup.lastLimit != 0 {
		t.Fatalf("unconfigured limit = %d, want 0", lookup.lastLimit)
	}

	if _, err := adapter.ListNicknameHistory(t.Context(), "room-1", "user-1", 3); err != nil {
		t.Fatalf("ListNicknameHistory(explicit) error = %v", err)
	}

	if lookup.lastLimit != 3 {
		t.Fatalf("explicit limit = %d, want 3", lookup.lastLimit)
	}
}

type limitRecordingProfileLookup struct {
	lastLimit int
}

func (l *limitRecordingProfileLookup) LookupProfileImages(context.Context, string, string) ([]string, error) {
	return nil, nil
}

func (l *limitRecordingProfileLookup) ListMembers(context.Context, string) ([]profile.NicknameMember, error) {
	return nil, nil
}

func (l *limitRecordingProfileLookup) ListMembersByUserID(context.Context, string, []string) ([]profile.NicknameMember, error) {
	return nil, nil
}

func (l *limitRecordingProfileLookup) ListNicknameHistory(_ context.Context, _, _ string, limit int) ([]profile.NicknameHistoryEntry, error) {
	l.lastLimit = limit

	return nil, nil
}

func (l *limitRecordingProfileLookup) SearchNicknameByExact(context.Context, string, string) ([]profile.NicknameLookupResult, error) {
	return nil, nil
}
