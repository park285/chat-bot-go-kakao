package plaintext

import "testing"

func TestAlignedEquationChainThroughPlaintextTransport(t *testing.T) {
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

	const want = "┌─ aligned ─────\n\n│ 1 + 1 = 1 + S(0)\n│ = S(1 + 0)\n│ = S(1)\n│ = 2\n└────────────"

	if got := RenderPlain(RenderMathMarkdown(input)); got != want {
		t.Fatalf("plaintext transport = %q, want %q", got, want)
	}
}
