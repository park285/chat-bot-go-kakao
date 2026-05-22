package bot

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func (s hangangController) handleHangangCommand(ctx context.Context, meta *messageContext, _ parse.ParsedCommand) {
	if s.hangang == nil {
		s.sendHangangError(ctx, meta, "hangang reporter is nil")

		return
	}

	result, err := s.hangang.Report(ctx)
	if err != nil {
		s.sendHangangError(ctx, meta, err.Error())

		return
	}

	s.sendReplyWithPolicy(ctx, meta, result, replyPolicy{
		failureLog: "send hangang reply failed",
	})
}

func (s hangangController) sendHangangError(ctx context.Context, meta *messageContext, detail string) {
	s.sendLoggedFailureReply(ctx, meta, "hangang_report_failed", detail, "bot.hangang.error", "send hangang error message failed")
}
