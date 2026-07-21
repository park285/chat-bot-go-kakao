package draw

import (
	"fmt"
	"strings"
)

func (s Controller) buildDrawRefreshPrompt(state *ImageState, latestPrompt string) (string, error) {
	previous := ""

	if state != nil {
		previous = strings.TrimSpace(state.Prompt)
	}

	rendered, err := s.Deps.Prompts.Render("image_generation.edit_refresh_user", map[string]string{
		"previous": previous,
		"latest":   strings.TrimSpace(latestPrompt),
	})
	if err != nil {
		return "", fmt.Errorf("render draw refresh prompt: %w", err)
	}

	return strings.TrimSpace(rendered), nil
}
