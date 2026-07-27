package bot

import (
	"context"
	"fmt"

	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentions"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func newInMemoryChatSummaryCursorStore() chatstats.CursorStore {
	return chatstats.NewInMemoryCursorStore()
}

func chatstatsDepsVal(s *Service) chatstats.Deps {
	return chatstats.Deps{
		Analytics:         s.chatAnalytics,
		Cursors:           s.chatSummaryCursors,
		SummaryPool:       serviceChatSummaryQueue{s: s},
		Generator:         s.generator,
		Guard:             s.guard,
		Messages:          s.messages,
		Prompts:           s.prompts,
		Metrics:           chatstatsMetricsAdapter{s.metrics},
		Logger:            s.logger,
		ProfileHistory:    chatstatsProfileHistoryAdapter{s: s},
		GenerationTimeout: s.workerPolicy.chatSummaryJobTimeout,
		ChatModel:         s.defaultChatModel,
		JobTimeout:        s.workerPolicy.chatSummaryJobTimeout,
		MaxQueueAge:       s.workerPolicy.chatSummaryMaxQueueAge,
		AcquirePaidWork: func(ctx context.Context, meta *types.MessageContext) (func(), bool) {
			return acquirePaidWork(ctx, s, meta, types.ExecutionLaneStandard)
		},
		RejectIfBanned: func(meta *types.MessageContext) bool {
			return s.rejectIfBanned(meta)
		},
		SendReplyWithPolicy: func(ctx context.Context, meta *types.MessageContext, message string, policy types.ReplyPolicy) bool {
			return s.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: policy.FailureLog})
		},
		SendChatAnalyticsError: func(ctx context.Context, meta *types.MessageContext, detail string) {
			s.sendLoggedFailureReply(ctx, meta, "chat_analytics_failed", detail, "bot.errors.generation_failed", "send_chat_analytics_error_failed")
		},
		HandleAnswerBlocked: func(ctx context.Context, meta *types.MessageContext, err error) {
			s.handleAnswerBlocked(ctx, meta, err)
		},
		ValidateGeneratedAnswer:       validateGeneratedAnswer,
		NewGenerationContext:          s.newGenerationContext,
		MentionTargetsWithPromptNames: mentions.TargetsWithPromptNames,
	}
}

type serviceChatSummaryQueue struct {
	s *Service
}

func (q serviceChatSummaryQueue) TrySubmit(task workerpool.JobSpec) bool {
	return q.TrySubmitResult(task).Accepted
}

func (q serviceChatSummaryQueue) TrySubmitResult(task workerpool.JobSpec) workerpool.ManagedSubmitResult {
	if q.s == nil || q.s.chatSummaryPool == nil {
		return workerpool.ManagedSubmitResult{}
	}

	return trySubmitManagedTask(q.s.chatSummaryPool, task)
}

type chatstatsMetricsAdapter struct {
	inner botMetrics
}

func (a chatstatsMetricsAdapter) ObserveBotGenerationFailure() {
	if a.inner != nil {
		a.inner.ObserveBotGenerationFailure()
	}
}

type chatstatsProfileHistoryAdapter struct {
	s *Service
}

func (a chatstatsProfileHistoryAdapter) ListNicknameHistory(ctx context.Context, roomID, userID string, limit int) ([]chatstats.NicknameHistoryEntry, error) {
	if a.s == nil || a.s.profileLookup == nil {
		return nil, nil
	}

	if limit <= 0 {
		limit = nicknameHistoryDisplayLimit(a.s.nicknameHistoryDisplayLimits, roomID, userID)
	}

	history, err := a.s.profileLookup.ListNicknameHistory(ctx, roomID, userID, limit)
	if err != nil {
		return nil, fmt.Errorf("list profile nickname history: %w", err)
	}

	return history, nil
}
