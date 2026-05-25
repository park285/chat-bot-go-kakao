package chatstats

import (
	"context"
	"fmt"
	"log/slog"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const (
	chatSummaryPageLimit = 1000
	ChatSummaryWindow    = 48 * 60 * 60
	chatSummarySeparator = "════════════════════"
)

type chatSummarySourceMessage struct {
	ID        int64
	UserID    int64
	Speaker   string
	Message   string
	CreatedAt int64
}

func (c Controller) HandleChatSummaryCommand(ctx context.Context, meta *MessageMeta, _ parse.ParsedCommand) {
	if c.rejectIfBanned(meta) {
		return
	}

	if c.analytics == nil {
		c.sendChatAnalyticsError(ctx, meta, "chat analytics client is nil")

		return
	}

	start, ok := c.enqueueChatSummary(ctx, meta)
	if !ok {
		c.sendChatAnalyticsError(ctx, meta, "chat summary queue is full")

		return
	}

	if !c.sendReplyWithPolicy(ctx, meta, c.messages.Get("bot.chat_summary.progress"), ReplyPolicy{FailureLog: "send chat summary progress failed"}) {
		start <- false
		return
	}

	start <- true
}

func (c Controller) enqueueChatSummary(ctx context.Context, meta *MessageMeta) (chan<- bool, bool) {
	if c.summaryPool == nil {
		return nil, false
	}

	jobMeta := cloneMessageMeta(meta)
	jobCtx := context.WithoutCancel(ctx)
	start := make(chan bool, 1)

	if ok := c.summaryPool.TrySubmit(func() {
		if !<-start {
			return
		}

		if err := c.runChatSummary(jobCtx, jobMeta); err != nil {
			c.sendChatAnalyticsError(jobCtx, jobMeta, err.Error())
		}
	}); !ok {
		return nil, false
	}

	return start, true
}

func (c Controller) runChatSummary(ctx context.Context, meta *MessageMeta) error {
	roomID, err := parseSummaryInt64(meta.RoomID, "room id")
	if err != nil {
		return fmt.Errorf("parse chat summary room id: %w", err)
	}

	scope := ScopeFromMeta(meta)

	messages, _, err := c.loadChatSummaryMessages(ctx, meta, roomID, scope)
	if err != nil {
		return fmt.Errorf("load chat summary messages: %w", err)
	}

	if len(messages) == 0 {
		c.sendReplyWithPolicy(ctx, meta, c.messages.Get("bot.chat_summary.empty"), ReplyPolicy{FailureLog: "send empty chat summary message failed"})

		return nil
	}

	nicknames := c.loadChatSummaryNicknames(ctx, meta, roomID)
	sourceMessages := buildChatSummarySourceMessages(messages, nicknames)

	summary, err := c.generateChatSummary(ctx, scope, sourceMessages, meta.sessionModel)
	if err != nil {
		return fmt.Errorf("generate chat summary answer: %w", err)
	}

	if err := c.validateGeneratedAnswer(summary); err != nil {
		c.handleAnswerBlocked(ctx, meta, err)

		return nil
	}

	finalReply := RenderChatSummaryReply(len(sourceMessages), summary)
	if !c.sendReplyWithPolicy(ctx, meta, finalReply, ReplyPolicy{FailureLog: "send chat summary final failed"}) {
		return nil
	}

	if err := c.cursors.Store(ctx, scope, maxChatSummaryMessageID(messages)); err != nil {
		if c.logger != nil {
			c.logger.Warn(
				"chat_summary_cursor_store_failed",
				slog.Any("error", err),
				slog.String("room", meta.RoomID),
				slog.String("user_id", scope.UserID),
				slog.String("thread_id", scope.ThreadID),
			)
		}
	}

	return nil
}

func (c Controller) HandleChatVolumeCommand(ctx context.Context, meta *MessageMeta, _ parse.ParsedCommand) {
	if c.rejectIfBanned(meta) {
		return
	}

	if c.analytics == nil {
		c.sendChatAnalyticsError(ctx, meta, "chat analytics client is nil")

		return
	}

	roomID, err := parseSummaryInt64(meta.RoomID, "room id")
	if err != nil {
		c.sendChatAnalyticsError(ctx, meta, err.Error())

		return
	}

	period := "7d"

	resp, err := c.analytics.QueryMemberStats(ctx, iris.QueryMemberStatsRequest{ChatID: roomID, Period: &period, Limit: 10})
	if err != nil {
		c.sendChatAnalyticsError(ctx, meta, fmt.Sprintf("query member stats: %v", err))

		return
	}

	c.sendReplyWithPolicy(ctx, meta, renderChatVolumeReply(resp), ReplyPolicy{FailureLog: "send chat volume reply failed"})
}

func cloneMessageMeta(meta *MessageMeta) *MessageMeta {
	if meta == nil {
		return &MessageMeta{}
	}

	cloned := *meta

	return &cloned
}
