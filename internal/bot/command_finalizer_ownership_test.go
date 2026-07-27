package bot

import (
	"context"
	"sync/atomic"
	"testing"

	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type commandOwnershipQueue struct {
	result workerpool.ManagedSubmitResult
	job    workerpool.JobSpec
}

func (q *commandOwnershipQueue) TrySubmit(workerpool.JobSpec) bool {
	panic("TrySubmit called instead of TrySubmitResult")
}

func (q *commandOwnershipQueue) TrySubmitResult(job workerpool.JobSpec) workerpool.ManagedSubmitResult {
	q.job = job

	return q.result
}

func (*commandOwnershipQueue) CloseContext(context.Context) error { return nil }

func TestEnqueueCommandJobRejectedFinalizerOwnership(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name              string
		finalizerClaimed  bool
		wantImmediateCall int32
	}{
		{name: "claimed", finalizerClaimed: true, wantImmediateCall: 0},
		{name: "unclaimed", finalizerClaimed: false, wantImmediateCall: 1},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			queue := &commandOwnershipQueue{result: workerpool.ManagedSubmitResult{
				FinalizerClaimed: tt.finalizerClaimed,
			}}
			svc := &Service{
				serviceCoreDeps:      &serviceCoreDeps{metrics: &stubMetrics{}},
				serviceAsyncDeps:     &serviceAsyncDeps{commandPool: queue},
				serviceRuntimeConfig: &serviceRuntimeConfig{},
			}

			var releaseCalls atomic.Int32

			released := make(chan struct{}, 2)

			accepted := enqueueCommandJob(t.Context(), svc, "test", &types.MessageContext{}, func() {
				releaseCalls.Add(1)

				released <- struct{}{}
			}, func(context.Context, *types.MessageContext) {})
			if accepted {
				t.Fatal("enqueueCommandJob() = true, want false")
			}

			if got := releaseCalls.Load(); got != tt.wantImmediateCall {
				t.Fatalf("release calls before pool finalization = %d, want %d", got, tt.wantImmediateCall)
			}

			assertImmediateReleaseSignal(t, released, tt.wantImmediateCall == 1)

			if queue.job.Finalize == nil {
				t.Fatal("submitted job Finalize is nil")
			}

			queue.job.Finalize(t.Context(), workerpool.JobOutcomeRejected)
			queue.job.Finalize(t.Context(), workerpool.JobOutcomeRejected)

			if got := releaseCalls.Load(); got != 1 {
				t.Fatalf("release calls after duplicate pool finalization = %d, want 1", got)
			}
		})
	}
}

func TestServiceChatSummaryQueuePropagatesFinalizerOwnership(t *testing.T) {
	t.Parallel()

	want := workerpool.ManagedSubmitResult{FinalizerClaimed: true}
	queue := &commandOwnershipQueue{result: want}
	service := &Service{serviceAsyncDeps: &serviceAsyncDeps{chatSummaryPool: queue}}

	if got := (serviceChatSummaryQueue{s: service}).TrySubmitResult(workerpool.JobSpec{}); got != want {
		t.Fatalf("TrySubmitResult() = %+v, want %+v", got, want)
	}
}

func assertImmediateReleaseSignal(t *testing.T, released <-chan struct{}, want bool) {
	t.Helper()

	select {
	case <-released:
		if !want {
			t.Fatal("release signaled before claimed finalization")
		}
	default:
		if want {
			t.Fatal("release was not signaled by unclaimed fallback")
		}
	}
}
