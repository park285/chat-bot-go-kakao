package admin

import (
	"strings"
	"unicode/utf8"
)

func PreviewText(input string, maxRunes int) (string, bool) {
	input = strings.TrimSpace(input)

	if maxRunes <= 0 {
		return "", input != ""
	}

	if utf8.RuneCountInString(input) <= maxRunes {
		return input, false
	}

	runes := []rune(input)

	return strings.TrimSpace(string(runes[:maxRunes])), true
}
