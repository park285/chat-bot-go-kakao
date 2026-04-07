package response

import (
	"strings"
	"unicode"
)

func ResolveLocale(input string) string {
	trimmed := strings.TrimSpace(input)
	if trimmed == "" {
		return "en"
	}

	if containsRuneClass(trimmed, isHangulRune) {
		return "ko"
	}

	if containsRuneClass(trimmed, isJapaneseKanaRune) {
		return "ja"
	}

	if containsRuneClass(trimmed, isHanRune) {
		return "zh"
	}

	if containsRuneClass(trimmed, isLatinRune) {
		return "en"
	}

	return "en"
}

func containsRuneClass(input string, match func(rune) bool) bool {
	for _, r := range input {
		if match(r) {
			return true
		}
	}

	return false
}

func isHangulRune(r rune) bool {
	return unicode.Is(unicode.Hangul, r)
}

func isJapaneseKanaRune(r rune) bool {
	return unicode.In(r, unicode.Hiragana, unicode.Katakana)
}

func isHanRune(r rune) bool {
	return unicode.Is(unicode.Han, r)
}

func isLatinRune(r rune) bool {
	return unicode.In(r, unicode.Latin) && unicode.IsLetter(r)
}
