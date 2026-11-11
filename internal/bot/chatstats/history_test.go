package chatstats

import (
	"context"
	"errors"
	"log/slog"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestLoadChatStatsNicknameHistoryUsesProfileHistory(t *testing.T) {
	t.Parallel()

	profileHistory := []profile.NicknameHistoryEntry{
		{OldNickname: "안영", NewNickname: "배부른 춘식이", Timestamp: 2},
		{OldNickname: "그전", NewNickname: "안영", Timestamp: 1},
	}
	ctrl := Controller{Deps: Deps{
		Logger:         slog.New(slog.DiscardHandler),
		ProfileHistory: &stubProfileHistoryLookup{history: profileHistory},
	}}

	got := ctrl.loadChatStatsNicknameHistory(t.Context(), &types.MessageContext{RoomID: "room-1"}, "user-1")
	if len(got) != len(profileHistory) {
		t.Fatalf("loadChatStatsNicknameHistory() = %#v, want profile history %#v", got, profileHistory)
	}

	for i := range profileHistory {
		if got[i] != profileHistory[i] {
			t.Fatalf("loadChatStatsNicknameHistory()[%d] = %#v, want %#v", i, got[i], profileHistory[i])
		}
	}
}

func TestLoadChatStatsNicknameHistoryReturnsEmptyOnProfileHistoryError(t *testing.T) {
	t.Parallel()

	ctrl := Controller{Deps: Deps{
		Logger:         slog.New(slog.DiscardHandler),
		ProfileHistory: &stubProfileHistoryLookup{err: errors.New("iris unavailable")},
	}}

	got := ctrl.loadChatStatsNicknameHistory(t.Context(), &types.MessageContext{RoomID: "room-1"}, "user-1")
	if len(got) != 0 {
		t.Fatalf("loadChatStatsNicknameHistory() = %#v, want empty on error", got)
	}
}

type stubProfileHistoryLookup struct {
	history   []profile.NicknameHistoryEntry
	err       error
	lastLimit int
}

func (s *stubProfileHistoryLookup) ListNicknameHistory(_ context.Context, _, _ string, limit int) ([]profile.NicknameHistoryEntry, error) {
	s.lastLimit = limit

	return append([]profile.NicknameHistoryEntry(nil), s.history...), s.err
}

func TestCB03aChatStatsNicknameHistoryUsesBoundedLimit_7f98ddd6(t *testing.T) {
	t.Parallel()

	lookup := &stubProfileHistoryLookup{}
	ctrl := Controller{Deps: Deps{Logger: slog.New(slog.DiscardHandler), ProfileHistory: lookup}}

	ctrl.loadChatStatsNicknameHistory(t.Context(), &types.MessageContext{RoomID: "room-1"}, "user-1")

	if lookup.lastLimit != chatStatsNicknameHistoryCap {
		t.Fatalf("ListNicknameHistory limit = %d, want bounded %d (not hardcoded 0)", lookup.lastLimit, chatStatsNicknameHistoryCap)
	}

	if lookup.lastLimit <= 0 {
		t.Fatal("chat stats nickname history limit must be bounded (> 0)")
	}
}
