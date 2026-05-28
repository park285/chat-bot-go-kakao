package chatstats

import (
	"context"
	"fmt"
	"log/slog"

	iris "github.com/park285/iris-client-go/iris"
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

		nextAfter := maxRoomEventID(page)
		if nextAfter <= after {
			return records, nil
		}

		after = nextAfter
	}
}

func (c Controller) loadChatStatsNicknameHistory(ctx context.Context, meta *MessageMeta, userID string) []NicknameHistoryEntry {
	if c.Deps.NicknameHistory != nil {
		history, err := c.Deps.NicknameHistory.ListNicknameHistory(ctx, meta.RoomID, userID, 0)
		if err == nil && len(history) > 0 {
			return history
		}

		if err != nil {
			c.logChatStatsNicknameHistoryFailure(meta, userID, err)
		}
	}

	if c.Deps.ProfileHistory == nil {
		return nil
	}

	history, err := c.Deps.ProfileHistory.ListNicknameHistory(ctx, meta.RoomID, userID, 0)
	if err != nil {
		c.logChatStatsNicknameHistoryFailure(meta, userID, err)

		return nil
	}

	return history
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
