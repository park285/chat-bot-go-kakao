package plaintext

import "strings"

func renderMarkdownChecklistLineWithMode(line string, kakao bool) string {
	parts := reMarkdownChecklist.FindStringSubmatch(line)
	if len(parts) < 5 {
		return line
	}

	checkMark := "✖"

	if strings.EqualFold(strings.TrimSpace(parts[3]), "x") {
		checkMark = "✔"
	}

	return markdownListIndent(len(parts[1])/2, kakao) + checkMark + " " + parts[4]
}

func renderMarkdownOrderedListLineWithMode(line string, kakao bool) string {
	parts := reMarkdownOrderedList.FindStringSubmatch(line)
	if len(parts) < 4 {
		return line
	}

	return markdownListIndent(len(parts[1])/2, kakao) + parts[2] + ". " + parts[3]
}

func renderMarkdownBulletListLineWithMode(line string, kakao bool) string {
	parts := reMarkdownBulletList.FindStringSubmatch(line)
	if len(parts) < 4 {
		return line
	}

	level := len(parts[1]) / 2

	return markdownListIndent(level, kakao) + markdownBulletForLevel(level) + " " + parts[3]
}

func markdownListIndent(level int, kakao bool) string {
	if kakao {
		return strings.Repeat("　", level)
	}

	return strings.Repeat("  ", level)
}

func markdownBulletForLevel(level int) string {
	switch {
	case level <= 0:
		return "⦁"
	case level == 1:
		return "￮"
	case level == 2:
		return "▸"
	default:
		return "▹"
	}
}
