package parse

import (
	"strings"
	"unicode"
	"unicode/utf8"
)

func isPositiveIntegerArg(raw string) bool {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return false
	}

	for _, ch := range trimmed {
		if ch < '0' || ch > '9' {
			return false
		}
	}

	return true
}

func parseCommandRest(raw, command string) (string, bool) {
	if !strings.HasPrefix(raw, command) {
		return "", false
	}

	if len(raw) == len(command) {
		return "", true
	}

	next, _ := utf8.DecodeRuneInString(raw[len(command):])
	if !unicode.IsSpace(next) {
		return "", false
	}

	return raw[len(command):], true
}
