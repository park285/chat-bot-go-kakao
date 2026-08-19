package webhookinbox

import (
	"crypto/sha256"
	"errors"
	"fmt"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v2/webhook"
	"github.com/park285/shared-go/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

const (
	testInboxMessage = "hello"
	testInboxRoom    = "room"
)

func TestStableMessageIDPrefersProducerIdentity(t *testing.T) {
	sourceLogID := int64(42)
	generation := int64(3)
	tests := []struct {
		name    string
		message *webhook.Message
		want    string
	}{
		{
			name:    "message id",
			message: &webhook.Message{Room: testInboxRoom, JSON: &webhook.MessageJSON{MessageID: "mid-1", ChatLogID: "chat-1"}},
			want:    "message:mid-1",
		},
		{
			name:    "chat log id is room scoped",
			message: &webhook.Message{Room: testInboxRoom, JSON: &webhook.MessageJSON{ChatLogID: "chat-1"}},
			want:    "chatlog:room:chat-1",
		},
		{
			name: "source identity",
			message: &webhook.Message{JSON: &webhook.MessageJSON{
				SourceAccountID: "account", SourceGenerationID: &generation, SourceLogID: &sourceLogID,
			}},
			want: "source:account:3:42",
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			got, err := StableMessageID(test.message)
			if err != nil {
				t.Fatalf("StableMessageID() error = %v", err)
			}

			if got != test.want {
				t.Fatalf("StableMessageID() = %q, want %q", got, test.want)
			}
		})
	}
}

func TestStableMessageIDRejectsPayloadOnlyFallback(t *testing.T) {
	_, err := StableMessageID(&webhook.Message{Msg: "same", Room: testInboxRoom})
	if !errors.Is(err, ErrMissingMessageIdentity) {
		t.Fatalf("StableMessageID() error = %v, want ErrMissingMessageIdentity", err)
	}
}

func TestStableOrderingKeyIsBoundedAndThreadScoped(t *testing.T) {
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
	repo, db := newTestRepository(t)
	message := &webhook.Message{Msg: testInboxMessage, Room: testInboxRoom, JSON: &webhook.MessageJSON{MessageID: "mid-1"}}

	if err := repo.Admit(t.Context(), message); err != nil {
		t.Fatalf("Admit() error = %v", err)
	}

	if err := repo.Admit(t.Context(), message); err != nil {
		t.Fatalf("duplicate Admit() error = %v", err)
	}

	assertInboxStatusCount(t, db, "pending", 1)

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
	repo, _ := newTestRepository(t)
	message := &webhook.Message{Msg: "hello", Room: testInboxRoom, JSON: &webhook.MessageJSON{MessageID: "admission-result"}}

	first, err := repo.AdmitResult(t.Context(), message)
	if err != nil || first != workercontract.AdmissionAccepted {
		t.Fatalf("first AdmitResult() = %q, %v", first, err)
	}
	second, err := repo.AdmitResult(t.Context(), message)
	if err != nil || second != workercontract.AdmissionDuplicate {
		t.Fatalf("second AdmitResult() = %q, %v", second, err)
	}
}

func TestRepositoryRetryDeadAndLeaseRecovery(t *testing.T) {
	repo, db := newTestRepository(t)

	for _, id := range []string{"retry", "lease"} {
		if err := repo.Admit(t.Context(), &webhook.Message{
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

	if _, execErr := db.Exec(t.Context(), `UPDATE webhook_inbox SET claimed_at = NOW() - INTERVAL '1 hour' WHERE id = $1`, items.Items[1].ID); execErr != nil {
		t.Fatalf("age processing claim: %v", execErr)
	}

	recovery, err := repo.RecoverExpiredClaims(t.Context(), time.Now().Add(-time.Minute), 3)
	if err != nil || recovery != (RecoveryResult{Retried: 1}) {
		t.Fatalf("RecoverExpiredClaims() = %#v, %v, want one retry, nil", recovery, err)
	}

	assertInboxStatusCount(t, db, "retry", 1)
}

func TestRepositoryClaimPreservesRoomThreadOrdering(t *testing.T) {
	repo, _ := newTestRepository(t)
	thread := "thread-1"

	for _, id := range []string{"ordered-1", "ordered-2"} {
		message := &webhook.Message{
			Msg:  id,
			Room: testInboxRoom,
			JSON: &webhook.MessageJSON{MessageID: id, ThreadID: &thread},
		}
		if err := repo.Admit(t.Context(), message); err != nil {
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
	repo, _ := newTestRepository(t)

	for index, thread := range []string{"thread-a", "thread-b"} {
		id := fmt.Sprintf("parallel-%d", index)
		message := &webhook.Message{
			Msg:  id,
			Room: testInboxRoom,
			JSON: &webhook.MessageJSON{MessageID: id, ThreadID: &thread},
		}

		if err := repo.Admit(t.Context(), message); err != nil {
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
	repo, db := newTestRepository(t)
	if err := repo.Admit(t.Context(), &webhook.Message{Msg: "old", Room: testInboxRoom, JSON: &webhook.MessageJSON{MessageID: "old"}}); err != nil {
		t.Fatalf("Admit() error = %v", err)
	}

	if _, err := db.Exec(t.Context(), `UPDATE webhook_inbox SET created_at = NOW() - INTERVAL '2 minutes'`); err != nil {
		t.Fatalf("age inbox row: %v", err)
	}

	snapshot, err := repo.ReadBacklogSnapshot(t.Context())
	if err != nil || snapshot.Pending != 1 || snapshot.Processing != 0 || snapshot.OldestAge < time.Minute {
		t.Fatalf("ReadBacklogSnapshot() = %#v, %v", snapshot, err)
	}

	marked, err := repo.MarkStaleBefore(t.Context(), time.Now().Add(-time.Minute))
	if err != nil || marked != 1 {
		t.Fatalf("MarkStaleBefore() = %d, %v, want 1, nil", marked, err)
	}

	assertInboxStatusCount(t, db, "stale", 1)
	assertInboxPayloadRedacted(t, db, "stale")
}

func TestRuntimeRedactsCrashedClaimPastQueueAge(t *testing.T) {
	repo, db := newTestRepository(t)
	message := &webhook.Message{
		Msg:  "recover after crash",
		Room: testInboxRoom,
		JSON: &webhook.MessageJSON{MessageID: "crash-recovery", ChatLogID: "crash-recovery"},
	}

	if err := repo.Admit(t.Context(), message); err != nil {
		t.Fatalf("Admit() error = %v", err)
	}

	if err := repo.Admit(t.Context(), message); err != nil {
		t.Fatalf("duplicate Admit() error = %v", err)
	}

	claimed, claimErr := repo.Claim(t.Context(), 1)
	if claimErr != nil || len(claimed.Items) != 1 {
		t.Fatalf("Claim() items=%d error=%v, want one processing row", len(claimed.Items), claimErr)
	}

	// 운영에서 created_at <= claimed_at 은 항상 성립하므로 lease 만료는 created_at 도 최소
	// 같은 만큼 과거임을 뜻한다. claimed_at 만 늙히면 도달 불가능한 상태를 검증하게 된다.
	if _, execErr := db.Exec(t.Context(), `
		UPDATE webhook_inbox
		SET created_at = NOW() - INTERVAL '2 seconds',
		    claimed_at = NOW() - INTERVAL '2 seconds'
		WHERE id = $1`, claimed.Items[0].ID); execErr != nil {
		t.Fatalf("age abandoned claim: %v", execErr)
	}

	handler := &recordingHandler{called: make(chan *webhook.Message, 1)}
	config := testRuntimeConfig()

	config.MaxQueueAge = 100 * time.Millisecond
	config.JobTimeout = 100 * time.Millisecond
	config.CleanupTimeout = 50 * time.Millisecond
	config.ProcessingLease = time.Second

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
			FROM webhook_inbox
			WHERE message_id = 'message:crash-recovery'
		`).Scan(&status, &rows)
		if err != nil {
			t.Fatalf("query recovered inbox state: %v", err)
		}

		if status == "stale" {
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

func newTestRepository(t *testing.T, options ...RepositoryOption) (*Repository, *pgxpool.Pool) {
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

	return NewRepository(pool, options...), db
}

func assertInboxStatusCount(t *testing.T, db *pgxpool.Pool, status string, want int) {
	t.Helper()

	var got int

	if err := db.QueryRow(t.Context(), `SELECT COUNT(*) FROM webhook_inbox WHERE status = $1`, status).Scan(&got); err != nil {
		t.Fatalf("query status %s: %v", status, err)
	}

	if got != want {
		t.Fatalf("status %s count = %d, want %d", status, got, want)
	}
}

func assertInboxPayloadRedacted(t *testing.T, db *pgxpool.Pool, status string) {
	t.Helper()

	var payload string

	if err := db.QueryRow(t.Context(), `SELECT payload::text FROM webhook_inbox WHERE status = $1 LIMIT 1`, status).Scan(&payload); err != nil {
		t.Fatalf("query payload for status %s: %v", status, err)
	}

	if payload != "{}" {
		t.Fatalf("payload for status %s = %s, want redacted object", status, payload)
	}
}
