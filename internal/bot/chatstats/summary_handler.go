package chatstats

import (
	"context"
	"fmt"
	"log/slog"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

const (
	chatSummaryPageLimit          = 1000
	chatSummarySeparator          = "════════════════════"
	chatSummaryReplyHeading       = "✅ 채팅 "
	chatSummaryProgressMessageKey = "bot.chat_summary.progress"
)

type chatSummarySourceMessage struct {
	ID        int64
	UserID    int64
	Speaker   string
	Message   string
	CreatedAt int64
}

func (c Controller) HandleChatSummaryCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand, release func()) {
	if c.Deps.Analytics == nil {
		releaseSummaryLock(release)
		c.Deps.SendChatAnalyticsError(ctx, meta, "chat analytics client is nil")

		return
	}

	if !c.enqueueChatSummary(ctx, meta, release) {
		c.Deps.SendChatAnalyticsError(ctx, meta, "chat summary queue is full")

		return
	}
}

func releaseSummaryLock(release func()) {
	if release != nil {
		release()
	}
}

func (c Controller) enqueueChatSummary(ctx context.Context, meta *types.MessageContext, release func()) bool {
	state := &summaryJobState{}

	return c.Deps.EnqueueSummaryJob(ctx, meta, types.ManagedChildJob{
		Kind:        config.WorkerSummary,
		Timeout:     c.Deps.JobTimeout,
		MaxQueueAge: c.Deps.MaxQueueAge,
		Release:     release,
		Run: func(jobCtx context.Context, jobMeta *types.MessageContext) {
			c.runQueuedChatSummary(jobCtx, jobMeta, state)
		},
		Settle: func(cleanupCtx context.Context, jobMeta *types.MessageContext, outcome workerpool.JobOutcome) workerpool.JobOutcome {
			if state.failureReported || outcome == workerpool.JobOutcomeRejected || outcome == workerpool.JobOutcomeShutdown {
				return outcome
			}

			detail := state.failureDetail
			if detail == "" {
				detail = summaryOutcomeDetail(outcome)
			}

			if detail != "" {
				c.Deps.SendChatAnalyticsError(cleanupCtx, jobMeta, detail)
			}

			return outcome
		},
	})
}

func (c Controller) runQueuedChatSummary(ctx context.Context, meta *types.MessageContext, state *summaryJobState) {
	if c.Deps.AcquirePaidWork != nil {
		releasePaidWork, admitted := c.Deps.AcquirePaidWork(ctx, meta)
		if !admitted {
			return
		}

		defer releasePaidWork()
	}

	state.progressSent = c.Deps.Replier.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get(chatSummaryProgressMessageKey), types.ReplyPolicy{
		// 진행 안내와 최종 결과는 같은 입력에서 발생하는 서로 다른 발화다.
		RequestPhase: "summary-progress",
		FailureLog:   "send_chat_summary_progress_failed",
	})
	if !state.progressSent {
		return
	}

	if err := c.runChatSummary(ctx, meta); err != nil {
		state.failureDetail = err.Error()

		if context.Cause(ctx) == nil {
			c.Deps.SendChatAnalyticsError(ctx, meta, state.failureDetail)

			state.failureReported = true
		}
	}
}

type summaryJobState struct {
	failureDetail   string
	failureReported bool
	progressSent    bool
}

func summaryOutcomeDetail(outcome workerpool.JobOutcome) string {
	switch outcome {
	case workerpool.JobOutcomeStale:
		return "chat summary queue age exceeded"
	case workerpool.JobOutcomePanic:
		return "chat summary job panicked"
	case workerpool.JobOutcomeTimeout:
		return "chat summary job timed out"
	case workerpool.JobOutcomeCanceled:
		return "chat summary job canceled"
	case workerpool.JobOutcomeSuccess, workerpool.JobOutcomeRejected, workerpool.JobOutcomeShutdown:
		return ""
	}

	return ""
}

func (c Controller) runChatSummary(ctx context.Context, meta *types.MessageContext) error {
	roomID, err := parseSummaryInt64(meta.RoomID, "room id")
	if err != nil {
		return fmt.Errorf("parse chat summary room id: %w", err)
	}

	scope := ScopeFromMeta(meta)

	messages, rebaseCursor, err := c.loadChatSummaryMessages(ctx, meta, roomID, scope)
	if err != nil {
		return fmt.Errorf("load chat summary messages: %w", err)
	}

	if len(messages) == 0 {
		c.Deps.Replier.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.chat_summary.empty"), types.ReplyPolicy{FailureLog: "send_empty_chat_summary_message_failed"})

		return nil
	}

	nicknames := c.loadChatSummaryNicknames(ctx, meta, roomID)
	sourceMessages := buildChatSummarySourceMessages(messages, nicknames)

	summary, err := c.generateChatSummary(ctx, scope, sourceMessages, c.Deps.ChatModel)
	if err != nil {
		return fmt.Errorf("generate chat summary answer: %w", err)
	}

	if err := validateGeneratedAnswer(summary); err != nil {
		c.Deps.HandleAnswerBlocked(ctx, meta, err)

		return nil
	}

	finalReply := RenderChatSummaryReply(len(sourceMessages), summary)
	if !c.Deps.Replier.SendReplyWithPolicy(ctx, meta, finalReply, types.ReplyPolicy{FailureLog: "send_chat_summary_final_failed"}) {
		return nil
	}

	cursor := maxChatSummaryMessageID(messages)
	operation := "advance"
	storeCursor := c.Deps.Cursors.Store

	if rebaseCursor {
		operation = "rebase"
		storeCursor = c.Deps.Cursors.Rebase
	}

	if err := storeCursor(ctx, scope, cursor); err != nil {
		if c.Deps.Logger != nil {
			c.Deps.Logger.Warn(
				"chat_summary_cursor_store_failed",
				slog.Any("error", err),
				slog.String("operation", operation),
				slog.String("room", meta.RoomID),
				slog.String("user_id", privacylog.Ref(scope.UserID)),
				slog.String("thread_id", scope.ThreadID),
			)
		}
	}

	return nil
}

func (c Controller) HandleChatVolumeCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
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

	c.Deps.Replier.SendReplyWithPolicy(ctx, meta, renderChatVolumeReply(resp), types.ReplyPolicy{FailureLog: "send_chat_volume_reply_failed"})
}
