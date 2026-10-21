package webhookinbox

import (
	"context"
	"fmt"
	"sync/atomic"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v3/webhook"
	"github.com/park285/shared-go/v2/pkg/workerpool"
)

type transitionStore struct {
	*fakeStore

	retry        Transition
	succeedErr   error
	decodeRowID  atomic.Int64
	recovery     RecoveryResult
	recoveryDone atomic.Bool
	staleSwept   atomic.Int64
}

func newTransitionStore(retry Transition) *transitionStore {
	return &transitionStore{fakeStore: newFakeStore(), retry: retry}
}

func (s *transitionStore) Claim(ctx context.Context, limit int) (ClaimResult, error) {
	result, err := s.fakeStore.Claim(ctx, limit)
	if err != nil {
		return ClaimResult{}, fmt.Errorf("claim from fake store: %w", err)
	}

	if rowID := s.decodeRowID.Swap(0); rowID > 0 {
		result.DecodeFailedRowIDs = []int64{rowID}
	}

	return result, nil
}

func (s *transitionStore) RecoverExpiredClaims(context.Context, time.Time, int, int) (RecoveryResult, error) {
	if s.recoveryDone.Swap(true) {
		return RecoveryResult{}, nil
	}

	return s.recovery, nil
}

func (s *transitionStore) MarkStaleBefore(context.Context, time.Time, int) (RecoveryResult, error) {
	return RecoveryResult{Stale: s.staleSwept.Swap(0)}, nil
}

func (s *transitionStore) MarkSucceeded(ctx context.Context, item Item) (Transition, error) {
	transition, err := s.fakeStore.MarkSucceeded(ctx, item)
	if err != nil {
		return failedTransition(err), fmt.Errorf("fake succeed: %w", err)
	}

	if s.succeedErr != nil {
		return failedTransition(s.succeedErr), fmt.Errorf("fake succeed: %w", s.succeedErr)
	}

	return transition, nil
}

func (s *transitionStore) MarkRetry(
	ctx context.Context,
	item Item,
	detail string,
	availableAt time.Time,
	maxAttempts int,
) (Transition, error) {
	if _, err := s.fakeStore.MarkRetry(ctx, item, detail, availableAt, maxAttempts); err != nil {
		return failedTransition(err), fmt.Errorf("fake retry: %w", err)
	}

	return s.retry, nil
}

type permanentFailureHandler struct{}

func (permanentFailureHandler) HandleMessage(ctx context.Context, _ *webhook.Message) {
	ReportProcessingPermanentFailure(ctx)
}

type retryableFailureHandler struct{}

func (retryableFailureHandler) HandleMessage(ctx context.Context, _ *webhook.Message) {
	ReportProcessingFailure(ctx)
}

func TestRuntimeCountsPermanentFailureAsDeadLetter(t *testing.T) {
	t.Parallel()

	store := newTransitionStore(Transition{Kind: TransitionDead, DeadReason: DeadReasonPermanent})

	store.claims = [][]Item{{deadLetterItem(1)}}

	runtime := newDeadLetterRuntime(t, store, permanentFailureHandler{})

	awaitDeadReason(t, runtime, DeadReasonPermanent)

	if outcomes := runtime.Snapshot().Outcomes; outcomes[JobOutcomePermanentFailure] != 1 {
		t.Fatalf("outcomes = %#v, want one permanent worker outcome", outcomes)
	}
}

func TestRuntimeCountsMaxAttemptExhaustionAsDeadLetter(t *testing.T) {
	t.Parallel()

	store := newTransitionStore(Transition{Kind: TransitionDead, DeadReason: DeadReasonMaxAttempts})
	exhausted := deadLetterItem(2)

	exhausted.Attempts = 3
	store.claims = [][]Item{{exhausted}}

	runtime := newDeadLetterRuntime(t, store, retryableFailureHandler{})

	awaitDeadReason(t, runtime, DeadReasonMaxAttempts)

	if diagnostics := runtime.Diagnostics(); diagnostics.Transitions[TransitionRetry] != 0 {
		t.Fatalf("transitions = %#v, want no retry transition for an exhausted row", diagnostics.Transitions)
	}
}

func TestRuntimeCountsPayloadDecodeFailureAsDeadLetter(t *testing.T) {
	t.Parallel()

	store := newTransitionStore(Transition{Kind: TransitionRetry})

	store.decodeRowID.Store(77)

	runtime := newDeadLetterRuntime(t, store, &recordingHandler{})

	awaitDeadReason(t, runtime, DeadReasonDecodeFailure)
}

func TestRuntimeRecordsLostClaimWithoutCreditingOutcome(t *testing.T) {
	t.Parallel()

	store := newTransitionStore(Transition{Kind: TransitionRetry})

	store.succeedErr = ErrClaimLost
	store.claims = [][]Item{{deadLetterItem(3)}}

	runtime := newDeadLetterRuntime(t, store, &recordingHandler{})

	awaitTransition(t, runtime, TransitionClaimLost, 1)

	diagnostics := runtime.Diagnostics()
	if diagnostics.Transitions[TransitionSucceeded] != 0 {
		t.Fatalf("transitions = %#v, want no succeeded transition when the claim was lost", diagnostics.Transitions)
	}

	if outcomes := runtime.Snapshot().Outcomes; outcomes[workerpool.JobOutcomeSuccess] != 0 {
		t.Fatalf("outcomes = %#v, want no outcome credit for an uncommitted transition", outcomes)
	}
}

func TestRuntimeCountsLeaseRecoveryDeadLetters(t *testing.T) {
	t.Parallel()

	store := newTransitionStore(Transition{Kind: TransitionRetry})

	store.recovery = RecoveryResult{Retried: 2, Dead: 1}

	runtime := newDeadLetterRuntime(t, store, &recordingHandler{})

	awaitDeadReason(t, runtime, DeadReasonMaxAttempts)

	if transitions := runtime.Diagnostics().Transitions; transitions[TransitionRetry] != 2 {
		t.Fatalf("transitions = %#v, want two recovered retry transitions", transitions)
	}
}

func TestRuntimeCountsBulkStaleSweep(t *testing.T) {
	t.Parallel()

	store := newTransitionStore(Transition{Kind: TransitionRetry})

	store.staleSwept.Store(4)

	runtime := newDeadLetterRuntime(t, store, &recordingHandler{})

	awaitTransition(t, runtime, TransitionStale, 4)

	if got := runtime.WorkerTotalsSnapshot().Discarded.Stale; got != 4 {
		t.Fatalf("stale discard total=%d, want four swept rows", got)
	}
}

func TestRuntimeExposesDeadBacklogWithoutInflatingQueueDepth(t *testing.T) {
	t.Parallel()

	store := newTransitionStore(Transition{Kind: TransitionRetry})

	store.backlog = BacklogSnapshot{
		Pending:        2,
		Processing:     1,
		Dead:           5,
		UnresolvedDead: 2,
		OldestAge:      time.Minute,
		OldestRetryAge: 30 * time.Second,
		OldestDeadAge:  2 * time.Hour,
	}

	runtime := newDeadLetterRuntime(t, store, &recordingHandler{})
	deadline := time.Now().Add(time.Second)

	for {
		diagnostics := runtime.Diagnostics()
		if diagnostics.DeadRows == 5 && diagnostics.UnresolvedDeadRows == 2 &&
			diagnostics.OldestDeadAge == 2*time.Hour && diagnostics.OldestRetryAge == 30*time.Second {
			if depth := runtime.Snapshot().QueueDepth; depth != 0 {
				t.Fatalf("QueueDepth = %d, want only locally buffered work", depth)
			}

			return
		}

		if time.Now().After(deadline) {
			t.Fatalf("Diagnostics() = %#v, want dead backlog exposure", diagnostics)
		}

		time.Sleep(time.Millisecond)
	}
}

func deadLetterItem(id int64) Item {
	return Item{
		ID:        id,
		MessageID: fmt.Sprintf("message:%d", id),
		Message:   webhook.Message{Msg: testInboxMessage, Room: testInboxRoom},
		Attempts:  1,
		CreatedAt: time.Now(),
	}
}

func newDeadLetterRuntime(t *testing.T, store Store, handler webhook.MessageHandler) *Runtime {
	t.Helper()

	runtime, err := NewRuntime(t.Context(), store, handler, testRuntimeConfig())
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	return runtime
}

func awaitDeadReason(t *testing.T, runtime *Runtime, reason DeadReason) {
	t.Helper()

	const want uint64 = 1

	deadline := time.Now().Add(time.Second)

	for {
		diagnostics := runtime.Diagnostics()
		if diagnostics.DeadReasons[reason] == want {
			if got := diagnostics.Transitions[TransitionDead]; got != want {
				t.Fatalf("dead transitions = %d, want %d", got, want)
			}

			return
		}

		if time.Now().After(deadline) {
			t.Fatalf("Diagnostics() = %#v, want dead reason %q = %d", diagnostics, reason, want)
		}

		time.Sleep(time.Millisecond)
	}
}

func awaitTransition(t *testing.T, runtime *Runtime, kind TransitionKind, want uint64) {
	t.Helper()

	deadline := time.Now().Add(time.Second)

	for {
		diagnostics := runtime.Diagnostics()
		if diagnostics.Transitions[kind] == want {
			return
		}

		if time.Now().After(deadline) {
			t.Fatalf("Diagnostics() = %#v, want transition %q = %d", diagnostics, kind, want)
		}

		time.Sleep(time.Millisecond)
	}
}
