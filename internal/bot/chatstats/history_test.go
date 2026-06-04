package chatstats

import (
	"context"
	"errors"
	"testing"
)

func TestLoadChatStatsNicknameHistoryUsesIrisAsSSOTEvenWhenLocalStoreExists(t *testing.T) {
	t.Parallel()

	profileHistory := []NicknameHistoryEntry{
		{OldNickname: "안영", NewNickname: "배부른 춘식이", Timestamp: 2},
		{OldNickname: "그전", NewNickname: "안영", Timestamp: 1},
	}
	ctrl := Controller{Deps: Deps{
		NicknameHistoryCache: &stubNicknameHistoryLookup{},
		ProfileHistory:       &stubProfileHistoryLookup{history: profileHistory},
	}}

	got := ctrl.loadChatStatsNicknameHistory(t.Context(), &MessageMeta{RoomID: "room-1"}, "user-1")
	if len(got) != len(profileHistory) {
		t.Fatalf("loadChatStatsNicknameHistory() = %#v, want Iris history %#v", got, profileHistory)
	}

	for i := range profileHistory {
		if got[i] != profileHistory[i] {
			t.Fatalf("loadChatStatsNicknameHistory()[%d] = %#v, want %#v", i, got[i], profileHistory[i])
		}
	}
}

func TestLoadChatStatsNicknameHistoryUsesIrisAsSSOTEvenWhenLocalStoreErrors(t *testing.T) {
	t.Parallel()

	profileHistory := []NicknameHistoryEntry{
		{OldNickname: "안영", NewNickname: "배부른 춘식이", Timestamp: 2},
	}
	ctrl := Controller{Deps: Deps{
		NicknameHistoryCache: &stubNicknameHistoryLookup{err: errors.New("pg unavailable")},
		ProfileHistory:       &stubProfileHistoryLookup{history: profileHistory},
	}}

	got := ctrl.loadChatStatsNicknameHistory(t.Context(), &MessageMeta{RoomID: "room-1"}, "user-1")
	if len(got) != len(profileHistory) {
		t.Fatalf("loadChatStatsNicknameHistory() = %#v, want Iris history %#v", got, profileHistory)
	}
}

func TestLoadChatStatsNicknameHistoryUsesIrisWhenLocalStoreIsMissing(t *testing.T) {
	t.Parallel()

	profileHistory := []NicknameHistoryEntry{
		{OldNickname: "안영", NewNickname: "배부른 춘식이", Timestamp: 2},
	}
	ctrl := Controller{Deps: Deps{
		ProfileHistory: &stubProfileHistoryLookup{history: profileHistory},
	}}

	got := ctrl.loadChatStatsNicknameHistory(t.Context(), &MessageMeta{RoomID: "room-1"}, "user-1")
	if len(got) != len(profileHistory) {
		t.Fatalf("loadChatStatsNicknameHistory() = %#v, want profile history %#v", got, profileHistory)
	}
}

type stubNicknameHistoryLookup struct {
	history []NicknameHistoryEntry
	err     error
}

func (s *stubNicknameHistoryLookup) ListNicknameHistory(context.Context, string, string, int) ([]NicknameHistoryEntry, error) {
	return append([]NicknameHistoryEntry(nil), s.history...), s.err
}

type stubProfileHistoryLookup struct {
	history []NicknameHistoryEntry
	err     error
}

func (s *stubProfileHistoryLookup) ListNicknameHistory(context.Context, string, string, int) ([]NicknameHistoryEntry, error) {
	return append([]NicknameHistoryEntry(nil), s.history...), s.err
}
