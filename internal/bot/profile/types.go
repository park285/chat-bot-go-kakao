package profile

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

type LookupClient interface {
	LookupProfileImages(ctx context.Context, roomID, userID string) ([]string, error)
	ListMembers(ctx context.Context, roomID string) ([]NicknameMember, error)
	ListMembersByUserID(ctx context.Context, roomID string, userIDs []string) ([]NicknameMember, error)
	ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]chatstats.NicknameHistoryEntry, error)
	SearchNicknameByExact(ctx context.Context, roomID, nickname string) ([]NicknameLookupResult, error)
}

type NicknameMember struct {
	UserID   string
	Nickname string
}

type NicknameLookupResult struct {
	UserID   string
	Nickname string
	History  []chatstats.NicknameHistoryEntry
}

type NickSearchSource string

const (
	NickSearchSourceCurrent    NickSearchSource = "current"
	NickSearchSourcePast       NickSearchSource = "past"
	NickSearchSourceDesignated NickSearchSource = "designated"
)

type NickSearchMatch struct {
	UserID      string
	CurrentNick string
	Sources     []NickSearchSource
	History     []chatstats.NicknameHistoryEntry
}
