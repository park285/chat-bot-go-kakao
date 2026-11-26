package plaintext

import (
	"strings"
	"testing"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"
)

func TestRenderMathMarkdownPreservesInvalidInput(t *testing.T) {
	t.Parallel()

	for _, input := range []string{"\xff", " \xff ", "**\xff**", "\x00CODE0\x00"} {
		if got := RenderMathMarkdown(input); got != input {
			t.Fatalf("invalid input changed: got %q, want %q", got, input)
		}
	}
}

func TestRenderMathMarkdownPreservesNestedFenceSurroundings(t *testing.T) {
	t.Parallel()

	const input = "````text\nbefore\n```go\nx\n```\nafter\n\n\n````"

	if got := RenderMathMarkdown(input); got != input {
		t.Fatalf("nested fence changed: got %q, want %q", got, input)
	}
}

func TestRenderPreservesMultilineCodeAndMalformedMath(t *testing.T) {
	t.Parallel()

	code := "``first\n# heading\n[link](https://example.com)\n~~literal~~``"
	if got := RenderMathMarkdown(code); got != code {
		t.Fatalf("multiline code changed: %q", got)
	}

	for _, input := range []string{"[\n\\frac{1}\n]", `\(\unknown{x}+\alpha\)`, `\[\unknown{x}+\alpha\]`} {
		if got := kakaoformat.Render(RenderMathMarkdown(input)); got != input {
			t.Fatalf("invalid math changed in transport: got=%q want=%q", got, input)
		}
	}
}

func TestRenderMathMarkdownCodeSpanDoesNotCrossCodeBlock(t *testing.T) {
	t.Parallel()

	input := "`before\n```tex\n\\frac{1}{2}\n```\nafter`"
	if got := RenderMathMarkdown(input); got != input {
		t.Fatalf("code block changed: got %q, want %q", got, input)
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

		if got := RenderMathMarkdown(code); got != code {
			t.Fatalf("code changed: got=%q want=%q", got, code)
		}
	})
}
