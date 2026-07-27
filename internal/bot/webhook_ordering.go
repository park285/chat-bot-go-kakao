package bot

import (
	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// ResolveWebhookExecutionPartition maps an admitted webhook onto the canonical
// execution partition shared with the paid-work limiter.
func ResolveWebhookExecutionPartition(message *webhook.Message) (types.ExecutionPartition, bool) {
	if message == nil || message.JSON == nil {
		return types.ExecutionPartition{}, false
	}

	threadID := ""

	if message.JSON.ThreadID != nil {
		threadID = *message.JSON.ThreadID
	}

	return types.ResolveExecutionPartition(
		message.JSON.UserID,
		message.Room,
		threadID,
		executionLaneForMessage(message.Msg),
	)
}

func executionLaneForMessage(text string) types.ExecutionLane {
	if parse.IsDrawWork(text) {
		return types.ExecutionLaneDraw
	}

	return types.ExecutionLaneStandard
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
