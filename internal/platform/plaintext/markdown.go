package plaintext

import (
	"regexp"
	"strings"
	"unicode/utf8"

	"github.com/park285/shared-go/v2/pkg/kakaoformat"
)

var (
	reMarkdownHeading     = regexp.MustCompile(`^(#{1,6})\s+(.*)$`)
	reMarkdownChecklist   = regexp.MustCompile(`^([ \t]*)([-*])\s+\[([ xX])\]\s+(.*)$`)
	reMarkdownBulletList  = regexp.MustCompile(`^([ \t]*)([-*+])\s+(.*)$`)
	reMarkdownOrderedList = regexp.MustCompile(`^([ \t]*)(\d+)\.\s+(.*)$`)
	reMarkdownBlockquote  = regexp.MustCompile(`^((?:>\s*)+)(.*)$`)
	reMarkdownBoldItalic  = regexp.MustCompile(`(\*{3}|___)(.*?)(\*{3}|___)`)
	reMarkdownBold        = regexp.MustCompile(`(\*\*|__)(.*?)(\*\*|__)`)
	reMarkdownItalic      = regexp.MustCompile(`(\*|_)(.*?)(\*|_)`)
	reMarkdownStrike      = regexp.MustCompile(`~~(.*?)~~`)
)

// RenderMarkdown은 Markdown 서식을 카카오 표시용 텍스트로 바꾸며 LaTeX 수식은 해석하지 않는다.
// NUL 또는 잘못된 UTF-8이 있으면 입력을 그대로 반환한다.
func RenderMarkdown(input string) string {
	if strings.TrimSpace(input) == "" || strings.ContainsRune(input, 0) || !utf8.ValidString(input) {
		return input
	}

	codeBlocks := newMarkdownPlaceholderStore("CODE")

	text := protectCodeFences(input, codeBlocks, formatKakaoFence)

	text = protectInlineCodeSpans(text, codeBlocks)
	text = kakaoformat.TransformEscapes(text, func(value string) string { return codeBlocks.Put("\\" + value) })
	text = renderMarkdownLines(text, codeBlocks)
	text = protectInlineCodeSpans(text, codeBlocks)
	text = renderMarkdownTables(text)
	text = renderMarkdownLinks(text)
	text = reLiteralURL.ReplaceAllStringFunc(text, codeBlocks.Put)
	text = renderMarkdownEmphasis(text)
	text = renderMarkdownStrike(text)
	text = cleanupMarkdownSpacing(text)

	return strings.TrimSpace(codeBlocks.Restore(text))
}
