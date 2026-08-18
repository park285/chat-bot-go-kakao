package profile

import (
	"context"

	iris "github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type irisNicknameHistorySearchClient interface {
	SearchNicknameHistoryExact(ctx context.Context, chatID int64, name string, limit int) (*iris.NicknameHistorySearchResponse, error)
}

type LookupClient interface {
	LookupProfileImages(ctx context.Context, roomID, userID string) ([]string, error)
	ListMembers(ctx context.Context, roomID string) ([]NicknameMember, error)
	ListMembersByUserID(ctx context.Context, roomID string, userIDs []string) ([]NicknameMember, error)
	ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]chatstats.NicknameHistoryEntry, error)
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

var nicknameHistoryTimeZone = types.KSTZone
