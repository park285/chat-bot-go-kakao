//nolint:wsl_v5 // 기존 LaTeX 변환 흐름의 compact formatting을 보존한다.
package plaintext

import "strings"

// RenderLaTeX는 upstream helper 기준으로 LaTeX 표기를 읽기 쉬운 텍스트로 바꾼다.
func RenderLaTeX(input string) string {
	trimmed := strings.TrimSpace(input)
	if trimmed == "" {
		return input
	}

	text := renderLatexEnvironments(trimmed)
	text = reLatexDisplayWrap.ReplaceAllStringFunc(text, func(match string) string {
		parts := reLatexDisplayWrap.FindStringSubmatch(match)
		return renderLatexExpression(firstNonEmptyString(parts[1], parts[2]))
	})
	text = reLatexInlineWrap.ReplaceAllStringFunc(text, func(match string) string {
		parts := reLatexInlineWrap.FindStringSubmatch(match)
		return renderLatexExpression(firstNonEmptyString(parts[1], parts[2]))
	})

	if looksLikeLatexExpression(text) {
		return renderLatexExpression(text)
	}

	return strings.TrimSpace(text)
}

func looksLikeLatexExpression(input string) bool {
	return strings.Contains(input, `\`) || strings.Contains(input, "^") || strings.Contains(input, "_")
}
