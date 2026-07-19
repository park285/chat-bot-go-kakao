package answer

import (
	"slices"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

func insertContextMessages(messages []cliproxy.Message, extra ...cliproxy.Message) []cliproxy.Message {
	if len(extra) == 0 {
		return messages
	}

	instructions := make([]cliproxy.Message, 0, len(extra))
	data := make([]cliproxy.Message, 0, len(extra))

	for _, message := range extra {
		if isInstructionRole(message.Role) {
			instructions = append(instructions, message)
		} else {
			data = append(data, message)
		}
	}

	messages = insertAfterInstructionBlock(messages, instructions...)

	return insertBeforeFinalUser(messages, data...)
}

func insertAfterInstructionBlock(messages []cliproxy.Message, instructions ...cliproxy.Message) []cliproxy.Message {
	if len(instructions) == 0 {
		return messages
	}

	insertAt := len(messages)
	for i := range messages {
		if !isInstructionRole(messages[i].Role) {
			insertAt = i

			break
		}
	}

	out := make([]cliproxy.Message, 0, len(messages)+len(instructions))

	out = append(out, messages[:insertAt]...)
	out = append(out, instructions...)

	return append(out, messages[insertAt:]...)
}

func isInstructionRole(role string) bool {
	switch strings.ToLower(strings.TrimSpace(role)) {
	case cliproxy.MessageRoleSystem, cliproxy.MessageRoleDeveloper:
		return true
	default:
		return false
	}
}

func insertBeforeFinalUser(messages []cliproxy.Message, contextMessages ...cliproxy.Message) []cliproxy.Message {
	if len(contextMessages) == 0 {
		return messages
	}

	insertAt := len(messages)
	for i, message := range slices.Backward(messages) {
		if message.Role == cliproxy.MessageRoleUser {
			insertAt = i

			break
		}
	}

	out := make([]cliproxy.Message, 0, len(messages)+len(contextMessages))

	out = append(out, messages[:insertAt]...)
	out = append(out, contextMessages...)

	return append(out, messages[insertAt:]...)
}
