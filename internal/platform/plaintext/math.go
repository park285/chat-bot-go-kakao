package plaintext

import (
	"regexp"
	"strings"
	"unicode/utf8"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext/latex"
)

var (
	reLiteralURL          = regexp.MustCompile(`https?://[^\s<>]+`)
	reReferenceDefinition = regexp.MustCompile(`(?m)^[ \t]{0,3}\[[^\]\n]+\]:[^\n]*`)
)

// RenderMath는 코드·주소·Markdown 원문을 보존하고 본문의 수식만 평문으로 변환한다.
func RenderMath(input string) string {
	return renderMath(input, func(value string) string { return value })
}

// RenderMathMarkdown은 수식을 변환하고 그 결과를 Markdown에 안전하게 삽입한다.
// 코드·기존 Markdown 원문은 유지하며 반환값에는 후속 렌더러용 이스케이프가 포함된다.
func RenderMathMarkdown(input string) string { return renderMath(input, kakaoformat.EscapeMarkdown) }

func renderMath(input string, format func(string) string) string {
	if !utf8.ValidString(input) || strings.ContainsRune(input, 0) {
		return input
	}

	protected := mathProtectedRanges(input)

	var output strings.Builder

	plainStart := 0
	flush := func(end int) {
		output.WriteString(latex.TransformLooseInlineLatexParens(input[plainStart:end], format))
	}

	for i := 0; i < len(input); {
		if end, ok := protected[i]; ok {
			flush(i)
			output.WriteString(input[i:end])

			i, plainStart = end, end

			continue
		}

		end, display, found := mathExpressionEnd(input, i)
		if found {
			flush(i)

			original := input[i:end]
			output.WriteString(formatMathExpression(original, display, format))

			i, plainStart = end, end

			continue
		}

		if end, normalized, ok := looseDisplayAt(input, i); ok {
			flush(i)

			if normalized == input[i:end] {
				output.WriteString(input[i:end])
			} else {
				output.WriteString(formatMathExpression(normalized, true, format))
			}

			i, plainStart = end, end

			continue
		}

		if input[i] == '\\' && i+1 < len(input) && (input[i+1] == '\\' || input[i+1] == '$') {
			i += 2
		} else {
			i++
		}
	}

	flush(len(input))

	return output.String()
}

func formatMathExpression(input string, display bool, format func(string) string) string {
	rendered := latex.RenderLaTeX(input)
	if display && rendered != input {
		return "\n" + format(rendered) + "\n"
	}

	return format(rendered)
}

func mathProtectedRanges(input string) map[int]int {
	ranges := make(map[int]int)
	add := func(start, end int) {
		// 빈 링크 목적지에는 보호할 바이트가 없으며 커서를 같은 위치에 묶어서는 안 된다.
		if start < end {
			ranges[start] = max(ranges[start], end)
		}
	}

	for _, code := range kakaoformat.CodeRanges(input) {
		add(code.Start, code.End)
	}

	for _, link := range markdownLinks(input) {
		add(link.labelEnd+2, link.end-1)
	}

	for _, re := range []*regexp.Regexp{reLiteralURL, reReferenceDefinition} {
		for _, match := range re.FindAllStringIndex(input, -1) {
			add(match[0], match[1])
		}
	}

	return ranges
}
