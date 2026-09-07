package plaintext

import (
	"regexp"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext/latex"
)

var (
	reDisplayMath     = regexp.MustCompile(`(?s)\$\$(.+?)\$\$|\\\[(.+?)\\\]`)
	reInlineMath      = regexp.MustCompile(`\$(.+?)\$|\\\((.+?)\\\)`)
	reLiteralURL      = regexp.MustCompile(`https?://[^\s<>]+`)
	reMathEnvironment = regexp.MustCompile(`(?s)\\begin\{(?:align|align\*|gather|gather\*|cases|pmatrix|bmatrix)\}.*?\\end\{(?:align|align\*|gather|gather\*|cases|pmatrix|bmatrix)\}`)
	reMathExpression  = regexp.MustCompile("(?:" + reDisplayMath.String() + ")|(?:" + reMathEnvironment.String() + ")|(?:" + reInlineMath.String() + ")")
)

// RenderMath는 Markdown과 코드 원문을 보존하고 본문의 LaTeX 수식만 읽기 쉬운 텍스트로 바꾼다.
func RenderMath(input string) string {
	code := newMarkdownPlaceholderStore("MATHCODE")
	references := newMarkdownPlaceholderStore("MATHREF")
	urls := newMarkdownPlaceholderStore("MATHURL")
	text := protectCodeFences(input, code, nil)

	text = protectInlineCodeSpans(text, code)
	text = protectLinkDestinations(text, references)
	text = reLiteralURL.ReplaceAllStringFunc(text, urls.Put)
	text = protectEscapedDollars(text, code)
	text = renderMathExpressions(text)

	// 주소가 코드 표식을 포함할 수 있으므로 바깥 보호 영역부터 복원한다.
	return code.Restore(references.Restore(urls.Restore(text)))
}

func renderMathExpressions(input string) string {
	expressions := newMarkdownPlaceholderStore("MATHEXPR")
	text := latex.NormalizeLooseDisplayMathBlocks(input)

	text = renderProtectedMath(text, expressions)

	// 명시적 수식 구분자를 먼저 처리해야 일반 괄호 변환이 \( ... \)를 훼손하지 않는다.
	return expressions.Restore(latex.RenderLooseInlineLatexParens(text))
}

func renderProtectedMath(input string, expressions *markdownPlaceholderStore) string {
	var output strings.Builder

	last := 0

	// 가장 먼저 시작하는 바깥 식을 한 번만 처리하여 중첩 환경의 내부 표식을 만들지 않는다.
	for _, match := range reMathExpression.FindAllStringIndex(input, -1) {
		start, end := match[0], match[1]
		output.WriteString(input[last:start])

		// 일반 답변의 $5부터 $10까지를 수식으로 오인해 통화 기호를 삭제하지 않는다.
		original := input[start:end]
		display := strings.HasPrefix(original, "$$") || strings.HasPrefix(original, `\[`)

		if !display && input[start] == '$' && (end < len(input) && (input[end] >= '0' && input[end] <= '9' || input[end] == '.') || strings.HasSuffix(input[start:end-1], " ")) {
			output.WriteString(input[start:end])
		} else {
			rendered := latex.RenderLaTeX(original)
			if display && rendered != original {
				rendered = "\n" + rendered + "\n"
			}

			output.WriteString(expressions.Put(rendered))
		}

		last = end
	}

	output.WriteString(input[last:])

	return output.String()
}

func protectEscapedDollars(input string, store *markdownPlaceholderStore) string {
	var output strings.Builder

	for i := 0; i < len(input); i++ {
		if input[i] == '\\' && i+1 < len(input) && input[i+1] == '$' && !isEscaped(input, i) {
			output.WriteString(store.Put(input[i : i+2]))

			i++
		} else {
			output.WriteByte(input[i])
		}
	}

	return output.String()
}
