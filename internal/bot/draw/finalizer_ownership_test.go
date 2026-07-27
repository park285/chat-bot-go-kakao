package draw

import (
	"sync/atomic"
	"testing"

	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type drawOwnershipQueue struct {
	result workerpool.ManagedSubmitResult
	job    workerpool.JobSpec
}

func (*drawOwnershipQueue) TrySubmit(workerpool.JobSpec) bool {
	panic("TrySubmit called instead of TrySubmitResult")
}

func (q *drawOwnershipQueue) TrySubmitResult(job workerpool.JobSpec) workerpool.ManagedSubmitResult {
	q.job = job

	return q.result
}

func TestEnqueueDrawRejectedFinalizerOwnership(t *testing.T) {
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

			h := newDrawHandlerHarness(t)
			queue := &drawOwnershipQueue{result: workerpool.ManagedSubmitResult{
				FinalizerClaimed: tt.finalizerClaimed,
			}}

			h.ctrl.Deps.DrawPool = queue

			var releaseCalls atomic.Int32

			released := make(chan struct{}, 2)

			accepted := h.ctrl.enqueueDrawJob(
				t.Context(),
				&types.MessageContext{RoomID: testRoomID, UserID: testUserID},
				"cat",
				drawGenerationRequest{},
				"bot.draw.accepted",
				func() {
					releaseCalls.Add(1)

					released <- struct{}{}
				},
				true,
			)
			if accepted {
				t.Fatal("enqueueDrawJob() = true, want false")
			}

			if got := releaseCalls.Load(); got != tt.wantImmediateCall {
				t.Fatalf("release calls before pool finalization = %d, want %d", got, tt.wantImmediateCall)
			}

			assertDrawImmediateReleaseSignal(t, released, tt.wantImmediateCall == 1)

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

func assertDrawImmediateReleaseSignal(t *testing.T, released <-chan struct{}, want bool) {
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
