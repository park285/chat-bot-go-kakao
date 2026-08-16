package plaintext

import "strings"

func renderMarkdownChecklistLine(line string) string {
	parts := reMarkdownChecklist.FindStringSubmatch(line)
	if len(parts) < 5 {
		return line
	}

	checkMark := "✖"

	if strings.EqualFold(strings.TrimSpace(parts[3]), "x") {
		checkMark = "✔"
	}

	return kakaoListIndent(len(parts[1])/2) + checkMark + " " + parts[4]
}

func renderMarkdownOrderedListLine(line string) string {
	parts := reMarkdownOrderedList.FindStringSubmatch(line)
	if len(parts) < 4 {
		return line
	}

	return kakaoListIndent(len(parts[1])/2) + parts[2] + ". " + parts[3]
}

func renderMarkdownBulletListLine(line string) string {
	parts := reMarkdownBulletList.FindStringSubmatch(line)
	if len(parts) < 4 {
		return line
	}

	level := len(parts[1]) / 2

	return kakaoListIndent(level) + markdownBulletForLevel(level) + " " + parts[3]
}

func kakaoListIndent(level int) string {
	return strings.Repeat("　", level)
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
