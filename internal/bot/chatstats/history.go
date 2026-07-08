package chatstats

import (
	"context"
	"fmt"
	"log/slog"
	"strings"

	iris "github.com/park285/iris-client-go/iris"
)

const (
	chatStatsMaxTotalEvents     = 10000
	chatStatsNicknameHistoryCap = 50
)

func (c Controller) loadChatStatsRoomEvents(ctx context.Context, roomID, targetUserID int64) ([]iris.RoomEventRecord, error) {
	records := make([]iris.RoomEventRecord, 0)
	after := int64(0)

	for {
		page, err := c.Deps.Analytics.GetRoomUserEvents(ctx, roomID, targetUserID, ChatStatsEventPageLimit, after)
		if err != nil {
			return nil, fmt.Errorf("get room events after %d: %w", after, err)
		}

		records = append(records, page...)
		if len(page) < ChatStatsEventPageLimit {
			return records, nil
		}

		if len(records) >= chatStatsMaxTotalEvents {
			return records[:chatStatsMaxTotalEvents], nil
		}

		nextAfter := maxRoomEventID(page)
		if nextAfter <= after {
			return records, nil
		}

		after = nextAfter
	}
}

func (c Controller) loadChatStatsNicknameHistory(ctx context.Context, meta *MessageMeta, userID string) []NicknameHistoryEntry {
	if c.Deps.ProfileHistory == nil {
		return nil
	}

	history, err := c.Deps.ProfileHistory.ListNicknameHistory(ctx, meta.RoomID, userID, chatStatsNicknameHistoryCap)
	if err != nil {
		c.logChatStatsNicknameHistoryFailure(meta, userID, err)

		return nil
	}

	return history
}

func (c Controller) loadChatStatsMemberNickname(ctx context.Context, meta *MessageMeta, roomID, targetUserID int64) string {
	if c.Deps.Analytics == nil {
		return ""
	}

	members, err := c.Deps.Analytics.GetMembers(ctx, roomID)
	if err != nil {
		c.logChatStatsMemberLookupFailure(meta, targetUserID, err)

		return ""
	}

	if members == nil {
		return ""
	}

	for _, member := range members.Members {
		if member.UserID != targetUserID || member.Nickname == nil {
			continue
		}

		if nickname := strings.TrimSpace(*member.Nickname); chatStatsMemberNicknameResolved(nickname, targetUserID) {
			return nickname
		}
	}

	return ""
}

func chatStatsMemberNicknameResolved(nickname string, targetUserID int64) bool {
	trimmed := strings.TrimSpace(nickname)
	if trimmed == "" {
		return false
	}

	target := fmt.Sprint(targetUserID)

	return trimmed != target && trimmed != "user:"+target
}

func (c Controller) logChatStatsNicknameHistoryFailure(meta *MessageMeta, userID string, err error) {
	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Warn(
		"chat_stats_nickname_history_lookup_failed",
		slog.String("room", meta.RoomID),
		slog.String("user_id", userID),
		slog.Any("error", err),
	)
}

func (c Controller) logChatStatsMemberLookupFailure(meta *MessageMeta, targetUserID int64, err error) {
	if c.Deps.Logger == nil {
		return
	}

	roomID := ""

	if meta != nil {
		roomID = meta.RoomID
	}

	c.Deps.Logger.Warn(
		"chat_stats_member_lookup_failed",
		slog.String("room", roomID),
		slog.Int64("target_user_id", targetUserID),
		slog.Any("error", err),
	)
}
