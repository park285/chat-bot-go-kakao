package pipeline

import (
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func messagesContain(messages []ai.Message, value string) bool {
	for _, message := range messages {
		if strings.Contains(message.Content, value) {
			return true
		}
	}

	return false
}
