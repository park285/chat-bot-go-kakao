package bot

import (
	"github.com/park285/iris-client-go/webhook"
)

func WebhookOrderingPartitionKey(message *webhook.Message) string {
	if message == nil || message.JSON == nil {
		return ""
	}

	key, ok := executionPartitionKey(message.JSON.UserID, executionLaneForMessage(message.Msg))
	if !ok {
		return ""
	}

	return key
}
