package webhookinbox

import (
	"context"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/analytics"
)

type analyticsObservationKey struct{}

// HTTP 수락 시간이 아닌 관리 자식 작업이 모두 끝난 처리 시도의 시간을 기록합니다.
func (r *Runtime) recordAnalytics(ctx context.Context, outcome workerpool.JobOutcome, transition Transition, err error, handlerRan bool) {
	observation, ok := ctx.Value(analyticsObservationKey{}).(analytics.Observation)
	if !ok || !handlerRan || r.config.Analytics == nil {
		return
	}

	observation.Duration = time.Since(observation.StartedAt)
	observation.Outcome = "unknown"

	if err == nil && transition.Kind != TransitionClaimLost && transition.Kind != TransitionFailed {
		switch outcome {
		case workerpool.JobOutcomeSuccess:
			observation.Outcome = "succeeded"
		case workerpool.JobOutcomeShutdown, workerpool.JobOutcomeCanceled:
			observation.Outcome = "canceled"
		case JobOutcomeFailed, JobOutcomePermanentFailure, workerpool.JobOutcomeTimeout, workerpool.JobOutcomePanic, workerpool.JobOutcomeStale, workerpool.JobOutcomeRejected:
			observation.Outcome = "failed"
		}
	}

	r.config.Analytics.Record(ctx, observation)
}
