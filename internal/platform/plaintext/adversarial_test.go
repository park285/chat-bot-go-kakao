package plaintext

import (
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext/latex"
)

// 적대적 리뷰에서 확인한 수식 의미와 비수식 원문 손상을 회귀 검증한다.
func TestAdversarialReview(t *testing.T) {
	for _, tc := range []struct {
		name   string
		render func(string) string
		input  string
		want   string
	}{
		{"math tilde code", RenderMath, "~~~tex\n$\\frac{1}{2}$\n~~~", "~~~tex\n$\\frac{1}{2}$\n~~~"},
		{"math unclosed code", RenderMath, "```tex\n$\\frac{1}{2}$", "```tex\n$\\frac{1}{2}$"},
		{"math indented code", RenderMath, "    $\\frac{1}{2}$", "    $\\frac{1}{2}$"},
		{"math nested backticks", RenderMath, "``a` $\\frac{1}{2}$``", "``a` $\\frac{1}{2}$``"},
		{"math short closing fence", RenderMath, "````tex\n```\n$\\frac{1}{2}$\n```", "````tex\n```\n$\\frac{1}{2}$\n```"},
		{"math URL dollars", RenderMath, "[link](https://example.com/$foo$/item)", "[link](https://example.com/$foo$/item)"},
		{"math literal escaped dollars", RenderMath, `\$x\$`, `\$x\$`},
		{"math currency leading dot", RenderMath, `$.50 or $.75`, `$.50 or $.75`},
		{"math prose in parens", RenderMath, `(변수 foo_bar와 \alpha를 사용)`, `(변수 foo_bar와 α를 사용)`},
		{"math cdots", latex.RenderLaTeX, `\cdots`, "…"},
		{"math left right", latex.RenderLaTeX, `\left(x+1\right)`, "(x + 1)"},
		{"math integral", latex.RenderLaTeX, `\int_0^1 x dx`, "∫₀¹ x dx"},
		{"math set braces", latex.RenderLaTeX, `\left\{a,b\right\}`, "{a,b}"},
		{"math case sensitive exponent", latex.RenderLaTeX, `x^A`, "xᴬ"},
		{"math unmappable subscript", latex.RenderLaTeX, `x_q`, "x_(q)"},
		{"math denominator product", latex.RenderLaTeX, `\frac{a}{bc}`, "a/(bc)"},
		{"math align relation", latex.RenderLaTeX, "\\begin{align}a&<b\\end{align}", "┌─ align ─────\n\n\n│ a < b\n└────────────"},
		{"math unknown command", latex.RenderLaTeX, `\unknown{x}`, `\unknown{x}`},
		{"math malformed fraction", latex.RenderLaTeX, `\frac{1}`, `\frac{1}`},
		{"markdown code link", RenderMarkdown, "`[x](https://example.com)`", "`[x](https://example.com)`"},
		{"markdown code strike", RenderMarkdown, "`~~x~~`", "`~~x~~`"},
		{"markdown nested URL parens", RenderMarkdown, "[x](https://example.com/a_(b))", "x( https://example.com/a_(b) )"},
		{"math proper fraction", RenderMath, `$\frac{5\cdot4}{2}=10$`, "(5 · 4)/2 = 10"},
		{"math proper code", RenderMath, "```tex\n$\\frac{1}{2}$\n```", "```tex\n$\\frac{1}{2}$\n```"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			got := tc.render(tc.input)
			if got != tc.want {
				t.Errorf("input=%q got=%q want=%q", tc.input, got, tc.want)
			}
		})
	}
}

func TestAdversarialReviewScaling(t *testing.T) {
	for _, size := range []int{4096, 8192, 16384, 32768, 87381} {
		input := strings.Repeat(`\frac{1}{2}+`, size)
		started := time.Now()
		got := RenderMath("$" + input + "$")

		if want := strings.TrimSpace(strings.Repeat("1/2 + ", size)); got != want {
			t.Fatal("large formula was truncated or changed")
		}

		t.Logf("fractions=%d bytes=%d elapsed=%s output_bytes=%d", size, len(input), time.Since(started), len(got))
	}
}
