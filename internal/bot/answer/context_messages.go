package answer

import (
	"slices"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func insertContextMessages(messages []ai.Message, extra ...ai.Message) []ai.Message {
	if len(extra) == 0 {
		return messages
	}

	instructions := make([]ai.Message, 0, len(extra))
	data := make([]ai.Message, 0, len(extra))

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

func insertAfterInstructionBlock(messages []ai.Message, instructions ...ai.Message) []ai.Message {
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

	out := make([]ai.Message, 0, len(messages)+len(instructions))

	out = append(out, messages[:insertAt]...)
	out = append(out, instructions...)

	return append(out, messages[insertAt:]...)
}

func isInstructionRole(role string) bool {
	switch strings.ToLower(strings.TrimSpace(role)) {
	case ai.MessageRoleSystem, ai.MessageRoleDeveloper:
		return true
	default:
		return false
	}
}

func insertBeforeFinalUser(messages []ai.Message, contextMessages ...ai.Message) []ai.Message {
	if len(contextMessages) == 0 {
		return messages
	}

	insertAt := len(messages)
	for i, message := range slices.Backward(messages) {
		if message.Role == ai.MessageRoleUser {
			insertAt = i

			break
		}
	}

	out := make([]ai.Message, 0, len(messages)+len(contextMessages))

	out = append(out, messages[:insertAt]...)
	out = append(out, contextMessages...)

	return append(out, messages[insertAt:]...)
}
