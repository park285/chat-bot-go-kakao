package latex

import (
	"regexp"
	"strings"
	"unicode"
)

// 명령 지원 여부는 수식 파서가 소유하며 여기서는 구간 후보만 찾는다.
var reLooseLatexCommand = regexp.MustCompile(`\\[A-Za-z]+`)

func NormalizeLooseDisplayMathBlocks(input string) string {
	lines := strings.Split(input, "\n")
	output := make([]string, 0, len(lines))

	for index := 0; index < len(lines); {
		if strings.TrimSpace(lines[index]) != "[" {
			output = append(output, lines[index])
			index++

			continue
		}

		end := index + 1
		for end < len(lines) && strings.TrimSpace(lines[end]) != "]" {
			end++
		}

		if end >= len(lines) {
			output = append(output, lines[index:]...)
			break
		}

		content := strings.Join(lines[index+1:end], "\n")
		if !looksLikeLooseLatex(content) || strings.Contains(content, `:\`) || looseProse(content) {
			output = append(output, lines[index:end+1]...)
			index = end + 1

			continue
		}

		if _, ok := parseMath(content, 0); !ok {
			output = append(output, lines[index:end+1]...)
			index = end + 1

			continue
		}

		output = append(output, `\[`+content+`\]`)
		index = end + 1
	}

	return strings.Join(output, "\n")
}

func RenderLooseInlineLatexParens(input string) string {
	return TransformLooseInlineLatexParens(input, func(value string) string { return value })
}

// TransformLooseInlineLatexParens는 일반 괄호 속 LaTeX를 변환하고 수식 결과에만 format을 적용한다.
// 설명문의 식별자와 Markdown은 유지하며 실패한 명령은 원문으로 남긴다.
func TransformLooseInlineLatexParens(input string, format func(string) string) string {
	var (
		builder strings.Builder
		matches map[int]int
	)

	for index := 0; index < len(input); {
		if input[index] != '(' {
			builder.WriteByte(input[index])

			index++

			continue
		}

		if matches == nil {
			matches = matchParens(input)
		}

		end, ok := matches[index]
		if !ok {
			builder.WriteByte(input[index])

			index++

			continue
		}

		content := input[index+1 : end]
		if strings.Contains(content, "\n") || strings.Contains(content, `:\`) || !looksLikeLooseLatex(content) {
			builder.WriteString(input[index : end+1])

			index = end + 1

			continue
		}

		if !looseProse(content) {
			rendered := RenderLaTeX(content)
			if rendered == content {
				builder.WriteString(input[index : end+1])
			} else {
				builder.WriteString(format("(" + rendered + ")"))
			}
		} else {
			builder.WriteByte('(')
			builder.WriteString(renderLooseContent(content, format))
			builder.WriteByte(')')
		}

		index = end + 1
	}

	return builder.String()
}

var (
	reProseWord       = regexp.MustCompile(`[A-Za-z]{3,}`)
	reLooseIdentifier = regexp.MustCompile(`[A-Za-z]{2,}_`)
)

func looseProse(input string) bool {
	prose := reProseWord.MatchString(reLooseLatexCommand.ReplaceAllString(input, ""))
	for _, char := range input {
		if unicode.IsLetter(char) && char > unicode.MaxASCII && !unicode.Is(unicode.Greek, char) {
			return true
		}
	}

	// 구분자 없는 id_a 같은 식별자는 명시된 명령과 달리 첨자로 해석하지 않는다.
	return prose || reLooseIdentifier.MatchString(input)
}

func renderLooseContent(input string, format func(string) string) string {
	if strings.Contains(input, `:\`) {
		return input
	}

	// 일반 문장의 식별자·첨자처럼 보이는 문자는 그대로 두고 명시된 명령만 변환한다.
	var output strings.Builder

	for index := 0; index < len(input); {
		if input[index] != '\\' {
			output.WriteByte(input[index])

			index++

			continue
		}

		parser := mathParser{input: input, pos: index}
		value, ok := parser.atom(0)

		if !ok {
			return input
		}

		value, ok = parser.scripts(value, 0)
		if !ok || consumesProse(input[index:parser.pos]) {
			// (\frac 명령)처럼 명령 이름을 설명하는 문장에서 한글을 인자로 삼으면 문장이 깨진다.
			return input
		}

		output.WriteString(format(value.text))

		index = parser.pos
	}

	return output.String()
}

func looksLikeLooseLatex(input string) bool {
	return reLooseLatexCommand.MatchString(input)
}

func matchParens(input string) map[int]int {
	matches := make(map[int]int)
	stack := make([]int, 0)

	for index := range len(input) {
		switch input[index] {
		case '(':
			stack = append(stack, index)
		case ')':
			if len(stack) > 0 {
				open := stack[len(stack)-1]

				stack = stack[:len(stack)-1]
				matches[open] = index
			}
		}
	}

	return matches
}

func consumesProse(source string) bool {
	for _, char := range source {
		if unicode.IsLetter(char) && char > unicode.MaxASCII && !unicode.Is(unicode.Greek, char) {
			return true
		}
	}

	return false
}
