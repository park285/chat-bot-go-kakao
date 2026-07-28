package plaintext

import (
	"strings"
	"unicode"
)

func renderMarkdownLines(input string, opts MarkdownOptions) string {
	lines := strings.Split(input, "\n")
	for index, line := range lines {
		switch {
		case isMarkdownHorizontalRule(line):
			lines[index] = strings.Repeat("━", 20)
		case reMarkdownHeading.MatchString(line):
			lines[index] = renderMarkdownHeadingLine(line, opts)
		case reMarkdownChecklist.MatchString(line):
			lines[index] = renderMarkdownChecklistLineWithMode(line, opts.UseKakaoMarkdown)
		case reMarkdownOrderedList.MatchString(line):
			lines[index] = renderMarkdownOrderedListLineWithMode(line, opts.UseKakaoMarkdown)
		case reMarkdownBulletList.MatchString(line):
			lines[index] = renderMarkdownBulletListLineWithMode(line, opts.UseKakaoMarkdown)
		case reMarkdownBlockquote.MatchString(line):
			lines[index] = renderMarkdownBlockquoteLine(line, opts)
		}
	}

	if opts.UseKakaoMarkdown {
		return wrapMarkdownBlockquotesForKakao(lines)
	}

	return strings.Join(lines, "\n")
}

func renderMarkdownHeadingLine(line string, opts MarkdownOptions) string {
	parts := reMarkdownHeading.FindStringSubmatch(line)
	if len(parts) < 3 {
		return line
	}

	level := len(parts[1])
	content := strings.TrimSpace(parts[2])
	indent := strings.Repeat(" ", markdownHeadingIndent(level, opts.UseKakaoMarkdown))

	if opts.UseKakaoMarkdown {
		return "\n" + indent + "**【" + content + "】**\n"
	}

	return "\n" + indent + "【" + content + "】\n"
}

func markdownHeadingIndent(level int, kakao bool) int {
	if kakao {
		return 0
	}

	return max(0, 8-(level*2))
}

func renderMarkdownBlockquoteLine(line string, opts MarkdownOptions) string {
	parts := reMarkdownBlockquote.FindStringSubmatch(line)
	if len(parts) < 3 {
		return line
	}

	depth := countMarkdownBlockquoteDepth(parts[1])
	content := strings.TrimSpace(parts[2])

	if opts.UseKakaoMarkdown {
		return strings.Repeat("  ", max(0, depth-1)) + "‖ " + content
	}

	return strings.Repeat("  ", depth) + strings.Repeat("‖ ", depth) + content
}

func countMarkdownBlockquoteDepth(prefix string) int {
	depth := 0

	for _, char := range prefix {
		if char == '>' {
			depth++
		}
	}

	return depth
}

func isMarkdownHorizontalRule(line string) bool {
	trimmed := strings.TrimSpace(line)
	if len(trimmed) < 3 {
		return false
	}

	marker := trimmed[0]
	if marker != '-' && marker != '*' && marker != '_' {
		return false
	}

	count := 0

	for _, char := range trimmed {
		if char == rune(marker) {
			count++
			continue
		}

		if !unicode.IsSpace(char) {
			return false
		}
	}

	return count >= 3
}
