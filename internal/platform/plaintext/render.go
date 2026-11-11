package plaintext

import (
	"strings"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"
)

func Render(input string) string {
	return RenderKakao(input)
}

// RenderPlain은 Markdown을 일반 채팅용 평문으로 바꾸며 LaTeX 수식은 해석하지 않는다.
func RenderPlain(input string) string {
	return kakaoformat.Render(input)
}

// RenderPlainAfterMention은 첫 줄 "@"+nickname을 원문으로 두고 나머지만 RenderPlain으로 바꾼다. Iris admission(mention_ordinals)은
// @nickname 원문으로 멘션 위치를 검증하므로 닉네임 속 Markdown 문자가 렌더링으로 바뀌면 요청이 거절된다.
func RenderPlainAfterMention(input, nickname string) string {
	mentionLine := "@" + nickname + "\n\n"

	body, found := strings.CutPrefix(input, mentionLine)
	if !found {
		return RenderPlain(input)
	}

	return mentionLine + RenderPlain(body)
}

func RenderKakao(input string) string {
	return RenderMarkdown(RenderMathMarkdown(input))
}
