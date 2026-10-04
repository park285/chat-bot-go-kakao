package plaintext

import (
	"strings"
	"testing"
	"time"
)

// 답변 수식 렌더링 조사에서 원문이 그대로 남거나 의미가 바뀐 사례를 회귀 검증한다.
func TestRenderMathAnswerRegressions(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct{ name, input, want string }{
		{
			"unsupported long arrow",
			"\\[\n\\frac{\\log n}{\\sqrt n}\\longrightarrow0\n\\]\n\n오른쪽도\n\n\\[\n(2n)^{1/(2\\sqrt n)}\n=\\exp\\left(\\frac{\\log2+\\log n}{2\\sqrt n}\\right)\n\\longrightarrow1\n\\]",
			"\n(log n)/√n → 0\n\n\n오른쪽도\n\n\n(2n)^(1/(2√n)) = exp((log 2 + log n)/(2√n)) → 1\n",
		},
		{"relations", `\(a \ne b\), \(a \equiv b \pmod{n}\), \(X \sim N(\mu,\sigma^2)\), \(P(A \mid B)\), \(a \not= b\)`, "a ≠ b, a ≡ b (mod n), X ∼ N(μ,σ²), P(A ∣ B), a ≠ b"},
		{"operators", `\(f \circ g\), \(30^\circ\), \(A \setminus B\), \(\neg p\), \(\bigcup_{i} A_i\), \(A^\top\)`, "f ∘ g, 30°, A ∖ B, ¬ p, ⋃[ᵢ] Aᵢ, Aᵀ"},
		{"function names", `\(\max(a,b)\), \(\arg\max f\), \(\gcd(a,b)\), \(\arcsin x\), \(a \bmod n\)`, "max(a,b), arg max f, gcd(a,b), arcsin x, a mod n"},
		{"delimiters and spacing", `\(\lfloor x \rfloor\), \(\big( x \big)\), \(a\:b\), \(a\hspace{1em}b\)`, "⌊ x ⌋, ( x ), a b, a b"},
		{"fonts", `\(\textbf{v}\), \(\boldsymbol{v}\), \(\text{\textbf{a} b}\)`, "v, 𝐯, a b"},
		{"structures", `\(\overset{def}{=}\), \(\underset{x}{\arg\min}\), \({n \choose k}\), \({a \over b}\), \(x = 1 \tag{1}\)`, "=ᵈᵉᶠ, arg minₓ, C(n, k), (a/b), x = 1 (1)"},
		{"chemistry", `\(\ce{2H2 + O2 -> 2H2O}\), \(\ce{SO4^2-}\)`, "2H₂ + O₂ → 2H₂O, SO₄²⁻"},
		{"line breaks without environment", "\\[\na = b \\\\\nc = d\n\\]", "\na = b\nc = d\n"},
		{"percent", "할인율은 \\(20%\\)이고 확률은 $50%$\n\\[\nP = 30%\n\\]", "할인율은 20%이고 확률은 50%\n\nP = 30%\n"},
		{"half open intervals", `\([0, 1)\), \((0, 1]\), \(x \in [a, b)\)`, "[0, 1), (0, 1], x ∈ [a, b)"},
		{"fraction before bar", `\(|\frac{a}{b}|\), \(\left|\frac{1}{2}\right|\), \(\frac{1}{2}\%\)`, "|a/b|, |1/2|, 1/2%"},
		{"unary signs", `\(x = -1\), \(f(-3)\), \(x = \frac{-b \pm \sqrt{b^2-4ac}}{2a}\), \(\pm\sqrt{2}\)`, "x = -1, f(-3), x = (-b ± √(b² - 4ac))/(2a), ±√2"},
		{"radicals", `\(\sqrt{2}\), \(\sqrt{x+1}\), \(\sqrt{2}x\), \(2\sqrt{3}\)`, "√2, √(x + 1), √2 · x, 2√3"},
		{"assignment and segment", `\(x := 1\), \(\overline{AB} = 5\), \(\overrightarrow{AB}\)`, "x := 1, A\u0304B\u0304 = 5, vec(AB)"},
		{"inline display in sentence", "값은 $$x^2$$ 입니다. 따라서\\[x=1\\]입니다.", "값은 x² 입니다. 따라서x = 1입니다."},
		{"display inside table cell", "| 식 | 값 |\n|---|---|\n| $$x^2$$ | 1 |", "| 식 | 값 |\n|---|---|\n| x² | 1 |"},
		{"escaped brackets", "참고 문헌 \\[1\\]과 \\[2, 3\\], 함수 f\\(x\\)는 증가, \\(주의\\) 표시", "참고 문헌 [1]과 [2, 3], 함수 f(x)는 증가, (주의) 표시"},
		{"loose prose about commands", `분수는 (\frac 명령)이고 (\alpha 값)입니다.`, `분수는 (\frac 명령)이고 (α 값)입니다.`},
		{"cases unary row", "\\[\nf(x)=\\begin{cases} x & x \\ge 0 \\\\ -x & x < 0 \\end{cases}\n\\]", "\nf(x) = ┌─ cases ─────\n\n\n│ x if x ≥ 0\n│ -x if x < 0\n└────────────\n"},
	} {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			if got := RenderMath(tc.input); got != tc.want {
				t.Fatalf("RenderMath() = %q, want %q", got, tc.want)
			}
		})
	}
}

// 금액·변수 표기의 $는 수식 구분자로 짝짓지 않으며, 그 사이의 정상 수식은 그대로 변환한다.
func TestRenderMathKeepsDollarProse(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct{ input, want string }{
		{"범위는 $5~$10입니다.", "범위는 $5~$10입니다."},
		{"차액은 $5 - $3 = $2입니다.", "차액은 $5 - $3 = $2입니다."},
		{"요금은 $100/월이고 프로는 $200/월입니다.", "요금은 $100/월이고 프로는 $200/월입니다."},
		{"합계 $1,000 + $500 = $1,500", "합계 $1,000 + $500 = $1,500"},
		{"$TSLA 주가는 $250입니다. $AAPL와 $TSLA", "$TSLA 주가는 $250입니다. $AAPL와 $TSLA"},
		{"환경 변수 $PATH와 $HOME", "환경 변수 $PATH와 $HOME"},
		{`가격은 $5 달러이고 \(x^2\)는 $10 달러`, "가격은 $5 달러이고 x²는 $10 달러"},
		{"가격은 $5이고 $x^2$는 $10 입니다.", "가격은 $5이고 x²는 $10 입니다."},
	} {
		t.Run(tc.input, func(t *testing.T) {
			t.Parallel()

			if got := RenderMath(tc.input); got != tc.want {
				t.Fatalf("RenderMath() = %q, want %q", got, tc.want)
			}
		})
	}
}

// 닫히지 않은 구분자는 여는 구분자만 원문으로 남기고, 뒤 본문의 Markdown과 다른 수식은 계속 처리한다.
func TestRenderMathUnclosedDelimiterKeepsFollowingText(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct{ input, want string }{
		{"식 \\(x^2 은 이렇습니다.\n\n**굵게**\n\n## 제목", "식 \\(x^2 은 이렇습니다.\n\n**굵게**\n\n## 제목"},
		{"식 \\(x^2 은 이렇습니다.\n\n그리고 \\(\\alpha\\)와 $\\frac{1}{2}$", "식 \\(x^2 은 이렇습니다.\n\n그리고 α와 1/2"},
		{"LaTeX 문서는 \\begin{document}로 시작합니다. **굵게** \\(\\alpha\\)", "LaTeX 문서는 \\begin{document}로 시작합니다. **굵게** α"},
		{"그러면\n[\n\\alpha\n\n본문 \\(\\beta\\)", "그러면\n[\n\\alpha\n\n본문 β"},
	} {
		t.Run(tc.input, func(t *testing.T) {
			t.Parallel()

			if got := RenderMathMarkdown(tc.input); got != tc.want {
				t.Fatalf("RenderMathMarkdown() = %q, want %q", got, tc.want)
			}
		})
	}
}

func TestRenderMathRepeatedUnclosedDelimitersBoundedTime(t *testing.T) {
	t.Parallel()

	for _, input := range []string{
		strings.Repeat(`\(a `, 100000),
		strings.Repeat(`\begin{x}`, 50000),
		strings.Repeat("[\n", 100000),
		strings.Repeat("$5 ", 100000),
	} {
		done := make(chan string)

		go func() { done <- RenderMath(input) }()

		select {
		case got := <-done:
			if got != input {
				t.Fatalf("RenderMath() changed unclosed input prefix %q", input[:16])
			}
		case <-time.After(3 * time.Second):
			t.Fatalf("RenderMath() did not finish for repeated %q", input[:16])
		}
	}
}

// 답변 전송 경로는 수식 변환 뒤 kakaoformat으로 Markdown을 평문화하며, 한국어 범위 표기와 조사 앞 강조를 보존해야 한다.
func TestRenderPlainAnswerKeepsKoreanMarkdown(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct{ input, want string }{
		{"기간은 3~5일이고, 비용은 10~20만 원입니다.", "기간은 3~5일이고, 비용은 10~20만 원입니다."},
		{"**최대 50%**까지 할인되고 \\(x \\ne 1\\)입니다.", "❪최대 𝟱𝟬%❫까지 할인되고 x ≠ 1입니다."},
		{"범위는 $5~$10이고 **주의:**다음", "범위는 $5~$10이고 ❪주의:❫다음"},
	} {
		t.Run(tc.input, func(t *testing.T) {
			t.Parallel()

			if got := RenderPlain(RenderMathMarkdown(tc.input)); got != tc.want {
				t.Fatalf("RenderPlain(RenderMathMarkdown()) = %q, want %q", got, tc.want)
			}
		})
	}
}
