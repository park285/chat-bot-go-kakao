package bot

import (
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

// ExecutionLane은 공통 transport domain의 typed execution lane이다.
type ExecutionLane = bottypes.ExecutionLane

const (
	ExecutionLaneStandard = bottypes.ExecutionLaneStandard
	ExecutionLaneDraw     = bottypes.ExecutionLaneDraw
)

const (
	executionLaneStandard = ExecutionLaneStandard
	executionLaneDraw     = ExecutionLaneDraw
)

// ExecutionPartition은 durable inbox와 paid-work limiter가 공유하는 불변 실행 경계다.
type ExecutionPartition = bottypes.ExecutionPartition

// ExecutionPartitionKey는 limiter가 문자열 조립 없이 사용하는 comparable key다.
type ExecutionPartitionKey = bottypes.ExecutionPartitionKey

// ResolveExecutionPartition은 공통 domain resolver를 노출하는 package adapter다.
func ResolveExecutionPartition(userID, roomID, threadID string, lane ExecutionLane) (ExecutionPartition, bool) {
	return bottypes.ResolveExecutionPartition(userID, roomID, threadID, lane)
}

func executionLaneForMessage(text string) ExecutionLane {
	if parse.IsDrawWork(text) {
		return ExecutionLaneDraw
	}

	return ExecutionLaneStandard
}
