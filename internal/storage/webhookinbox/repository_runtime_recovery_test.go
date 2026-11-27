package webhookinbox

import (
	"context"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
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

	statedbtest.Exec(t, db, `
		UPDATE iris_webhook_inbox
		SET created_at = ?1,
		    lease_until = ?1
		WHERE id = ?2`, msAgo(2*time.Second), claimed.Items[0].ID)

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

func assertCrashedClaimRedacted(t *testing.T, db *statedb.DB) {
	t.Helper()

	var (
		status string
		rows   int
	)

	err := db.Reader().QueryRowContext(t.Context(), `
 SELECT min(status), count(*) FROM iris_webhook_inbox
 WHERE message_id = 'message:crash-recovery'`).Scan(&status, &rows)
	if err != nil {
		t.Fatalf("query recovered inbox state: %v", err)
	}

	if status != "completed" || rows != 1 {
		t.Fatalf("recovered state = %q, rows = %d, want completed with one deduplicated row", status, rows)
	}
}

func observeInboxSettlement(t *testing.T, db *statedb.DB) func(string) {
	t.Helper()

	return func(messageID string) {
		t.Helper()

		ctx, cancel := context.WithTimeout(t.Context(), 5*time.Second)
		defer cancel()

		ticker := time.NewTicker(10 * time.Millisecond)
		defer ticker.Stop()

		for {
			var settled bool

			err := db.Reader().QueryRowContext(ctx, `SELECT EXISTS (
 SELECT 1 FROM iris_webhook_inbox WHERE message_id = ?1 AND status IN ('completed', 'manual_review'))`, messageID).Scan(&settled)
			if err != nil {
				t.Fatalf("wait for %q settlement: %v", messageID, err)
			}

			if settled {
				return
			}

			select {
			case <-ctx.Done():
				t.Fatalf("wait for %q settlement: %v", messageID, ctx.Err())
			case <-ticker.C:
			}
		}
	}
}
