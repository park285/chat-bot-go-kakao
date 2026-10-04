package plaintext

import (
	"regexp"
	"strings"
	"unicode"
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
	scan := newMathScan(input)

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

		end, display, found := scan.expressionEnd(i)
		if found {
			flush(i)
			output.WriteString(formatDelimitedMath(input, i, end, display, format))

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

// formatDelimitedMath는 구분자로 감싼 식을 변환하되, 문장 안의 디스플레이 구분자는 줄을 나누지 않고
// Markdown 이스케이프로 쓴 괄호·대괄호는 원래 문자로 되돌린다.
func formatDelimitedMath(input string, start, end int, display bool, format func(string) string) string {
	original := input[start:end]
	if literal, ok := escapedBracketText(input, start, original); ok {
		return format(literal)
	}

	// 문장이나 표 칸 안에서 줄을 나누면 문장과 표 행이 끊기므로 줄 전체를 차지할 때만 디스플레이로 둔다.
	if display && !ownLine(input, start, end) {
		display = false
	}

	return formatMathExpression(original, display, format)
}

func ownLine(input string, start, end int) bool {
	lineStart := strings.LastIndexByte(input[:start], '\n') + 1
	lineEnd := len(input)

	if next := strings.IndexByte(input[end:], '\n'); next >= 0 {
		lineEnd = end + next
	}

	return strings.TrimSpace(input[lineStart:start]) == "" && strings.TrimSpace(input[end:lineEnd]) == ""
}

// escapedBracketText는 수식 신호가 없는 \(…\)·\[…\]를 Markdown 이스케이프 괄호로 판정한다.
// 영문자·숫자에 바로 붙은 f\(x\) 같은 괄호, 한글이 든 괄호, 문장 안 \[1\] 같은 번호 참조가 해당한다.
func escapedBracketText(input string, start int, original string) (string, bool) {
	var open, closeText string

	switch {
	case strings.HasPrefix(original, `\(`):
		open, closeText = "(", ")"
	case strings.HasPrefix(original, `\[`):
		open, closeText = "[", "]"
	default:
		return "", false
	}

	body := original[2 : len(original)-2]
	if strings.TrimSpace(body) == "" || strings.ContainsAny(body, `\^_{}`) {
		return "", false
	}

	attached := start > 0 && isASCIIAlphanumeric(input[start-1])
	citation := open == "[" && strings.Trim(body, "0123456789, -–") == "" && !ownLine(input, start, start+len(original))

	if attached || citation || containsHangul(body) {
		return open + body + closeText, true
	}

	return "", false
}

func isASCIIAlphanumeric(char byte) bool {
	return char >= '0' && char <= '9' || char >= 'a' && char <= 'z' || char >= 'A' && char <= 'Z'
}

func containsHangul(value string) bool {
	for _, char := range value {
		if unicode.Is(unicode.Hangul, char) {
			return true
		}
	}

	return false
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
