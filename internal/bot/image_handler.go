package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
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

	if s.imageGen == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.image.vision_unavailable"), replyPolicy{
			failureLog: "send vision unavailable message failed",
		})

		return
	}

	if err := s.pendingImages.Store(ctx, parsed.Prompt, meta); err != nil {
		if s.logger != nil {
			s.logPendingImageCoordinationFailure("pending_image_store_failed", "pending_image_store_key_unavailable", meta, err)
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{
			failureLog: "send pending image store failure message failed",
		})

		return
	}

	s.metrics.ObserveBotAskAccepted()

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.image.waiting"), replyPolicy{
		failureLog: "send image waiting message failed",
	})
}

func (s *Service) handleAskImageTipCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.image.usage"), replyPolicy{
		failureLog: "send image usage message failed",
	})
}

//nolint:funlen // 이미지 수신 흐름은 다운로드·검증·응답 경로를 한 눈에 보여주는 편이 안전하다.
func (s *Service) handleIncomingImage(ctx context.Context, msg *IncomingMessage, imageURL string) {
	meta := messageContextFromIncoming(msg)

	userID := strings.TrimSpace(meta.userID)
	if userID == "" {
		return
	}

	pending, ok, err := s.pendingImages.Take(ctx, meta)
	if err != nil {
		if s.logger != nil {
			s.logPendingImageCoordinationFailure("pending_image_take_failed", "pending_image_take_key_unavailable", meta, err)
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.errors.generation_failed"), replyPolicy{
			failureLog: "send pending image take failure message failed",
		})

		return
	}

	if !ok {
		s.logImageNoPending(meta.roomID, userID)

		return
	}

	if s.imageGen == nil {
		s.sendReplyWithPolicy(ctx, &pending.meta,
			s.messages.Get("bot.image.vision_unavailable"),
			replyPolicy{failureLog: "send vision unavailable message failed"},
		)

		return
	}

	if guardErr := s.guard.EnsureSafeFrom(pending.prompt, "user_prompt"); guardErr != nil {
		s.handleGuardFailure(ctx, &pending.meta, guardErr)

		return
	}

	if s.logger != nil {
		s.logger.Info("image_download_attempt",
			slog.String("room", pending.meta.roomID),
			slog.String("user_id", userID),
			slog.String("image_url", imageURL),
		)
	}

	result, err := s.downloadImageFn(ctx, imageURL)
	if err != nil {
		s.logImageDownloadFailure(userID, err, imageURL)
		s.sendReplyWithPolicy(ctx, &pending.meta, s.messages.Get("bot.image.download_failed"), replyPolicy{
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
	meta := &pending.meta

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeImage, s.imageGenerationTimeout+userLockSlack)
	if !ok {
		return
	}

	defer release()

	s.runAnswerPipeline(ctx, meta, pending.prompt, CommandAskImage, s.imageGenerationTimeout, func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error) {
		answer, err := s.imageGen.CompleteWithImage(ctx, cliproxy.ImageCompletionRequest{
			Messages:  messages,
			ImageData: result.Data,
			MIMEType:  result.MIMEType,
		})
		if err != nil {
			return cliproxy.CompletionResult{}, fmt.Errorf("complete image answer: %w", err)
		}

		return cliproxy.CompletionResult{Text: answer}, nil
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

func (s *Service) logPendingImageCoordinationFailure(defaultEvent, keyUnavailableEvent string, meta *messageContext, err error) {
	if s.logger == nil {
		return
	}

	event := defaultEvent

	if errors.Is(err, ErrPendingImageCoordinationKey) {
		event = keyUnavailableEvent
	}

	fields := []any{
		slog.String("room", meta.roomID),
		slog.String("user_id", meta.userID),
		slog.String("thread_id", meta.threadID),
		slog.Any("error", err),
	}

	if meta.chatLogID != "" {
		fields = append(fields, slog.String("chat_log_id", meta.chatLogID))
	}

	if meta.observedThreadID != "" {
		fields = append(fields, slog.String("observed_thread_id", meta.observedThreadID))
	}

	s.logger.Warn(event, fields...)
}
