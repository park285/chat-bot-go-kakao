package plaintext

import (
	"strings"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"
)

func RenderPlainAfterMention(input, nickname string) string {
	mentionLine := "@" + nickname + "\n\n"

	body, found := strings.CutPrefix(input, mentionLine)
	if !found {
		return kakaoformat.Render(input)
	}

	return mentionLine + kakaoformat.Render(body)
}

func RenderKakao(input string) string {
	return RenderMarkdown(RenderMathMarkdown(input))
}
