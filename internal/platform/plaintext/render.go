package plaintext

import (
	"strings"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"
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
