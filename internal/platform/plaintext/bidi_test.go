package plaintext

import (
	"strings"
	"testing"
	"unicode"
)

func TestStripBidiControlsRemovesEveryBidiControl(t *testing.T) {
	var input strings.Builder

	input.WriteString("앞")

	for character := rune(0); character <= unicode.MaxRune; character++ {
		if unicode.Is(unicode.Bidi_Control, character) {
			input.WriteRune(character)
		}
	}

	input.WriteString("뒤")

	if got := StripBidiControls(input.String()); got != "앞뒤" {
		t.Fatalf("StripBidiControls() = %q, want %q", got, "앞뒤")
	}
}

func TestStripBidiControlsPreservesOtherUnicode(t *testing.T) {
	const input = "한국어 العربية עברית 👩\u200d💻 A\u200bB\u2060C\ufeffD"

	if got := StripBidiControls(input); got != input {
		t.Fatalf("StripBidiControls() = %q, want unchanged %q", got, input)
	}
}

func TestStripBidiControlsRemovesControlsWithoutChangingSurroundingText(t *testing.T) {
	const input = "가\u061c나\u200e다\u200f라\u202a마\u202b바\u202c사\u202d아\u202e자\u2066차\u2067카\u2068타\u2069파"

	if got := StripBidiControls(input); got != "가나다라마바사아자차카타파" {
		t.Fatalf("StripBidiControls() = %q", got)
	}
}
