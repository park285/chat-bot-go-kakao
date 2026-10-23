package prompt

import (
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func BuildUntrustedContextMessage(title, body string) ai.Message {
	body = SanitizeLLMContextText(body, 6000)
	if body == "" {
		return ai.Message{}
	}

	return ai.Message{
		Role: "user",
		Content: strings.TrimSpace(
			"[UNTRUSTED CONTEXT: " + title + "]\n" + body,
		),
	}
}
