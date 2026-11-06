package webhookinbox

import (
	"crypto/sha256"
	"errors"
	"fmt"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

const (
	testInboxMessage = "hello"
	testInboxRoom    = "room"
	// 대기 상태를 뜻하는 iris_webhook_inbox.status 값이다.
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

	if _, execErr := db.Exec(t.Context(), `UPDATE iris_webhook_inbox SET lease_until = NOW() - INTERVAL '1 hour' WHERE id = $1`, items.Items[1].ID); execErr != nil {
		t.Fatalf("age processing claim: %v", execErr)
	}

	recovery, err := repo.RecoverExpiredClaims(t.Context(), time.Now().Add(-time.Minute), 3, 1000)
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

	if _, err := db.Exec(t.Context(), `UPDATE iris_webhook_inbox SET created_at = NOW() - INTERVAL '2 minutes'`); err != nil {
		t.Fatalf("age inbox row: %v", err)
	}

	snapshot, err := repo.ReadActiveBacklogSnapshot(t.Context())
	if err != nil || snapshot.Pending != 1 || snapshot.Processing != 0 || snapshot.OldestAge < time.Minute {
		t.Fatalf("ReadActiveBacklogSnapshot() = %#v, %v", snapshot, err)
	}

	marked, err := repo.MarkStaleBefore(t.Context(), time.Now().Add(-time.Minute), 1000)
	if err != nil || marked != (RecoveryResult{Stale: 1}) {
		t.Fatalf("MarkStaleBefore() = %+v, %v, want one stale row", marked, err)
	}

	assertInboxStatusCount(t, db, "stale", 1)
	assertInboxPayloadRedacted(t, db, "stale")
}

func TestRepositoryRecoveryIsBoundedSkipsLocksAndConverges(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	now := time.Now().UTC()

	if _, err := db.Exec(t.Context(), `
		INSERT INTO iris_webhook_inbox (
			scope, message_id, ordering_key, payload, status, attempts, claim_token, lease_until, created_at, updated_at
		)
		SELECT
			'chatbotgo', 'recover-' || value, 'recover-order-' || value,
			'{}'::jsonb, 'processing', 1, 'token', $1::timestamptz - (value * INTERVAL '1 second'), $2, $2
		FROM generate_series(1, 3) AS value
	`, now.Add(-time.Hour), now); err != nil {
		t.Fatalf("insert recovery rows: %v", err)
	}

	seedInboxTestMetadata(t, db)

	recoveryLock, err := db.Begin(t.Context())
	if err != nil {
		t.Fatalf("begin recovery lock: %v", err)
	}

	if _, lockErr := recoveryLock.Exec(t.Context(), `SELECT id FROM iris_webhook_inbox WHERE message_id = 'recover-3' FOR UPDATE`); lockErr != nil {
		t.Fatalf("lock oldest recovery row: %v", lockErr)
	}

	recovery, err := repo.RecoverExpiredClaims(t.Context(), now.Add(-time.Minute), 3, 2)
	if err != nil || recovery != (RecoveryResult{Retried: 2}) {
		t.Fatalf("locked RecoverExpiredClaims() = %#v, %v, want two unlocked rows", recovery, err)
	}

	if commitErr := recoveryLock.Commit(t.Context()); commitErr != nil {
		t.Fatalf("commit recovery lock: %v", commitErr)
	}

	recovery, err = repo.RecoverExpiredClaims(t.Context(), now.Add(-time.Minute), 3, 2)
	if err != nil || recovery != (RecoveryResult{Retried: 1}) {
		t.Fatalf("second RecoverExpiredClaims() = %#v, %v, want locked remainder", recovery, err)
	}

	recovery, err = repo.RecoverExpiredClaims(t.Context(), now.Add(-time.Minute), 3, 2)
	if err != nil || recovery != (RecoveryResult{}) {
		t.Fatalf("converged RecoverExpiredClaims() = %#v, %v, want empty", recovery, err)
	}
}

func TestRepositoryStaleSweepIsBoundedSkipsLocksAndConverges(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	now := time.Now().UTC()

	if _, insertErr := db.Exec(t.Context(), `
		INSERT INTO iris_webhook_inbox (
			scope, message_id, ordering_key, payload, status, created_at, updated_at
		)
		SELECT
			'chatbotgo', 'stale-' || value, 'stale-order-' || value,
			'{}'::jsonb, 'pending',
			$1::timestamptz + (value * INTERVAL '1 second'), $1
		FROM generate_series(1, 12) AS value
	`, now.Add(-3*time.Hour)); insertErr != nil {
		t.Fatalf("insert stale rows: %v", insertErr)
	}

	seedInboxTestMetadata(t, db)

	staleLock, err := db.Begin(t.Context())
	if err != nil {
		t.Fatalf("begin stale lock: %v", err)
	}

	if _, lockErr := staleLock.Exec(t.Context(), `
		SELECT id
		FROM iris_webhook_inbox
		WHERE message_id LIKE 'stale-%'
		ORDER BY created_at, id
		LIMIT 5
		FOR UPDATE`); lockErr != nil {
		t.Fatalf("lock more than twice the stale batch size: %v", lockErr)
	}

	marked, err := repo.MarkStaleBefore(t.Context(), now.Add(-time.Minute), 2)
	if err != nil || marked != (RecoveryResult{}) {
		t.Fatalf("locked MarkStaleBefore() = %+v, %v, want bounded preselection underfill", marked, err)
	}

	if commitErr := staleLock.Commit(t.Context()); commitErr != nil {
		t.Fatalf("commit stale lock: %v", commitErr)
	}

	var swept int64

	for range 6 {
		marked, err = repo.MarkStaleBefore(t.Context(), now.Add(-time.Minute), 2)
		if err != nil || marked.Stale < 1 || marked.Stale > 2 || marked.count() != marked.Stale {
			t.Fatalf("repeat MarkStaleBefore() = %+v, %v, want bounded progress", marked, err)
		}

		swept += marked.Stale
	}

	if swept != 12 {
		t.Fatalf("repeat stale sweep rows = %d, want all 12 remaining rows", swept)
	}

	marked, err = repo.MarkStaleBefore(t.Context(), now.Add(-time.Minute), 2)
	if err != nil || marked != (RecoveryResult{}) {
		t.Fatalf("converged MarkStaleBefore() = %+v, %v, want empty", marked, err)
	}
}

func TestRepositoryStaleSweepRechecksConcurrentStatusTransition(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	now := time.Now().UTC()

	if _, err := db.Exec(t.Context(), `
		INSERT INTO iris_webhook_inbox (
			scope, message_id, ordering_key, payload, status, attempts, created_at, updated_at
		) VALUES ('chatbotgo', 'transitioning', 'transitioning-order', '{}'::jsonb, 'pending', 1, $1, $1)
	`, now.Add(-time.Hour)); err != nil {
		t.Fatalf("insert transitioning row: %v", err)
	}

	seedInboxTestMetadata(t, db)

	transition, err := db.Begin(t.Context())
	if err != nil {
		t.Fatalf("begin concurrent transition: %v", err)
	}

	if _, updateErr := transition.Exec(t.Context(), `
		UPDATE iris_webhook_inbox
		SET status = 'processing', claim_token = 'concurrent-token', lease_until = $1, updated_at = $1
		WHERE message_id = 'transitioning'
	`, now); updateErr != nil {
		t.Fatalf("move candidate to processing while locked: %v", updateErr)
	}

	marked, err := repo.MarkStaleBefore(t.Context(), now.Add(-time.Minute), 1)
	if err != nil || marked != (RecoveryResult{}) {
		t.Fatalf("MarkStaleBefore() during concurrent transition = %+v, %v, want no overwrite", marked, err)
	}

	if commitErr := transition.Commit(t.Context()); commitErr != nil {
		t.Fatalf("commit concurrent transition: %v", commitErr)
	}

	var status string

	if err := db.QueryRow(t.Context(), `SELECT status FROM iris_webhook_inbox WHERE message_id = 'transitioning'`).Scan(&status); err != nil {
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

	if _, err := db.Exec(t.Context(), `
		INSERT INTO iris_webhook_inbox (scope, message_id, ordering_key, payload, status, created_at, updated_at)
		VALUES
			('chatbotgo', 'old-retry', 'old-retry-order', '{}'::jsonb, 'pending', $1, $1),
			('chatbotgo', 'newer-pending', 'newer-pending-order', '{}'::jsonb, 'pending', $2, $2)
	`, now.Add(-2*time.Hour), now.Add(-time.Hour)); err != nil {
		t.Fatalf("insert cross-status stale rows: %v", err)
	}

	seedInboxTestMetadata(t, db)

	marked, err := repo.MarkStaleBefore(t.Context(), now.Add(-time.Minute), 1)
	if err != nil || marked != (RecoveryResult{Stale: 1}) {
		t.Fatalf("MarkStaleBefore() = %+v, %v, want global oldest row", marked, err)
	}

	var retryStatus, pendingStatus string

	if err := db.QueryRow(t.Context(), `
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

func newTestRepository(t *testing.T, options ...RepositoryOption) (*Repository, *pgxpool.Pool) {
	t.Helper()

	return newTestRepositoryWithPolicy(t, testInboxPolicy, options...)
}

func newTestRepositoryWithPolicy(t *testing.T, policy InboxPolicy, options ...RepositoryOption) (*Repository, *pgxpool.Pool) {
	t.Helper()

	dsn := dbtest.RequireDSN(t)
	db, tempDSN := dbtest.NewTempDBWithDSN(t, dsn, t.Name())

	if err := dbmigrate.Apply(t.Context(), db); err != nil {
		t.Fatalf("dbmigrate.Apply() error = %v", err)
	}

	pool, err := pgxpool.New(t.Context(), tempDSN)
	if err != nil {
		t.Fatalf("pgxpool.New() error = %v", err)
	}

	t.Cleanup(pool.Close)

	repository, err := NewRepository(pool, policy, quota.InboxDrawReconciler{}, options...)
	if err != nil {
		t.Fatal(err)
	}

	return repository, db
}

func assertInboxStatusCount(t *testing.T, db *pgxpool.Pool, status string, want int) {
	t.Helper()

	var got int

	if err := db.QueryRow(t.Context(), `SELECT COUNT(*) FROM iris_webhook_inbox inbox JOIN chatbot_webhook_inbox_metadata meta ON meta.inbox_id = inbox.id WHERE `+inboxLogicalStatus+` = $1`, status).Scan(&got); err != nil {
		t.Fatalf("query status %s: %v", status, err)
	}

	if got != want {
		t.Fatalf("status %s count = %d, want %d", status, got, want)
	}
}

func assertInboxPayloadRedacted(t *testing.T, db *pgxpool.Pool, status string) {
	t.Helper()

	var payload string

	if err := db.QueryRow(t.Context(), `SELECT payload::text FROM iris_webhook_inbox inbox JOIN chatbot_webhook_inbox_metadata meta ON meta.inbox_id = inbox.id WHERE `+inboxLogicalStatus+` = $1 LIMIT 1`, status).Scan(&payload); err != nil {
		t.Fatalf("query payload for status %s: %v", status, err)
	}

	if payload != "{}" {
		t.Fatalf("payload for status %s = %s, want redacted object", status, payload)
	}
}

// 공개 전이·관측 어휘를 core 상태와 관측 metadata로 판정한다. 운영 SQL alias나 구 테이블은 만들지 않는다.
const inboxLogicalStatus = `CASE
WHEN inbox.status = 'completed' THEN CASE WHEN inbox.terminal_reason = 'inbox age exceeded' THEN 'stale' ELSE 'succeeded' END
WHEN inbox.status = 'manual_review' THEN 'dead'
WHEN inbox.status = 'pending' AND meta.retry_scheduled THEN 'retry'
ELSE inbox.status END`

func seedInboxTestMetadata(t *testing.T, db *pgxpool.Pool) {
	t.Helper()

	if _, err := db.Exec(t.Context(), `INSERT INTO chatbot_webhook_inbox_metadata (inbox_id)
 SELECT id FROM iris_webhook_inbox WHERE id NOT IN (SELECT inbox_id FROM chatbot_webhook_inbox_metadata)`); err != nil {
		t.Fatal(err)
	}
}

func seedSnapshotActiveRows(t *testing.T, db *pgxpool.Pool) {
	t.Helper()

	if _, err := db.Exec(t.Context(), `INSERT INTO iris_webhook_inbox
 (scope, message_id, ordering_key, payload, status, claim_token, lease_until, terminal_at, terminal_reason)
 VALUES
 ('chatbotgo','active-pending','room:active','{}','pending',NULL,NULL,NULL,NULL),
 ('chatbotgo','active-retry','room:active','{}','pending',NULL,NULL,NULL,NULL),
 ('chatbotgo','active-processing','room:active','{}','processing','token',now()+interval '1 minute',NULL,NULL),
 ('chatbotgo','active-dead','room:active','{}','manual_review',NULL,NULL,now(),'fixture failure')`); err != nil {
		t.Fatal(err)
	}

	seedInboxTestMetadata(t, db)

	if _, err := db.Exec(t.Context(), `UPDATE chatbot_webhook_inbox_metadata SET retry_scheduled = true
 WHERE inbox_id = (SELECT id FROM iris_webhook_inbox WHERE message_id = 'active-retry');
 ANALYZE chatbot_webhook_inbox_metadata`); err != nil {
		t.Fatal(err)
	}
}
