package plaintext

import (
	"strings"
	"unicode"
)

func renderMarkdownLines(input string, code *markdownPlaceholderStore) string {
	lines := strings.Split(input, "\n")
	for index, line := range lines {
		switch {
		case isMarkdownHorizontalRule(line):
			lines[index] = strings.Repeat("━", 20)
		case reMarkdownHeading.MatchString(line):
			lines[index] = renderMarkdownHeadingLine(line)
		case reMarkdownChecklist.MatchString(line):
			lines[index] = renderMarkdownChecklistLine(line)
		case reMarkdownOrderedList.MatchString(line):
			lines[index] = renderMarkdownOrderedListLine(line)
		case reMarkdownBulletList.MatchString(line):
			lines[index] = renderMarkdownBulletListLine(line)
		case reMarkdownBlockquote.MatchString(line):
			lines[index] = renderMarkdownBlockquoteLine(code.Restore(line))
		}
	}

	return wrapMarkdownBlockquotesForKakao(lines)
}

func renderMarkdownHeadingLine(line string) string {
	parts := reMarkdownHeading.FindStringSubmatch(line)
	if len(parts) < 3 {
		return line
	}

	return "\n**【" + strings.TrimSpace(parts[2]) + "】**\n"
}

func renderMarkdownBlockquoteLine(line string) string {
	parts := reMarkdownBlockquote.FindStringSubmatch(line)
	if len(parts) < 3 {
		return line
	}

	depth := countMarkdownBlockquoteDepth(parts[1])

	return strings.Repeat("  ", max(0, depth-1)) + "‖ " + strings.TrimSpace(parts[2])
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
