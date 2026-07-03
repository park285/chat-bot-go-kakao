package prompt

import (
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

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
