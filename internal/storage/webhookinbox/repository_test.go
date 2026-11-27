package webhookinbox

import (
	"crypto/sha256"
	"errors"
	"fmt"
	"slices"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

const (
	testInboxMessage       = "hello"
	testInboxRoom          = "room"
	testInboxStatusPending = "pending"
)

func TestStableMessageIDUsesRequiredProducerIdentity(t *testing.T) {
	t.Parallel()

	message := &webhook.Message{Room: testInboxRoom, JSON: &webhook.MessageJSON{MessageID: " mid-1 ", ChatLogID: "chat-1"}}

	got, err := StableMessageID(message)
	if err != nil {
		t.Fatalf("StableMessageID() error = %v", err)
	}

	if got != "message:mid-1" {
		t.Fatalf("StableMessageID() = %q, want message:mid-1", got)
	}
}

func TestStableMessageIDRejectsFallbackIdentities(t *testing.T) {
	t.Parallel()

	sourceLogID := int64(42)
	for _, message := range []*webhook.Message{
		{Msg: "same", Room: testInboxRoom},
		{Room: testInboxRoom, JSON: &webhook.MessageJSON{ChatLogID: "chat-1"}},
		{Room: testInboxRoom, JSON: &webhook.MessageJSON{SourceAccountID: "account", SourceLogID: &sourceLogID}},
	} {
		_, err := StableMessageID(message)
		if !errors.Is(err, ErrMissingMessageIdentity) {
			t.Fatalf("StableMessageID(%#v) error = %v, want ErrMissingMessageIdentity", message, err)
		}
	}
}

func TestStableOrderingKeyIsBoundedAndThreadScoped(t *testing.T) {
	t.Parallel()

	threadA := "thread-a"
	threadB := "thread-b"
	first := StableOrderingKey(&webhook.Message{Room: testInboxRoom, JSON: &webhook.MessageJSON{ThreadID: &threadA}})
	same := StableOrderingKey(&webhook.Message{Room: testInboxRoom, JSON: &webhook.MessageJSON{ThreadID: &threadA}})
	different := StableOrderingKey(&webhook.Message{Room: testInboxRoom, JSON: &webhook.MessageJSON{ThreadID: &threadB}})

	if first != same || first == different {
		t.Fatalf("ordering keys = %q, %q, %q; want stable same-thread and distinct cross-thread keys", first, same, different)
	}

	if strings.Contains(first, testInboxRoom) || strings.Contains(first, threadA) || len(first) != len("sha256:")+sha256.Size*2 {
		t.Fatalf("ordering key = %q, want bounded redacted digest", first)
	}
}

func TestRepositoryAdmissionClaimAndSuccess(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	message := &webhook.Message{Msg: testInboxMessage, Room: testInboxRoom, JSON: &webhook.MessageJSON{MessageID: "mid-1"}}

	if err := admitTestMessage(t.Context(), t, repo, message); err != nil {
		t.Fatalf("Admit() error = %v", err)
	}

	if err := admitTestMessage(t.Context(), t, repo, message); err != nil {
		t.Fatalf("duplicate Admit() error = %v", err)
	}

	assertInboxStatusCount(t, db, testInboxStatusPending, 1)

	items, err := repo.Claim(t.Context(), 10)
	if err != nil {
		t.Fatalf("Claim() error = %v", err)
	}

	if len(items.Items) != 1 || items.Items[0].Attempts != 1 || items.Items[0].Message.Msg != testInboxMessage {
		t.Fatalf("Claim() = %#v, want one decoded attempt", items)
	}

	if _, err := repo.MarkSucceeded(t.Context(), items.Items[0]); err != nil {
		t.Fatalf("MarkSucceeded() error = %v", err)
	}

	assertInboxStatusCount(t, db, "succeeded", 1)
	assertInboxPayloadRedacted(t, db, "succeeded")

	if _, err := repo.MarkSucceeded(t.Context(), items.Items[0]); !errors.Is(err, ErrClaimLost) {
		t.Fatalf("second MarkSucceeded() error = %v, want ErrClaimLost", err)
	}
}

func TestRepositoryAdmitResultDistinguishesAcceptedAndDuplicate(t *testing.T) {
	t.Parallel()

	repo, _ := newTestRepository(t)
	message := &webhook.Message{Msg: "hello", Room: testInboxRoom, JSON: &webhook.MessageJSON{MessageID: "admission-result"}}

	first, err := repo.AdmitResult(t.Context(), message, testIrisBody(t, message))
	if err != nil || first != workercontract.AdmissionAccepted {
		t.Fatalf("first AdmitResult() = %q, %v", first, err)
	}

	second, err := repo.AdmitResult(t.Context(), message, testIrisBody(t, message))
	if err != nil || second != workercontract.AdmissionDuplicate {
		t.Fatalf("second AdmitResult() = %q, %v", second, err)
	}
}

func TestRepositoryRetryDeadAndLeaseRecovery(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)

	for _, id := range []string{"retry", "lease"} {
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

	if _, retryErr := repo.MarkRetry(t.Context(), items.Items[0], "failed", time.Now(), 1); retryErr != nil {
		t.Fatalf("MarkRetry(dead) error = %v", retryErr)
	}

	assertInboxStatusCount(t, db, "dead", 1)
	assertInboxPayloadRedacted(t, db, "dead")

	statedbtest.Exec(t, db, `UPDATE iris_webhook_inbox SET lease_until = ?1 WHERE id = ?2`, msAgo(time.Hour), items.Items[1].ID)

	recovery, err := repo.RecoverExpiredClaims(t.Context(), time.Now(), 3, 1000)
	if err != nil || recovery != (RecoveryResult{Retried: 1}) {
		t.Fatalf("RecoverExpiredClaims() = %#v, %v, want one retry, nil", recovery, err)
	}

	assertInboxStatusCount(t, db, "retry", 1)
}

func TestRepositoryClaimPreservesRoomThreadOrdering(t *testing.T) {
	t.Parallel()

	repo, _ := newTestRepository(t)
	thread := "thread-1"

	for _, id := range []string{"ordered-1", "ordered-2"} {
		message := &webhook.Message{
			Msg:  id,
			Room: testInboxRoom,
			JSON: &webhook.MessageJSON{MessageID: id, ThreadID: &thread},
		}
		if err := admitTestMessage(t.Context(), t, repo, message); err != nil {
			t.Fatalf("Admit(%s) error = %v", id, err)
		}
	}

	first, err := repo.Claim(t.Context(), 2)
	if err != nil {
		t.Fatalf("first Claim() error = %v", err)
	}

	if len(first.Items) != 1 || first.Items[0].MessageID != "message:ordered-1" {
		t.Fatalf("first Claim() = %#v, want only the first same-key row", first)
	}

	if _, markErr := repo.MarkSucceeded(t.Context(), first.Items[0]); markErr != nil {
		t.Fatalf("MarkSucceeded(first) error = %v", markErr)
	}

	second, err := repo.Claim(t.Context(), 2)
	if err != nil {
		t.Fatalf("second Claim() error = %v", err)
	}

	if len(second.Items) != 1 || second.Items[0].MessageID != "message:ordered-2" {
		t.Fatalf("second Claim() = %#v, want the next same-key row", second)
	}
}

func TestRepositoryClaimAllowsDifferentThreadsInParallel(t *testing.T) {
	t.Parallel()

	repo, _ := newTestRepository(t)

	for index, thread := range []string{"thread-a", "thread-b"} {
		id := fmt.Sprintf("parallel-%d", index)
		message := &webhook.Message{
			Msg:  id,
			Room: testInboxRoom,
			JSON: &webhook.MessageJSON{MessageID: id, ThreadID: &thread},
		}

		if err := admitTestMessage(t.Context(), t, repo, message); err != nil {
			t.Fatalf("Admit(%s) error = %v", id, err)
		}
	}

	items, err := repo.Claim(t.Context(), 2)
	if err != nil {
		t.Fatalf("Claim() error = %v", err)
	}

	if len(items.Items) != 2 {
		t.Fatalf("Claim() items = %d, want both distinct ordering keys", len(items.Items))
	}
}

func TestRepositoryBacklogAndStaleTransitions(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	if err := admitTestMessage(t.Context(), t, repo, &webhook.Message{Msg: "old", Room: testInboxRoom, JSON: &webhook.MessageJSON{MessageID: "old"}}); err != nil {
		t.Fatalf("Admit() error = %v", err)
	}

	statedbtest.Exec(t, db, `UPDATE iris_webhook_inbox SET created_at = ?1`, msAgo(2*time.Minute))

	marked, err := repo.MarkStaleBefore(t.Context(), time.Now().Add(-time.Minute), 1000)
	if err != nil || marked != (RecoveryResult{Stale: 1}) {
		t.Fatalf("MarkStaleBefore() = %+v, %v, want one stale row", marked, err)
	}

	assertInboxStatusCount(t, db, "stale", 1)
	assertInboxPayloadRedacted(t, db, "stale")
}

func TestRepositoryRecoveryIsBoundedAndConverges(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	now := time.Now().UTC()

	statedbtest.Exec(t, db, `
		WITH RECURSIVE series(value) AS (SELECT 1 UNION ALL SELECT value + 1 FROM series WHERE value < 3)
		INSERT INTO iris_webhook_inbox (
			scope, message_id, ordering_key, payload, status, attempts, claim_token, lease_until, available_at, created_at, updated_at
		)
		SELECT
			'chatbotgo', 'recover-' || value, 'recover-order-' || value,
			'{}', 'processing', 1, 'token', ?1 - value * 1000, ?2, ?2, ?2
		FROM series
	`, now.Add(-time.Hour).UnixMilli(), now.UnixMilli())

	seedInboxTestMetadata(t, db)

	recovery, err := repo.RecoverExpiredClaims(t.Context(), now, 3, 2)
	if err != nil || recovery != (RecoveryResult{Retried: 2}) {
		t.Fatalf("first RecoverExpiredClaims() = %#v, %v, want the bounded batch", recovery, err)
	}

	recovery, err = repo.RecoverExpiredClaims(t.Context(), now, 3, 2)
	if err != nil || recovery != (RecoveryResult{Retried: 1}) {
		t.Fatalf("second RecoverExpiredClaims() = %#v, %v, want the remainder", recovery, err)
	}

	recovery, err = repo.RecoverExpiredClaims(t.Context(), now, 3, 2)
	if err != nil || recovery != (RecoveryResult{}) {
		t.Fatalf("converged RecoverExpiredClaims() = %#v, %v, want empty", recovery, err)
	}
}

func TestRepositoryStaleSweepIsBoundedAndConverges(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	now := time.Now().UTC()

	statedbtest.Exec(t, db, `
		WITH RECURSIVE series(value) AS (SELECT 1 UNION ALL SELECT value + 1 FROM series WHERE value < 12)
		INSERT INTO iris_webhook_inbox (
			scope, message_id, ordering_key, payload, status, available_at, created_at, updated_at
		)
		SELECT
			'chatbotgo', 'stale-' || value, 'stale-order-' || value,
			'{}', 'pending', ?1, ?1 + value * 1000, ?1
		FROM series
	`, now.Add(-3*time.Hour).UnixMilli())

	seedInboxTestMetadata(t, db)

	var swept int64

	for range 6 {
		marked, err := repo.MarkStaleBefore(t.Context(), now.Add(-time.Minute), 2)
		if err != nil || marked.Stale < 1 || marked.Stale > 2 || marked.count() != marked.Stale {
			t.Fatalf("repeat MarkStaleBefore() = %+v, %v, want bounded progress", marked, err)
		}

		swept += marked.Stale
	}

	if swept != 12 {
		t.Fatalf("repeat stale sweep rows = %d, want all 12 rows", swept)
	}

	marked, err := repo.MarkStaleBefore(t.Context(), now.Add(-time.Minute), 2)
	if err != nil || marked != (RecoveryResult{}) {
		t.Fatalf("converged MarkStaleBefore() = %+v, %v, want empty", marked, err)
	}
}

func TestRepositoryStaleSweepKeepsRowClaimedBeforeSweep(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	now := time.Now().UTC()

	statedbtest.Exec(t, db, `
		INSERT INTO iris_webhook_inbox (
			scope, message_id, ordering_key, payload, status, attempts, available_at, created_at, updated_at
		) VALUES ('chatbotgo', 'transitioning', 'transitioning-order', '{}', 'pending', 1, ?1, ?1, ?1)
	`, now.Add(-time.Hour).UnixMilli())

	seedInboxTestMetadata(t, db)

	statedbtest.Exec(t, db, `
		UPDATE iris_webhook_inbox
		SET status = 'processing', claim_token = 'concurrent-token', lease_until = ?1, updated_at = ?1
		WHERE message_id = 'transitioning'
	`, now.UnixMilli())

	marked, err := repo.MarkStaleBefore(t.Context(), now.Add(-time.Minute), 1)
	if err != nil || marked != (RecoveryResult{}) {
		t.Fatalf("MarkStaleBefore() after claim = %+v, %v, want no overwrite", marked, err)
	}

	var status string

	if err := db.Reader().QueryRowContext(t.Context(), `SELECT status FROM iris_webhook_inbox WHERE message_id = 'transitioning'`).Scan(&status); err != nil {
		t.Fatalf("read transitioned status: %v", err)
	}

	if status != "processing" {
		t.Fatalf("transitioned status = %q, want processing preserved", status)
	}
}

func TestRepositoryStaleSweepSelectsGlobalOldestAcrossStatuses(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	now := time.Now().UTC()

	statedbtest.Exec(t, db, `
		INSERT INTO iris_webhook_inbox (scope, message_id, ordering_key, payload, status, available_at, created_at, updated_at)
		VALUES
			('chatbotgo', 'old-retry', 'old-retry-order', '{}', 'pending', ?1, ?1, ?1),
			('chatbotgo', 'newer-pending', 'newer-pending-order', '{}', 'pending', ?2, ?2, ?2)
	`, now.Add(-2*time.Hour).UnixMilli(), now.Add(-time.Hour).UnixMilli())

	seedInboxTestMetadata(t, db)

	marked, err := repo.MarkStaleBefore(t.Context(), now.Add(-time.Minute), 1)
	if err != nil || marked != (RecoveryResult{Stale: 1}) {
		t.Fatalf("MarkStaleBefore() = %+v, %v, want global oldest row", marked, err)
	}

	var retryStatus, pendingStatus string

	if err := db.Reader().QueryRowContext(t.Context(), `
		SELECT
			max(status) FILTER (WHERE message_id = 'old-retry'),
			max(status) FILTER (WHERE message_id = 'newer-pending')
		FROM iris_webhook_inbox
	`).Scan(&retryStatus, &pendingStatus); err != nil {
		t.Fatalf("read cross-status results: %v", err)
	}

	if retryStatus != "completed" || pendingStatus != testInboxStatusPending {
		t.Fatalf("cross-status results = retry %q, pending %q; want global oldest retry only", retryStatus, pendingStatus)
	}
}

func newTestRepository(t *testing.T, options ...RepositoryOption) (*Repository, *statedb.DB) {
	t.Helper()

	return newTestRepositoryWithPolicy(t, testInboxPolicy, options...)
}

func newTestRepositoryWithPolicy(t *testing.T, policy InboxPolicy, options ...RepositoryOption) (*Repository, *statedb.DB) {
	t.Helper()

	db := statedbtest.Open(t)

	repository, err := NewRepository(db, policy, quota.InboxDrawReconciler{}, options...)
	if err != nil {
		t.Fatal(err)
	}

	return repository, db
}

func msAgo(d time.Duration) int64 {
	return time.Now().Add(-d).UnixMilli()
}

func assertInboxStatusCount(t *testing.T, db *statedb.DB, status string, want int) {
	t.Helper()

	var got int

	if err := db.Reader().QueryRowContext(t.Context(), `SELECT COUNT(*) FROM iris_webhook_inbox inbox JOIN chatbot_webhook_inbox_metadata meta ON meta.inbox_id = inbox.id WHERE `+inboxLogicalStatus+` = ?1`, status).Scan(&got); err != nil {
		t.Fatalf("query status %s: %v", status, err)
	}

	if got != want {
		t.Fatalf("status %s count = %d, want %d", status, got, want)
	}
}

func assertInboxPayloadRedacted(t *testing.T, db *statedb.DB, status string) {
	t.Helper()

	var payload string

	if err := db.Reader().QueryRowContext(t.Context(), `SELECT payload FROM iris_webhook_inbox inbox JOIN chatbot_webhook_inbox_metadata meta ON meta.inbox_id = inbox.id WHERE `+inboxLogicalStatus+` = ?1 LIMIT 1`, status).Scan(&payload); err != nil {
		t.Fatalf("query payload for status %s: %v", status, err)
	}

	if payload != "{}" {
		t.Fatalf("payload for status %s = %s, want redacted object", status, payload)
	}
}

const inboxLogicalStatus = `CASE
WHEN inbox.status = 'completed' THEN CASE WHEN inbox.terminal_reason = 'inbox age exceeded' THEN 'stale' ELSE 'succeeded' END
WHEN inbox.status = 'manual_review' THEN 'dead'
WHEN inbox.status = 'pending' AND meta.retry_scheduled THEN 'retry'
ELSE inbox.status END`

func seedInboxTestMetadata(t *testing.T, db *statedb.DB) {
	t.Helper()

	statedbtest.Exec(t, db, `INSERT INTO chatbot_webhook_inbox_metadata (inbox_id)
 SELECT id FROM iris_webhook_inbox WHERE id NOT IN (SELECT inbox_id FROM chatbot_webhook_inbox_metadata)`)
}

func seedSnapshotActiveRows(t *testing.T, db *statedb.DB) {
	t.Helper()

	now := time.Now().UnixMilli()

	statedbtest.Exec(t, db, `INSERT INTO iris_webhook_inbox
 (scope, message_id, ordering_key, payload, status, claim_token, lease_until, terminal_at, terminal_reason, available_at, created_at, updated_at)
 VALUES
 ('chatbotgo','active-pending','room:active','{}','pending',NULL,NULL,NULL,NULL,?1,?1,?1),
 ('chatbotgo','active-retry','room:active','{}','pending',NULL,NULL,NULL,NULL,?1,?1,?1),
 ('chatbotgo','active-processing','room:active','{}','processing','token',?2,NULL,NULL,?1,?1,?1),
 ('chatbotgo','active-dead','room:active','{}','manual_review',NULL,NULL,?1,'fixture failure',?1,?1,?1)`, now, now+time.Minute.Milliseconds())

	seedInboxTestMetadata(t, db)

	statedbtest.Exec(t, db, `UPDATE chatbot_webhook_inbox_metadata SET retry_scheduled = 1
 WHERE inbox_id = (SELECT id FROM iris_webhook_inbox WHERE message_id = 'active-retry')`)
}

func querySnapshot(t *testing.T, db *statedb.DB, query string, args ...any) string {
	t.Helper()

	return maskedSnapshot(t, db, nil, query, args...)
}

func maskedSnapshot(t *testing.T, db *statedb.DB, mask func(map[string]any) []string, query string, args ...any) string {
	t.Helper()

	rows, err := db.Reader().QueryContext(t.Context(), query, args...)
	if err != nil {
		t.Fatalf("snapshot query: %v", err)
	}
	defer rows.Close()

	columns, err := rows.Columns()
	if err != nil {
		t.Fatalf("snapshot columns: %v", err)
	}

	var snapshot strings.Builder

	for rows.Next() {
		values := make([]any, len(columns))
		targets := make([]any, len(columns))

		for i := range values {
			targets[i] = &values[i]
		}

		if err := rows.Scan(targets...); err != nil {
			t.Fatalf("snapshot scan: %v", err)
		}

		var masked []string

		if mask != nil {
			named := make(map[string]any, len(columns))
			for i, column := range columns {
				named[column] = values[i]
			}

			masked = mask(named)
		}

		for i, column := range columns {
			if slices.Contains(masked, column) {
				fmt.Fprintf(&snapshot, "%s=masked;", column)

				continue
			}

			fmt.Fprintf(&snapshot, "%s=%#v;", column, values[i])
		}

		snapshot.WriteByte('\n')
	}

	if err := rows.Err(); err != nil {
		t.Fatalf("snapshot rows: %v", err)
	}

	return snapshot.String()
}
