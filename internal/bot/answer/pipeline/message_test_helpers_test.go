package pipeline

import (
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func messagesContain(messages []cliproxy.Message, value string) bool {
	for _, message := range messages {
		if strings.Contains(message.Content, value) {
			return true
		}
	}

	return false
}
