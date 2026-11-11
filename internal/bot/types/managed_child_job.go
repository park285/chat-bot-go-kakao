package types

import (
	"context"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"
)

// ManagedChildJob은 durable inbox 처리 하나에 속해 managed pool에서 실행되는 자식 작업이다.
// Run과 Settle은 제출 시점에 복제한 MessageContext를 받는다.
type ManagedChildJob struct {
	Kind        string
	Timeout     time.Duration
	MaxQueueAge time.Duration
	// Release는 Settle이 끝난 뒤(panic 포함) inbox 완료 전에 한 번 호출되므로, 정산 안내가 나가는 동안 사용자 잠금은 유지된다.
	Release func()
	Run     func(ctx context.Context, meta *MessageContext)
	// Settle은 거절·성공·panic을 가리지 않고 작업당 정확히 한 번 호출되며, 반환한 결과로 inbox 자식 작업을 완료한다.
	Settle func(ctx context.Context, meta *MessageContext, outcome workerpool.JobOutcome) workerpool.JobOutcome
}
