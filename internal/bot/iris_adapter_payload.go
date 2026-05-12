package bot

import (
	"strings"

	"github.com/park285/iris-client-go/iris/webhook"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

func semanticEventPayloadText(msg *webhook.MessageJSON) string {
	if msg == nil {
		return ""
	}

	switch strings.TrimSpace(msg.Type) {
	case memberNicknameUpdatedEventType, memberIdentityEventProfileChange:
		return strings.TrimSpace(string(msg.EventPayload))
	default:
		if eventPayloadType(msg.EventPayload) == memberNicknameUpdatedEventType {
			return strings.TrimSpace(string(msg.EventPayload))
		}

		return ""
	}
}

func eventPayloadType(raw []byte) string {
	rawText := strings.TrimSpace(string(raw))
	if rawText == "" {
		return ""
	}

	var payload struct {
		Type string `json:"type"`
	}
	if err := jsonx.Unmarshal([]byte(rawText), &payload); err != nil {
		return ""
	}

	return strings.TrimSpace(payload.Type)
}
