package draw

import (
	"context"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func hasReusableDrawStateScope(meta *types.MessageContext) bool {
	if meta == nil {
		return false
	}

	if strings.TrimSpace(meta.ObservedThreadID) != "" {
		return true
	}

	if strings.TrimSpace(meta.ThreadID) != "" {
		return true
	}

	return types.IsOpenChatContext(meta) && strings.TrimSpace(meta.ChatLogID) != ""
}

//nolint:nilnil // nil, false, nil은 이전 이미지가 없는 정상적인 조회 결과다.
func (s Controller) LoadPreviousDrawState(ctx context.Context, meta *types.MessageContext) (*ImageState, bool, error) {
	if !hasReusableDrawStateScope(meta) {
		return nil, false, nil
	}

	stateCtx, cancel := s.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	state, ok, err := s.Deps.DrawStates.Get(stateCtx, meta)
	if err != nil {
		return nil, false, fmt.Errorf("look up previous draw state: %w", err)
	}

	if !ok || state == nil {
		return nil, false, nil
	}

	if err := validateDrawStateInput(state, meta, defaultDrawStateLimits()); err != nil {
		s.Deps.Logger.Warn("draw_state_candidate_rejected",
			slog.Any("error", err),
		)

		return nil, false, nil
	}

	return state, true, nil
}
