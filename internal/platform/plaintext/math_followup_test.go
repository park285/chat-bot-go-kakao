package plaintext

import (
	"strings"
	"testing"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"
)

func TestMathFollowupThroughPlaintextTransport(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct{ name, input, want string }{
		{"comment cells", "$\\begin{pmatrix}1&2% & bogus\n\\\\3&4\\end{pmatrix}$", "( (1, 2); (3, 4) )"},
		{"row spacing", `\begin{align}a&=b\\*[2pt]c&=d\end{align}`, "┌─ align ─────\n\n│ a = b\n│ c = d\n└────────────"},
		{"natural condition", `\begin{cases}1&x>0\\0&\text{그 외}\end{cases}`, "┌─ cases ─────\n\n│ 1 if x > 0\n│ 0 그 외\n└────────────"},
		{"functions", `$\sin{x}+\log_{2}{8}+\operatorname{rank}A$`, "sin x + log₂ 8 + rank A"},
		{"nested equation", `\begin{equation*}\begin{split}a&=b\\&=c\end{split}\end{equation*}`, "┌─ split ─────\n\n│ a = b\n│ = c\n└────────────"},
		{"determinant", `$\begin{vmatrix}1&2\\3&4\end{vmatrix}$`, "| (1, 2); (3, 4) |"},
		{"angle and greek", `$\left\langle\rho,\psi\right\rangle$`, "⟨ρ,ψ⟩"},
		{"unsupported option", `\[\begin{align}a&=b\\[bad]c&=d\end{align}\]`, `\[\begin{align}a&=b\\[bad]c&=d\end{align}\]`},
		{"unsupported column spec", `$\begin{array}{c|c}1&2\end{array}$`, `$\begin{array}{c|c}1&2\end{array}$`},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if got := kakaoformat.Render(RenderMathMarkdown(tc.input)); got != tc.want {
				t.Fatalf("transport = %q, want %q", got, tc.want)
			}
		})
	}
}

func TestMathInCodeRemainsLiteralThroughPlaintextTransport(t *testing.T) {
	t.Parallel()

	for _, input := range []string{"```tex\n$\\sin{x}$\n```", "`$\\sin{x}$`"} {
		got := kakaoformat.Render(RenderMathMarkdown(input))
		if !strings.Contains(got, `$\sin{x}$`) {
			t.Fatalf("transport = %q, lost literal math in code", got)
		}
	}
}
