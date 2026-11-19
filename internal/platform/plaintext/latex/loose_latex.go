package latex

import (
	"regexp"
	"strings"
	"unicode"
)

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

	return prose || reLooseIdentifier.MatchString(input)
}

func renderLooseContent(input string, format func(string) string) string {
	if strings.Contains(input, `:\`) {
		return input
	}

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
