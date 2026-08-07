package session

import (
	"slices"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func NormalizeTurnMessages(turns []Turn) []cliproxy.Message {
	messages := make([]cliproxy.Message, 0, len(turns))
	for _, turn := range turns {
		if strings.TrimSpace(turn.Content) == "" {
			continue
		}

		role := strings.ToLower(strings.TrimSpace(turn.Role))
		if role != string(memtypes.RoleAssistant) {
			role = string(memtypes.RoleUser)
		}

		messages = append(messages, cliproxy.Message{Role: role, Content: turn.Content})
	}

	// explicit prompt cache prefix의 끝은 마지막 user turn이다: Responses API가
	// breakpoint를 input 블록에만 허용해, assistant turn에 찍으면 무시되어 캐시가 통째로 꺼진다.
	for i, message := range slices.Backward(messages) {
		if message.Role != string(memtypes.RoleAssistant) {
			messages[i].CacheBreakpoint = true

			break
		}
	}

	return messages
}

func ContextMessages(sess Session, label string) []cliproxy.Message {
	var messages []cliproxy.Message

	if trimmed := strings.TrimSpace(sess.Summary); trimmed != "" {
		msg := prompt.BuildUntrustedContextMessage(label, trimmed)
		if msg.Content != "" {
			messages = append(messages, msg)
		}
	}

	return append(messages, NormalizeTurnMessages(sess.Turns)...)
}
