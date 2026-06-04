package profile

import (
	"context"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type LookupClient interface {
	LookupProfileImages(ctx context.Context, roomID, userID string) ([]string, error)
	ListMembersByNickname(ctx context.Context, roomID, nickname string) ([]NicknameMember, error)
	ListMembersByUserID(ctx context.Context, roomID string, userIDs []string) ([]NicknameMember, error)
	ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]NicknameHistoryEntry, error)
}

type NicknameHistoryStore interface {
	SaveNicknameHistory(ctx context.Context, roomID, userID string, entry NicknameHistoryEntry) error
	ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]NicknameHistoryEntry, error)
}

type NicknameUpdateStore interface {
	SaveNicknameUpdate(ctx context.Context, event *NicknameUpdateRecord) (bool, error)
}

type ObservedRoomStore interface {
	ObserveRoom(ctx context.Context, roomID string) error
}

type NicknameUpdateRecord struct {
	ChatID              string
	UserID              string
	PreviousDisplayName string
	CurrentDisplayName  string
	SourceLogID         int64
	CreatedAtMs         int64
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

var nicknameHistoryTimeZone = bottypes.KSTZone
