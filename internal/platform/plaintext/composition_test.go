package plaintext

import (
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"
)

func TestMathEmptyLinkDestinations(t *testing.T) {
	t.Parallel()

	for _, input := range []string{"[x]()", "[]()", "[x]() 다음 " + `$\frac12$`} {
		want := strings.ReplaceAll(input, `$\frac12$`, "1/2")
		if got := RenderMathMarkdown(input); got != want {
			t.Errorf("input=%q got=%q", input, got)
		}
	}
}

func TestMathRepeatedIncompleteAmountFormula(t *testing.T) {
	t.Parallel()

	input := strings.Repeat("$1{", 100000)
	if got := RenderMathMarkdown(input); got != input {
		t.Fatal("incomplete formulas were changed")
	}
}

func TestCompositionMathMeaning(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct{ input, want string }{
		{`$\frac12\frac34$`, "1/2 · 3/4"},
		{`$2\frac34$`, "2 3/4"},
		{`$\sqrt[2]{9}=3$`, "√9 = 3"},
		{`$\sqrt[n+1]{x}$`, "root[n + 1](x)"},
		{`$\sqrt[\frac12]{x}$`, "root[1/2](x)"},
		{`$\sqrt[\sqrt[3]{n}]{x}$`, "root[∛n](x)"},
		{`$\overline{a+b}$`, "overline(a + b)"},
		{`$\vec{AB}$`, "vec(AB)"},
		{`$\|x\|$`, "‖x‖"},
		{`$\left\|x\right\|$`, "‖x‖"},
		{`$\mathbf{0}+0$`, "𝟎 + 0"},
		{`$\sum+\Sigma+\prod+\Pi$`, "∑ + Σ + ∏ + Π"},
		{`$\begin{pmatrix}a&b\end{pmatrix}$`, "( (a, b) )"},
		{`$\begin{pmatrix}a b\end{pmatrix}$`, "( ((a b)) )"},
		{`$\begin{pmatrix}&1\\0&\end{pmatrix}$`, "( (, 1); (0, ) )"},
		{`$\begin{pmatrix}1\\0\end{pmatrix}$`, "( (1); (0) )"},
		{`\begin{pmatrix}a\end{pmatrix}^2`, "( (a) )²"},
		{`$x^{\text{a b}}+x^{\text{ab}}$`, "x^(a b) + xᵃᵇ"},
		{`$x_{\text{a e}}+x_{\text{ae}}$`, "x_(a e) + xₐₑ"},
		{`$\text{A\&B}$`, "A&B"},
		{`$x+\$+y$`, "x + $ + y"},
		{`$\text{https://example.com}$`, "https://example.com"},
		{`$\text{value $x^2$}$`, "value x²"},
		{`$\text{한글 수식}$`, "한글 수식"},
		{`$\frac12$.`, "1/2."},
		{`$x^2 $`, "x²"},
		{`$x^2$와 $y^2$2개`, "x²와 y²2개"},
		{`가격 $5, 수식 $\frac12$`, "가격 $5, 수식 1/2"},
		{`$a\to b$`, "a → b"},
		{`$\lim_{n\to\infty}a_n$`, "lim[_(n → ∞)] aₙ"},
		{`$a\implies b\iff c$`, "a ⇒ b ⟺ c"},
		{`$\mathrm{kg}$`, "kg"},
		{`$f\colon A\rightarrow B$`, "f: A → B"},
		{"\\[1 % +100\n+1=2\\]", "\n1 + 1 = 2\n"},
		{"[\n(1,2,3,\\dots,n)\\to(n,n-1,\\dots,1)\n]", "\n(1,2,3,…,n) → (n,n - 1,…,1)\n"},
	} {
		t.Run(tc.input, func(t *testing.T) {
			t.Parallel()

			if got := kakaoformat.Render(RenderMathMarkdown(tc.input)); got != strings.TrimSpace(tc.want) {
				t.Fatalf("got %q, want %q", got, tc.want)
			}
		})
	}
}

func TestCompositionNestedEnvironments(t *testing.T) {
	t.Parallel()

	for _, inner := range []string{"pmatrix", "bmatrix"} {
		input := `$\begin{pmatrix}\begin{` + inner + `}a&b\end{` + inner + `}&c\end{pmatrix}$`
		got := RenderMathMarkdown(input)

		if strings.Contains(got, `\begin`) || !strings.Contains(got, "a, b") || !strings.Contains(got, ", c") {
			t.Fatalf("nested matrix lost structure: %q", got)
		}
	}

	invalid := `$\begin{pmatrix}a\end{bmatrix}$`
	if got := kakaoformat.Render(RenderMathMarkdown(invalid)); got != invalid {
		t.Fatalf("mismatched environment changed: %q", got)
	}
}

func TestCompositionPreservesInvalidAndNonMath(t *testing.T) {
	t.Parallel()

	for _, input := range []string{
		`$\sqrt[\unknown{n}]{x}$`, `$\left(x+1$`, `$x+1\right)$`, `$x^{}^2$`, `$\frac{1}{2$`,
	} {
		if got := kakaoformat.Render(RenderMathMarkdown(input)); got != input {
			t.Errorf("input=%q got=%q", input, got)
		}
	}

	for _, input := range []string{
		"[\n(\\frac12)+\\unknown{x}\n]", "[\n변수 foo_bar와 \\alpha를 사용\n]",
		"[ref]: /$x^2$/file\n\n[link][ref]", `(C:\alpha\beta)`,
		"원문 \x00MATHCODE0\x00와 `$x$`",
		"~~~tex\n$\\frac12$\n~~~", "> ~~~tex\n> $\\frac12$\n> ~~~",
		"- ~~~tex\n  $\\frac12$\n  ~~~", "> ```tex\n> $\\frac12$\n> ````",
	} {
		if got := RenderMathMarkdown(input); got != input {
			t.Errorf("input=%q got=%q", input, got)
		}
	}
}

func TestCompositionNoGeneratedMarkers(t *testing.T) {
	t.Parallel()

	for _, font := range []string{"mathbf", "mathbb", "mathcal", "mathfrak"} {
		for _, body := range []string{`\$5`, "`x`", `[x](y)`, "https://example.com "} {
			input := `$\` + font + `{` + body + `}$`

			got := RenderMathMarkdown(input)
			if strings.ContainsRune(got, 0) || strings.Contains(got, "MATHCODE") {
				t.Errorf("input=%q got=%q", input, got)
			}
		}
	}
}

func TestCompositionMarkdownTransport(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct{ input, want string }{
		{`$\text{[x](y)}$`, "[x](y)"},
		{`$\text{**hello**}$`, "**hello**"},
		{`$\text{&amp;}$`, "&amp;"},
		{`$\text{0)}$`, "0)"},
		{`$\text{0.}$`, "0."},
		{`$[a](x_q)$`, "[a](x_(q))"},
		{`$\mathbf{\$5}$`, "$𝟓"},
		{`\[\text{\# title}\]`, "# title"},
		{`$\text{https://example.com/a_b}$`, "https://example.com/a_b"},
	} {
		if got := kakaoformat.Render(RenderMathMarkdown(tc.input)); got != tc.want {
			t.Errorf("input=%q got=%q want=%q", tc.input, got, tc.want)
		}
	}

	input := "| expr | meaning |\n| --- | --- |\n| $\\|x\\|$ | norm |"
	got := kakaoformat.Render(RenderMathMarkdown(input))

	if !strings.Contains(got, "‖x‖") || !strings.Contains(got, "norm") {
		t.Fatalf("table content lost: %q", got)
	}
}

func FuzzMathMarkdownMarkers(f *testing.F) {
	for _, input := range []string{`$\mathbf{\$5}$`, `$\frac12$`, "[\n\\alpha\n]", `$\text{[x](y)}$`, "[x]()", "[]()"} {
		f.Add(input)
	}

	f.Fuzz(func(t *testing.T, input string) {
		if len(input) > 4096 || strings.ContainsRune(input, 0) {
			t.Skip()
		}

		done := make(chan string, 1)

		go func() { done <- RenderMathMarkdown(input) }()

		select {
		case got := <-done:
			if strings.ContainsRune(got, 0) {
				t.Fatalf("generated NUL: %q", got)
			}
		case <-time.After(time.Second):
			t.Fatal("bounded input did not finish")
		}
	})
}
