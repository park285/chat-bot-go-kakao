package webhookinbox

import (
	"context"
	"errors"
	"testing"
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
			store := &prefetchSnapshotStore{fakeStore: newFakeStore(), snapshotErr: tc.snapshotErr}

			now := time.Now()

			store.claims = [][]Item{{
				{ID: 1, CreatedAt: now, EligibleAt: now.Add(-10 * time.Second)},
				{ID: 2, CreatedAt: now, EligibleAt: now.Add(-10 * time.Second)},
				{ID: 3, CreatedAt: now, EligibleAt: now.Add(-10 * time.Second)},
			}}

			handler := &blockingInboxHandler{started: make(chan struct{}, 3), release: make(chan struct{})}
			cfg := testRuntimeConfig()

			cfg.JobTimeout = 5 * time.Second
			cfg.MaxQueueAge = time.Minute
			cfg.ProcessingLease = 2 * time.Minute
			cfg.ClaimBatchSize = 1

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

			waitForLocalPrefetch(t, runtime)
			assertPrefetchAccounting(t, runtime, tc.snapshotErr != nil)

			close(handler.release)

			released = true

			for range 3 {
				waitForStoreResult(t, store.fakeStore)
			}

			waitForPrefetchedAttempts(t, runtime)
		})
	}
}

func waitForLocalPrefetch(t *testing.T, runtime *Runtime) {
	t.Helper()

	deadline := time.Now().Add(time.Second)

	for {
		sample := runtime.WorkerQueueSnapshot()
		sampled := sample.Status == workercontract.QueueSnapshotCurrent || sample.ErrorCode != nil && *sample.ErrorCode == workercontract.QueueSnapshotFailed

		if runtime.Diagnostics().LocalBufferedDepth == 2 && sampled {
			return
		}

		if time.Now().After(deadline) {
			t.Fatal("prefetch did not reach two waiting items")
		}

		time.Sleep(time.Millisecond)
	}
}

func assertPrefetchAccounting(t *testing.T, runtime *Runtime, snapshotFailed bool) {
	t.Helper()

	local := runtime.Diagnostics()
	if local.OldestLocalBufferedAge < 10*time.Second || local.OldestLocalBufferedAge > 15*time.Second {
		t.Fatalf("local eligibility age = %v", local.OldestLocalBufferedAge)
	}

	if executor := runtime.WorkerExecutorSnapshot(); executor.InFlight != 1 {
		t.Fatalf("prefetch counted as running: %#v", executor)
	}

	if totals := runtime.WorkerTotalsSnapshot(); totals != (workercontract.WorkerTotals{}) {
		t.Fatalf("claim/prefetch fabricated completed work: %#v", totals)
	}

	shared := runtime.WorkerQueueSnapshot()
	if snapshotFailed {
		if shared.Status != workercontract.QueueSnapshotUnavailable || shared.Depth != nil {
			t.Fatalf("local buffer masked failed shared snapshot: %#v", shared)
		}
	} else if shared.Depth == nil || *shared.Depth != 0 {
		t.Fatalf("local work added to independently sampled shared depth: %#v", shared)
	}
}

func waitForPrefetchedAttempts(t *testing.T, runtime *Runtime) {
	t.Helper()

	deadline := time.Now().Add(time.Second)

	for runtime.WorkerTotalsSnapshot().Attempts.Success != 3 {
		if time.Now().After(deadline) {
			t.Fatal("genuine attempts did not settle")
		}

		time.Sleep(time.Millisecond)
	}

	if local := runtime.Diagnostics(); local.LocalBufferedDepth != 0 || local.OldestLocalBufferedAge != 0 {
		t.Fatalf("completed work remained buffered: %#v", local)
	}
}
