package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

func (s drawController) runDrawJob(ctx context.Context, meta *messageContext, promptText string, quotaRemaining int, release func()) {
	defer release()
	defer func() {
		if recovered := recover(); recovered != nil {
			if s.logger != nil {
				s.logger.Error("draw_job_panic", slog.Any("panic", recovered), slog.String("room", meta.roomID))
			}

			s.sendDrawFailureReply(ctx, meta)
		}
	}()

	s.handleDraw(ctx, meta, promptText, quotaRemaining)
}

func (s drawController) runDrawEditJob(ctx context.Context, meta *messageContext, promptText string, baseImage DrawImageBlob, quotaRemaining int, release func()) {
	defer release()
	defer func() {
		if recovered := recover(); recovered != nil {
			if s.logger != nil {
				s.logger.Error("draw_job_panic", slog.Any("panic", recovered), slog.String("room", meta.roomID))
			}

			s.sendDrawFailureReply(ctx, meta)
		}
	}()

	s.handleDrawEdit(ctx, meta, promptText, baseImage, quotaRemaining)
}

func cloneMessageContext(meta *messageContext) *messageContext {
	if meta == nil {
		return &messageContext{}
	}

	cloned := *meta

	return &cloned
}

func (s drawController) handleDraw(ctx context.Context, meta *messageContext, promptText string, quotaRemaining int) {
	systemInstruction := s.loadDrawSystemInstruction()
	request := s.buildDrawGenerationRequest(ctx, meta, promptText, systemInstruction)

	s.handleDrawRequest(ctx, meta, promptText, request, quotaRemaining)
}

func (s drawController) handleDrawEdit(ctx context.Context, meta *messageContext, promptText string, baseImage DrawImageBlob, quotaRemaining int) {
	systemInstruction := s.loadDrawSystemInstruction()
	request := s.buildUploadedDrawEditRequest(promptText, systemInstruction, baseImage)

	s.handleDrawRequest(ctx, meta, promptText, request, quotaRemaining)
}

func (s drawController) generateDrawImage(ctx context.Context, request drawGenerationRequest) (*DrawImageResult, error) {
	if request.edit == nil {
		result, err := s.imageCreator.GenerateImage(ctx, request.prompt, request.systemInstruction)
		if err != nil {
			return nil, fmt.Errorf("generate image: %w", err)
		}

		return result, nil
	}

	editor, ok := s.imageCreator.(imageEditor)
	if !ok {
		result, err := s.imageCreator.GenerateImage(ctx, drawEditFallbackPrompt(request.edit), request.systemInstruction)
		if err != nil {
			return nil, fmt.Errorf("generate image edit fallback: %w", err)
		}

		return result, nil
	}

	result, err := editor.GenerateImageEdit(ctx, request.edit)
	if err != nil {
		return nil, fmt.Errorf("generate image edit: %w", err)
	}

	return result, nil
}

func (s drawController) sendDrawResult(ctx context.Context, meta *messageContext, result *DrawImageResult) bool {
	if len(result.ImageData) == 0 {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.no_image"), replyPolicy{
			failureLog: "send draw no image message failed",
		})

		return false
	}

	return s.sendDrawImage(ctx, meta, result.ImageData)
}

func (s drawController) sendDrawImage(ctx context.Context, meta *messageContext, imageData []byte) bool {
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

func (s drawController) handleDrawGenerationError(ctx context.Context, meta *messageContext, err error) {
	s.logDrawGenerationError(meta, err)

	if errors.Is(err, gemini.ErrNoImagePart) {
		s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.no_image"), replyPolicy{
			failureLog: "send draw no image message failed",
		})

		return
	}

	s.sendDrawFailureReply(ctx, meta)
}

func (s drawController) logDrawGenerationError(meta *messageContext, err error) {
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

func (s drawController) sendDrawFailureReply(ctx context.Context, meta *messageContext) {
	s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.draw.failed"), replyPolicy{
		failureLog: "send draw failure message failed",
	})
}

func (s drawController) sendDrawQuotaRemainingIfKnown(ctx context.Context, meta *messageContext, remaining int) {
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

func drawSessionAnswerText(result *DrawImageResult, request drawGenerationRequest) string {
	mode := "이미지 생성 완료"

	if request.edit != nil {
		mode = "이미지 수정 완료"

		if request.edit.Refresh {
			mode = "이미지 재생성 완료"
		}
	}

	text := strings.TrimSpace(result.Text)
	if text == "" {
		return mode
	}

	if utf8.RuneCountInString(text) > 1000 {
		runes := []rune(text)

		text = string(runes[:1000])
	}

	return mode + "\n" + text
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
