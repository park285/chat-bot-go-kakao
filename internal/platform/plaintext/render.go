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

// RenderPlainAfterMention은 첫 줄이 "@"+nickname인 멘션 답변에서 멘션 줄을 원문 그대로 두고 나머지 본문만
// RenderPlain으로 바꾼다. Iris는 전송 data의 @nickname 원문으로 멘션 위치를 검증하므로(Iris admission의
// mention_ordinals) 닉네임 안의 Markdown 문자(백슬래시 이스케이프, 강조 표시)가 렌더링으로 바뀌면 요청이 거절된다.
// 멘션 줄이 없는 입력은 RenderPlain과 같다.
func RenderPlainAfterMention(input, nickname string) string {
	mentionLine := "@" + nickname + "\n\n"

	body, found := strings.CutPrefix(input, mentionLine)
	if !found {
		return RenderPlain(input)
	}

	return mentionLine + RenderPlain(body)
}

// RenderKakao는 수식 변환 후 Markdown 서식 변환을 적용한다.
func RenderKakao(input string) string {
	return RenderMarkdown(RenderMathMarkdown(input))
}
