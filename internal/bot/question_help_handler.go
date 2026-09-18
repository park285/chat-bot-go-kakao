package bot

import (
	"context"

	"github.com/park285/shared-go/v2/pkg/reflectutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (s *Service) handleAskUsageCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	s.metrics.ObserveBotAskAccepted()

	usePlaintext := parsed.Kind == parse.CommandAskUsageText || reflectutil.IsNil(s.imageReplier)
	if !usePlaintext && !allowQuestionHelpCards(s, meta) {
		s.metrics.ObserveQuestionHelpCardsThrottled()

		usePlaintext = true
	}

	if usePlaintext {
		if !s.applyReplyPolicy(sendQuestionHelpText(ctx, s, meta, questionStatusDashboard(ctx, s, meta), "plaintext"), meta, types.ReplyPolicy{
			FailureLog: "send_usage_message_failed",
			ObserveSuccess: func(metrics types.ReplyObserver) {
				metrics.ObserveBotUsageReply()
			},
		}) {
			reportQuestionProcessingFailure(ctx, s)
		}

		return
	}

	if !s.applyReplyPolicy(sendQuestionHelpText(ctx, s, meta, questionStatusCompactDashboard(ctx, s, meta), "status"), meta, types.ReplyPolicy{
		FailureLog: "send_usage_message_failed",
	}) {
		reportQuestionProcessingFailure(ctx, s)

		return
	}

	if !s.applyReplyPolicy(sendQuestionHelpCards(ctx, s, meta), meta, types.ReplyPolicy{
		FailureLog: "send_usage_cards_failed",
		ObserveSuccess: func(metrics types.ReplyObserver) {
			metrics.ObserveBotUsageReply()
		},
	}) {
		reportQuestionProcessingFailure(ctx, s)
	}
}

func allowQuestionHelpCards(s *Service, meta *types.MessageContext) bool {
	if s == nil || meta == nil {
		return false
	}

	return s.questionStatus.HelpCards.Allow(meta.RoomID, meta.UserID)
}
