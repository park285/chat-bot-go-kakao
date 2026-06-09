package profile

import (
	"context"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type LookupClient interface {
	LookupProfileImages(ctx context.Context, roomID, userID string) ([]string, error)
	ListMembers(ctx context.Context, roomID string) ([]NicknameMember, error)
	ListMembersByUserID(ctx context.Context, roomID string, userIDs []string) ([]NicknameMember, error)
	ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]NicknameHistoryEntry, error)
	SearchNicknameByExact(ctx context.Context, roomID, nickname string) ([]NicknameLookupResult, error)
}

type ObservedRoomStore interface {
	ObserveRoom(ctx context.Context, roomID string) error
}

type NicknameMember struct {
	UserID   string
	Nickname string
}

type NicknameLookupResult struct {
	UserID   string
	Nickname string
	History  []NicknameHistoryEntry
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
	History     []NicknameHistoryEntry
}

var nicknameHistoryTimeZone = bottypes.KSTZone
