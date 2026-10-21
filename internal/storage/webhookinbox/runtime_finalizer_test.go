package webhookinbox

import (
	"context"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v3/webhook"
	"github.com/park285/shared-go/v2/pkg/workerpool"
)

func TestRuntimeWaitsForManagedChildFinalizerBeforeSuccess(t *testing.T) {
	t.Parallel()

	store := newFakeStore()

	store.claims = [][]Item{{{
		ID: 4, MessageID: "message:4", Message: webhook.Message{Msg: "async", Room: testInboxRoom}, Attempts: 1, CreatedAt: time.Now(),
	}}}

	handler := &trackedChildHandler{started: make(chan struct{}), done: make(chan func(workerpool.JobOutcome), 1)}

	runtime, err := NewRuntime(t.Context(), store, handler, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	select {
	case <-handler.started:
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for tracked child")
	}

	select {
	case <-store.resultReady:
		t.Fatal("inbox completed before child finalizer")
	case <-time.After(20 * time.Millisecond):
	}

	finish := <-handler.done
	finish(workerpool.JobOutcomeSuccess)
	waitForStoreResult(t, store)
	store.mu.Lock()
	defer store.mu.Unlock()

	if len(store.succeeded) != 1 {
		t.Fatalf("succeeded = %d, want 1", len(store.succeeded))
	}
}

func TestRuntimeTrackedChildTimeoutIsRetried(t *testing.T) {
	t.Parallel()

	store := newFakeStore()

	store.claims = [][]Item{{{
		ID: 5, MessageID: "message:5", Message: webhook.Message{Msg: "async", Room: testInboxRoom}, Attempts: 1, CreatedAt: time.Now(),
	}}}

	handler := &trackedChildHandler{started: make(chan struct{}), done: make(chan func(workerpool.JobOutcome), 1)}

	runtime, err := NewRuntime(t.Context(), store, handler, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	finish := <-handler.done
	finish(workerpool.JobOutcomeTimeout)
	waitForStoreResult(t, store)
	store.mu.Lock()
	defer store.mu.Unlock()

	if len(store.retried) != 1 || len(store.succeeded) != 0 {
		t.Fatalf("retried=%d succeeded=%d, want 1/0", len(store.retried), len(store.succeeded))
	}
}

func TestRuntimeTrackedChildRejectionIsRetried(t *testing.T) {
	t.Parallel()

	store := newFakeStore()

	store.claims = [][]Item{{{
		ID: 6, MessageID: "message:6", Message: webhook.Message{Msg: "async", Room: testInboxRoom}, Attempts: 1, CreatedAt: time.Now(),
	}}}

	handler := &trackedChildHandler{started: make(chan struct{}), done: make(chan func(workerpool.JobOutcome), 1)}

	runtime, err := NewRuntime(t.Context(), store, handler, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	finish := <-handler.done
	finish(workerpool.JobOutcomeRejected)
	waitForStoreResult(t, store)
	store.mu.Lock()
	defer store.mu.Unlock()

	if len(store.retried) != 1 || len(store.succeeded) != 0 {
		t.Fatalf("retried=%d succeeded=%d, want 1/0", len(store.retried), len(store.succeeded))
	}

	if len(store.released) != 0 {
		t.Fatalf("released=%d, want 0 — 핸들러가 실행된 뒤의 rejection이 시도를 환불했다", len(store.released))
	}

	if store.retryDetails[0] != string(workerpool.JobOutcomeRejected) {
		t.Fatalf("retry detail = %q, want %q", store.retryDetails[0], workerpool.JobOutcomeRejected)
	}
}

func TestRuntimeSubmitFinalizerOwnership(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name                 string
		reserveFinalizerSlot bool
	}{
		{name: "pool finalizer owns claimed rejection", reserveFinalizerSlot: false},
		{name: "runtime requeues unclaimed rejection", reserveFinalizerSlot: true},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			assertRuntimeSubmitFinalizerOwnership(t, test.reserveFinalizerSlot)
		})
	}
}

func assertRuntimeSubmitFinalizerOwnership(t *testing.T, reserveFinalizerSlot bool) {
	t.Helper()

	runtime, store := newFinalizerOwnershipRuntime(t)
	blockFinalizerOwnershipRuntime(t, runtime, reserveFinalizerSlot)
	fillFinalizerOwnershipQueue(t, runtime, reserveFinalizerSlot)

	callerCtx, cancel := context.WithCancel(t.Context())
	cancel()
	runtime.submit(callerCtx, Item{ID: 99, CreatedAt: time.Now(), Attempts: 1}, time.Now())

	assertDetachedRetryContext(t, awaitRetryContext(t, store), runtime.config.CleanupTimeout)

	store.mu.Lock()

	requeues := len(store.released)
	store.mu.Unlock()

	if requeues != 1 {
		t.Fatalf("requeue transitions = %d, want exactly 1", requeues)
	}
}

func newFinalizerOwnershipRuntime(t *testing.T) (*Runtime, *fakeStore) {
	t.Helper()

	store := newFakeStore()

	store.retryCtx = make(chan retryContextState, 1)

	runtime, err := NewRuntime(t.Context(), store, &recordingHandler{}, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	return runtime, store
}

func blockFinalizerOwnershipRuntime(t *testing.T, runtime *Runtime, reserveFinalizerSlot bool) {
	t.Helper()

	started := make(chan struct{})
	release := make(chan struct{})

	t.Cleanup(func() { close(release) })

	blocker := workerpool.JobSpec{
		Kind: "blocker",
		Run: func(context.Context) {
			close(started)
			<-release
		},
	}

	if reserveFinalizerSlot {
		blocker.Finalize = func(context.Context, workerpool.JobOutcome) {}
	}

	if result := runtime.pool.TrySubmitResult(blocker); !result.Accepted {
		t.Fatalf("TrySubmitResult(blocker) = %+v, want accepted", result)
	}

	select {
	case <-started:
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for blocker")
	}
}

func fillFinalizerOwnershipQueue(t *testing.T, runtime *Runtime, reserveFinalizerSlot bool) {
	t.Helper()

	for range runtime.config.QueueSize {
		if reserveFinalizerSlot {
			runtime.submit(t.Context(), Item{CreatedAt: time.Now(), Attempts: 1}, time.Now())

			continue
		}

		if result := runtime.pool.TrySubmitResult(workerpool.JobSpec{Kind: "queued", Run: func(context.Context) {}}); !result.Accepted {
			t.Fatalf("TrySubmitResult(queued) = %+v, want accepted", result)
		}
	}
}

func assertDetachedRetryContext(t *testing.T, retry retryContextState, cleanupTimeout time.Duration) {
	t.Helper()

	if retry.err != nil {
		t.Fatalf("retry context error = %v, want caller cancellation detached", retry.err)
	}

	if !retry.hasTimer || time.Until(retry.deadline) <= 0 || time.Until(retry.deadline) > cleanupTimeout {
		t.Fatalf("retry deadline = %v, want bounded cleanup timeout %v", retry.deadline, cleanupTimeout)
	}
}

func TestRuntimeAvailableClaimSlotsReservesFinalizerCapacity(t *testing.T) {
	t.Parallel()

	finalizationBlocked := make(chan struct{})

	runtime, err := NewRuntime(t.Context(), newFakeStore(), &recordingHandler{}, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })
	t.Cleanup(func() { close(finalizationBlocked) })

	started := make(chan struct{})
	release := make(chan struct{})

	var releaseOnce sync.Once

	t.Cleanup(func() { releaseOnce.Do(func() { close(release) }) })

	if result := runtime.pool.TrySubmitResult(workerpool.JobSpec{
		Kind: "blocker",
		Run: func(context.Context) {
			close(started)
			<-release
		},
		Finalize: func(context.Context, workerpool.JobOutcome) {
			<-finalizationBlocked
		},
	}); !result.Accepted {
		t.Fatalf("TrySubmitResult(blocker) = %+v, want accepted", result)
	}

	select {
	case <-started:
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for blocker")
	}

	for range runtime.config.QueueSize {
		if result := runtime.pool.TrySubmitResult(workerpool.JobSpec{
			Kind:     "queued",
			Run:      func(context.Context) {},
			Finalize: func(context.Context, workerpool.JobOutcome) {},
		}); !result.Accepted {
			t.Fatalf("TrySubmitResult(queued) = %+v, want accepted", result)
		}
	}

	releaseOnce.Do(func() { close(release) })

	deadline := time.Now().Add(time.Second)

	for {
		snapshot := runtime.pool.Snapshot()
		if snapshot.QueueDepth == 0 && snapshot.Finalizer.Reservations == snapshot.Finalizer.QueueSize {
			break
		}

		if time.Now().After(deadline) {
			t.Fatalf("finalizer saturation not reached: %+v", snapshot.Finalizer)
		}

		time.Sleep(time.Millisecond)
	}

	if slots := runtime.availableClaimSlots(); slots != 0 {
		t.Fatalf("availableClaimSlots() = %d, want 0 when finalizer reservations are saturated", slots)
	}
}
