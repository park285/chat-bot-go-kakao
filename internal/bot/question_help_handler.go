package bot

import (
	"context"
	"log/slog"

	"github.com/park285/shared-go/v2/pkg/reflectutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

func (s *Service) handleAskUsageCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	s.metrics.ObserveBotAskAccepted()

	usePlaintext := parsed.Kind == parse.CommandAskUsageText || reflectutil.IsNil(s.imageReplier)
	if !usePlaintext && !allowQuestionHelpCards(ctx, s, meta) {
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

// allowQuestionHelpCards는 이 창의 첫 요청에만 카드 배치를 허용한다. 창 확인이 Valkey 오류로 실패하면
// throttled로 세지 않고 경고 로그를 남긴 뒤 전체 plaintext 도움말을 보낸다.
func allowQuestionHelpCards(ctx context.Context, s *Service, meta *types.MessageContext) bool {
	if s == nil || meta == nil {
		return false
	}

	allowed, err := s.questionStatus.HelpCards.Allow(ctx, meta.RoomID, meta.UserID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("question_help_card_limit_failed", slog.String("room", meta.RoomID), slog.String("user_id", privacylog.Ref(meta.UserID)), slog.Any("error", err))
		}

		return false
	}

	if !allowed {
		s.metrics.ObserveQuestionHelpCardsThrottled()
	}

	return allowed
}
