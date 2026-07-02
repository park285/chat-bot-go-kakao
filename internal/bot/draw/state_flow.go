package draw

import (
	"context"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

func (s Controller) finalizeDraw(ctx context.Context, meta *MessageMeta, promptText string, result *DrawImageResult, request drawGenerationRequest) {
	s.storeDrawState(ctx, meta, promptText, result, request)
	s.appendDrawSession(ctx, meta, promptText, result, request)
}

func (s Controller) storeDrawState(ctx context.Context, meta *MessageMeta, promptText string, result *DrawImageResult, request drawGenerationRequest) {
	if s.Deps.DrawStates == nil || result == nil || len(result.ImageData) == 0 {
		return
	}

	state := &ImageState{
		Prompt:    nextDrawStatePrompt(promptText, request),
		Image:     DrawImageBlob{Data: append([]byte(nil), result.ImageData...), MIMEType: result.MIMEType},
		EditCount: nextDrawEditCount(request),
	}

	storeCtx, cancel := s.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	if err := s.Deps.DrawStates.Store(storeCtx, state, meta); err != nil && s.Deps.Logger != nil {
		s.Deps.Logger.Warn("draw_state_store_failed", slog.Any("error", err), slog.String("room", meta.RoomID))
	}
}

func (s Controller) appendDrawSession(ctx context.Context, meta *MessageMeta, promptText string, result *DrawImageResult, request drawGenerationRequest) {
	answer := drawSessionAnswerText(result, request)
	if strings.TrimSpace(answer) == "" {
		return
	}

	s.Deps.Runtime.FinalizeAnswer(ctx, meta, promptText, answer, answer, cliproxy.TokenUsage{}, "")
}

func drawEditFallbackPrompt(req *DrawImageEditRequest) string {
	if req == nil {
		return ""
	}

	if rendered := strings.TrimSpace(req.FallbackPrompt); rendered != "" {
		return rendered
	}

	if req.Refresh {
		return req.Prompt
	}

	previous := strings.TrimSpace(req.PreviousPrompt)
	latest := strings.TrimSpace(req.Prompt)

	if previous == "" {
		return latest
	}

	return strings.TrimSpace(fmt.Sprintf("Previous image prompt:\n%s\n\nApply this edit in the next image:\n%s", previous, latest))
}

func nextDrawStatePrompt(promptText string, request drawGenerationRequest) string {
	if request.edit == nil {
		return truncateDrawStatePrompt(promptText)
	}

	if request.edit.Refresh {
		return truncateDrawStatePrompt(request.edit.Prompt)
	}

	previous := strings.TrimSpace(request.edit.PreviousPrompt)
	if previous == "" {
		return truncateDrawStatePrompt(promptText)
	}

	return truncateDrawStatePrompt(previous + "\nEdit request: " + strings.TrimSpace(promptText))
}

func nextDrawEditCount(request drawGenerationRequest) int {
	if request.edit == nil || request.edit.Refresh || request.previousState == nil {
		return 0
	}

	return request.edit.EditCount + 1
}
