//nolint:nlreturn,wsl_v5 // 느슨한 LaTeX 보정 스캔은 단계별 조기 continue가 더 읽기 쉽다.
package latex

import (
	"regexp"
	"strings"
)

var reLooseLatexCommand = regexp.MustCompile(`\\(?:alpha|beta|gamma|Gamma|delta|Delta|epsilon|theta|Theta|lambda|Lambda|mu|pi|Pi|sigma|Sigma|phi|Phi|omega|Omega|times|cdot|pm|mp|div|neq|leq|geq|le|ge|approx|rightarrow|leftarrow|leftrightarrow|Rightarrow|Leftarrow|Leftrightarrow|infty|partial|nabla|forall|exists|in|notin|subseteq|supseteq|subset|supset|cup|cap|therefore|because|left|right|cdots|ldots|quad|qquad|frac|sqrt|boxed|text|textcolor|operatorname|sum|prod|int|oint|mathbf|mathbb|mathcal|mathfrak|overline|widehat|widetilde|vec|bar|dot|ddot|hat|tilde|begin|end|sin|cos|tan|cot|sec|csc|log|ln|exp)\b`)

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
		if !looksLikeLooseLatex(content) {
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
	var builder strings.Builder
	var matches map[int]int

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
		if strings.Contains(content, "\n") || !looksLikeLooseLatex(content) {
			builder.WriteString(input[index : end+1])
			index = end + 1
			continue
		}

		builder.WriteByte('(')
		builder.WriteString(RenderLaTeX(content))
		builder.WriteByte(')')
		index = end + 1
	}

	return builder.String()
}

func looksLikeLooseLatex(input string) bool {
	return reLooseLatexCommand.MatchString(input)
}

func matchParens(input string) map[int]int {
	matches := make(map[int]int)
	stack := make([]int, 0)

	for index := 0; index < len(input); index++ {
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
