package bot

import (
	"context"
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const (
	chatStatsEventPageLimit = 500
	chatStatsBarWidth       = 12
	chatStatsUsageMessage   = "사용법: !채팅 @닉네임"
)

var chatStatsTimeZone = time.FixedZone("KST", 9*60*60)

type chatStatsPeriodCounters struct {
	messageCount int
	charCount    int
	fileCount    int
}

type chatStatsResult struct {
	nickname string
	today    chatStatsPeriodCounters
	total    chatStatsPeriodCounters
	hourly   [24]int
	weekday  [7]int
	history  []NicknameHistoryEntry
}

func (s summaryController) handleChatStatsCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	if s.chatAnalytics == nil {
		s.sendChatAnalyticsError(ctx, meta, "chat analytics client is nil")

		return
	}

	target, ok := chatStatsMentionTarget(meta, parsed.Prompt)
	if !ok {
		s.sendReplyWithPolicy(ctx, meta, chatStatsUsageMessage, replyPolicy{failureLog: "send chat stats usage failed"})

		return
	}

	roomID, err := parseSummaryInt64(meta.roomID, "room id")
	if err != nil {
		s.sendChatAnalyticsError(ctx, meta, err.Error())

		return
	}

	targetUserID, err := parseSummaryInt64(target.UserID, "mention user id")
	if err != nil {
		s.sendReplyWithPolicy(ctx, meta, "멘션 대상의 userId를 확인할 수 없습니다.", replyPolicy{failureLog: "send chat stats invalid mention failed"})

		return
	}

	stats, err := s.buildMentionChatStats(ctx, meta, roomID, targetUserID, target)
	if err != nil {
		s.sendChatAnalyticsError(ctx, meta, fmt.Sprintf("load chat stats: %v", err))

		return
	}

	s.sendReplyWithPolicy(ctx, meta, renderMentionChatStats(stats), replyPolicy{failureLog: "send chat stats reply failed"})
}

func chatStatsMentionTarget(meta *messageContext, prompt string) (IncomingMentionTarget, bool) {
	if meta == nil {
		return IncomingMentionTarget{}, false
	}

	mentions := incomingMentionTargetsWithPromptNames(prompt, meta.mentions)
	if len(mentions) == 0 {
		return IncomingMentionTarget{}, false
	}

	return mentions[0], true
}

func (s summaryController) buildMentionChatStats(
	ctx context.Context,
	meta *messageContext,
	roomID int64,
	targetUserID int64,
	target IncomingMentionTarget,
) (chatStatsResult, error) {
	records, err := s.loadChatStatsRoomEvents(ctx, roomID, targetUserID)
	if err != nil {
		return chatStatsResult{}, err
	}

	stats := summarizeChatStatsEvents(records, targetUserID, time.Now().In(chatStatsTimeZone))
	stats.history = s.loadChatStatsNicknameHistory(ctx, meta, target.UserID)
	stats.nickname = strings.TrimSpace(target.Nickname)
	if stats.nickname == "" {
		stats.nickname = latestNicknameFromHistory(stats.history)
	}
	if stats.nickname == "" {
		stats.nickname = "user:" + strings.TrimSpace(target.UserID)
	}

	return stats, nil
}
