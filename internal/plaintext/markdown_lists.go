//nolint:nlreturn,wsl_v5 // 원본 markdown helper 규칙을 파일 분리 후에도 보존한다.
package plaintext

import "strings"

func renderMarkdownChecklistLineWithMode(line string, kakao bool) string {
	parts := reMarkdownChecklist.FindStringSubmatch(line)
	checkMark := "✖"
	if strings.EqualFold(strings.TrimSpace(parts[3]), "x") {
		checkMark = "✔"
	}
	return markdownListIndent(len(parts[1])/2, kakao) + checkMark + " " + parts[4]
}

func renderMarkdownOrderedListLineWithMode(line string, kakao bool) string {
	parts := reMarkdownOrderedList.FindStringSubmatch(line)
	return markdownListIndent(len(parts[1])/2, kakao) + parts[2] + ". " + parts[3]
}

func renderMarkdownBulletListLineWithMode(line string, kakao bool) string {
	parts := reMarkdownBulletList.FindStringSubmatch(line)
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
