package webhookinbox

import (
	"context"
	"errors"
	"log/slog"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v2/webhook"
	"github.com/park285/shared-go/pkg/workercontract"
	"github.com/park285/shared-go/pkg/workerpool"
)

type fakeStore struct {
	mu           sync.Mutex
	admitted     []*webhook.Message
	claims       [][]Item
	claimLimits  []int
	succeeded    []Item
	retried      []Item
	retryDetails []string
	stale        []Item
	backlog      BacklogSnapshot
	backlogReads int
	admitErr     error
	resultReady  chan struct{}
	retryCtx     chan retryContextState
	succeedWait  <-chan struct{}
}

type retryContextState struct {
	err      error
	deadline time.Time
	hasTimer bool
}

func newFakeStore() *fakeStore {
	return &fakeStore{resultReady: make(chan struct{}, 8)}
}

func (s *fakeStore) AdmitResult(_ context.Context, message *webhook.Message) (workercontract.AdmissionResult, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.admitted = append(s.admitted, message)

	if s.admitErr != nil {
		return workercontract.AdmissionFailed, s.admitErr
	}
	return workercontract.AdmissionAccepted, nil
}

func (s *fakeStore) Claim(_ context.Context, limit int) (ClaimResult, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.claimLimits = append(s.claimLimits, limit)

	if len(s.claims) == 0 {
		return ClaimResult{}, nil
	}

	items := s.claims[0]
	if len(items) > limit {
		s.claims[0] = items[limit:]

		return ClaimResult{Items: items[:limit]}, nil
	}

	s.claims = s.claims[1:]

	return ClaimResult{Items: items}, nil
}

func (s *fakeStore) MarkSucceeded(_ context.Context, item Item) (Transition, error) {
	s.mu.Lock()

	s.succeeded = append(s.succeeded, item)

	wait := s.succeedWait
	s.mu.Unlock()

	if wait != nil {
		<-wait
	}

	s.resultReady <- struct{}{}

	return Transition{Kind: TransitionSucceeded}, nil
}

func (s *fakeStore) MarkRetry(ctx context.Context, item Item, detail string, _ time.Time, _ int) (Transition, error) {
	s.mu.Lock()

	s.retried = append(s.retried, item)
	s.retryDetails = append(s.retryDetails, detail)

	retryCtx := s.retryCtx
	s.mu.Unlock()

	if retryCtx != nil {
		deadline, hasTimer := ctx.Deadline()
		select {
		case retryCtx <- retryContextState{err: ctx.Err(), deadline: deadline, hasTimer: hasTimer}:
		default:
		}
	}

	s.resultReady <- struct{}{}

	return Transition{Kind: TransitionRetry}, nil
}

func (s *fakeStore) MarkStaleClaim(_ context.Context, item Item) (Transition, error) {
	s.mu.Lock()

	s.stale = append(s.stale, item)
	s.mu.Unlock()

	s.resultReady <- struct{}{}

	return Transition{Kind: TransitionStale}, nil
}

func (s *fakeStore) RecoverExpiredClaims(context.Context, time.Time, int) (RecoveryResult, error) {
	return RecoveryResult{}, nil
}

func (s *fakeStore) MarkStaleBefore(context.Context, time.Time) (int64, error) {
	return 0, nil
}

func (s *fakeStore) PruneTerminalBefore(context.Context, time.Time, int) (int64, error) {
	return 0, nil
}

func (s *fakeStore) ReadBacklogSnapshot(context.Context) (BacklogSnapshot, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.backlogReads++

	return s.backlog, nil
}

func (s *fakeStore) ReadReadySnapshot(context.Context) (ReadySnapshot, error) {
	s.mu.Lock()
	defer s.mu.Unlock()
	return ReadySnapshot{Depth: s.backlog.Pending, OldestAge: s.backlog.OldestAge}, nil
}

func TestRuntimeRefreshesBacklogAtBoundedCadence(t *testing.T) {
	store := newFakeStore()
	runtime := &Runtime{store: store, logger: slog.Default()}
	started := time.Unix(1_700_000_000, 0)

	runtime.refreshBacklogIfDue(t.Context(), started)
	runtime.refreshBacklogIfDue(t.Context(), started.Add(backlogSnapshotRefreshInterval-time.Nanosecond))
	runtime.refreshBacklogIfDue(t.Context(), started.Add(backlogSnapshotRefreshInterval))

	store.mu.Lock()
	defer store.mu.Unlock()

	if store.backlogReads != 2 {
		t.Fatalf("ReadBacklogSnapshot() calls = %d, want initial and one interval refresh", store.backlogReads)
	}
}

type recordingHandler struct {
	called   chan *webhook.Message
	deadline chan time.Duration
	identity chan string
	panicNow bool
}

type trackedChildHandler struct {
	started chan struct{}
	done    chan func(workerpool.JobOutcome)
}

func (h *trackedChildHandler) HandleMessage(ctx context.Context, _ *webhook.Message) {
	finish := BeginManagedChild(ctx)
	h.done <- finish

	close(h.started)
}

func (h *recordingHandler) HandleMessage(ctx context.Context, message *webhook.Message) {
	if h.panicNow {
		panic("boom")
	}

	if deadline, ok := ctx.Deadline(); ok && h.deadline != nil {
		h.deadline <- time.Until(deadline)
	}

	if h.called != nil {
		h.called <- message
	}

	if h.identity != nil {
		h.identity <- CanonicalMessageID(ctx)
	}
}

func TestRuntimeAdmitCommitsToStore(t *testing.T) {
	store := newFakeStore()

	runtime, err := NewRuntime(t.Context(), store, &recordingHandler{}, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	want := &webhook.Message{Msg: testInboxMessage, Room: testInboxRoom}
	if err := runtime.AdmitMessage(t.Context(), want); err != nil {
		t.Fatalf("AdmitMessage() error = %v", err)
	}

	store.mu.Lock()
	defer store.mu.Unlock()

	if len(store.admitted) != 1 || store.admitted[0] != want {
		t.Fatalf("admitted = %#v, want one original message", store.admitted)
	}
}

func TestRuntimeClaimsRunsAndMarksSuccess(t *testing.T) {
	store := newFakeStore()

	store.claims = [][]Item{{{
		ID:        1,
		MessageID: "message:1",
		Message:   webhook.Message{Msg: testInboxMessage, Room: testInboxRoom},
		Attempts:  1,
		CreatedAt: time.Now(),
	}}}

	handler := &recordingHandler{called: make(chan *webhook.Message, 1), deadline: make(chan time.Duration, 1)}

	runtime, err := NewRuntime(t.Context(), store, handler, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	select {
	case got := <-handler.called:
		if got.Msg != testInboxMessage {
			t.Fatalf("message = %#v, want hello", got)
		}
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for claimed message")
	}

	select {
	case remaining := <-handler.deadline:
		if remaining <= 0 || remaining > 250*time.Millisecond {
			t.Fatalf("job deadline remaining = %v, want dequeue-time budget", remaining)
		}
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for job deadline")
	}

	waitForStoreResult(t, store)

	store.mu.Lock()
	defer store.mu.Unlock()

	if len(store.succeeded) != 1 || len(store.retried) != 0 {
		t.Fatalf("succeeded=%d retried=%d, want 1/0", len(store.succeeded), len(store.retried))
	}
}

func TestRuntimePanickedJobIsRetried(t *testing.T) {
	store := newFakeStore()

	store.claims = [][]Item{{{
		ID: 2, MessageID: "message:2", Message: webhook.Message{Msg: "panic", Room: testInboxRoom}, Attempts: 1, CreatedAt: time.Now(),
	}}}

	runtime, err := NewRuntime(t.Context(), store, &recordingHandler{panicNow: true}, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	waitForStoreResult(t, store)
	store.mu.Lock()
	defer store.mu.Unlock()

	if len(store.retried) != 1 || len(store.succeeded) != 0 {
		t.Fatalf("retried=%d succeeded=%d, want 1/0", len(store.retried), len(store.succeeded))
	}
}

func TestRuntimeOldClaimIsMarkedStaleWithoutExecution(t *testing.T) {
	store := newFakeStore()

	store.claims = [][]Item{{{
		ID: 3, MessageID: "message:3", Message: webhook.Message{Msg: "old", Room: testInboxRoom}, Attempts: 1, CreatedAt: time.Now().Add(-time.Minute),
	}}}

	handler := &recordingHandler{called: make(chan *webhook.Message, 1)}

	runtime, err := NewRuntime(t.Context(), store, handler, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	waitForStoreResult(t, store)

	select {
	case <-handler.called:
		t.Fatal("stale claimed item was executed")
	default:
	}

	store.mu.Lock()
	defer store.mu.Unlock()

	if len(store.stale) != 1 {
		t.Fatalf("stale = %d, want 1", len(store.stale))
	}
}

func TestRuntimeRejectsMissingDependencies(t *testing.T) {
	_, err := NewRuntime(t.Context(), nil, &recordingHandler{}, testRuntimeConfig())
	if err == nil {
		t.Fatal("NewRuntime(nil store) error = nil")
	}

	_, err = NewRuntime(t.Context(), newFakeStore(), nil, testRuntimeConfig())
	if err == nil {
		t.Fatal("NewRuntime(nil handler) error = nil")
	}

	store := newFakeStore()

	store.admitErr = errors.New("db unavailable")

	runtime, err := NewRuntime(t.Context(), store, &recordingHandler{}, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	if err := runtime.AdmitMessage(t.Context(), &webhook.Message{}); !errors.Is(err, store.admitErr) {
		t.Fatalf("AdmitMessage() error = %v, want wrapped store error", err)
	}
}

func testRuntimeConfig() RuntimeConfig {
	return RuntimeConfig{
		Workers:             1,
		QueueSize:           2,
		JobTimeout:          200 * time.Millisecond,
		MaxQueueAge:         500 * time.Millisecond,
		CleanupTimeout:      100 * time.Millisecond,
		FinalizeConcurrency: 1,
		FinalizeCapacity:    3,
		PollInterval:        time.Millisecond,
		ClaimBatchSize:      2,
		ProcessingLease:     time.Second,
		RetryBaseDelay:      time.Millisecond,
		MaxAttempts:         3,
		TerminalRetention:   time.Hour,
		PruneInterval:       time.Minute,
		PruneBatchSize:      100,
		PruneMaxBatches:     2,
		Logger:              slog.New(slog.DiscardHandler),
	}
}

func waitForStoreResult(t *testing.T, store *fakeStore) {
	t.Helper()

	select {
	case <-store.resultReady:
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for inbox state transition")
	}
}

func awaitRetryContext(t *testing.T, store *fakeStore) retryContextState {
	t.Helper()

	select {
	case ctx := <-store.retryCtx:
		return ctx
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for retry transition")

		return retryContextState{}
	}
}

//nolint:usetesting // Cleanup은 t.Context가 취소된 뒤 실행되므로 독립된 bounded context가 필요하다.
func closeRuntimeForTest(t *testing.T, runtime *Runtime) {
	t.Helper()

	ctx, cancel := context.WithTimeout(context.Background(), time.Second)
	defer cancel()

	if err := runtime.CloseContext(ctx); err != nil {
		t.Errorf("CloseContext() error = %v", err)
	}
}
