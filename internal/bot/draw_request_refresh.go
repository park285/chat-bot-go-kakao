package bot

import (
	"log/slog"
	"strings"
)

func (s drawController) buildDrawRefreshPrompt(state *drawImageState, latestPrompt string) string {
	previous := ""

	if state != nil {
		previous = strings.TrimSpace(state.Prompt)
	}

	rendered, err := s.prompts.Render("image_generation.edit_refresh_user", map[string]string{
		"previous": previous,
		"latest":   strings.TrimSpace(latestPrompt),
	})
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("draw_refresh_prompt_render_failed", slog.Any("error", err))
		}

		return buildDrawRefreshPrompt(state, latestPrompt)
	}

	return strings.TrimSpace(rendered)
}

func (s drawController) buildDrawEditFallbackPrompt(req *DrawImageEditRequest) string {
	if req == nil {
		return ""
	}

	if req.Refresh {
		return req.Prompt
	}

	previous := strings.TrimSpace(req.PreviousPrompt)
	latest := strings.TrimSpace(req.Prompt)

	if previous == "" {
		return latest
	}

	rendered, err := s.prompts.Render("image_generation.edit_fallback_user", map[string]string{
		"previous": previous,
		"latest":   latest,
	})
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("draw_edit_fallback_prompt_render_failed", slog.Any("error", err))
		}

		return drawEditFallbackPrompt(req)
	}

	return strings.TrimSpace(rendered)
}
