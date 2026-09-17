package latex

import (
	"strings"
	"testing"
)

func TestEnvironmentCommentsAndRowControls(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct{ input, want string }{
		{"$\\begin{pmatrix}1&2% & bogus\n\\\\3&4\\end{pmatrix}$", "( (1, 2); (3, 4) )"},
		{"\\begin{align}a&=b% \\\\c&=d\n\\\\e&=f\\end{align}", followupFrame("align", "a = b", "e = f")},
		{"\\begin{align}a&=b% } \\end{align}\n\\\\c&=d\\end{align}", followupFrame("align", "a = b", "c = d")},
		{`\begin{align}a&=b\\[2pt]c&=d\end{align}`, followupFrame("align", "a = b", "c = d")},
		{`\begin{align}a&=b\\*[-.5em]c&=d\end{align}`, followupFrame("align", "a = b", "c = d")},
		{`\begin{align}a&=b\\*c&=d\end{align}`, followupFrame("align", "a = b", "c = d")},
		{`\begin{align}a&=b\\ [x]&=d\end{align}`, followupFrame("align", "a = b", "[x] = d")},
		{`\begin{pmatrix}1&2\\[1ex]3&4\end{pmatrix}`, "( (1, 2); (3, 4) )"},
		{`\begin{pmatrix}\text{a\%b}&2\\3&4\end{pmatrix}`, "( ((a%b), 2); (3, 4) )"},
		{"$\\frac% ignored\n{1}{2}$", "1/2"},
		{"$\\sin% ignored\nx$", "sin x"},
		{"$a% ignored\nb$", "ab"},
		{"\\begin{align}a&=b\\\\% ignored\n[2pt]c&=d\\end{align}", followupFrame("align", "a = b", "c = d")},
	} {
		t.Run(tc.input, func(t *testing.T) {
			t.Parallel()

			if got := RenderLaTeX(tc.input); got != tc.want {
				t.Fatalf("got %q, want %q", got, tc.want)
			}
		})
	}
}

func TestAdditionalMathCommands(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct{ input, want string }{
		{`$\sin{x}$`, "sin x"},
		{`$\sin(x)$`, "sin(x)"},
		{`$\sin^{2}{x}$`, "sin² x"},
		{`$2\sin\theta$`, "2 sin θ"},
		{`$\log_{2}{8}$`, "log₂ 8"},
		{`$\operatorname{rank}A$`, "rank A"},
		{`$\operatorname*{arg max}_{x}f(x)$`, "arg max[ₓ] f(x)"},
		{`$\sum\limits_{i=1}^{n}a_i$`, "∑[ⁿᵢ₌₁] aᵢ"},
		{`$\sum\nolimits_{i=1}^{n}a_i$`, "∑ᵢ₌₁ⁿ aᵢ"},
		{`$\int\limits_0^1f(x)dx$`, "∫[¹₀] f(x)dx"},
		{`$\lim\displaylimits_{x\to0}f(x)$`, "lim[_(x → 0)] f(x)"},
		{`$\tfrac{1}{2}$`, "1/2"},
		{`$\cfrac{1}{1+\cfrac[r]{2}{3}}$`, "1/(1 + 2/3)"},
		{`$\cfrac[l]{1}{2}$`, "1/2"},
		{`$\rho+\psi+\zeta+\varphi$`, "ρ + ψ + ζ + ϕ"},
		{`$\eta+\iota+\kappa+\nu+\xi+\tau+\upsilon+\chi$`, "η + ι + κ + ν + ξ + τ + υ + χ"},
		{`$\Xi+\Upsilon+\Psi+\vartheta+\varrho+\varsigma+\varpi$`, "Ξ + Υ + Ψ + ϑ + ϱ + ς + ϖ"},
		{`$\left\langle x,y\right\rangle$`, "⟨x,y⟩"},
		{`\begin{cases}1&x>0\\0&\text{그 외}\end{cases}`, followupFrame("cases", "1 if x > 0", "0 그 외")},
		{`\begin{cases}1&\text{if }x>0\\0&\text{otherwise}\end{cases}`, followupFrame("cases", "1 if x > 0", "0 otherwise")},
	} {
		t.Run(tc.input, func(t *testing.T) {
			t.Parallel()

			if got := RenderLaTeX(tc.input); got != tc.want {
				t.Fatalf("got %q, want %q", got, tc.want)
			}
		})
	}
}

func TestAdditionalMathEnvironments(t *testing.T) {
	t.Parallel()

	const matrixRows = "(1, 2); (3, 4)"

	for _, tc := range []struct{ input, want string }{
		{`\begin{equation}a=b\end{equation}`, "a = b"},
		{`\begin{equation*}\begin{split}a&=b\\&=c\end{split}\end{equation*}`, followupFrame("split", "a = b", "= c")},
		{`\begin{split}a&=b\\&=c\end{split}`, followupFrame("split", "a = b", "= c")},
		{`\begin{gathered}[b]a=b\\c=d\end{gathered}`, followupFrame("gathered", "a = b", "c = d")},
		{`\begin{multline}a+b\\+c\end{multline}`, followupFrame("multline", "a + b", "+ c")},
		{`\begin{multline*}a+b\\+c\end{multline*}`, followupFrame("multline", "a + b", "+ c")},
		{`\begin{alignat}{2}a&=b&c&=d\end{alignat}`, followupFrame("alignat", "a = b ; c = d")},
		{`\begin{aligned}a&=b&c&=d\end{aligned}`, followupFrame("aligned", "a = b ; c = d")},
		{`\begin{alignat*}{1}a&=b\end{alignat*}`, followupFrame("alignat", "a = b")},
		{`\begin{alignedat}[t]{1}a&=b\end{alignedat}`, followupFrame("alignedat", "a = b")},
		{`\begin{array}[c]{lr}1&2\\3&4\end{array}`, matrixRows},
		{`\begin{array}{lr}1&2\\ [2pt]3&4\end{array}`, matrixRows},
		{`\begin{array}{lr}1&2\\ * [2pt]3&4\end{array}`, matrixRows},
		{`\begin{pmatrix}1&2\\ [x]&4\end{pmatrix}`, "( (1, 2); ([x], 4) )"},
		{`\begin{matrix}1&2\\3&4\end{matrix}`, matrixRows},
		{`\begin{smallmatrix}1&2\\3&4\end{smallmatrix}`, matrixRows},
		{`\begin{Bmatrix}1&2\\3&4\end{Bmatrix}`, "{ (1, 2); (3, 4) }"},
		{`\begin{vmatrix}1&2\\3&4\end{vmatrix}`, "| (1, 2); (3, 4) |"},
		{`\begin{Vmatrix}1&2\\3&4\end{Vmatrix}`, "‖ (1, 2); (3, 4) ‖"},
		{`\begin{pmatrix}\begin{matrix}1&2\\3&4\end{matrix}&5\\6&7\end{pmatrix}`, "( (((1, 2); (3, 4)), 5); (6, 7) )"},
	} {
		t.Run(tc.input, func(t *testing.T) {
			t.Parallel()

			if got := RenderLaTeX(tc.input); got != tc.want {
				t.Fatalf("got %q, want %q", got, tc.want)
			}
		})
	}
}

func TestUnsupportedMathOptionsPreserveEntireInput(t *testing.T) {
	t.Parallel()

	for _, input := range []string{
		`\begin{align}a&=b\\[x]c&=d\end{align}`,
		`\begin{align}a&=b\\[2pt c&=d\end{align}`,
		`\begin{align}a&=b\\[\baselineskip]c&=d\end{align}`,
		`\begin{alignedat}[x]{1}a&=b\end{alignedat}`,
		`\begin{alignedat}{0}a&=b\end{alignedat}`,
		`\begin{alignat}{99999999999999999999999}a&=b\end{alignat}`,
		`\begin{alignat}{1}a&=b&c&=d\end{alignat}`,
		`\begin{alignat}a&=b\end{alignat}`,
		`\begin{gathered}a&=b\end{gathered}`,
		`\begin{split}a&=b&c\end{split}`,
		`\begin{array}{c|c}1&2\end{array}`,
		`\begin{array}{*{2}{c}}1&2\end{array}`,
		`\begin{array}{c}1&2\end{array}`,
		`\begin{array}{}1\end{array}`,
		`\begin{equation}a=b\\c=d\end{equation}`,
		`$\cfrac[c]{1}{2}$`, `$\cfrac[l]{1}$`, `$\operatorname*{}x$`,
		`$x\limits_0^1$`, `$\sum\limitsUnknown_0^1$`,
		`$\begin{matrix}1&\unknown{2}\end{matrix}$`,
		`$\begin{matrix}1&2\end{pmatrix}$`,
	} {
		t.Run(input, func(t *testing.T) {
			t.Parallel()

			if got := RenderLaTeX(input); got != input {
				t.Fatalf("unsupported input changed: %q", got)
			}
		})
	}
}

func followupFrame(name string, rows ...string) string {
	return "┌─ " + name + " ─────\n\n\n│ " + strings.Join(rows, "\n│ ") + "\n└────────────"
}
