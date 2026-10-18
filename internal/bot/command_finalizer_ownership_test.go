package bot

import (
	"context"
	"sync/atomic"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type commandOwnershipQueue struct {
	result workerpool.ManagedSubmitResult
	job    workerpool.JobSpec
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
				serviceRuntimeConfig: &serviceRuntimeConfig{workerPolicy: managedWorkerPolicy{commandAskJobTimeout: time.Second}},
			}

			var releaseCalls atomic.Int32

			released := make(chan struct{}, 2)

			accepted := enqueueCommandJob(t.Context(), svc, string(parse.CommandAsk), &types.MessageContext{}, func() {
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

func TestCommandAdmissionRejectsMissingFiniteBudget(t *testing.T) {
	t.Parallel()

	for _, inline := range []bool{false, true} {
		for _, budget := range []time.Duration{0, -time.Millisecond} {
			for _, kind := range []string{string(parse.CommandAsk), "image", "stock", "unknown"} {
				queue := &commandOwnershipQueue{result: workerpool.ManagedSubmitResult{Accepted: true}}
				svc := &Service{
					serviceCoreDeps:  &serviceCoreDeps{metrics: &stubMetrics{}},
					serviceAsyncDeps: &serviceAsyncDeps{commandPool: queue},
					serviceRuntimeConfig: &serviceRuntimeConfig{workerPolicy: managedWorkerPolicy{
						commandAskJobTimeout: budget, commandImageJobTimeout: budget, commandStockJobTimeout: budget,
					}},
				}

				svc.inlineCommandJobs = inline

				released, ran := 0, false
				accepted := enqueueCommandJob(t.Context(), svc, kind, &types.MessageContext{}, func() { released++ }, func(context.Context, *types.MessageContext) { ran = true })

				if accepted || ran || queue.job.Run != nil || released != 1 {
					t.Fatalf("inline=%v kind=%s budget=%v: accepted=%v ran=%v submitted=%v releases=%d", inline, kind, budget, accepted, ran, queue.job.Run != nil, released)
				}
			}
		}
	}
}
