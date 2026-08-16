package plaintext

import (
	"regexp"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext/latex"
)

var (
	reMarkdownWrappedCode  = regexp.MustCompile("(?ms)^([ \t]*)`{4,}\n(.*?)\n`{4,}[ \t]*")
	reMarkdownCodeBlock    = regexp.MustCompile("(?ms)^([ \t]*)```([^\n`]*)\n(.*?)\n```[ \t]*")
	reMarkdownInlineCode   = regexp.MustCompile("`([^`\n]+)`")
	reMarkdownDisplayMath  = regexp.MustCompile(`(?s)\$\$(.+?)\$\$|\\\[(.+?)\\\]`)
	reMarkdownInlineMath   = regexp.MustCompile(`\$(.+?)\$|\\\((.+?)\\\)`)
	reMarkdownHeading      = regexp.MustCompile(`^(#{1,6})\s+(.*)$`)
	reMarkdownChecklist    = regexp.MustCompile(`^([ \t]*)([-*])\s+\[([ xX])\]\s+(.*)$`)
	reMarkdownBulletList   = regexp.MustCompile(`^([ \t]*)([-*+])\s+(.*)$`)
	reMarkdownOrderedList  = regexp.MustCompile(`^([ \t]*)(\d+)\.\s+(.*)$`)
	reMarkdownBlockquote   = regexp.MustCompile(`^((?:>\s*)+)(.*)$`)
	reMarkdownImage        = regexp.MustCompile(`!\[([^\]]*)\]\(([^)]+)\)`)
	reMarkdownLink         = regexp.MustCompile(`\[([^\]]+)\]\(([^)]+)\)`)
	reMarkdownBoldItalic   = regexp.MustCompile(`(\*{3}|___)(.*?)(\*{3}|___)`)
	reMarkdownBold         = regexp.MustCompile(`(\*\*|__)(.*?)(\*\*|__)`)
	reMarkdownItalic       = regexp.MustCompile(`(\*|_)(.*?)(\*|_)`)
	reMarkdownStrike       = regexp.MustCompile(`~~(.*?)~~`)
	reStandaloneLatexBlock = regexp.MustCompile(`(?s)\\begin\{(?:align|align\*|gather|gather\*|cases|pmatrix|bmatrix)\}.*?\\end\{(?:align|align\*|gather|gather\*|cases|pmatrix|bmatrix)\}`)
)

func renderKakaoMarkdown(input string) string {
	if strings.TrimSpace(input) == "" {
		return input
	}

	codeBlocks := newMarkdownPlaceholderStore("CODE")
	inlineCodes := newMarkdownPlaceholderStore("INLINE")

	text := protectMarkdownWrappedCodeBlocks(input, codeBlocks)

	text = protectMarkdownCodeBlocks(text, codeBlocks)
	text = protectMarkdownInlineCode(text, inlineCodes)
	text = latex.NormalizeLooseDisplayMathBlocks(text)
	text = latex.RenderLooseInlineLatexParens(text)
	text = renderStandaloneLatexBlocks(text)
	text = renderMarkdownDisplayMath(text)
	text = inlineCodes.Restore(text)
	text = renderMarkdownLines(text)
	text = renderMarkdownTables(text)
	text = renderMarkdownLinks(text)
	text = renderMarkdownInlineMath(text)
	text = renderMarkdownEmphasis(text)
	text = renderMarkdownStrike(text)
	text = cleanupMarkdownSpacing(text)

	return codeBlocks.Restore(text)
}
