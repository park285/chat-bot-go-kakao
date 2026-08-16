package plaintext

import (
	"strings"

	"github.com/park285/shared-go/pkg/kakaoformat"
)

func Render(input string) string {
	return RenderKakao(input)
}

func RenderPlain(input string) string {
	return kakaoformat.Render(input)
}

func RenderKakao(input string) string {
	if strings.TrimSpace(input) == "" {
		return input
	}

	return strings.TrimSpace(renderKakaoMarkdown(input))
}
