package draw

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"unicode/utf8"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

func cloneMessageContext(meta *types.MessageContext) *types.MessageContext {
	if meta == nil {
		return &types.MessageContext{}
	}

	cloned := *meta

	return &cloned
}

func (s Controller) generateDrawImage(ctx context.Context, request drawGenerationRequest) (*DrawImageResult, error) {
	if request.edit == nil {
		result, err := s.Deps.ImageCreator.GenerateImage(ctx, request.prompt, request.systemInstruction)
		if err != nil {
			return nil, fmt.Errorf("generate image: %w", err)
		}

		return result, nil
	}

	editor, ok := s.Deps.ImageCreator.(ImageEditor)
	if !ok {
		return nil, ErrImageEditUnsupported
	}

	result, err := editor.GenerateImageEdit(ctx, request.edit)
	if err != nil {
		return nil, fmt.Errorf("generate image edit: %w", err)
	}

	return result, nil
}

func (s Controller) sendDrawResult(ctx context.Context, meta *types.MessageContext, result *DrawImageResult) bool {
	if result == nil || len(result.ImageData) == 0 {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.no_image"), types.ReplyPolicy{
			FailureLog: "send_draw_no_image_message_failed",
		})

		return false
	}

	return s.sendDrawImage(ctx, meta, result.ImageData)
}

func (s Controller) sendDrawImage(ctx context.Context, meta *types.MessageContext, imageData []byte) bool {
	s.Deps.Runtime.SendResponseMention(ctx, meta, "send_draw_mention_failed")

	if err := s.Deps.ImageReplier.SendImageReply(ctx, imageReplyCommand(meta, imageData)); err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Error("draw_image_send_failed", slog.Any("error", err), slog.String("room", meta.RoomID))
		}

		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.image_send_failed"), types.ReplyPolicy{
			FailureLog: "send_draw_image_failure_message_failed",
		})

		return false
	}

	return true
}

func (s Controller) handleDrawGenerationError(ctx context.Context, meta *types.MessageContext, err error) {
	s.logDrawGenerationError(meta, err)

	if errors.Is(err, ErrImageGenerationRefused) {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.errors.safety_blocked"), types.ReplyPolicy{
			FailureLog: "send_safety_block_message_failed",
		})

		return
	}

	if errors.Is(err, ErrNoImageGenerated) {
		s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.no_image"), types.ReplyPolicy{
			FailureLog: "send_draw_no_image_message_failed",
		})

		return
	}

	s.sendDrawFailureReply(ctx, meta)
}

func (s Controller) logDrawGenerationError(meta *types.MessageContext, err error) {
	s.Deps.Metrics.ObserveBotGenerationFailure()

	if s.Deps.Logger != nil {
		if errors.Is(err, ErrImageGenerationRefused) {
			s.Deps.Logger.Warn("draw_generation_refused",
				slog.String("reason", "provider_safety_refusal"),
				slog.String("room", meta.RoomID))

			return
		}

		if errors.Is(err, ErrNoImageGenerated) {
			s.Deps.Logger.Warn("draw_generation_no_image",
				slog.String("reason", "no_image_part"),
				slog.String("room", meta.RoomID))

			return
		}

		s.Deps.Logger.Error("draw_generation_failed", slog.Any("error", err), slog.String("room", meta.RoomID))
	}
}

func (s Controller) sendDrawFailureReply(ctx context.Context, meta *types.MessageContext) {
	s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.failed"), types.ReplyPolicy{
		FailureLog: "send_draw_failure_message_failed",
	})
}

func (s Controller) sendDrawQuotaRemainingIfKnown(ctx context.Context, meta *types.MessageContext, remaining int) {
	if remaining < 0 {
		return
	}

	s.Deps.Runtime.SendReplyWithPolicy(ctx, meta, s.Deps.Messages.Get("bot.draw.quota_remaining",
		messageprovider.P("Remaining", remaining),
		messageprovider.P("Limit", s.Deps.QuotaLimit),
	), types.ReplyPolicy{
		FailureLog:   "send_draw_quota_remaining_message_failed",
		RequestPhase: "draw-quota",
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
func imageReplyCommand(meta *types.MessageContext, imageData []byte) types.ImageReplyCommand {
	if meta == nil {
		return types.ImageReplyCommand{ImageData: append([]byte(nil), imageData...)}
	}

	threadID, threadScope := meta.OutboundThread()

	return types.ImageReplyCommand{
		RoomID:          meta.RoomID,
		ImageData:       append([]byte(nil), imageData...),
		ClientRequestID: imageReplyClientRequestID(meta, imageData),
		ThreadID:        threadID,
		ThreadScope:     threadScope,
	}
}

func imageReplyClientRequestID(meta *types.MessageContext, imageData []byte) string {
	sum := sha256.Sum256(imageData)
	return imageReplyRequestID(meta, hex.EncodeToString(sum[:]))
}

// BatchClientRequestID는 모든 command가 식별자를 가질 때만 batch 식별자를 만든다. 하나라도 비면 빈 값을
// 돌려 전송 경계에서 거절되게 하며, 식별자가 있는 일부만으로 batch ID를 만들지 않는다.
func BatchClientRequestID(commands []types.ImageReplyCommand) string {
	ids := make([]string, 0, len(commands))

	for _, command := range commands {
		id := strings.TrimSpace(command.ClientRequestID)
		if id == "" {
			return ""
		}

		ids = append(ids, id)
	}

	if len(ids) == 0 {
		return ""
	}

	sum := sha256.Sum256([]byte(strings.Join(ids, "\n")))

	return "batch-" + hex.EncodeToString(sum[:])
}
