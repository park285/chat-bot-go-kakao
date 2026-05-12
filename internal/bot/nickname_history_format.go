package bot

import "strings"

func nicknameHistoryDisplayValue(value, placeholder string) string {
	trimmed := strings.TrimSpace(value)
	if trimmed == "" {
		return placeholder
	}

	return trimmed
}
