package bot

import (
	"context"
	"fmt"
	"log/slog"

	iris "github.com/park285/iris-client-go/iris"
)

func (s summaryController) loadChatStatsRoomEvents(ctx context.Context, roomID, targetUserID int64) ([]iris.RoomEventRecord, error) {
	records := make([]iris.RoomEventRecord, 0)
	after := int64(0)

	for {
		page, err := s.chatAnalytics.GetRoomUserEvents(ctx, roomID, targetUserID, chatStatsEventPageLimit, after)
		if err != nil {
			return nil, fmt.Errorf("get room events after %d: %w", after, err)
		}

		records = append(records, page...)
		if len(page) < chatStatsEventPageLimit {
			return records, nil
		}

		nextAfter := maxRoomEventID(page)
		if nextAfter <= after {
			return records, nil
		}

		after = nextAfter
	}
}

func (s summaryController) loadChatStatsNicknameHistory(ctx context.Context, meta *messageContext, userID string) []NicknameHistoryEntry {
	if s.nicknameHistoryStore != nil {
		history, err := s.nicknameHistoryStore.ListNicknameHistory(ctx, meta.roomID, userID, 0)
		if err == nil && len(history) > 0 {
			return history
		}
		if err != nil {
			s.logChatStatsNicknameHistoryFailure(meta, userID, err)
		}
	}

	if s.profileLookup == nil {
		return nil
	}

	history, err := s.profileLookup.ListNicknameHistory(ctx, meta.roomID, userID, 0)
	if err != nil {
		s.logChatStatsNicknameHistoryFailure(meta, userID, err)

		return nil
	}

	return history
}

func (s summaryController) logChatStatsNicknameHistoryFailure(meta *messageContext, userID string, err error) {
	if s.logger == nil {
		return
	}

	s.logger.Warn(
		"chat_stats_nickname_history_lookup_failed",
		slog.String("room", meta.roomID),
		slog.String("user_id", userID),
		slog.Any("error", err),
	)
}
