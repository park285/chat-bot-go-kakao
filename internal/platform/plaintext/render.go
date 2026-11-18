package plaintext

import (
	"strings"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"
)

// RenderPlainAfterMention은 첫 줄 "@"+nickname을 원문으로 두고 나머지만 평문으로 바꾼다. Iris admission(mention_ordinals)은
// @nickname 원문으로 멘션 위치를 검증하므로 닉네임 속 Markdown 문자가 렌더링으로 바뀌면 요청이 거절된다.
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
