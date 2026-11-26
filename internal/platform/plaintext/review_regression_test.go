package plaintext

import (
	"strings"
	"testing"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"
)

func TestReviewPreservesUnsupportedMathAndNestedLiterals(t *testing.T) {
	t.Parallel()

	for _, input := range []string{
		`$\unknown{(\frac{1}{2})}$`,
		`$$\unknown{(\frac{1}{2})}$$`,
		`\[\unknown{(\frac{1}{2})}\]`,
	} {
		if got := kakaoformat.Render(RenderMathMarkdown(input)); got != input {
			t.Errorf("math transport(%q) = %q", input, got)
		}
	}

	for _, input := range []string{
		"[x](https://example.com/`item`)",
		"`[x](https://example.com/item)`",
	} {
		if got := RenderMathMarkdown(input); got != input {
			t.Errorf("RenderMathMarkdown(%q) = %q", input, got)
		}
	}
}

func TestReviewPlainLinkDoesNotLeakInternalMarkers(t *testing.T) {
	t.Parallel()

	input := "[x](https://example.com/`item`)"
	got := kakaoformat.Render(input)

	if strings.ContainsRune(got, '\x00') || !strings.Contains(got, "https://example.com/`item`") {
		t.Fatalf("kakaoformat.Render(%q) = %q", input, got)
	}
}

func TestReviewNestedExpressionAndURLLabel(t *testing.T) {
	t.Parallel()

	for _, input := range []string{`$$\begin{pmatrix}1&2\\3&4\end{pmatrix}$$`, `\[\begin{pmatrix}1&2\\3&4\end{pmatrix}\]`} {
		if got := RenderMathMarkdown(input); strings.TrimSpace(got) != "( (1, 2); (3, 4) )" {
			t.Errorf("RenderMathMarkdown(%q) = %q", input, got)
		}
	}

	input := `[https://example.com/x](https://example.com/y)`
	if got := RenderMathMarkdown(input); got != input {
		t.Errorf("RenderMathMarkdown(%q) = %q", input, got)
	}
}
