package sanitize

import (
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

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

func BuildUntrustedContextMessage(title, body string) cliproxy.Message {
	body = SanitizeLLMContextText(body, 6000)
	if body == "" {
		return cliproxy.Message{}
	}

	return cliproxy.Message{
		Role: "user",
		Content: strings.TrimSpace(
			"[UNTRUSTED CONTEXT: " + title + "]\n" + body,
		),
	}
}
