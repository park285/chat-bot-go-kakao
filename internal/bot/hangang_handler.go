package bot

import (
	"context"
	"log/slog"
)

func (s *Service) handleHangangCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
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

func (s *Service) sendHangangError(ctx context.Context, meta *messageContext, detail string) {
	if s.logger != nil {
		s.logger.Warn("hangang_report_failed",
			slog.String("error", detail),
			slog.String("room", meta.roomID),
		)
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.hangang.error"), replyPolicy{
		failureLog: "send hangang error message failed",
	})
}
