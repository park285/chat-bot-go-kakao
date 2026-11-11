package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func chatstatsDepsVal(s *Service) chatstats.Deps {
	return chatstats.Deps{
		Analytics:      s.chatAnalytics,
		Cursors:        s.chatSummaryCursors,
		Generator:      s.generator,
		Guard:          s.guard,
		Messages:       s.messages,
		Prompts:        s.prompts,
		Metrics:        s.metrics,
		Logger:         s.logger,
		Replier:        serviceRuntime{s},
		ProfileHistory: s.profileLookup,
		ChatModel:      s.defaultChatModel,
		JobTimeout:     s.workerPolicy.chatSummaryJobTimeout,
		MaxQueueAge:    s.workerPolicy.chatSummaryMaxQueueAge,
		AcquirePaidWork: func(ctx context.Context, meta *types.MessageContext) (func(), bool) {
			return acquirePaidWork(ctx, s, meta, types.ExecutionLaneStandard)
		},
		EnqueueSummaryJob: func(ctx context.Context, meta *types.MessageContext, job types.ManagedChildJob) bool {
			return submitManagedChildJob(ctx, s.chatSummaryPool, meta, job)
		},
		SendChatAnalyticsError: func(ctx context.Context, meta *types.MessageContext, detail string) {
			s.sendLoggedFailureReply(ctx, meta, "chat_analytics_failed", detail, "bot.errors.generation_failed", "send_chat_analytics_error_failed")
		},
		HandleAnswerBlocked: func(ctx context.Context, meta *types.MessageContext, err error) {
			s.handleAnswerBlocked(ctx, meta, err)
		},
	}
}
