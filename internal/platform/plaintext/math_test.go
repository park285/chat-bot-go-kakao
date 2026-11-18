package plaintext

import (
	"testing"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"
)

func TestRenderMathPreservesMarkdownAndCode(t *testing.T) {
	t.Parallel()

	prefix := "# 제목\n**강조**와 [링크](https://example.com)\n- 항목\n> 인용\n"
	code := "\n```tex\n\\[\\frac{5}{2}\\]\n```\n`$\\frac{5}{2}$`\n````\n```tex\n$\\pi$\n```\n````"
	input := prefix + `\(\frac{5\cdot4}{2}=10\)` + code
	want := prefix + "(5 · 4)/2 = 10" + code

	if got := RenderMath(input); got != want {
		t.Fatalf("RenderMath() = %q, want %q", got, want)
	}
}

func TestRenderMathLadderAnswer(t *testing.T) {
	t.Parallel()

	input := "선택지가 5개라면\n[\n\\frac{5\\cdot4}{2}=10\n]\n개입니다. 또한 (\\frac{n(n-1)}{2})입니다."
	want := "선택지가 5개라면\n\n(5 · 4)/2 = 10\n\n개입니다. 또한 ((n(n - 1))/2)입니다."

	if got := RenderMath(input); got != want {
		t.Fatalf("RenderMath() = %q, want %q", got, want)
	}
}

func TestRenderMathLadderSequenceAndLooseCommands(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct{ input, want string }{
		{`(a_1,a_2,\dots,a_n)`, "(a₁,a₂,…,aₙ)"},
		{`(\binom n2)`, "(C(n, 2))"},
		{`(\dfrac{1}{2})`, "(1/2)"},
		{"[\nC:\\alpha\\beta\n]", "[\nC:\\alpha\\beta\n]"},
	} {
		t.Run(tc.input, func(t *testing.T) {
			t.Parallel()

			if got := RenderMath(tc.input); got != tc.want {
				t.Fatalf("RenderMath() = %q, want %q", got, tc.want)
			}
		})
	}
}

func TestRenderMathBoxedLadderBound(t *testing.T) {
	t.Parallel()

	input := "[\n\\boxed{\\binom n2=\\frac{n(n-1)}2}\n]"
	want := "\n[C(n, 2) = (n(n - 1))/2]\n"

	if got := RenderMath(input); got != want {
		t.Fatalf("RenderMath() = %q, want %q", got, want)
	}
}

func TestRenderMathKeepsCurrencyBesideMath(t *testing.T) {
	t.Parallel()

	input := `가격은 $5부터 $10까지입니다. 수식: $\frac{5}{2}$`
	want := `가격은 $5부터 $10까지입니다. 수식: 5/2`

	if got := RenderMath(input); got != want {
		t.Fatalf("RenderMath() = %q, want %q", got, want)
	}
}

func TestMathAndMarkdownRenderersHaveIndependentEffects(t *testing.T) {
	t.Parallel()

	input := "# 제목\n" + `**계산**: $\frac{5}{2}$`

	for _, tc := range []struct {
		name   string
		render func(string) string
		want   string
	}{
		{name: "math only", render: RenderMath, want: "# 제목\n**계산**: 5/2"},
		{name: "markdown only", render: RenderMarkdown, want: "**【제목】**\n\n" + `**계산**: $\frac{5}{2}$`},
		{name: "plain markdown only", render: kakaoformat.Render, want: "【제목】\n\n" + `❪계산❫: $\frac{5}{2}$`},
		{name: "combined", render: RenderKakao, want: "**【제목】**\n\n**계산**: 5/2"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if got := tc.render(input); got != tc.want {
				t.Fatalf("render() = %q, want %q", got, tc.want)
			}
		})
	}
}
