package plaintext

import (
	"strings"
	"unicode"
)

func StripBidiControls(value string) string {
	return strings.Map(func(character rune) rune {
		if unicode.Is(unicode.Bidi_Control, character) {
			return -1
		}

		return character
	}, value)
}
