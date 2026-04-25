package bot

import (
	"context"
	"errors"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

const drawImageTimeout = 10 * time.Minute

func (s *Service) handleDrawImageCommand(ctx context.Context, meta *messageContext, parsed ParsedCommand) {
	if s.rejectIfBanned(meta) {
		return
	}

	if s.skipThreadedImageIfGraftNotReady(meta) {
		return
	}

	if isNilDependency(s.imageCreator) || isNilDependency(s.imageReplier) {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.unavailable"), replyPolicy{
			failureLog: "send draw unavailable message failed",
		})

		return
	}

	if err := s.guard.EnsureSafeFrom(parsed.Prompt, "user_prompt"); err != nil {
		s.handleGuardFailure(ctx, meta, err)

		return
	}

	release, ok := s.acquireUserLock(ctx, meta, userLockScopeDraw, drawImageTimeout+userLockSlack)
	if !ok {
		return
	}

	if !s.enqueueDraw(ctx, meta, parsed.Prompt, release) {
		release()
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.queue_full"), replyPolicy{
			failureLog: "send draw queue full message failed",
		})

		return
	}
}

func (s *Service) enqueueDraw(ctx context.Context, meta *messageContext, promptText string, release func()) bool {
	if s.drawPool == nil {
		return false
	}

	jobMeta := cloneMessageContext(meta)
	start := make(chan struct{})

	if ok := s.drawPool.TrySubmit(func() {
		<-start
		s.runDrawJob(ctx, jobMeta, promptText, release)
	}); !ok {
		return false
	}

	s.metrics.ObserveBotAskAccepted()
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.accepted"), replyPolicy{
		failureLog: "send draw accepted message failed",
	})
	close(start)

	return true
}

func (s *Service) runDrawJob(ctx context.Context, meta *messageContext, promptText string, release func()) {
	defer release()
	defer func() {
		if recovered := recover(); recovered != nil {
			if s.logger != nil {
				s.logger.Error("draw_job_panic", slog.Any("panic", recovered), slog.String("room", meta.roomID))
			}

			s.sendDrawFailureReply(ctx, meta)
		}
	}()

	s.handleDraw(ctx, meta, promptText)
}

func cloneMessageContext(meta *messageContext) *messageContext {
	if meta == nil {
		return &messageContext{}
	}

	cloned := *meta

	return &cloned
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
	systemInstruction := s.loadDrawSystemInstruction()

	genCtx, cancel := s.newGenerationContext(ctx, drawImageTimeout)
	defer cancel()

	if s.quotaEnforcer == nil || s.isImageQuotaExemptRoom(meta) || s.isImageQuotaExemptUser(meta) {
		result, err := s.imageCreator.GenerateImage(genCtx, promptText, systemInstruction)
		if err != nil {
			s.handleDrawGenerationError(ctx, meta, err)

			return
		}

		s.sendDrawResult(ctx, meta, result)

		return
	}

	var qe *QuotaExceededError

	result, remaining, err := s.quotaEnforcer.Execute(genCtx, meta.userID, func() (*DrawImageResult, error) {
		return s.imageCreator.GenerateImage(genCtx, promptText, systemInstruction)
	})
	if err != nil {
		if errors.As(err, &qe) {
			s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.quota_exceeded",
				messageprovider.P("Used", qe.Used),
				messageprovider.P("Limit", qe.Limit),
			), replyPolicy{
				failureLog: "send draw quota exceeded message failed",
			})

			return
		}

		if errors.Is(err, ErrQuotaUnavailable) {
			s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.quota_unavailable"), replyPolicy{
				failureLog: "send draw quota unavailable message failed",
			})

			return
		}

		s.handleDrawGenerationError(ctx, meta, err)
		s.sendDrawQuotaRemainingIfKnown(ctx, meta, remaining)

		return
	}

	s.sendDrawResult(ctx, meta, result)
	s.sendDrawQuotaRemainingIfKnown(ctx, meta, remaining)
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

func (s *Service) sendDrawResult(ctx context.Context, meta *messageContext, result *DrawImageResult) bool {
	if len(result.ImageData) == 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.no_image"), replyPolicy{
			failureLog: "send draw no image message failed",
		})

		return false
	}

	return s.sendDrawImage(ctx, meta, result.ImageData)
}

func (s *Service) sendDrawImage(ctx context.Context, meta *messageContext, imageData []byte) bool {
	replyCtx := replyContext(ctx)

	if err := s.imageReplier.SendImageReply(replyCtx, imageReplyCommand(meta, imageData)); err != nil {
		if s.logger != nil {
			s.logger.Error("draw_image_send_failed", slog.Any("error", err), slog.String("room", meta.roomID))
		}

		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.image_send_failed"), replyPolicy{
			failureLog: "send draw image failure message failed",
		})

		return false
	}

	return true
}

func (s *Service) handleDrawGenerationError(ctx context.Context, meta *messageContext, err error) {
	s.logDrawGenerationError(meta, err)

	if errors.Is(err, gemini.ErrNoImagePart) {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.no_image"), replyPolicy{
			failureLog: "send draw no image message failed",
		})

		return
	}

	s.sendDrawFailureReply(ctx, meta)
}

func (s *Service) logDrawGenerationError(meta *messageContext, err error) {
	s.metrics.ObserveBotGenerationFailure()

	if s.logger != nil {
		if errors.Is(err, gemini.ErrNoImagePart) {
			s.logger.Warn("draw_generation_no_image",
				slog.String("reason", "no_image_part"),
				slog.String("room", meta.roomID))

			return
		}

		s.logger.Error("draw_generation_failed", slog.Any("error", err), slog.String("room", meta.roomID))
	}
}

func (s *Service) sendDrawFailureReply(ctx context.Context, meta *messageContext) {
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.failed"), replyPolicy{
		failureLog: "send draw failure message failed",
	})
}

func (s *Service) sendDrawQuotaRemainingIfKnown(ctx context.Context, meta *messageContext, remaining int) {
	if remaining < 0 || s.quotaEnforcer == nil {
		return
	}

	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.quota_remaining",
		messageprovider.P("Remaining", remaining),
		messageprovider.P("Limit", s.quotaEnforcer.Limit()),
	), replyPolicy{
		failureLog: "send draw quota remaining message failed",
	})
}

// imageReplyCommand는 호출 이후 원본 슬라이스 변경이 전송 데이터에 영향을 주지 않도록 이미지를 복사한다.
func imageReplyCommand(meta *messageContext, imageData []byte) ImageReplyCommand {
	if meta == nil {
		return ImageReplyCommand{ImageData: append([]byte(nil), imageData...)}
	}

	return ImageReplyCommand{
		RoomID:      meta.roomID,
		ImageData:   append([]byte(nil), imageData...),
		ThreadID:    meta.threadID,
		ThreadScope: meta.threadScope,
	}
}
