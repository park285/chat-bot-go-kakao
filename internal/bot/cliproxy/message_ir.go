package cliproxy

import "strings"

type messageIR struct {
	rawRole      string
	content      string
	attachImages bool
}

func buildMessageIR(messages []Message, inputImages []ImageGenerationInputImage) []messageIR {
	lastUserIndex := lastUserMessageIndex(messages)
	hasImages := len(inputImages) > 0

	out := make([]messageIR, 0, len(messages))

	for i, message := range messages {
		content := strings.TrimSpace(message.Content)
		if content == "" {
			continue
		}

		out = append(out, messageIR{
			rawRole:      strings.ToLower(strings.TrimSpace(message.Role)),
			content:      content,
			attachImages: hasImages && i == lastUserIndex,
		})
	}

	return out
}

func (m messageIR) streamingRole() string {
	if m.rawRole == "" {
		return messageRoleUser
	}

	return m.rawRole
}
