package session

import (
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func NormalizeTurnMessages(turns []Turn) []cliproxy.Message {
	messages := make([]cliproxy.Message, 0, len(turns))
	for _, turn := range turns {
		if strings.TrimSpace(turn.Content) == "" {
			continue
		}

		role := strings.ToLower(strings.TrimSpace(turn.Role))
		if role != string(memoryv2.RoleAssistant) {
			role = string(memoryv2.RoleUser)
		}

		messages = append(messages, cliproxy.Message{Role: role, Content: turn.Content})
	}

	return messages
}
