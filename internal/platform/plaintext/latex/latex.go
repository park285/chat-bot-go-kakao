package latex

import (
	"strings"
	"unicode/utf8"
)

// RenderLaTeX는 지원하는 수식을 평문으로 변환하고 미지원·불완전·깊이 초과 식은 원문 그대로 반환한다.
func RenderLaTeX(input string) string {
	if !utf8.ValidString(input) {
		return input
	}

	body := strings.TrimSpace(input)
	if body == "" {
		return input
	}

	for _, pair := range [][2]string{{`\[`, `\]`}, {`\(`, `\)`}, {"$$", "$$"}, {"$", "$"}} {
		if strings.HasPrefix(body, pair[0]) {
			if len(body) < len(pair[0])+len(pair[1]) || !strings.HasSuffix(body, pair[1]) {
				return input
			}

			body = body[len(pair[0]) : len(body)-len(pair[1])]

			break
		}
	}

	value, ok := parseMath(body, 0)
	if !ok {
		return input
	}

	return value.text
}
