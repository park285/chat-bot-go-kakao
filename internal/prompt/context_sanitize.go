package prompt

import "strings"

var llmContextReplacer = strings.NewReplacer(
	"\r\n", " ⏎ ",
	"\n", " ⏎ ",
	"\r", " ⏎ ",
	"<", "＜",
	">", "＞",
	"&", "＆",
	"\x00", "",
)

func SanitizeLLMContextText(value string, maxRunes int) string {
	value = strings.TrimSpace(value)
	if value == "" || maxRunes <= 0 {
		return ""
	}

	value = llmContextReplacer.Replace(value)
	value = strings.Join(strings.Fields(value), " ")

	runes := []rune(value)
	if len(runes) > maxRunes {
		value = string(runes[:maxRunes]) + " …[truncated]"
	}

	return value
}
