package webhookinbox

import (
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v5/webhook"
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

	// 운영에서 created_at <= lease_until 은 항상 성립하므로 lease 만료는 created_at 도 최소
	// 같은 만큼 과거임을 뜻한다. lease_until 만 늙히면 도달 불가능한 상태를 검증하게 된다.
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

	runtime, runtimeErr := NewRuntime(t.Context(), repo, handler, config)
	if runtimeErr != nil {
		t.Fatalf("NewRuntime() error = %v", runtimeErr)
	}

	t.Cleanup(func() { closeRuntimeForTest(t, runtime) })
	waitForCrashedClaimRedacted(t, db)

	select {
	case got := <-handler.called:
		t.Fatalf("webhook past MaxQueueAge was reprocessed: %#v", got)
	default:
	}

	assertInboxPayloadRedacted(t, db, "stale")
}

func waitForCrashedClaimRedacted(t *testing.T, db *pgxpool.Pool) {
	t.Helper()

	deadline := time.Now().Add(2 * time.Second)

	for {
		var (
			status string
			rows   int
		)

		err := db.QueryRow(t.Context(), `
			SELECT min(status), count(*)
			FROM iris_webhook_inbox
			WHERE message_id = 'message:crash-recovery'
		`).Scan(&status, &rows)
		if err != nil {
			t.Fatalf("query recovered inbox state: %v", err)
		}

		if status == "completed" {
			if rows != 1 {
				t.Fatalf("recovered state rows = %d, want the duplicate Admit to be deduplicated to 1", rows)
			}

			return
		}

		if time.Now().After(deadline) {
			t.Fatalf("crashed claim status = %q, want stale", status)
		}

		time.Sleep(time.Millisecond)
	}
}
