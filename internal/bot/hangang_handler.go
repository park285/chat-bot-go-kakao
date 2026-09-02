package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (s *Service) handleHangangCommand(ctx context.Context, meta *types.MessageContext, _ parse.ParsedCommand) {
	if s.hangang == nil {
		sendHangangError(ctx, s, meta, "hangang reporter is nil")

		return
	}

	result, err := s.hangang.Report(ctx)
	if err != nil {
		sendHangangError(ctx, s, meta, err.Error())

		return
	}

	s.sendReplyWithPolicy(ctx, meta, result, types.ReplyPolicy{FailureLog: "send_hangang_reply_failed"})
}

func sendHangangError(ctx context.Context, s *Service, meta *types.MessageContext, detail string) {
	s.sendLoggedFailureReply(ctx, meta, "hangang_report_failed", detail, "bot.hangang.error", "send_hangang_error_message_failed")
}
