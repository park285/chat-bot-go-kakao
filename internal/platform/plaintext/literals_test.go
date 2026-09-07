package plaintext

import (
	"strings"
	"testing"
)

func TestRenderPreservesMultilineCodeAndMalformedMath(t *testing.T) {
	t.Parallel()

	code := "``first\n# heading\n[link](https://example.com)\n~~literal~~``"
	if got := RenderMarkdown(code); got != code {
		t.Fatalf("multiline code changed: %q", got)
	}

	for _, input := range []string{"[\n\\frac{1}\n]", `\(\unknown{x}+\alpha\)`, `\[\unknown{x}+\alpha\]`} {
		if got := RenderMath(input); got != input {
			t.Fatalf("invalid math changed: got=%q want=%q", got, input)
		}
	}
}

func TestMarkdownCodeSpanDoesNotCrossCodeBlock(t *testing.T) {
	t.Parallel()

	input := "`before\n```tex\n\\frac{1}{2}\n```\nafter`"
	got := RenderMarkdown(input)

	if strings.ContainsRune(got, '\x00') || !strings.Contains(got, `\frac{1}{2}`) {
		t.Fatalf("code block was lost or leaked a placeholder: %q", got)
	}
}

func FuzzRenderMathCodePreservation(f *testing.F) {
	for _, input := range []string{`$\frac12$`, "~~~\n`$x$`\n~~~", "`a`", "\x00MATHCODE0\x00", "\r\n## title"} {
		f.Add(input)
	}

	f.Fuzz(func(t *testing.T, input string) {
		if len(input) > 4096 {
			t.Skip()
		}

		width, run := 3, 0

		for _, char := range input {
			if char == '`' {
				run++

				width = max(width, run+1)
			} else {
				run = 0
			}
		}

		fence := strings.Repeat("`", width)
		code := fence + "\n" + input + "\n" + fence

		if got := RenderMath(code); got != code {
			t.Fatalf("code changed: got=%q want=%q", got, code)
		}
	})
}
