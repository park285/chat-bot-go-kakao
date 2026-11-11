package bot

import (
	"context"

	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentions"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func chatstatsDepsVal(s *Service) chatstats.Deps {
	return chatstats.Deps{
		Analytics:      s.chatAnalytics,
		Cursors:        s.chatSummaryCursors,
		SummaryPool:    serviceChatSummaryQueue{s: s},
		Generator:      s.generator,
		Guard:          s.guard,
		Messages:       s.messages,
		Prompts:        s.prompts,
		Metrics:        s.metrics,
		Logger:         s.logger,
		ProfileHistory: s.profileLookup,
		ChatModel:      s.defaultChatModel,
		JobTimeout:     s.workerPolicy.chatSummaryJobTimeout,
		MaxQueueAge:    s.workerPolicy.chatSummaryMaxQueueAge,
		AcquirePaidWork: func(ctx context.Context, meta *types.MessageContext) (func(), bool) {
			return acquirePaidWork(ctx, s, meta, types.ExecutionLaneStandard)
		},
		SendReplyWithPolicy: func(ctx context.Context, meta *types.MessageContext, message string, policy types.ReplyPolicy) bool {
			return s.sendReplyWithPolicy(ctx, meta, message, policy)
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

func (q serviceChatSummaryQueue) TrySubmitResult(task workerpool.JobSpec) workerpool.ManagedSubmitResult {
	if q.s == nil || q.s.chatSummaryPool == nil {
		return workerpool.ManagedSubmitResult{}
	}

	return q.s.chatSummaryPool.TrySubmitResult(task)
}
