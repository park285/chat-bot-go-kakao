package plaintext

import "strings"

// MarkdownOptions는 Markdown 렌더링 옵션을 정의한다.
type MarkdownOptions struct {
	UseKakaoMarkdown bool
}

// Render는 기본 Kakao 병행 렌더링 모드로 Markdown/LaTeX 표기를 정규화한다.
func Render(input string) string {
	return RenderKakao(input)
}

// RenderPlain은 기본 plain-text 모드로 Markdown/LaTeX 표기를 정규화한다.
func RenderPlain(input string) string {
	if strings.TrimSpace(input) == "" {
		return input
	}

	return strings.TrimSpace(RenderMarkdown(input, MarkdownOptions{}))
}

// RenderKakao는 Kakao 병행 렌더링 모드로 Markdown/LaTeX 표기를 정규화한다.
func RenderKakao(input string) string {
	if strings.TrimSpace(input) == "" {
		return input
	}

	return strings.TrimSpace(RenderMarkdown(input, MarkdownOptions{UseKakaoMarkdown: true}))
}
