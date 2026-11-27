package webhookinbox

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/park285/shared-go/v2/pkg/workercontract"
	"github.com/stretchr/testify/require"
)

func TestRuntimePanickedJobIsRetried(t *testing.T) {
	t.Parallel()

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

	if err := runtime.Err(); err != nil {
		t.Fatalf("handler panic stopped required loops: %v", err)
	}

	store.mu.Lock()
	defer store.mu.Unlock()

	if len(store.retried) != 1 || len(store.succeeded) != 0 {
		t.Fatalf("retried=%d succeeded=%d, want 1/0", len(store.retried), len(store.succeeded))
	}
}

func TestRuntimeOldClaimIsMarkedStaleWithoutExecution(t *testing.T) {
	t.Parallel()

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

	if err := runtime.AdmitMessage(t.Context(), &webhook.Message{}, []byte("{}")); !errors.Is(err, store.admitErr) {
		t.Fatalf("AdmitMessage() error = %v, want wrapped store error", err)
	}
}

type processingFailureHandler func(context.Context)

func (h processingFailureHandler) HandleMessage(ctx context.Context, _ *webhook.Message) {
	h(ctx)
}

func TestRuntimeReportedFailuresCountAfterSettlement(t *testing.T) {
	cases := []struct {
		name       string
		report     func(context.Context)
		transition TransitionKind
		status     string
	}{
		{name: "retryable", report: ReportProcessingFailure, transition: TransitionRetry, status: "retry"},
		{name: "permanent", report: ReportProcessingPermanentFailure, transition: TransitionDead, status: "dead"},
	}

	for _, tc := range cases {
		for _, settlement := range []string{"settled", "claim-lost"} {
			t.Run(tc.name+"/"+settlement, func(t *testing.T) {
				repo, db := newTestRepositoryWithPolicy(t, InboxPolicy{Lease: 2 * time.Minute, TerminalRetention: testInboxPolicy.TerminalRetention})
				admitTransitionRows(t, repo, "reported-failure")

				handled := make(chan error, 1)
				handler := processingFailureHandler(func(ctx context.Context) {
					tc.report(ctx)

					var err error

					if settlement == "claim-lost" {
						_, err = db.Writer().ExecContext(ctx, `UPDATE iris_webhook_inbox
							SET claim_token='ffffffff-ffff-ffff-ffff-ffffffffffff'
							WHERE message_id='message:reported-failure'`)
					}

					handled <- err
				})
				cfg := testRuntimeConfig()

				cfg.JobTimeout = 2 * time.Second
				cfg.MaxQueueAge = time.Minute
				cfg.CleanupTimeout = time.Second
				cfg.RetryBaseDelay = time.Hour

				runtime, err := NewRuntime(t.Context(), repo, handler, cfg)
				require.NoError(t, err)
				t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

				select {
				case err := <-handled:
					require.NoError(t, err)
				case <-time.After(5 * time.Second):
					t.Fatal("reported failure handler did not run")
				}

				wantTransition := tc.transition
				wantStatus := tc.status
				want := workercontract.WorkerTotals{}

				want.Attempts.Failed = 1

				if settlement == "claim-lost" {
					wantTransition = TransitionClaimLost
					wantStatus = "processing"
					want.Attempts.Failed = 0
					want.Attempts.OutcomeUnknown = 1
				}

				require.Eventually(t, func() bool {
					return runtime.Diagnostics().Transitions[wantTransition] == 1
				}, 5*time.Second, time.Millisecond)
				closeRuntimeForTest(t, runtime)
				assertInboxStatusCount(t, db, wantStatus, 1)
				require.Equal(t, want, runtime.WorkerTotalsSnapshot())
			})
		}
	}
}
