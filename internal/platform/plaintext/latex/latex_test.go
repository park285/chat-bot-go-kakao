package latex

import "testing"

type latexFixtureCase struct {
	name     string
	input    string
	expected string
}

var latexFixtureCases = []latexFixtureCase{
	{
		name:     "fraction and sqrt",
		input:    "$\\frac{x+1}{\\sqrt{2}}$",
		expected: "(x + 1)/√2",
	},
	{
		name:     "boxed and scripts",
		input:    "$\\boxed{x_1^2}$",
		expected: "[x₁²]",
	},
	{
		name:     "fonts",
		input:    "$\\mathbf{ABC}+\\mathbb{R}+\\mathcal{F}+\\mathfrak{g}$",
		expected: "𝐀𝐁𝐂 + ℝ + ℱ + 𝔤",
	},
	{
		name:     "decorations",
		input:    "$\\vec{x}+\\overline{AB}$",
		expected: "x⃗ + A\u0304B\u0304",
	},
	{
		name:     "sum and product",
		input:    "$\\sum_{i=1}^{n} i + \\prod_{k=1}^{m} k$",
		expected: "∑[ⁿᵢ₌₁] i + ∏[ᵐₖ₌₁] k",
	},
	{
		name:     "align environment",
		input:    "\\begin{align}\na&=b+c\\\\\nd&=e-f\n\\end{align}",
		expected: "┌─ align ─────\n\n\n│ a = b + c\n│ d = e - f\n└────────────",
	},
	{
		name:     "gather environment",
		input:    "\\begin{gather}\na=b\\\\\nc=d\n\\end{gather}",
		expected: "┌─ gather ─────\n\n\n│ a = b\n│ c = d\n└────────────",
	},
	{
		name:     "cases environment",
		input:    "\\begin{cases}\nx^2 & x>0\\\\\n0 & x\\le 0\n\\end{cases}",
		expected: "┌─ cases ─────\n\n\n│ x² if x > 0\n│ 0 if x ≤ 0\n└────────────",
	},
	{
		name:     "matrix environment",
		input:    "$\\begin{pmatrix}a & b\\\\ c & d\\end{pmatrix}$",
		expected: "( (a, b); (c, d) )",
	},
}

func TestRenderLaTeXMatchesUpstreamFixtures(t *testing.T) {
	t.Parallel()

	for _, tc := range latexFixtureCases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			got := RenderLaTeX(tc.input)
			if got != tc.expected {
				t.Fatalf("RenderLaTeX() = %q, want %q", got, tc.expected)
			}
		})
	}
}
