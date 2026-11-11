package bot

import (
	"context"
	"sync/atomic"
	"testing"

	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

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

			queue := &commandOwnershipQueue{result: workerpool.ManagedSubmitResult{
				FinalizerClaimed: tt.finalizerClaimed,
			}}
			svc := &Service{serviceAsyncDeps: &serviceAsyncDeps{drawPool: queue}}

			var releaseCalls atomic.Int32

			released := make(chan struct{}, 2)

			// draw는 quota 정산 뒤에 잠금을 풀기 위해 Release를 비우고 Settle 안에서 푼다.
			accepted := serviceRuntime{svc}.EnqueueDrawJob(
				t.Context(),
				&types.MessageContext{RoomID: testRoomID, UserID: captureTestUserID},
				types.ManagedChildJob{
					Kind: "draw.generate",
					Run:  func(context.Context, *types.MessageContext) {},
					Settle: func(_ context.Context, _ *types.MessageContext, outcome workerpool.JobOutcome) workerpool.JobOutcome {
						releaseCalls.Add(1)

						released <- struct{}{}

						return outcome
					},
				},
			)
			if accepted {
				t.Fatal("enqueueDrawJob() = true, want false")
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
