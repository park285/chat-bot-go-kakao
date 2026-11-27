package webhookinbox

import (
	"math"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func TestRuntimeFinalizerWaitsForBusyWriterWithoutReplayingUnknownOutcome(t *testing.T) {
	t.Parallel()

	cfg := testRuntimeConfig()

	lifetime := time.Duration(math.MaxInt64 / 4)

	if deadline, ok := t.Deadline(); ok {
		lifetime = min(lifetime, time.Until(deadline))
	}

	cfg.JobTimeout = lifetime
	cfg.CleanupTimeout = lifetime
	cfg.MaxQueueAge = lifetime

	repo, db := newTestRepositoryWithPolicy(t, InboxPolicy{Lease: 4 * lifetime, TerminalRetention: 8 * 24 * time.Hour})
	waitForSettlement := observeInboxSettlement(t, db)

	handler := &trackedChildHandler{started: make(chan struct{}), done: make(chan func(workerpool.JobOutcome), 1)}

	runtime, err := NewRuntime(t.Context(), repo, handler, cfg)
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })

	message := &webhook.Message{Msg: "control", Room: testInboxRoom, JSON: &webhook.MessageJSON{MessageID: "busy-writer"}}
	if admitErr := runtime.AdmitMessage(t.Context(), message, testIrisBody(t, message)); admitErr != nil {
		t.Fatal(admitErr)
	}

	var finish func(workerpool.JobOutcome)

	select {
	case finish = <-handler.done:
	case <-time.After(3 * time.Second):
		t.Fatal("inbox handler did not start")
	}

	held := make(chan struct{})
	release := make(chan struct{})
	holdDone := make(chan error, 1)

	go func() {
		holdDone <- statedb.Write(t.Context(), db, func(*statedb.Tx) error {
			close(held)
			<-release

			return nil
		})
	}()

	select {
	case <-held:
	case <-time.After(3 * time.Second):
		t.Fatal("writer was not held")
	}

	time.AfterFunc(50*time.Millisecond, func() { close(release) })
	finish(JobOutcomeUnknown)

	if holdErr := <-holdDone; holdErr != nil {
		t.Fatal(holdErr)
	}

	waitForSettlement("message:busy-writer")
	assertUnknownInboxReview(t, db, "message:busy-writer")
}

func assertUnknownInboxReview(t *testing.T, db *statedb.DB, messageID string) {
	t.Helper()

	var status, reason string

	if err := db.Reader().QueryRowContext(t.Context(), "SELECT status, coalesce(terminal_reason, '') FROM iris_webhook_inbox WHERE message_id=?1", messageID).Scan(&status, &reason); err != nil {
		t.Fatal(err)
	}

	if status != "manual_review" || reason != string(JobOutcomeUnknown) {
		t.Fatalf("settled inbox = %q, %q; want manual review for unknown outcome", status, reason)
	}
}
