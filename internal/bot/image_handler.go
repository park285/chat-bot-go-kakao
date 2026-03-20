package bot

import (
	"context"
	"log/slog"
	"strings"
)

func (s *Service) handleAskImageCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.isBannedUser(meta) {
		s.observeIgnoredCommand()
		s.logBannedUser(meta)

		return
	}

	userID := strings.TrimSpace(meta.userID)
	if userID == "" {
		s.observeIgnoredCommand()

		return
	}

	s.pendingImages.Store(userID, parsed.Prompt, meta)

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.image.waiting"), replyPolicy{
		failureLog: "send image waiting message failed",
	})
}

func (s *Service) handleAskImageTipCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.image.usage"), replyPolicy{
		failureLog: "send image usage message failed",
	})
}

func (s *Service) handleIncomingImage(ctx context.Context, msg *IncomingMessage, imageURL string) {
	userID := strings.TrimSpace(msg.UserID)
	if userID == "" {
		return
	}

	pending, ok := s.pendingImages.Take(userID)
	if !ok {
		return
	}

	if s.logger != nil {
		s.logger.Info("image_download_attempt",
			slog.String("room", pending.meta.roomID),
			slog.String("user_id", userID),
			slog.String("image_url", imageURL),
		)
	}

	result, err := downloadImage(ctx, imageURL)
	if err != nil {
		s.logImageDownloadFailure(userID, err, imageURL)
		s.sendReplyWithPolicy(ctx, pending.meta, s.messages.Get("bot.image.download_failed"), replyPolicy{
			failureLog: "send image download failure message failed",
		})

		return
	}

	if s.logger != nil {
		s.logger.Info("image_download_success",
			slog.String("room", pending.meta.roomID),
			slog.String("user_id", userID),
			slog.Int("size_bytes", len(result.Data)),
			slog.String("mime_type", result.MIMEType),
		)
	}

	// TODO: Gemini 3.1 Pro 연동 후 실제 응답 생성
	s.sendReplyWithPolicy(ctx, pending.meta,
		s.messages.Get("bot.image.download_success"),
		replyPolicy{failureLog: "send image download success message failed"},
	)
}

func (s *Service) logImageDownloadFailure(userID string, err error, imageURL string) {
	if s.logger == nil {
		return
	}

	s.logger.Error("image_download_failed",
		slog.Any("error", err),
		slog.String("user_id", userID),
		slog.String("image_url", imageURL),
	)
}
