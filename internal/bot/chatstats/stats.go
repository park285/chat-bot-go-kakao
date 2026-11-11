package chatstats

import (
	"context"
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	ChatStatsEventPageLimit = 500
	ChatStatsBarWidth       = 12
	chatStatsUsageMessage   = "사용법: !채팅 @닉네임"
)

type ChatStatsPeriodCounters struct {
	MessageCount int
	CharCount    int
	FileCount    int
}

type ChatStatsResult struct {
	Nickname  string
	Today     ChatStatsPeriodCounters
	Total     ChatStatsPeriodCounters
	Hourly    [24]int
	Weekday   [7]int
	History   []profile.NicknameHistoryEntry
	Truncated bool
}

func (c Controller) HandleChatStatsCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if c.Deps.Analytics == nil {
		c.Deps.SendChatAnalyticsError(ctx, meta, "chat analytics client is nil")

		return
	}

	target, ok := chatStatsMentionTarget(meta, parsed.Prompt, c.Deps.MentionTargetsWithPromptNames)
	if !ok {
		c.Deps.SendReplyWithPolicy(ctx, meta, chatStatsUsageMessage, types.ReplyPolicy{FailureLog: "send_chat_stats_usage_failed"})

		return
	}

	roomID, err := parseSummaryInt64(meta.RoomID, "room id")
	if err != nil {
		c.Deps.SendChatAnalyticsError(ctx, meta, err.Error())

		return
	}

	targetUserID, err := parseSummaryInt64(target.UserID, "mention user id")
	if err != nil {
		c.Deps.SendReplyWithPolicy(ctx, meta, "멘션 대상의 userId를 확인할 수 없습니다.", types.ReplyPolicy{FailureLog: "send_chat_stats_invalid_mention_failed"})

		return
	}

	stats, err := c.buildMentionChatStats(ctx, meta, roomID, targetUserID, target)
	if err != nil {
		c.Deps.SendChatAnalyticsError(ctx, meta, fmt.Sprintf("load chat stats: %v", err))

		return
	}

	c.Deps.SendReplyWithPolicy(ctx, meta, RenderMentionChatStats(stats), types.ReplyPolicy{FailureLog: "send_chat_stats_reply_failed"})
}

func chatStatsMentionTarget(meta *types.MessageContext, prompt string, mentionTargetsWithPromptNames func(string, []types.IncomingMentionTarget) []types.IncomingMentionTarget) (types.IncomingMentionTarget, bool) {
	if meta == nil {
		return types.IncomingMentionTarget{}, false
	}

	mentions := mentionTargetsWithPromptNames(prompt, meta.Mentions)
	if len(mentions) == 0 {
		return types.IncomingMentionTarget{}, false
	}

	return mentions[0], true
}

func (c Controller) buildMentionChatStats(
	ctx context.Context,
	meta *types.MessageContext,
	roomID int64,
	targetUserID int64,
	target types.IncomingMentionTarget,
) (ChatStatsResult, error) {
	records, truncated, err := c.loadChatStatsRoomEvents(ctx, roomID, targetUserID)
	if err != nil {
		return ChatStatsResult{}, fmt.Errorf("load chat stats room events: %w", err)
	}

	stats, err := SummarizeChatStatsEvents(records, targetUserID, time.Now().In(types.KSTZone))
	if err != nil {
		return ChatStatsResult{}, fmt.Errorf("summarize chat stats room events: %w", err)
	}

	stats.Truncated = truncated

	stats.History = c.loadChatStatsNicknameHistory(ctx, meta, target.UserID)
	stats.Nickname = profile.DisplayNickname(target.Nickname)

	if stats.Nickname == "" {
		stats.Nickname = profile.DisplayNickname(c.loadChatStatsMemberNickname(ctx, meta, roomID, targetUserID))
	}

	if stats.Nickname == "" {
		stats.Nickname = profile.DisplayNickname(profile.LatestNicknameFromHistory(stats.History))
	}

	if stats.Nickname == "" {
		stats.Nickname = "user:" + strings.TrimSpace(target.UserID)
	}

	return stats, nil
}
