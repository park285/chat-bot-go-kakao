package bot

import (
	"strings"

	"github.com/park285/iris-client-go/webhook"
)

// ResolveWebhookExecutionPartition maps an admitted webhook onto the canonical
// execution partition shared with the paid-work limiter.
func ResolveWebhookExecutionPartition(message *webhook.Message) (ExecutionPartition, bool) {
	if message == nil || message.JSON == nil {
		return ExecutionPartition{}, false
	}

	threadID := ""

	if message.JSON.ThreadID != nil {
		threadID = strings.TrimSpace(*message.JSON.ThreadID)
	}

	return ResolveExecutionPartition(
		message.JSON.UserID,
		message.Room,
		threadID,
		executionLaneForMessage(message.Msg),
	)
}

// WebhookOrderingPartitionKey returns the legacy-compatible raw partition key
// that the durable inbox hashes before persistence. An empty result means that
// identity is unavailable and claim ordering must fail closed to ordering_key.
func WebhookOrderingPartitionKey(message *webhook.Message) string {
	partition, ok := ResolveWebhookExecutionPartition(message)
	if !ok {
		return ""
	}

	return partition.OrderingPartitionKey()
}
