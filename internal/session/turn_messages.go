package session

import (
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func NormalizeTurnMessages(turns []Turn) []ai.Message {
	messages := make([]ai.Message, 0, len(turns))
	for _, turn := range turns {
		if strings.TrimSpace(turn.Content) == "" {
			continue
		}

		role := strings.ToLower(strings.TrimSpace(turn.Role))
		if role != string(memtypes.RoleAssistant) {
			role = string(memtypes.RoleUser)
		}

		messages = append(messages, ai.Message{Role: role, Content: turn.Content})
	}

	return messages
}

func ContextMessages(sess Session, label string) []ai.Message {
	var messages []ai.Message

	if trimmed := strings.TrimSpace(sess.Summary); trimmed != "" {
		msg := prompt.BuildUntrustedContextMessage(label, trimmed)
		if msg.Content != "" {
			messages = append(messages, msg)
		}
	}

	return append(messages, NormalizeTurnMessages(sess.Turns)...)
}
