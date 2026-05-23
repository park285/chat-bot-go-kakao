package bot

import (
	"context"
	"log/slog"
)

func (s *Service) sendLoggedFailureReply(ctx context.Context, meta *messageContext, logKey, detail, messageKey, failureLog string) {
	if s.logger != nil {
		s.logger.Warn(logKey,
			slog.String("error", detail),
			slog.String("room", meta.RoomID),
		)
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get(messageKey), replyPolicy{
		failureLog: failureLog,
	})
}
