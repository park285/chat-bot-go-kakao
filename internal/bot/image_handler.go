package bot

import (
	"context"
	"fmt"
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

	if !s.ensureImageGenerationAvailable(ctx, pending.meta) {
		return
	}

	if err := s.guard.EnsureSafe(pending.prompt); err != nil {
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

	if !s.ensureImageGenerationAvailable(ctx, meta) {
		return
	}

	answer, err := s.generateImageAnswer(ctx, meta, pending.prompt, result)
	if err != nil {
		s.handleGenerationError(ctx, meta, pending.prompt, err)

		return
	}

	// guard/compose 실패 시 이미 에러 응답 전송 후 빈 문자열 반환
	if answer == "" {
		return
	}

	if err := validateGeneratedAnswer(answer); err != nil {
		s.handleAnswerBlocked(ctx, meta, err)

		return
	}

	if !s.sendAnswer(ctx, meta, answer) {
		return
	}

	s.finalizeAnswer(ctx, meta, pending.prompt, answer)
}

func (s *Service) ensureImageGenerationAvailable(ctx context.Context, meta *messageContext) bool {
	if s.imageGen != nil {
		return true
	}

	s.sendReplyWithPolicy(ctx, meta,
		s.messages.Get("bot.image.vision_unavailable"),
		replyPolicy{failureLog: "send vision unavailable message failed"},
	)

	return false
}

func (s *Service) generateImageAnswer(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	result *ImageDownloadResult,
) (string, error) {
	if err := s.guard.EnsureSafe(promptText); err != nil {
		s.handleGuardFailure(ctx, meta, err)

		return "", nil
	}

	sessionState, contextBlock := s.loadPromptInputs(ctx, meta, promptText)
	composer := newPromptComposer(s.prompts, s.guard, s.logger)

	messages, err := composer.Compose(
		sessionState,
		contextBlock.PersonalHits,
		contextBlock.PersonalRecords,
		contextBlock.KnowledgeHits,
		contextBlock.Knowledge,
		promptText,
	)
	if err != nil {
		s.handleComposeError(ctx, meta, composer, err)

		return "", nil
	}

	generationCtx, cancel := s.newGenerationContext(ctx)
	defer cancel()

	answer, err := s.imageGen.CompleteWithImage(generationCtx, messages, result.Data, result.MIMEType)
	if err != nil {
		return "", fmt.Errorf("complete with image: %w", err)
	}

	return answer, nil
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
