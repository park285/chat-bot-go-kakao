package webhookinbox

import (
	"context"
	"errors"
	"testing"
	"testing/synctest"
	"time"

	"github.com/park285/shared-go/v2/pkg/workercontract"
)

type prefetchSnapshotStore struct {
	*fakeStore

	snapshotErr error
}

func (s *prefetchSnapshotStore) ReadReadySnapshot(context.Context) (ReadySnapshot, error) {
	return ReadySnapshot{}, s.snapshotErr
}

func TestLocalPrefetchDoesNotBecomeAnAttemptOrMaskSharedSnapshotFailure(t *testing.T) {
	for _, tc := range []struct {
		name        string
		snapshotErr error
	}{
		{name: "current shared snapshot"},
		{name: "unavailable shared snapshot", snapshotErr: errors.New("snapshot unavailable")},
	} {
		t.Run(tc.name, func(t *testing.T) {
			synctest.Test(t, func(t *testing.T) {
				store := &prefetchSnapshotStore{fakeStore: newFakeStore(), snapshotErr: tc.snapshotErr}

				now := time.Now()
				eligibleAt := now.Add(-10 * time.Second)

				store.claims = [][]Item{{
					{ID: 1, CreatedAt: now, EligibleAt: eligibleAt},
					{ID: 2, CreatedAt: now, EligibleAt: eligibleAt},
					{ID: 3, CreatedAt: now, EligibleAt: eligibleAt},
				}}

				handler := &blockingInboxHandler{started: make(chan struct{}, 3), release: make(chan struct{})}
				cfg := testRuntimeConfig()

				cfg.JobTimeout = 5 * time.Second
				cfg.MaxQueueAge = time.Minute
				cfg.ClaimBatchSize = 1
				store.policy.Lease = 2 * time.Minute

				runtime, err := NewRuntime(t.Context(), store, handler, cfg)
				if err != nil {
					t.Fatal(err)
				}

				t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

				released := false

				t.Cleanup(func() {
					if !released {
						close(handler.release)
					}
				})

				synctest.Sleep(2 * cfg.PollInterval)
				assertPrefetchAccounting(t, runtime, time.Since(eligibleAt), tc.snapshotErr != nil)

				close(handler.release)

				released = true

				for range 3 {
					waitForStoreResult(t, store.fakeStore)
				}

				assertPrefetchedAttempts(t, runtime)
			})
		})
	}
}

func assertPrefetchAccounting(t *testing.T, runtime *Runtime, wantAge time.Duration, snapshotFailed bool) {
	t.Helper()

	local := runtime.Diagnostics()
	if local.LocalBufferedDepth != 2 {
		t.Fatalf("buffered depth = %d, want two waiting items", local.LocalBufferedDepth)
	}

	if local.OldestLocalBufferedAge != wantAge {
		t.Fatalf("local eligibility age = %v, want %v", local.OldestLocalBufferedAge, wantAge)
	}

	if executor := runtime.WorkerExecutorSnapshot(); executor.InFlight != 1 {
		t.Fatalf("prefetch counted as running: %#v", executor)
	}

	if totals := runtime.WorkerTotalsSnapshot(); totals != (workercontract.WorkerTotals{}) {
		t.Fatalf("claim/prefetch fabricated completed work: %#v", totals)
	}

	shared := runtime.WorkerQueueSnapshot()
	if snapshotFailed {
		if shared.Status != workercontract.QueueSnapshotUnavailable || shared.Depth != nil || shared.ErrorCode == nil || *shared.ErrorCode != workercontract.QueueSnapshotFailed {
			t.Fatalf("local buffer masked failed shared snapshot: %#v", shared)
		}
	} else if shared.Status != workercontract.QueueSnapshotCurrent || shared.Depth == nil || *shared.Depth != 0 {
		t.Fatalf("local work added to independently sampled shared depth: %#v", shared)
	}
}

func assertPrefetchedAttempts(t *testing.T, runtime *Runtime) {
	t.Helper()

	synctest.Wait()

	if got := runtime.WorkerTotalsSnapshot().Attempts.Success; got != 3 {
		t.Fatalf("successful attempts = %d, want 3", got)
	}

	if local := runtime.Diagnostics(); local.LocalBufferedDepth != 0 || local.OldestLocalBufferedAge != 0 {
		t.Fatalf("completed work remained buffered: %#v", local)
	}
}
