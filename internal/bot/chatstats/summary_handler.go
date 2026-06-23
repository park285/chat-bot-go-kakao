package chatstats

import (
	"context"
	"fmt"
	"log/slog"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	chatSummaryPageLimit = 1000
	chatSummarySeparator = "════════════════════"
)

type chatSummarySourceMessage struct {
	ID        int64
	UserID    int64
	Speaker   string
	Message   string
	CreatedAt int64
}

func (c Controller) HandleChatSummaryCommand(ctx context.Context, meta *MessageMeta, _ parse.ParsedCommand, release func()) {
	if c.Deps.RejectIfBanned(meta) {
		releaseSummaryLock(release)

		return
	}

	if c.Deps.Analytics == nil {
		releaseSummaryLock(release)
		c.Deps.SendChatAnalyticsError(ctx, meta, "chat analytics client is nil")

		return
	}

	start, ok := c.enqueueChatSummary(ctx, meta, release)
	if !ok {
		releaseSummaryLock(release)
		c.Deps.SendChatAnalyticsError(ctx, meta, "chat summary queue is full")

		return
	}

	if !c.Deps.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.chat_summary.progress"), ReplyPolicy{FailureLog: "send_chat_summary_progress_failed"}) {
		start <- false
		return
	}

	start <- true
}

func releaseSummaryLock(release func()) {
	if release != nil {
		release()
	}
}

func (c Controller) enqueueChatSummary(ctx context.Context, meta *MessageMeta, release func()) (chan<- bool, bool) {
	if c.Deps.SummaryPool == nil {
		return nil, false
	}

	jobMeta := cloneMessageMeta(meta)
	jobCtx := bottypes.WithoutCancelWithRequestDeadlineValue(ctx)
	start := make(chan bool, 1)

	if ok := c.Deps.SummaryPool.TrySubmit(func() {
		defer releaseSummaryLock(release)

		if !<-start {
			return
		}

		if err := c.runChatSummary(jobCtx, jobMeta); err != nil {
			c.Deps.SendChatAnalyticsError(jobCtx, jobMeta, err.Error())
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

	messages, err := c.loadChatSummaryMessages(ctx, meta, roomID, scope)
	if err != nil {
		return fmt.Errorf("load chat summary messages: %w", err)
	}

	if len(messages) == 0 {
		c.Deps.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.chat_summary.empty"), ReplyPolicy{FailureLog: "send_empty_chat_summary_message_failed"})

		return nil
	}

	nicknames := c.loadChatSummaryNicknames(ctx, meta, roomID)
	sourceMessages := buildChatSummarySourceMessages(messages, nicknames)

	summary, err := c.generateChatSummary(ctx, scope, sourceMessages, meta.SessionModel)
	if err != nil {
		return fmt.Errorf("generate chat summary answer: %w", err)
	}

	if err := c.Deps.ValidateGeneratedAnswer(summary); err != nil {
		c.Deps.HandleAnswerBlocked(ctx, meta, err)

		return nil
	}

	finalReply := RenderChatSummaryReply(len(sourceMessages), summary)
	if !c.Deps.SendReplyWithPolicy(ctx, meta, finalReply, ReplyPolicy{FailureLog: "send_chat_summary_final_failed"}) {
		return nil
	}

	if err := c.Deps.Cursors.Store(ctx, scope, maxChatSummaryMessageID(messages)); err != nil {
		if c.Deps.Logger != nil {
			c.Deps.Logger.Warn(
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
	if c.Deps.RejectIfBanned(meta) {
		return
	}

	if c.Deps.Analytics == nil {
		c.Deps.SendChatAnalyticsError(ctx, meta, "chat analytics client is nil")

		return
	}

	roomID, err := parseSummaryInt64(meta.RoomID, "room id")
	if err != nil {
		c.Deps.SendChatAnalyticsError(ctx, meta, err.Error())

		return
	}

	period := "7d"

	resp, err := c.Deps.Analytics.QueryMemberStats(ctx, iris.QueryMemberStatsRequest{ChatID: roomID, Period: &period, Limit: 10})
	if err != nil {
		c.Deps.SendChatAnalyticsError(ctx, meta, fmt.Sprintf("query member stats: %v", err))

		return
	}

	c.Deps.SendReplyWithPolicy(ctx, meta, renderChatVolumeReply(resp), ReplyPolicy{FailureLog: "send_chat_volume_reply_failed"})
}

func cloneMessageMeta(meta *MessageMeta) *MessageMeta {
	if meta == nil {
		return &MessageMeta{}
	}

	cloned := *meta

	return &cloned
}
