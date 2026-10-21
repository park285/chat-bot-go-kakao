package webhookinbox

import (
	"context"
	"errors"
	"fmt"
	"sync"
	"sync/atomic"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v3/webhook"
)

type cancellationAwareHandler struct{}

func (cancellationAwareHandler) HandleMessage(ctx context.Context, _ *webhook.Message) {
	<-ctx.Done()
}

type blockingInboxHandler struct {
	started chan struct{}
	release chan struct{}
}

type shutdownAwareHandler struct {
	started  chan struct{}
	canceled chan struct{}
}

func (h *shutdownAwareHandler) HandleMessage(ctx context.Context, _ *webhook.Message) {
	close(h.started)
	<-ctx.Done()
	close(h.canceled)
}

type secondClaimBlockingStore struct {
	*fakeStore

	claimCalls atomic.Int32
	blockOnce  sync.Once
	blocked    chan struct{}
	release    chan struct{}
}

func (s *secondClaimBlockingStore) Claim(ctx context.Context, limit int) (ClaimResult, error) {
	if s.claimCalls.Add(1) > 1 {
		s.blockOnce.Do(func() { close(s.blocked) })
		<-s.release
	}

	result, err := s.fakeStore.Claim(ctx, limit)
	if err != nil {
		return ClaimResult{}, fmt.Errorf("claim from fake store: %w", err)
	}

	return result, nil
}

func (h *blockingInboxHandler) HandleMessage(context.Context, *webhook.Message) {
	select {
	case h.started <- struct{}{}:
	default:
	}

	<-h.release
}

func TestRuntimeParentTimeoutCannotCommitPrematureSuccess(t *testing.T) {
	t.Parallel()

	store := newFakeStore()

	store.claims = [][]Item{{{
		ID: 6, MessageID: "message:6", Message: webhook.Message{Msg: "wait", Room: testInboxRoom}, Attempts: 1, CreatedAt: time.Now(),
	}}}

	config := testRuntimeConfig()

	config.JobTimeout = 20 * time.Millisecond

	runtime, err := NewRuntime(t.Context(), store, cancellationAwareHandler{}, config)
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	waitForStoreResult(t, store)
	store.mu.Lock()
	defer store.mu.Unlock()

	if len(store.retried) != 1 || len(store.succeeded) != 0 {
		t.Fatalf("retried=%d succeeded=%d, want 1/0 after parent timeout", len(store.retried), len(store.succeeded))
	}
}

func TestRuntimeClaimsOnlyAvailableManagedQueueCapacity(t *testing.T) {
	t.Parallel()

	store := newFakeStore()

	store.claims = [][]Item{{
		{ID: 7, MessageID: "message:7", Message: webhook.Message{Msg: "one", Room: testInboxRoom}, Attempts: 1, CreatedAt: time.Now()},
		{ID: 8, MessageID: "message:8", Message: webhook.Message{Msg: "two", Room: testInboxRoom}, Attempts: 1, CreatedAt: time.Now()},
		{ID: 9, MessageID: "message:9", Message: webhook.Message{Msg: "three", Room: testInboxRoom}, Attempts: 1, CreatedAt: time.Now()},
	}}

	handler := &blockingInboxHandler{started: make(chan struct{}, 1), release: make(chan struct{})}
	config := testRuntimeConfig()

	config.QueueSize = 1
	config.ClaimBatchSize = 3

	runtime, err := NewRuntime(t.Context(), store, handler, config)
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() {
		close(handler.release)
		closeRuntimeForTest(t, runtime)
	})

	select {
	case <-handler.started:
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for first inbox job")
	}

	deadline := time.Now().Add(time.Second)

	for {
		store.mu.Lock()

		remaining := 0

		if len(store.claims) > 0 {
			remaining = len(store.claims[0])
		}

		limits := append([]int(nil), store.claimLimits...)
		retried := len(store.retried)
		store.mu.Unlock()

		if remaining == 1 {
			for _, limit := range limits {
				if limit > 1 {
					t.Fatalf("Claim() limit = %d, want managed queue capacity <= 1", limit)
				}
			}

			if retried != 0 {
				t.Fatalf("retried = %d, want 0 for local pool saturation", retried)
			}

			break
		}

		if time.Now().After(deadline) {
			t.Fatalf("remaining durable claims = %d, want 1 while worker and queue are occupied", remaining)
		}

		time.Sleep(time.Millisecond)
	}
}

func TestRuntimeSnapshotDoesNotCountDurableProcessingAsLocalAttempts(t *testing.T) {
	t.Parallel()

	store := newFakeStore()

	store.backlog = BacklogSnapshot{Pending: 4, Processing: 3, OldestAge: time.Minute}

	runtime, err := NewRuntime(t.Context(), store, &recordingHandler{}, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	deadline := time.Now().Add(time.Second)

	for {
		shared := runtime.WorkerQueueSnapshot()
		snapshot := runtime.Snapshot()

		if shared.Depth != nil && *shared.Depth == 4 {
			if snapshot.QueueDepth != 0 || snapshot.InFlight != 0 || snapshot.OldestQueueAge != 0 {
				t.Fatalf("durable backlog was merged into local executor: %#v", snapshot)
			}

			return
		}

		if time.Now().After(deadline) {
			t.Fatalf("shared snapshot = %#v, want independently sampled pending=4", shared)
		}

		time.Sleep(time.Millisecond)
	}
}

func TestRuntimeCloseDeadlineStillCancelsManagedJobs(t *testing.T) {
	t.Parallel()

	baseStore := newFakeStore()

	baseStore.claims = [][]Item{{{
		ID: 10, MessageID: "message:10", Message: webhook.Message{Msg: "shutdown", Room: testInboxRoom}, Attempts: 1, CreatedAt: time.Now(),
	}}}

	store := &secondClaimBlockingStore{fakeStore: baseStore, blocked: make(chan struct{}), release: make(chan struct{})}
	handler := &shutdownAwareHandler{started: make(chan struct{}), canceled: make(chan struct{})}
	config := testRuntimeConfig()

	config.JobTimeout = 10 * time.Second
	config.ProcessingLease = 20 * time.Second

	runtime, err := NewRuntime(t.Context(), store, handler, config)
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() {
		close(store.release)
		closeRuntimeForTest(t, runtime)
	})

	select {
	case <-handler.started:
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for inbox job")
	}

	select {
	case <-store.blocked:
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for consumer to enter blocking claim")
	}

	ctx, cancel := context.WithTimeout(t.Context(), 20*time.Millisecond)
	defer cancel()

	if closeErr := runtime.CloseContext(ctx); !errors.Is(closeErr, context.DeadlineExceeded) {
		t.Fatalf("CloseContext() error = %v, want deadline exceeded", closeErr)
	}

	select {
	case <-handler.canceled:
	case <-time.After(100 * time.Millisecond):
		t.Fatal("managed inbox job was not canceled after close deadline")
	}
}
