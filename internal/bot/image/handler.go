package image

import (
	"context"
	"errors"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const contextualImagePrompt = "첨부한 이미지를 현재 대화 맥락과 사용자의 최근 요청에 맞춰 분석해 답하세요."

func (c Controller) HandleAskImageCommand(ctx context.Context, meta *MessageMeta, _ parse.ParsedCommand) {
	if c.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	userID := strings.TrimSpace(meta.UserID)
	if userID == "" {
		c.Deps.Runtime.ObserveIgnoredCommand()

		return
	}

	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.image.usage"), ReplyPolicy{
		FailureLog: "send_image_usage_message_failed",
	})
}

func (c Controller) HandleAskImageTipCommand(ctx context.Context, meta *MessageMeta, _ parse.ParsedCommand) {
	c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.image.usage"), ReplyPolicy{
		FailureLog: "send_image_usage_message_failed",
	})
}

func (c Controller) HandleIncomingImageCommand(ctx context.Context, meta *MessageMeta, imageURL string, parsed parse.ParsedCommand) bool {
	if !parsed.Accepted || strings.TrimSpace(parsed.Prompt) == "" {
		return false
	}

	if parsed.Kind == parse.CommandDrawImage || parsed.Kind == parse.CommandDrawImageEdit {
		c.Deps.Draw.HandleIncomingDrawImageEdit(ctx, meta, imageURL, parsed.Prompt, true)

		return true
	}

	if parsed.Kind != parse.CommandAsk && parsed.Kind != parse.CommandAskImage {
		return false
	}

	if c.Deps.Runtime.RejectIfBanned(meta) {
		return true
	}

	if strings.TrimSpace(meta.UserID) == "" {
		c.Deps.Runtime.ObserveIgnoredCommand()

		return true
	}

	if !c.Deps.Runtime.ResolveActiveSessionUnderLock(ctx, meta) {
		return true
	}

	if c.EnqueueImageQuestion(ctx, meta, imageURL, parsed.Prompt) {
		c.Deps.Metrics.ObserveBotAskAccepted()
	}

	return true
}

func (c Controller) HandleIncomingReferencedImageCommand(ctx context.Context, meta *MessageMeta, imageURL string, parsed parse.ParsedCommand) bool {
	if !parsed.Accepted || strings.TrimSpace(parsed.Prompt) == "" {
		return false
	}

	switch parsed.Kind {
	case parse.CommandDrawImage, parse.CommandDrawImageEdit:
		c.Deps.Draw.HandleIncomingDrawImageEdit(ctx, meta, imageURL, parsed.Prompt, true)

		return true
	case parse.CommandAsk, parse.CommandAskImage:
		if c.Deps.Runtime.RejectIfBanned(meta) {
			return true
		}

		if strings.TrimSpace(meta.UserID) == "" {
			c.Deps.Runtime.ObserveIgnoredCommand()

			return true
		}

		if !c.Deps.Runtime.ResolveActiveSessionUnderLock(ctx, meta) {
			return true
		}

		if c.EnqueueImageQuestion(ctx, meta, imageURL, parsed.Prompt) {
			c.Deps.Metrics.ObserveBotAskAccepted()
		}

		return true
	default:
		return false
	}
}

func (c Controller) HandleIncomingImage(ctx context.Context, meta *MessageMeta, imageURL string, shouldSkipContextualText bool) {
	userID := strings.TrimSpace(meta.UserID)
	if userID == "" {
		return
	}

	if c.Deps.Runtime.RejectIfBanned(meta) {
		return
	}

	pending, ok, err := c.Deps.PendingImages.Take(ctx, meta)
	if err != nil {
		if c.Deps.Logger != nil {
			c.logPendingCoordinationFailure("pending_image_take_failed", "pending_image_take_key_unavailable", meta, err)
		}

		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.errors.generation_failed"), ReplyPolicy{
			FailureLog: "send_pending_image_take_failure_message_failed",
		})

		return
	}

	if !ok {
		if shouldSkipContextualText {
			c.logContextualImageSkipped(meta, "non_image_command_text")

			return
		}

		if !c.shouldProcessContextualImage(ctx, meta) {
			return
		}

		if c.EnqueueImageQuestion(ctx, meta, imageURL, contextualImagePrompt) {
			c.Deps.Metrics.ObserveBotAskAccepted()
		}

		return
	}

	if pending.Kind == parse.CommandDrawImageEdit {
		c.Deps.Draw.HandleIncomingDrawImageEdit(ctx, &pending.Meta, imageURL, pending.Prompt, false)

		return
	}

	c.EnqueueImageQuestion(ctx, &pending.Meta, imageURL, pending.Prompt)
}

func (c Controller) shouldProcessContextualImage(ctx context.Context, meta *MessageMeta) bool {
	if strings.TrimSpace(meta.ObservedThreadID) == "" {
		c.logContextualImageSkipped(meta, "missing_observed_thread")

		return false
	}

	if !c.Deps.Runtime.ResolveActiveSessionUnderLock(ctx, meta) {
		return false
	}

	sessionState, ok := c.loadContextualImageSession(ctx, meta)
	if !ok {
		return false
	}

	if !sessionHasPriorUserQuestion(sessionState) {
		c.logContextualImageSkipped(meta, "missing_prior_user_question")

		return false
	}

	c.logImageContextFallback(meta.RoomID, meta.UserID)

	return true
}

func (c Controller) loadContextualImageSession(ctx context.Context, meta *MessageMeta) (session.Session, bool) {
	loadCtx, cancel := c.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	keys := meta.SessionKeyArgs()

	sessionState, err := c.Deps.Sessions.Load(loadCtx, keys.RoomID, keys.ThreadID, keys.UserID)
	if err != nil {
		if c.Deps.Logger != nil {
			c.Deps.Logger.Warn("contextual_image_session_load_failed",
				slog.Any("error", err),
				slog.String("room", meta.RoomID),
				slog.String("thread_id", meta.ThreadID),
				slog.String("user_id", meta.UserID),
			)
		}

		return session.Session{}, false
	}

	return sessionState, true
}

func (c Controller) ProcessImageQuestion(ctx context.Context, meta *MessageMeta, imageURL, prompt string) {
	userID := strings.TrimSpace(meta.UserID)
	if userID == "" {
		return
	}

	if guardErr := c.Deps.Runtime.EnsureSafeFrom(prompt, "user_prompt"); guardErr != nil {
		c.Deps.Runtime.HandleGuardFailure(ctx, meta, guardErr)

		return
	}

	if c.Deps.Answer == nil || !c.Deps.Answer.SupportsVision() {
		if c.Deps.Logger != nil {
			c.Deps.Logger.Info("image_question_vision_unsupported",
				slog.String("room", meta.RoomID),
				slog.String("user_id", userID),
			)
		}

		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.image.vision_unavailable"), ReplyPolicy{
			FailureLog: "send_image_vision_unavailable_message_failed",
		})

		return
	}

	if c.Deps.Logger != nil {
		c.Deps.Logger.Debug("image_download_attempt",
			slog.String("room", meta.RoomID),
			slog.String("user_id", userID),
			slog.String("image_url", imageURL),
		)
	}

	result, err := c.Deps.Runtime.DownloadImage(ctx, imageURL)
	if err != nil {
		c.Deps.Runtime.LogImageDownloadFailure(userID, err, imageURL)
		c.Deps.Runtime.SendReplyWithPolicy(ctx, meta, c.Deps.Messages.Get("bot.image.download_failed"), ReplyPolicy{
			FailureLog: "send_image_download_failure_message_failed",
		})

		return
	}

	if c.Deps.Logger != nil {
		c.Deps.Logger.Debug("image_download_success",
			slog.String("room", meta.RoomID),
			slog.String("user_id", userID),
			slog.Int("size_bytes", len(result.Data)),
			slog.String("mime_type", result.MIMEType),
		)
	}

	c.Deps.Answer.RunImageAnswerPipeline(ctx, meta, prompt, result.Data, result.MIMEType)
}

func (c Controller) logImageContextFallback(roomID, userID string) {
	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Debug("image_contextual_question_fallback",
		slog.String("room", roomID),
		slog.String("user_id", userID),
	)
}

func (c Controller) logContextualImageSkipped(meta *MessageMeta, reason string) {
	if c.Deps.Logger == nil || meta == nil {
		return
	}

	c.Deps.Logger.Debug("contextual_image_skipped",
		slog.String("reason", reason),
		slog.String("room", meta.RoomID),
		slog.String("thread_id", meta.ThreadID),
		slog.String("observed_thread_id", meta.ObservedThreadID),
		slog.String("chat_log_id", meta.ChatLogID),
		slog.String("user_id", meta.UserID),
	)
}

func (c Controller) LogImageDownloadFailure(userID string, err error, imageURL string) {
	if c.Deps.Logger == nil {
		return
	}

	c.Deps.Logger.Error("image_download_failed",
		slog.Any("error", err),
		slog.String("user_id", userID),
		slog.String("image_url", imageURL),
	)
}

func (c Controller) logPendingCoordinationFailure(defaultEvent, keyUnavailableEvent string, meta *MessageMeta, err error) {
	if c.Deps.Logger == nil {
		return
	}

	event := defaultEvent

	if errors.Is(err, ErrPendingCoordinationKey) {
		event = keyUnavailableEvent
	}

	fields := []any{
		slog.String("room", meta.RoomID),
		slog.String("user_id", meta.UserID),
		slog.String("thread_id", meta.ThreadID),
		slog.Any("error", err),
	}

	if meta.ChatLogID != "" {
		fields = append(fields, slog.String("chat_log_id", meta.ChatLogID))
	}

	if meta.ObservedThreadID != "" {
		fields = append(fields, slog.String("observed_thread_id", meta.ObservedThreadID))
	}

	c.Deps.Logger.Warn(event, fields...)
}
