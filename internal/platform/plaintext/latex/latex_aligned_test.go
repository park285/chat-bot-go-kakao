package latex

import "testing"

func TestRenderLaTeXAlignedEquationChain(t *testing.T) {
	t.Parallel()

	const input = `\[
\begin{aligned}
1+1
&=1+S(0)\\
&=S(1+0)\\
&=S(1)\\
&=2
\end{aligned}
\]`

	const want = "┌─ aligned ─────\n\n\n│ 1 + 1 = 1 + S(0)\n│ = S(1 + 0)\n│ = S(1)\n│ = 2\n└────────────"

	if got := RenderLaTeX(input); got != want {
		t.Fatalf("RenderLaTeX() = %q, want %q", got, want)
	}
}

func TestRenderLaTeXAlignedPreservesInvalidInput(t *testing.T) {
	t.Parallel()

	for _, input := range []string{
		`\[\begin{aligned}a&=b\end{align}\]`,
		`\[\begin{aligned}a&=\unknown{b}\end{aligned}\]`,
		`\[\begin{aligned}[x]a&=b\end{aligned}\]`,
		`\[\begin{aligned}[ta&=b\end{aligned}\]`,
	} {
		if got := RenderLaTeX(input); got != input {
			t.Fatalf("invalid environment changed: %q", got)
		}
	}
}

func TestRenderLaTeXAlignedPositionIsNotEquationContent(t *testing.T) {
	t.Parallel()

	const want = "┌─ aligned ─────\n\n\n│ a = b\n│ c = d\n└────────────"

	for _, position := range []string{"t", "b", "c"} {
		input := `\[\begin{aligned}[` + position + `]a&=b\\c&=d\end{aligned}\]`
		if got := RenderLaTeX(input); got != want {
			t.Fatalf("position %s rendered as equation content: %q", position, got)
		}
	}
}
