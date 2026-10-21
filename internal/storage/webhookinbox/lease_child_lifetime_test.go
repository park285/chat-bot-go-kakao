package webhookinbox

import (
	"context"
	"testing"
	"testing/synctest"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"
)

func TestTrackedChildCompletesWithinSequentialLease(t *testing.T) {
	t.Parallel()

	synctest.Test(t, func(t *testing.T) {
		parent, child := newLeaseTestPool(t, 16), newLeaseTestPool(t, 2)

		started := time.Now()
		completed := make(chan time.Duration, 1)

		for range 80 {
			result := parent.TrySubmitResult(workerpool.JobSpec{Context: t.Context(), Timeout: 120 * time.Second, MaxQueueAge: 600 * time.Second, Run: func(context.Context) { time.Sleep(100 * time.Second) }})
			if !result.Accepted {
				t.Fatal("backlog rejected")
			}
		}

		var tracker *processingTracker

		result := parent.TrySubmitResult(workerpool.JobSpec{
			Context: t.Context(), Timeout: 120 * time.Second, MaxQueueAge: 600 * time.Second,
			Run: func(ctx context.Context) {
				var tracked context.Context

				tracked, tracker = withProcessingTracker(ctx, func(workerpool.JobOutcome) { completed <- time.Since(started) })

				finish := BeginManagedChild(tracked)
				submitted := child.TrySubmitResult(workerpool.JobSpec{Context: tracked, Timeout: 600 * time.Second, MaxQueueAge: 30 * time.Second, Run: func(context.Context) { time.Sleep(550 * time.Second) }, Finalize: func(_ context.Context, outcome workerpool.JobOutcome) { finish(outcome) }})

				if !submitted.Accepted {
					panic("child rejected")
				}

				tracker.seal()
			},
			Finalize: func(_ context.Context, outcome workerpool.JobOutcome) { tracker.finishParent(outcome) },
		})

		if !result.Accepted {
			t.Fatal("target rejected")
		}

		time.Sleep(735001 * time.Millisecond)
		synctest.Wait()

		select {
		case at := <-completed:
			t.Fatalf("unexpected early settlement at %s", at)
		default:
		}

		if child.Snapshot().InFlight != 1 {
			t.Fatal("expected tracked child after old parent-only lease")
		}

		at := <-completed
		if at != 1050*time.Second || at >= 32*time.Minute {
			t.Fatalf("tracked completion=%s must retain ownership through child execution", at)
		}
	})
}

func newLeaseTestPool(t *testing.T, workers int) *workerpool.ManagedPool {
	t.Helper()

	pool, err := workerpool.NewManagedPool(workerpool.ManagedConfig{Workers: workers, QueueSize: 128, FinalizeTimeout: 15 * time.Second, FinalizeConcurrency: workers, FinalizeQueueSize: 144})
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() {
		if err := pool.CloseContext(context.WithoutCancel(t.Context())); err != nil {
			t.Error(err)
		}
	})

	return pool
}
