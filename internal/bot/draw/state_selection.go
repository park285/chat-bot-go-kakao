package draw

import (
	"context"
	"log/slog"
	"strings"
)

func hasReusableDrawStateScope(meta *MessageMeta) bool {
	if meta == nil {
		return false
	}

	if strings.TrimSpace(meta.ObservedThreadID) != "" {
		return true
	}

	if strings.TrimSpace(meta.ThreadID) != "" {
		return true
	}

	return isOpenChat(meta) && strings.TrimSpace(meta.ChatLogID) != ""
}

func (s Controller) loadPreviousDrawState(ctx context.Context, meta *MessageMeta) (*ImageState, bool) {
	if s.Deps.DrawStates == nil || !hasReusableDrawStateScope(meta) {
		return nil, false
	}

	stateCtx, cancel := s.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	state, ok, err := s.Deps.DrawStates.Get(stateCtx, meta)
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("draw_state_lookup_failed", slog.Any("error", err), slog.String("room", meta.RoomID))
		}

		return nil, false
	}

	if !ok || state == nil || len(state.Image.Data) == 0 {
		return nil, false
	}

	return state, true
}

func (s Controller) LoadPreviousDrawState(ctx context.Context, meta *MessageMeta) (*ImageState, bool) {
	return s.loadPreviousDrawState(ctx, meta)
}
