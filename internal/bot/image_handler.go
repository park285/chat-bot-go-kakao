package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const contextualImagePrompt = "첨부한 이미지를 현재 대화 맥락과 사용자의 최근 요청에 맞춰 분석해 답하세요."

func (s imageController) handleAskImageCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	userID := strings.TrimSpace(meta.userID)
	if userID == "" {
		s.observeIgnoredCommand()

		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.image.usage"), replyPolicy{
		failureLog: "send image usage message failed",
	})
}

func (s imageController) handleAskImageTipCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.image.usage"), replyPolicy{
		failureLog: "send image usage message failed",
	})
}

func (s imageController) handleIncomingImageCommand(ctx context.Context, msg *IncomingMessage, imageURL string, parsed ParsedCommand) bool {
	if !parsed.Accepted || strings.TrimSpace(parsed.Prompt) == "" {
		return false
	}

	if parsed.Kind == CommandDrawImage || parsed.Kind == CommandDrawImageEdit {
		meta := messageContextFromIncoming(msg)
		(drawController(s)).handleIncomingDrawImageEdit(ctx, meta, imageURL, parsed.Prompt, true)

		return true
	}

	if parsed.Kind != CommandAsk && parsed.Kind != CommandAskImage {
		return false
	}

	meta := messageContextFromIncoming(msg)
	if s.rejectIfBanned(meta) {
		return true
	}

	if strings.TrimSpace(meta.userID) == "" {
		s.observeIgnoredCommand()

		return true
	}

	if s.imageGen == nil {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.image.vision_unavailable"), replyPolicy{
			failureLog: "send vision unavailable message failed",
		})

		return true
	}

	if !s.resolveActiveSessionUnderLock(ctx, meta) {
		return true
	}

	s.metrics.ObserveBotAskAccepted()
	s.processImageQuestion(ctx, meta, imageURL, parsed.Prompt)

	return true
}

func (s imageController) handleIncomingReferencedImageCommand(ctx context.Context, msg *IncomingMessage, imageURL string, parsed ParsedCommand) bool {
	if !parsed.Accepted || strings.TrimSpace(parsed.Prompt) == "" {
		return false
	}

	meta := messageContextFromIncoming(msg)

	switch parsed.Kind {
	case CommandDrawImage, CommandDrawImageEdit:
		(drawController(s)).handleIncomingDrawImageEdit(ctx, meta, imageURL, parsed.Prompt, true)

		return true
	case CommandAsk, CommandAskImage:
		if s.rejectIfBanned(meta) {
			return true
		}

		if strings.TrimSpace(meta.userID) == "" {
			s.observeIgnoredCommand()

			return true
		}

		if s.imageGen == nil {
			s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.image.vision_unavailable"), replyPolicy{
				failureLog: "send vision unavailable message failed",
			})

			return true
		}

		if !s.resolveActiveSessionUnderLock(ctx, meta) {
			return true
		}

		s.metrics.ObserveBotAskAccepted()
		s.processImageQuestion(ctx, meta, imageURL, parsed.Prompt)

		return true
	default:
		return false
	}
}

func (s imageController) handleIncomingImage(ctx context.Context, msg *IncomingMessage, imageURL string) {
	meta := messageContextFromIncoming(msg)

	userID := strings.TrimSpace(meta.userID)
	if userID == "" {
		return
	}

	if s.rejectIfBanned(meta) {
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
		if shouldSkipContextualImageText(msg) {
			s.logContextualImageSkipped(meta, "non_image_command_text")

			return
		}

		if !s.shouldProcessContextualImage(ctx, meta) {
			return
		}

		s.metrics.ObserveBotAskAccepted()
		s.processImageQuestion(ctx, meta, imageURL, contextualImagePrompt)

		return
	}

	if pending.kind == CommandDrawImageEdit {
		(drawController(s)).handleIncomingDrawImageEdit(ctx, &pending.meta, imageURL, pending.prompt, false)

		return
	}

	s.processImageQuestion(ctx, &pending.meta, imageURL, pending.prompt)
}

func shouldSkipContextualImageText(msg *IncomingMessage) bool {
	if msg == nil {
		return false
	}

	parsed := ParseCommand(msg.Text)
	if !parsed.Accepted {
		return false
	}

	return parsed.Kind != CommandAsk && parsed.Kind != CommandAskImage
}

func (s imageController) shouldProcessContextualImage(ctx context.Context, meta *messageContext) bool {
	if strings.TrimSpace(meta.observedThreadID) == "" {
		s.logContextualImageSkipped(meta, "missing_observed_thread")

		return false
	}

	if !s.resolveActiveSessionUnderLock(ctx, meta) {
		return false
	}

	sessionState, ok := s.loadContextualImageSession(ctx, meta)
	if !ok {
		return false
	}

	if !sessionHasPriorUserQuestion(sessionState) {
		s.logContextualImageSkipped(meta, "missing_prior_user_question")

		return false
	}

	s.logImageContextFallback(meta.roomID, meta.userID)

	return true
}

func (s imageController) loadContextualImageSession(ctx context.Context, meta *messageContext) (session.Session, bool) {
	loadCtx, cancel := s.newDependencyContext(ctx)
	defer cancel()

	keys := meta.sessionKeyArgs()

	sessionState, err := s.sessions.Load(loadCtx, keys.roomID, keys.threadID, keys.userID)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("contextual_image_session_load_failed",
				slog.Any("error", err),
				slog.String("room", meta.roomID),
				slog.String("thread_id", meta.threadID),
				slog.String("user_id", meta.userID),
			)
		}

		return session.Session{}, false
	}

	return sessionState, true
}

func sessionHasPriorUserQuestion(sessionState session.Session) bool {
	for i := len(sessionState.Turns) - 1; i >= 0; i-- {
		turn := sessionState.Turns[i]
		if strings.TrimSpace(turn.Content) == "" {
			continue
		}

		if strings.EqualFold(strings.TrimSpace(turn.Role), "user") {
			return true
		}
	}

	return false
}

func (s imageController) processImageQuestion(ctx context.Context, meta *messageContext, imageURL, prompt string) {
	userID := strings.TrimSpace(meta.userID)
	if userID == "" {
		return
	}

	if s.imageGen == nil {
		s.sendReplyWithPolicy(ctx, meta,
			s.messages.Get("bot.image.vision_unavailable"),
			replyPolicy{failureLog: "send vision unavailable message failed"},
		)

		return
	}

	if guardErr := s.guard.EnsureSafeFrom(prompt, "user_prompt"); guardErr != nil {
		s.handleGuardFailure(ctx, meta, guardErr)

		return
	}

	if s.logger != nil {
		s.logger.Info("image_download_attempt",
			slog.String("room", meta.roomID),
			slog.String("user_id", userID),
			slog.String("image_url", imageURL),
		)
	}

	result, err := s.downloadImageFn(ctx, imageURL)
	if err != nil {
		s.logImageDownloadFailure(userID, err, imageURL)
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.image.download_failed"), replyPolicy{
			failureLog: "send image download failure message failed",
		})

		return
	}

	if s.logger != nil {
		s.logger.Info("image_download_success",
			slog.String("room", meta.roomID),
			slog.String("user_id", userID),
			slog.Int("size_bytes", len(result.Data)),
			slog.String("mime_type", result.MIMEType),
		)
	}

	s.handleImageAnswer(ctx, &pendingImageQuestion{prompt: prompt, meta: *meta}, result)
}

func (s imageController) handleImageAnswer(ctx context.Context, pending *pendingImageQuestion, result *ImageDownloadResult) {
	meta := &pending.meta

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeImage, s.imageGenerationTimeout+userLockSlack)
	if !ok {
		return
	}

	defer release()

	(answerController(s)).runAnswerPipeline(ctx, meta, pending.prompt, CommandAskImage, s.imageGenerationTimeout, func(ctx context.Context, messages []cliproxy.Message) (cliproxy.CompletionResult, error) {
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

func (s imageController) logImageContextFallback(roomID, userID string) {
	if s.logger == nil {
		return
	}

	s.logger.Debug("image_contextual_question_fallback",
		slog.String("room", roomID),
		slog.String("user_id", userID),
	)
}

func (s imageController) logContextualImageSkipped(meta *messageContext, reason string) {
	if s.logger == nil || meta == nil {
		return
	}

	s.logger.Debug("contextual_image_skipped",
		slog.String("reason", reason),
		slog.String("room", meta.roomID),
		slog.String("thread_id", meta.threadID),
		slog.String("observed_thread_id", meta.observedThreadID),
		slog.String("chat_log_id", meta.chatLogID),
		slog.String("user_id", meta.userID),
	)
}

func (s imageController) logImageDownloadFailure(userID string, err error, imageURL string) {
	if s.logger == nil {
		return
	}

	s.logger.Error("image_download_failed",
		slog.Any("error", err),
		slog.String("user_id", userID),
		slog.String("image_url", imageURL),
	)
}

func (s imageController) logPendingImageCoordinationFailure(defaultEvent, keyUnavailableEvent string, meta *messageContext, err error) {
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
