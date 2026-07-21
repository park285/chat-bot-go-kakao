package draw

import (
	"fmt"
	"log/slog"
	"strings"
)

func (s Controller) buildDrawRefreshPrompt(state *ImageState, latestPrompt string) string {
	previous := ""

	if state != nil {
		previous = strings.TrimSpace(state.Prompt)
	}

	rendered, err := s.Deps.Prompts.Render("image_generation.edit_refresh_user", map[string]string{
		"previous": previous,
		"latest":   strings.TrimSpace(latestPrompt),
	})
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("draw_refresh_prompt_render_failed", slog.Any("error", err))
		}

		return defaultDrawRefreshPrompt(state, latestPrompt)
	}

	return strings.TrimSpace(rendered)
}

func defaultDrawRefreshPrompt(state *ImageState, latestPrompt string) string {
	previous := ""

	if state != nil {
		previous = strings.TrimSpace(state.Prompt)
	}

	return strings.TrimSpace(fmt.Sprintf(`Create a fresh, clean image using the provided reference image only as visual guidance.
Minimize artifacts from repeated image edits: stippling, grain, noisy texture, blur, muddy detail, and accumulated distortion.
Preserve the stable subject identity, composition, pose, style, clothing, and important visible details; apply the latest requested changes.

Previous consolidated prompt:
%s

Latest requested change:
%s`, previous, strings.TrimSpace(latestPrompt)))
}

func (s Controller) buildDrawEditFallbackPrompt(req *DrawImageEditRequest) string {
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

	rendered, err := s.Deps.Prompts.Render("image_generation.edit_fallback_user", map[string]string{
		"previous": previous,
		"latest":   latest,
	})
	if err != nil {
		if s.Deps.Logger != nil {
			s.Deps.Logger.Warn("draw_edit_fallback_prompt_render_failed", slog.Any("error", err))
		}

		return drawEditFallbackPrompt(req)
	}

	return strings.TrimSpace(rendered)
}
