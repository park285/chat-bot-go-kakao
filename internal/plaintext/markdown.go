//nolint:gocritic,wsl_v5 // 원본 markdown helper 규칙을 파일 분리 후에도 보존한다.
package plaintext

import (
	"regexp"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/plaintext/latex"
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
	reMarkdownBoldItalic   = regexp.MustCompile(`(\*\*\*|___)(.*?)(\*\*\*|___)`)
	reMarkdownBold         = regexp.MustCompile(`(\*\*|__)(.*?)(\*\*|__)`)
	reMarkdownItalic       = regexp.MustCompile(`(\*|_)(.*?)(\*|_)`)
	reMarkdownStrike       = regexp.MustCompile(`~~(.*?)~~`)
	reStandaloneLatexBlock = regexp.MustCompile(`(?s)\\begin\{(?:align|align\*|gather|gather\*|cases|pmatrix|bmatrix)\}.*?\\end\{(?:align|align\*|gather|gather\*|cases|pmatrix|bmatrix)\}`)
)

func RenderMarkdown(input string, opts MarkdownOptions) string {
	if strings.TrimSpace(input) == "" {
		return input
	}

	codeBlocks := newMarkdownPlaceholderStore("CODE")
	inlineCodes := newMarkdownPlaceholderStore("INLINE")

	text := protectMarkdownWrappedCodeBlocks(input, codeBlocks, opts)
	text = protectMarkdownCodeBlocks(text, codeBlocks, opts)
	text = protectMarkdownInlineCode(text, inlineCodes, opts)
	text = latex.NormalizeLooseDisplayMathBlocks(text)
	text = latex.RenderLooseInlineLatexParens(text)
	text = renderStandaloneLatexBlocks(text)
	text = renderMarkdownDisplayMath(text)
	if opts.UseKakaoMarkdown {
		text = inlineCodes.Restore(text)
	}
	text = renderMarkdownLines(text, opts)
	text = renderMarkdownTables(text)
	text = renderMarkdownLinks(text)
	text = renderMarkdownInlineMath(text)
	text = renderMarkdownEmphasis(text, opts)
	text = renderMarkdownStrike(text)
	if !opts.UseKakaoMarkdown {
		text = inlineCodes.Restore(text)
	}
	text = cleanupMarkdownSpacing(text)
	text = codeBlocks.Restore(text)

	return text
}
