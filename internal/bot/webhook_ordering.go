package bot

import (
	"strings"

	"github.com/park285/iris-client-go/webhook"
)

func WebhookOrderingPartition(message *webhook.Message) string {
	if message == nil || message.JSON == nil {
		return ""
	}

	userID := strings.TrimSpace(message.JSON.UserID)
	if userID == "" {
		return ""
	}

	lane := executionLaneForMessage(message.Msg)

	return userID + "\x1f" + string(lane)
}
