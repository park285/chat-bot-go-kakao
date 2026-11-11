package chatstats

import (
	"context"
	"fmt"
	"log/slog"
	"strconv"
	"strings"

	iris "github.com/park285/iris-client-go/v5/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

const (
	chatStatsMaxTotalEvents     = 10000
	chatStatsNicknameHistoryCap = 50
)

// 이 두 레코드의 canonical user_id는 요청자가 아니라 조회 대상이다. 그 key로 집계하는
// 소비자가 행위자에게 귀속시키지 않도록 대상임을 content-free로 표시한다.
const chatStatsUserIDRoleTarget = "target"

func (c Controller) loadChatStatsRoomEvents(ctx context.Context, roomID, targetUserID int64) ([]iris.RoomEventRecord, bool, error) {
	records := make([]iris.RoomEventRecord, 0)
	before := int64(0)

	for {
		page, err := c.Deps.Analytics.GetRoomUserEventsBefore(ctx, roomID, targetUserID, ChatStatsEventPageLimit, before)
		if err != nil {
			return nil, false, fmt.Errorf("get room events before %d: %w", before, err)
		}

		records = append(records, page...)
		if len(page) < ChatStatsEventPageLimit {
			return records, false, nil
		}

		if len(records) >= chatStatsMaxTotalEvents {
			truncated, err := c.hasOlderChatStatsRoomEvents(ctx, roomID, targetUserID, page)
			if err != nil {
				c.logChatStatsTruncationCheckFailure(roomID, targetUserID, err)

				truncated = true
			}

			return records[:chatStatsMaxTotalEvents], truncated, nil
		}

		nextBefore := minRoomEventID(page)
		if nextBefore == 0 || (before > 0 && nextBefore >= before) {
			return records, false, nil
		}

		before = nextBefore
	}
}

func (c Controller) hasOlderChatStatsRoomEvents(ctx context.Context, roomID, targetUserID int64, lastPage []iris.RoomEventRecord) (bool, error) {
	before := minRoomEventID(lastPage)
	if before == 0 {
		return false, nil
	}

	page, err := c.Deps.Analytics.GetRoomUserEventsBefore(ctx, roomID, targetUserID, 1, before)
	if err != nil {
		return false, fmt.Errorf("check room events before cap %d: %w", before, err)
	}

	return len(page) > 0, nil
}

func (c Controller) logChatStatsTruncationCheckFailure(roomID, targetUserID int64, err error) {
	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Warn(
		"chat_stats_truncation_check_failed",
		slog.String("room_id", strconv.FormatInt(roomID, 10)),
		slog.String("user_id", privacylog.Ref(strconv.FormatInt(targetUserID, 10))),
		slog.String("user_id_role", chatStatsUserIDRoleTarget),
		slog.Any("error", err),
	)
}

func (c Controller) loadChatStatsNicknameHistory(ctx context.Context, meta *types.MessageContext, userID string) []profile.NicknameHistoryEntry {
	if c.Deps.ProfileHistory == nil {
		return nil
	}

	history, err := c.Deps.ProfileHistory.ListNicknameHistory(ctx, meta.RoomID, userID, chatStatsNicknameHistoryCap)
	if err != nil {
		c.logChatStatsNicknameHistoryFailure(meta, userID, fmt.Errorf("list profile nickname history: %w", err))

		return nil
	}

	return history
}

func (c Controller) loadChatStatsMemberNickname(ctx context.Context, meta *types.MessageContext, roomID, targetUserID int64) string {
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

func (c Controller) logChatStatsNicknameHistoryFailure(meta *types.MessageContext, userID string, err error) {
	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Warn(
		"chat_stats_nickname_history_lookup_failed",
		slog.String("room", meta.RoomID),
		slog.String("user_id", privacylog.Ref(userID)),
		slog.Any("error", err),
	)
}

func (c Controller) logChatStatsMemberLookupFailure(meta *types.MessageContext, targetUserID int64, err error) {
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
		slog.String("user_id", privacylog.Ref(strconv.FormatInt(targetUserID, 10))),
		slog.String("user_id_role", chatStatsUserIDRoleTarget),
		slog.Any("error", err),
	)
}
