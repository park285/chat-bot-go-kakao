package pipeline

import (
	"context"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
)

type Controller struct {
	Deps contracts.Deps

	// PrepareGeneration은 outbox 복원 대상이 없을 때 생성 context를 만들기 전에 입력을 준비한다.
	// 준비 실패는 전송하지 않고 durable notice로 저장할 정확한 본문을 반환한다.
	PrepareGeneration func(context.Context) contracts.GenerationPreparation
}
