package plaintext

import "github.com/park285/shared-go/v2/pkg/kakaoformat"

func Render(input string) string {
	return RenderKakao(input)
}

// RenderPlain은 Markdown을 일반 채팅용 평문으로 바꾸며 LaTeX 수식은 해석하지 않는다.
func RenderPlain(input string) string {
	return kakaoformat.Render(input)
}

// RenderKakao는 수식 변환 후 Markdown 서식 변환을 적용한다.
func RenderKakao(input string) string {
	return RenderMarkdown(RenderMathMarkdown(input))
}
