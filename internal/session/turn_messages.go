package session

import (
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

	// 마지막 turn이 explicit prompt cache prefix의 끝이다: 이후에 붙는 새 사용자
	// 질문은 가변이라 여기까지만 캐시 재사용이 성립한다 (모델 지원 여부는 cliproxy가 판정).
	if len(messages) > 0 {
		messages[len(messages)-1].CacheBreakpoint = true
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
