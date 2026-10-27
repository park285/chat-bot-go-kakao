package webhookinbox

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v4/webhook"
	"github.com/park285/shared-go/v2/pkg/workercontract"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type fakeStore struct {
	mu            sync.Mutex
	admitted      []*webhook.Message
	claims        [][]Item
	claimLimits   []int
	succeeded     []Item
	retried       []Item
	retryDetails  []string
	stale         []Item
	released      []Item
	backlog       BacklogSnapshot
	activeReads   int
	terminalReads int
	admitErr      error
	resultReady   chan struct{}
	retryCtx      chan retryContextState
	succeedWait   <-chan struct{}
}

type retryContextState struct {
	err      error
	deadline time.Time
	hasTimer bool
}

func newFakeStore() *fakeStore {
	return &fakeStore{resultReady: make(chan struct{}, 8)}
}

func (s *fakeStore) AdmitResult(_ context.Context, message *webhook.Message, _ []byte) (workercontract.AdmissionResult, error) {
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

func (s *fakeStore) MarkUnattempted(ctx context.Context, item Item, _ time.Time) (Transition, error) {
	s.mu.Lock()

	s.released = append(s.released, item)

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

	return Transition{Kind: TransitionReleased}, nil
}

func (s *fakeStore) RecoverExpiredClaims(context.Context, time.Time, int, int) (RecoveryResult, error) {
	return RecoveryResult{}, nil
}

func (s *fakeStore) MarkStaleBefore(context.Context, time.Time, int) (RecoveryResult, error) {
	return RecoveryResult{}, nil
}

func (s *fakeStore) PruneTerminalBefore(context.Context, time.Time, int) (int64, error) {
	return 0, nil
}

func (s *fakeStore) ReadActiveBacklogSnapshot(context.Context) (ActiveBacklogSnapshot, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.activeReads++

	return ActiveBacklogSnapshot{
		Pending:        s.backlog.Pending,
		Processing:     s.backlog.Processing,
		OldestAge:      s.backlog.OldestAge,
		OldestRetryAge: s.backlog.OldestRetryAge,
	}, nil
}

func (s *fakeStore) ReadTerminalBacklogSnapshot(context.Context) (TerminalBacklogSnapshot, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.terminalReads++

	return TerminalBacklogSnapshot{
		Dead:           s.backlog.Dead,
		UnresolvedDead: s.backlog.UnresolvedDead,
		OldestDeadAge:  s.backlog.OldestDeadAge,
	}, nil
}

func (s *fakeStore) ReadReadySnapshot(context.Context) (ReadySnapshot, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	return ReadySnapshot{Depth: s.backlog.Pending, OldestAge: s.backlog.OldestAge}, nil
}

type saturatedMaintenanceStore struct {
	*fakeStore

	recoveryCalls  int
	staleCalls     int
	recoveryLimits []int
	staleLimits    []int
}

type deadlineMaintenanceStore struct {
	*fakeStore

	causes chan error
}

func (s *deadlineMaintenanceStore) wait(ctx context.Context) error {
	<-ctx.Done()

	s.causes <- context.Cause(ctx)

	return fmt.Errorf("wait for maintenance context: %w", context.Cause(ctx))
}

func (s *deadlineMaintenanceStore) RecoverExpiredClaims(ctx context.Context, _ time.Time, _, _ int) (RecoveryResult, error) {
	return RecoveryResult{}, fmt.Errorf("recover expired claims: %w", s.wait(ctx))
}

func (s *deadlineMaintenanceStore) MarkStaleBefore(ctx context.Context, _ time.Time, _ int) (RecoveryResult, error) {
	return RecoveryResult{}, fmt.Errorf("mark stale rows: %w", s.wait(ctx))
}

func (s *deadlineMaintenanceStore) PruneTerminalBefore(ctx context.Context, _ time.Time, _ int) (int64, error) {
	return 0, fmt.Errorf("prune terminal rows: %w", s.wait(ctx))
}

type partialFailureMaintenanceStore struct {
	*fakeStore

	calls int
}

func (s *partialFailureMaintenanceStore) RecoverExpiredClaims(
	context.Context,
	time.Time,
	int,
	int,
) (RecoveryResult, error) {
	s.calls++
	if s.calls == 1 {
		return RecoveryResult{Retried: 2}, nil
	}

	return RecoveryResult{}, errors.New("next recovery batch failed")
}

func (s *saturatedMaintenanceStore) RecoverExpiredClaims(
	_ context.Context,
	_ time.Time,
	_ int,
	limit int,
) (RecoveryResult, error) {
	s.recoveryCalls++

	s.recoveryLimits = append(s.recoveryLimits, limit)

	return RecoveryResult{Retried: int64(limit)}, nil
}

func (s *saturatedMaintenanceStore) MarkStaleBefore(_ context.Context, _ time.Time, limit int) (RecoveryResult, error) {
	s.staleCalls++

	s.staleLimits = append(s.staleLimits, limit)

	return RecoveryResult{Stale: int64(limit)}, nil
}

func TestRuntimeMaintenancePassIsBoundedAndAccountsEveryBatch(t *testing.T) {
	t.Parallel()

	store := &saturatedMaintenanceStore{fakeStore: newFakeStore()}
	runtime := &Runtime{
		store: store,
		config: RuntimeConfig{
			ProcessingLease: time.Minute,
			MaxQueueAge:     time.Hour,
			MaxAttempts:     3,
			PruneBatchSize:  2,
			PruneMaxBatches: 3,
		},
		logger:      slog.New(slog.DiscardHandler),
		transitions: make(map[TransitionKind]uint64),
		deadReasons: make(map[DeadReason]uint64),
	}

	runtime.recoverExpiredClaims(t.Context(), time.Now())
	runtime.sweepStaleRows(t.Context(), time.Now())

	if store.recoveryCalls != 3 || store.staleCalls != 3 {
		t.Fatalf("maintenance calls = recovery %d, stale %d; want pass cap 3 each", store.recoveryCalls, store.staleCalls)
	}

	for operation, limits := range map[string][]int{
		"recovery": store.recoveryLimits,
		"stale":    store.staleLimits,
	} {
		for index, limit := range limits {
			if limit != 2 {
				t.Fatalf("%s limit[%d] = %d, want configured batch size 2", operation, index, limit)
			}
		}
	}

	if runtime.transitions[TransitionRetry] != 6 || runtime.transitions[TransitionStale] != 6 {
		t.Fatalf("maintenance transitions = retry %d, stale %d; want every committed batch accounted", runtime.transitions[TransitionRetry], runtime.transitions[TransitionStale])
	}
}

func TestRuntimeMaintenanceCleanersHaveIndependentDeadlines(t *testing.T) {
	t.Parallel()

	store := &deadlineMaintenanceStore{fakeStore: newFakeStore(), causes: make(chan error, 3)}

	var logs bytes.Buffer

	runtime := &Runtime{
		store: store,
		config: RuntimeConfig{
			ProcessingLease:   90 * time.Millisecond,
			MaxQueueAge:       time.Hour,
			MaxAttempts:       3,
			TerminalRetention: time.Hour,
			PruneInterval:     time.Minute,
			PruneBatchSize:    2,
			PruneMaxBatches:   3,
		},
		logger:      slog.New(slog.NewJSONHandler(&logs, nil)),
		transitions: make(map[TransitionKind]uint64),
		deadReasons: make(map[DeadReason]uint64),
	}

	started := time.Now()
	runtime.runMaintenanceIfDue(t.Context(), started)

	if elapsed := time.Since(started); elapsed > 100*time.Millisecond {
		t.Fatalf("maintenance elapsed = %v, want bounded by one 30ms interval", elapsed)
	}

	for cleaner := range 3 {
		if cause := <-store.causes; !errors.Is(cause, errMaintenanceDeadline) {
			t.Fatalf("cleaner %d cause = %v, want maintenance deadline", cleaner, cause)
		}
	}

	if got := strings.Count(logs.String(), "webhook_inbox_maintenance_cleaner_deadline_exceeded"); got != 3 {
		t.Fatalf("maintenance deadline warnings = %d, want one per cleaner; logs=%s", got, logs.String())
	}
}

func TestRuntimeMaintenanceParentCancellationIsNotReportedAsCleanerDeadline(t *testing.T) {
	t.Parallel()

	store := &deadlineMaintenanceStore{fakeStore: newFakeStore(), causes: make(chan error, 3)}

	var logs bytes.Buffer

	runtime := &Runtime{
		store: store,
		config: RuntimeConfig{
			ProcessingLease:   90 * time.Millisecond,
			MaxQueueAge:       time.Hour,
			MaxAttempts:       3,
			TerminalRetention: time.Hour,
			PruneInterval:     time.Minute,
			PruneBatchSize:    2,
			PruneMaxBatches:   3,
		},
		logger:      slog.New(slog.NewJSONHandler(&logs, nil)),
		transitions: make(map[TransitionKind]uint64),
		deadReasons: make(map[DeadReason]uint64),
	}

	parent, cancel := context.WithCancel(t.Context())
	cancel()
	runtime.runMaintenanceIfDue(parent, time.Now())

	for cleaner := range 3 {
		if cause := <-store.causes; !errors.Is(cause, context.Canceled) {
			t.Fatalf("cleaner %d cause = %v, want parent cancellation", cleaner, cause)
		}
	}

	if strings.Contains(logs.String(), "webhook_inbox_maintenance_cleaner_deadline_exceeded") {
		t.Fatalf("parent cancellation reported as cleaner deadline: %s", logs.String())
	}
}

func TestRuntimeMaintenancePreservesCommittedBatchAccountingOnNextError(t *testing.T) {
	t.Parallel()

	store := &partialFailureMaintenanceStore{fakeStore: newFakeStore()}

	var logs bytes.Buffer

	runtime := &Runtime{
		store: store,
		config: RuntimeConfig{
			ProcessingLease: time.Minute,
			MaxAttempts:     3,
			PruneBatchSize:  2,
			PruneMaxBatches: 3,
		},
		logger:      slog.New(slog.NewJSONHandler(&logs, nil)),
		transitions: make(map[TransitionKind]uint64),
		deadReasons: make(map[DeadReason]uint64),
	}

	runtime.recoverExpiredClaims(t.Context(), time.Now())

	if runtime.transitions[TransitionRetry] != 2 {
		t.Fatalf("retry transitions = %d, want committed first batch 2", runtime.transitions[TransitionRetry])
	}

	logOutput := logs.String()
	if !strings.Contains(logOutput, "next recovery batch failed") || !strings.Contains(logOutput, `"recovered":2`) {
		t.Fatalf("partial failure log = %s, want cumulative rows and next error", logOutput)
	}
}

func TestRuntimeRefreshesBacklogAtBoundedCadence(t *testing.T) {
	t.Parallel()

	store := newFakeStore()
	runtime := &Runtime{store: store, logger: slog.Default()}
	started := time.Unix(1_700_000_000, 0)

	runtime.refreshBacklogIfDue(t.Context(), started)
	runtime.refreshBacklogIfDue(t.Context(), started.Add(backlogSnapshotRefreshInterval-time.Nanosecond))
	runtime.refreshBacklogIfDue(t.Context(), started.Add(backlogSnapshotRefreshInterval))

	store.mu.Lock()
	defer store.mu.Unlock()

	if store.activeReads != 2 || store.terminalReads != 1 {
		t.Fatalf("snapshot reads active=%d terminal=%d, want 2/1 within one terminal interval", store.activeReads, store.terminalReads)
	}
}

type recordingHandler struct {
	called   chan *webhook.Message
	deadline chan time.Duration
	identity chan string
	timing   chan bottypes.ProcessingTiming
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
		h.identity <- bottypes.CanonicalMessageID(ctx)
	}

	if h.timing != nil {
		timing, _ := bottypes.ProcessingTimingFromContext(ctx)
		h.timing <- timing
	}
}

func TestRuntimeAdmitCommitsToStore(t *testing.T) {
	t.Parallel()

	store := newFakeStore()

	runtime, err := NewRuntime(t.Context(), store, &recordingHandler{}, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	want := &webhook.Message{Msg: testInboxMessage, Room: testInboxRoom}
	if err := runtime.AdmitMessage(t.Context(), want, testIrisBody(t, want)); err != nil {
		t.Fatalf("AdmitMessage() error = %v", err)
	}

	store.mu.Lock()
	defer store.mu.Unlock()

	if len(store.admitted) != 1 || store.admitted[0] != want {
		t.Fatalf("admitted = %#v, want one original message", store.admitted)
	}
}

func TestRuntimeClaimsRunsAndMarksSuccess(t *testing.T) {
	t.Parallel()

	store := newFakeStore()
	admittedAt := time.Now()

	store.claims = [][]Item{{{
		ID:        1,
		MessageID: "message:1",
		Message:   webhook.Message{Msg: testInboxMessage, Room: testInboxRoom},
		Attempts:  1,
		CreatedAt: admittedAt,
	}}}

	handler := &recordingHandler{
		called:   make(chan *webhook.Message, 1),
		deadline: make(chan time.Duration, 1),
		timing:   make(chan bottypes.ProcessingTiming, 1),
	}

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

	select {
	case timing := <-handler.timing:
		if !timing.AdmittedAt.Equal(admittedAt) {
			t.Fatalf("AdmittedAt = %s, want %s", timing.AdmittedAt, admittedAt)
		}

		if timing.StartedAt.Before(timing.AdmittedAt) {
			t.Fatalf("StartedAt = %s before AdmittedAt = %s", timing.StartedAt, timing.AdmittedAt)
		}
	case <-time.After(time.Second):
		t.Fatal("timed out waiting for processing timing")
	}

	waitForStoreResult(t, store)

	store.mu.Lock()
	defer store.mu.Unlock()

	if len(store.succeeded) != 1 || len(store.retried) != 0 {
		t.Fatalf("succeeded=%d retried=%d, want 1/0", len(store.succeeded), len(store.retried))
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
