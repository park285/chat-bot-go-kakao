package bot

import (
	"context"
	"encoding/base64"
	"log/slog"
	"time"
)

const drawImageTimeout = 2 * time.Minute

func (s *Service) handleDrawImageCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	if isNilDependency(s.imageCreator) || isNilDependency(s.imageReplier) {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.unavailable"), replyPolicy{
			failureLog: "send draw unavailable message failed",
		})

		return
	}

	s.metrics.ObserveBotAskAccepted()

	if !s.tryAcquireUserLock(ctx, meta) {
		return
	}

	defer s.releaseUserLock(meta)

	s.handleDraw(ctx, meta, parsed.Prompt)
}

func (s *Service) handleDrawImageTipCommand(ctx context.Context, meta *messageContext, _ ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.usage"), replyPolicy{
		failureLog: "send draw usage message failed",
	})
}

func (s *Service) handleDraw(ctx context.Context, meta *messageContext, promptText string) {
	if err := s.guard.EnsureSafeFrom(promptText, "user_prompt"); err != nil {
		s.handleGuardFailure(ctx, meta, err)

		return
	}

	systemInstruction := s.loadDrawSystemInstruction()

	genCtx, cancel := context.WithTimeout(context.WithoutCancel(ctx), drawImageTimeout)
	defer cancel()

	result, err := s.imageCreator.GenerateImage(genCtx, promptText, systemInstruction)
	if err != nil {
		s.handleDrawGenerationError(ctx, meta, err)

		return
	}

	s.sendDrawResult(ctx, meta, result)
}

func (s *Service) loadDrawSystemInstruction() string {
	text, err := s.prompts.Static("image_generation.system")
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("draw_system_instruction_load_failed", slog.Any("error", err))
		}

		return ""
	}

	return text
}

func (s *Service) sendDrawResult(ctx context.Context, meta *messageContext, result *DrawImageResult) {
	s.sendDrawTextIfPresent(ctx, meta, result.Text)

	if len(result.ImageData) == 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.no_image"), replyPolicy{
			failureLog: "send draw no image message failed",
		})

		return
	}

	s.sendDrawImage(ctx, meta, result.ImageData)
}

func (s *Service) sendDrawTextIfPresent(ctx context.Context, meta *messageContext, text string) {
	if text == "" {
		return
	}

	if err := validateGeneratedAnswer(text); err != nil {
		if s.logger != nil {
			s.logger.Warn("draw_text_output_blocked", slog.Any("error", err))
		}

		return
	}

	if err := s.sendReply(ctx, meta, text); err != nil && s.logger != nil {
		s.logger.Warn("draw_text_send_failed", slog.Any("error", err), slog.String("room", meta.roomID))
	}
}

func (s *Service) sendDrawImage(ctx context.Context, meta *messageContext, imageData []byte) {
	encoded := base64.StdEncoding.EncodeToString(imageData)
	replyCtx := replyContext(ctx)

	if err := s.imageReplier.SendImageReply(replyCtx, imageReplyCommand(meta, encoded)); err != nil {
		if s.logger != nil {
			s.logger.Error("draw_image_send_failed", slog.Any("error", err), slog.String("room", meta.roomID))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.image_send_failed"), replyPolicy{
			failureLog: "send draw image failure message failed",
		})
	}
}

func (s *Service) handleDrawGenerationError(ctx context.Context, meta *messageContext, err error) {
	s.logDrawGenerationError(meta, err)
	s.sendDrawFailureReply(ctx, meta)
}

func (s *Service) logDrawGenerationError(meta *messageContext, err error) {
	s.metrics.ObserveBotGenerationFailure()

	if s.logger != nil {
		s.logger.Error("draw_generation_failed", slog.Any("error", err), slog.String("room", meta.roomID))
	}
}

func (s *Service) sendDrawFailureReply(ctx context.Context, meta *messageContext) {
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.failed"), replyPolicy{
		failureLog: "send draw failure message failed",
	})
}

func imageReplyCommand(meta *messageContext, imageBase64 string) ImageReplyCommand {
	if meta == nil {
		return ImageReplyCommand{ImageBase64: imageBase64}
	}

	return ImageReplyCommand{
		RoomID:      meta.roomID,
		ImageBase64: imageBase64,
		ThreadID:    meta.threadID,
		ThreadScope: meta.threadScope,
	}
}
