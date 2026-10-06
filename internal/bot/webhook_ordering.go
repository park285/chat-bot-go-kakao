package bot

import (
	"github.com/park285/iris-client-go/v3/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// ResolveWebhookExecutionPartition은 수락한 웹훅을 유료 작업 제한기와 같은 실행 파티션에 배정한다.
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

// WebhookOrderingPartitionKey는 durable inbox가 저장 전에 해시할 원본 파티션 키를 반환한다.
func WebhookOrderingPartitionKey(message *webhook.Message) string {
	partition, ok := ResolveWebhookExecutionPartition(message)
	if !ok {
		return ""
	}

	return partition.OrderingPartitionKey()
}
