package draw

import (
	"context"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func (s Controller) finalizeDraw(ctx context.Context, meta *types.MessageContext, promptText string, result *DrawImageResult, request drawGenerationRequest) {
	s.storeDrawState(ctx, meta, promptText, result, request)
	s.appendDrawSession(ctx, meta, promptText, result, request)
}

func (s Controller) storeDrawState(ctx context.Context, meta *types.MessageContext, promptText string, result *DrawImageResult, request drawGenerationRequest) {
	if s.Deps.DrawStates == nil || result == nil || len(result.ImageData) == 0 {
		return
	}

	state := &ImageState{
		Prompt:    nextDrawStatePrompt(promptText, request),
		Image:     types.ImageDownloadResult{Data: append([]byte(nil), result.ImageData...), MIMEType: result.MIMEType},
		EditCount: nextDrawEditCount(request),
	}

	storeCtx, cancel := s.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	if err := s.Deps.DrawStates.Store(storeCtx, state, meta); err != nil && s.Deps.Logger != nil {
		s.Deps.Logger.Warn("draw_state_store_failed", slog.Any("error", err), slog.String("room", meta.RoomID))
	}
}

func (s Controller) appendDrawSession(ctx context.Context, meta *types.MessageContext, promptText string, result *DrawImageResult, request drawGenerationRequest) {
	answer := drawSessionAnswerText(result, request)
	if strings.TrimSpace(answer) == "" {
		return
	}

	// 이미지는 이미 전송됐으므로 재처리하면 같은 이미지가 다시 나간다. 세션 기록 실패는 재시도하지 않고
	// 원인은 writer의 session_append_failed 로그·metric에, room 문맥은 이 로그에 남긴다.
	if !s.Deps.Runtime.FinalizeAnswer(ctx, meta, promptText, answer, cliproxy.TokenUsage{}, "") && s.Deps.Logger != nil {
		s.Deps.Logger.Warn("draw_session_finalize_failed", slog.String("room", meta.RoomID))
	}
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
