package bot

import (
	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

type (
	chatStatsResult         = chatstats.ChatStatsResult
	chatStatsPeriodCounters = chatstats.ChatStatsPeriodCounters
)

const (
	chatStatsEventPageLimit = chatstats.ChatStatsEventPageLimit
	chatStatsBarWidth       = chatstats.ChatStatsBarWidth
	chatSummaryWindow       = chatstats.ChatSummaryWindow
)

var (
	chatStatsTimeZone        = chatstats.ChatStatsTimeZone
	summarizeChatStatsEvents = chatstats.SummarizeChatStatsEvents
	renderMentionChatStats   = chatstats.RenderMentionChatStats
	renderChatSummaryReply   = chatstats.RenderChatSummaryReply
)
