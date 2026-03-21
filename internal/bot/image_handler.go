package bot

import (
	"context"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func (s *Service) handleAskImageCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	userID := strings.TrimSpace(meta.userID)
	if userID == "" {
		s.observeIgnoredCommand()

		return
	}

	s.metrics.ObserveBotAskAccepted()

	s.pendingImages.Store(parsed.Prompt, meta)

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
	meta := messageContextFromIncoming(msg)

	userID := strings.TrimSpace(meta.userID)
	if userID == "" {
		return
	}

	pending, ok := s.pendingImages.Take(meta)
	if !ok {
		s.logImageNoPending(meta.roomID, userID)

		return
	}

	if s.imageGen == nil {
		s.sendReplyWithPolicy(ctx, pending.meta,
			s.messages.Get("bot.image.vision_unavailable"),
			replyPolicy{failureLog: "send vision unavailable message failed"},
		)

		return
	}

	if err := s.guard.EnsureSafeFrom(pending.prompt, "user_prompt"); err != nil {
		s.handleGuardFailure(ctx, pending.meta, err)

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

	s.handleImageAnswer(ctx, pending, result)
}

func (s *Service) handleImageAnswer(ctx context.Context, pending *pendingImageQuestion, result *ImageDownloadResult) {
	meta := pending.meta

	if !s.tryAcquireUserLock(ctx, meta) {
		return
	}

	defer s.releaseUserLock(meta)

	s.runAnswerPipeline(ctx, meta, pending.prompt, func(ctx context.Context, messages []cliproxy.Message) (string, error) {
		return s.imageGen.CompleteWithImage(ctx, cliproxy.ImageCompletionRequest{
			Messages:  messages,
			ImageData: result.Data,
			MIMEType:  result.MIMEType,
		})
	})
}

func (s *Service) logImageNoPending(roomID, userID string) {
	if s.logger == nil {
		return
	}

	s.logger.Debug("image_no_pending_question",
		slog.String("room", roomID),
		slog.String("user_id", userID),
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
