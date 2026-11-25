package webhookinbox

import (
	"context"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v6/webhook"
)

func TestRuntimeRedactsCrashedClaimPastQueueAge(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepositoryWithPolicy(t, InboxPolicy{Lease: time.Second, TerminalRetention: testInboxPolicy.TerminalRetention})
	message := &webhook.Message{
		Msg:  "recover after crash",
		Room: testInboxRoom,
		JSON: &webhook.MessageJSON{MessageID: "crash-recovery", ChatLogID: "crash-recovery"},
	}

	if err := admitTestMessage(t.Context(), t, repo, message); err != nil {
		t.Fatalf("Admit() error = %v", err)
	}

	if err := admitTestMessage(t.Context(), t, repo, message); err != nil {
		t.Fatalf("duplicate Admit() error = %v", err)
	}

	claimed, claimErr := repo.Claim(t.Context(), 1)
	if claimErr != nil || len(claimed.Items) != 1 {
		t.Fatalf("Claim() items=%d error=%v, want one processing row", len(claimed.Items), claimErr)
	}

	if _, execErr := db.Exec(t.Context(), `
		UPDATE iris_webhook_inbox
		SET created_at = NOW() - INTERVAL '2 seconds',
		    lease_until = NOW() - INTERVAL '2 seconds'
		WHERE id = $1`, claimed.Items[0].ID); execErr != nil {
		t.Fatalf("age abandoned claim: %v", execErr)
	}

	handler := &recordingHandler{called: make(chan *webhook.Message, 1)}
	config := testRuntimeConfig()

	config.MaxQueueAge = 100 * time.Millisecond
	config.JobTimeout = 100 * time.Millisecond
	config.CleanupTimeout = 50 * time.Millisecond

	waitForSettlement := observeInboxSettlement(t, db)

	runtime, runtimeErr := NewRuntime(t.Context(), repo, handler, config)
	if runtimeErr != nil {
		t.Fatalf("NewRuntime() error = %v", runtimeErr)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })
	waitForSettlement("message:crash-recovery")
	assertCrashedClaimRedacted(t, db)

	select {
	case got := <-handler.called:
		t.Fatalf("webhook past MaxQueueAge was reprocessed: %#v", got)
	default:
	}

	assertInboxPayloadRedacted(t, db, "stale")
}

func assertCrashedClaimRedacted(t *testing.T, db *pgxpool.Pool) {
	t.Helper()

	var (
		status string
		rows   int
	)

	err := db.QueryRow(t.Context(), `
 SELECT min(status), count(*) FROM iris_webhook_inbox
 WHERE message_id = 'message:crash-recovery'`).Scan(&status, &rows)
	if err != nil {
		t.Fatalf("query recovered inbox state: %v", err)
	}

	if status != "completed" || rows != 1 {
		t.Fatalf("recovered state = %q, rows = %d, want completed with one deduplicated row", status, rows)
	}
}

func observeInboxSettlement(t *testing.T, db *pgxpool.Pool) func(string) {
	t.Helper()

	listener, err := db.Acquire(t.Context())
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(listener.Release)

	if _, err := listener.Exec(t.Context(), `
 CREATE FUNCTION notify_test_settlement() RETURNS trigger LANGUAGE plpgsql AS $$
 BEGIN
   PERFORM pg_notify('test_settlement', NEW.message_id);
   RETURN NEW;
 END $$;
 CREATE TRIGGER notify_test_settlement AFTER UPDATE OF status ON iris_webhook_inbox
 FOR EACH ROW WHEN (NEW.status IN ('completed', 'manual_review')) EXECUTE FUNCTION notify_test_settlement();
 LISTEN test_settlement`); err != nil {
		t.Fatalf("subscribe to committed inbox settlement: %v", err)
	}

	return func(messageID string) {
		t.Helper()

		ctx, cancel := context.WithTimeout(t.Context(), 5*time.Second)
		defer cancel()

		note, err := listener.Conn().WaitForNotification(ctx)
		if err != nil {
			t.Fatalf("wait for %q settlement: %v", messageID, err)
		}

		if note.Payload != messageID {
			t.Fatalf("settled message = %q, want %q", note.Payload, messageID)
		}
	}
}
