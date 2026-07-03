package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func (s *Service) handleHangangCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.hangang == nil {
		s.sendHangangError(ctx, meta, "hangang reporter is nil")

		return
	}

	result, err := s.hangang.Report(ctx)
	if err != nil {
		s.sendHangangError(ctx, meta, err.Error())

		return
	}

	s.sendReplyWithPolicy(ctx, meta, result, replyPolicy{failureLog: "send_hangang_reply_failed"})
}

func (s *Service) sendHangangError(ctx context.Context, meta *messageContext, detail string) {
	s.sendLoggedFailureReply(ctx, meta, "hangang_report_failed", detail, "bot.hangang.error", "send_hangang_error_message_failed")
}
