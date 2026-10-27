package webhookinbox

import (
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v4/webhook"
)

func TestRepositoryRecoverExpiredClaimsDeadLettersExhaustedAttempts(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)

	for _, id := range []string{"exhausted", "fresh"} {
		if err := admitTestMessage(t.Context(), t, repo, &webhook.Message{
			Msg:  id,
			Room: testInboxRoom,
			JSON: &webhook.MessageJSON{MessageID: id, ThreadID: &id},
		}); err != nil {
			t.Fatalf("Admit(%s) error = %v", id, err)
		}
	}

	items, err := repo.Claim(t.Context(), 2)
	if err != nil || len(items.Items) != 2 {
		t.Fatalf("Claim() items=%d error=%v, want 2", len(items.Items), err)
	}

	if _, execErr := db.Exec(t.Context(), `UPDATE iris_webhook_inbox SET lease_until = NOW() - INTERVAL '1 hour'`); execErr != nil {
		t.Fatalf("age claims: %v", execErr)
	}

	if _, execErr := db.Exec(t.Context(), `UPDATE iris_webhook_inbox SET attempts = 3 WHERE message_id = 'message:exhausted'`); execErr != nil {
		t.Fatalf("exhaust attempts: %v", execErr)
	}

	recovery, err := repo.RecoverExpiredClaims(t.Context(), time.Now().Add(-time.Minute), 3, 1000)
	if err != nil || recovery != (RecoveryResult{Retried: 1, Dead: 1}) {
		t.Fatalf("RecoverExpiredClaims() = %#v, %v, want one retry and one dead, nil", recovery, err)
	}

	assertInboxStatusCount(t, db, "retry", 1)
	assertInboxStatusCount(t, db, "dead", 1)
	assertInboxPayloadRedacted(t, db, "dead")

	var deadID string

	if scanErr := db.QueryRow(t.Context(), `SELECT message_id FROM iris_webhook_inbox WHERE status = 'manual_review'`).Scan(&deadID); scanErr != nil {
		t.Fatalf("query dead row: %v", scanErr)
	}

	if deadID != "message:exhausted" {
		t.Fatalf("dead row = %q, want message:exhausted", deadID)
	}
}

func TestRepositoryClaimIsolatesUndecodableRow(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	badThread := "thread-bad"
	goodThread := "thread-good"

	for _, admit := range []struct {
		id     string
		thread *string
	}{
		{id: "bad-1", thread: &badThread},
		{id: "bad-2", thread: &badThread},
		{id: "good-1", thread: &goodThread},
	} {
		if err := admitTestMessage(t.Context(), t, repo, &webhook.Message{
			Msg:  admit.id,
			Room: testInboxRoom,
			JSON: &webhook.MessageJSON{MessageID: admit.id, ThreadID: admit.thread},
		}); err != nil {
			t.Fatalf("Admit(%s) error = %v", admit.id, err)
		}
	}

	const payloadMarker = "MARKER7ROOM7SECRET"

	if _, err := db.Exec(t.Context(), `UPDATE iris_webhook_inbox SET payload = '{"room": "`+payloadMarker+`", "msg": 123}'::jsonb WHERE message_id = 'message:bad-1'`); err != nil {
		t.Fatalf("corrupt payload: %v", err)
	}

	items, err := repo.Claim(t.Context(), 10)
	if err != nil {
		t.Fatalf("Claim() error = %v", err)
	}

	if len(items.Items) != 1 || items.Items[0].MessageID != "message:good-1" {
		t.Fatalf("Claim() = %#v, want only the decodable row", items)
	}

	assertInboxStatusCount(t, db, "dead", 1)
	assertInboxPayloadRedacted(t, db, "dead")

	var lastError string

	if scanErr := db.QueryRow(t.Context(), `SELECT last_error FROM iris_webhook_inbox JOIN chatbot_webhook_inbox_metadata ON inbox_id = id WHERE status = 'manual_review'`).Scan(&lastError); scanErr != nil {
		t.Fatalf("query dead last_error: %v", scanErr)
	}

	if lastError != "webhook inbox payload decode failed" {
		t.Fatalf("dead last_error = %q, want content-free fixed reason", lastError)
	}

	if strings.Contains(lastError, payloadMarker) {
		t.Fatalf("dead last_error = %q, must not leak payload fragments", lastError)
	}

	next, err := repo.Claim(t.Context(), 10)
	if err != nil {
		t.Fatalf("second Claim() error = %v", err)
	}

	if len(next.Items) != 1 || next.Items[0].MessageID != "message:bad-2" {
		t.Fatalf("second Claim() = %#v, want the unblocked same-thread follow-up", next)
	}
}
