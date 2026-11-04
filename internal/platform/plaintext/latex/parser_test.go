package latex

import (
	"strings"
	"testing"
)

func TestParserPreservesMeaningAndUnknownInput(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct{ input, want string }{
		{`$\frac{a}{b}^2$`, "(a/b)²"},
		{`$x^{a+b}$`, "xᵃ⁺ᵇ"},
		{`$x_q+x_Q$`, "x_(q) + x_(Q)"},
		{`$\text{foo_bar}$`, "foo_bar"},
		{`$\unknown{x}+\alpha$`, `$\unknown{x}+\alpha$`},
		{`\[\frac{1}\]`, `\[\frac{1}\]`},
		{`$\frac12$`, "1/2"},
		{`$\sqrt[3]{x}$`, "∛x"},
		{`$\int_0^1 x dx$`, "∫₀¹ x dx"},
		{`$\frac{a}{\frac{b}{c}}$`, "a/(b/c)"},
	} {
		t.Run(tc.input, func(t *testing.T) {
			t.Parallel()

			if got := RenderLaTeX(tc.input); got != tc.want {
				t.Fatalf("RenderLaTeX() = %q, want %q", got, tc.want)
			}
		})
	}
}

func TestParserDepthLimitPreservesOriginal(t *testing.T) {
	t.Parallel()

	for _, input := range []string{
		"$" + strings.Repeat(`\sqrt{`, 128) + "1" + strings.Repeat("}", 128) + "$",
		"$" + strings.Repeat(`\left`, 128) + `\{x\right\}$`,
	} {
		if got := RenderLaTeX(input); got != input {
			t.Fatalf("depth limit changed original: %q", got)
		}
	}
}

// \not 피연산자도 한 단계 깊이를 쓴다. 그래야 \not 반복이 깊이 한도 없이 재귀하지 않는다.
func TestNegatedOperandConsumesDepth(t *testing.T) {
	t.Parallel()

	shallow := mathParser{input: `\not=`}
	if value, ok := shallow.atom(maxMathDepth - 1); !ok || strings.TrimSpace(value.text) != "≠" {
		t.Fatalf("atom(maxMathDepth-1) = %q, %v; want ≠", value.text, ok)
	}

	atLimit := mathParser{input: `\not=`}
	if value, ok := atLimit.atom(maxMathDepth); ok {
		t.Fatalf("atom(maxMathDepth) = %q; want depth limit rejection", value.text)
	}
}

func FuzzRenderLaTeX(f *testing.F) {
	for _, input := range []string{
		`$\frac12$`, `\left\{x\right\}`, `x^A`, `\begin{align}a&<b\end{align}`, `\unknown{x}`, `\text{a_b}`,
		"\\begin{pmatrix}1&2% & ignored\n\\\\[2pt]3&4\\end{pmatrix}",
		`\begin{alignedat}[b]{2}a&=b&c&=d\end{alignedat}`,
		`$\operatorname*{arg max}\limits_{x}\cfrac[l]{1}{2}$`,
		`\begin{array}{c|c}a&b\end{array}`,
	} {
		f.Add(input)
	}

	f.Fuzz(func(t *testing.T, input string) {
		if len(input) > 4096 {
			t.Skip()
		}

		got := RenderLaTeX(input)
		if len(got) > len(input)*32+128 {
			t.Fatalf("unbounded output: input=%d output=%d", len(input), len(got))
		}

		unknown := `\UnknownCommand{` + input + "}"
		if RenderLaTeX(unknown) != unknown {
			t.Fatal("unknown command was partially converted")
		}
	})
}
