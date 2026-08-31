package webhookinbox

import (
	"crypto/sha256"
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"strings"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v2/webhook"
	"github.com/park285/shared-go/v2/pkg/workercontract"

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

	recovery, err := repo.RecoverExpiredClaims(t.Context(), time.Now().Add(-time.Minute), 3, 1000)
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

	marked, err := repo.MarkStaleBefore(t.Context(), time.Now().Add(-time.Minute), 1000)
	if err != nil || marked != 1 {
		t.Fatalf("MarkStaleBefore() = %d, %v, want 1, nil", marked, err)
	}

	assertInboxStatusCount(t, db, "stale", 1)
	assertInboxPayloadRedacted(t, db, "stale")
}

func TestRepositoryRecoveryIsBoundedSkipsLocksAndConverges(t *testing.T) {
	repo, db := newTestRepository(t)
	now := time.Now().UTC()

	if _, err := db.Exec(t.Context(), `
		INSERT INTO webhook_inbox (
			message_id, ordering_key, ordering_partition, payload, status, attempts, claimed_at, created_at, updated_at
		)
		SELECT
			'recover-' || value, 'recover-order-' || value, 'recover-partition-' || value,
			'{}'::jsonb, 'processing', 1, $1::timestamptz - (value * INTERVAL '1 second'), $2, $2
		FROM generate_series(1, 3) AS value
	`, now.Add(-time.Hour), now); err != nil {
		t.Fatalf("insert recovery rows: %v", err)
	}

	recoveryLock, err := db.Begin(t.Context())
	if err != nil {
		t.Fatalf("begin recovery lock: %v", err)
	}

	if _, lockErr := recoveryLock.Exec(t.Context(), `SELECT id FROM webhook_inbox WHERE message_id = 'recover-3' FOR UPDATE`); lockErr != nil {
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
	repo, db := newTestRepository(t)
	now := time.Now().UTC()

	if _, insertErr := db.Exec(t.Context(), `
		INSERT INTO webhook_inbox (
			message_id, ordering_key, ordering_partition, payload, status, created_at, updated_at
		)
		SELECT
			'stale-' || value, 'stale-order-' || value, 'stale-partition-' || value,
			'{}'::jsonb, CASE WHEN value % 2 = 0 THEN 'retry' ELSE 'pending' END,
			$1::timestamptz + (value * INTERVAL '1 second'), $1
		FROM generate_series(1, 12) AS value
	`, now.Add(-3*time.Hour)); insertErr != nil {
		t.Fatalf("insert stale rows: %v", insertErr)
	}

	staleLock, err := db.Begin(t.Context())
	if err != nil {
		t.Fatalf("begin stale lock: %v", err)
	}

	if _, lockErr := staleLock.Exec(t.Context(), `
		SELECT id
		FROM webhook_inbox
		WHERE message_id LIKE 'stale-%'
		ORDER BY created_at, id
		LIMIT 5
		FOR UPDATE`); lockErr != nil {
		t.Fatalf("lock more than twice the stale batch size: %v", lockErr)
	}

	marked, err := repo.MarkStaleBefore(t.Context(), now.Add(-time.Minute), 2)
	if err != nil || marked != 0 {
		t.Fatalf("locked MarkStaleBefore() = %d, %v, want bounded preselection underfill", marked, err)
	}

	if commitErr := staleLock.Commit(t.Context()); commitErr != nil {
		t.Fatalf("commit stale lock: %v", commitErr)
	}

	var swept int64

	for range 6 {
		marked, err = repo.MarkStaleBefore(t.Context(), now.Add(-time.Minute), 2)
		if err != nil || marked < 1 || marked > 2 {
			t.Fatalf("repeat MarkStaleBefore() = %d, %v, want bounded progress", marked, err)
		}

		swept += marked
	}

	if swept != 12 {
		t.Fatalf("repeat stale sweep rows = %d, want all 12 remaining rows", swept)
	}

	marked, err = repo.MarkStaleBefore(t.Context(), now.Add(-time.Minute), 2)
	if err != nil || marked != 0 {
		t.Fatalf("converged MarkStaleBefore() = %d, %v, want empty", marked, err)
	}
}

func TestRepositoryStaleSweepRechecksConcurrentStatusTransition(t *testing.T) {
	repo, db := newTestRepository(t)
	now := time.Now().UTC()

	if _, err := db.Exec(t.Context(), `
		INSERT INTO webhook_inbox (
			message_id, ordering_key, ordering_partition, payload, status, attempts, created_at, updated_at
		) VALUES ('transitioning', 'transitioning-order', 'transitioning-partition', '{}'::jsonb, 'pending', 1, $1, $1)
	`, now.Add(-time.Hour)); err != nil {
		t.Fatalf("insert transitioning row: %v", err)
	}

	transition, err := db.Begin(t.Context())
	if err != nil {
		t.Fatalf("begin concurrent transition: %v", err)
	}

	if _, updateErr := transition.Exec(t.Context(), `
		UPDATE webhook_inbox
		SET status = 'processing', claimed_at = $1, updated_at = $1
		WHERE message_id = 'transitioning'
	`, now); updateErr != nil {
		t.Fatalf("move candidate to processing while locked: %v", updateErr)
	}

	marked, err := repo.MarkStaleBefore(t.Context(), now.Add(-time.Minute), 1)
	if err != nil || marked != 0 {
		t.Fatalf("MarkStaleBefore() during concurrent transition = %d, %v, want no overwrite", marked, err)
	}

	if commitErr := transition.Commit(t.Context()); commitErr != nil {
		t.Fatalf("commit concurrent transition: %v", commitErr)
	}

	var status string

	if err := db.QueryRow(t.Context(), `SELECT status FROM webhook_inbox WHERE message_id = 'transitioning'`).Scan(&status); err != nil {
		t.Fatalf("read transitioned status: %v", err)
	}

	if status != "processing" {
		t.Fatalf("transitioned status = %q, want processing preserved", status)
	}
}

func TestRepositoryStaleSweepSelectsGlobalOldestAcrossStatuses(t *testing.T) {
	repo, db := newTestRepository(t)
	now := time.Now().UTC()

	if _, err := db.Exec(t.Context(), `
		INSERT INTO webhook_inbox (message_id, ordering_key, ordering_partition, payload, status, created_at, updated_at)
		VALUES
			('old-retry', 'old-retry-order', 'old-retry-partition', '{}'::jsonb, 'retry', $1, $1),
			('newer-pending', 'newer-pending-order', 'newer-pending-partition', '{}'::jsonb, 'pending', $2, $2)
	`, now.Add(-2*time.Hour), now.Add(-time.Hour)); err != nil {
		t.Fatalf("insert cross-status stale rows: %v", err)
	}

	marked, err := repo.MarkStaleBefore(t.Context(), now.Add(-time.Minute), 1)
	if err != nil || marked != 1 {
		t.Fatalf("MarkStaleBefore() = %d, %v, want global oldest row", marked, err)
	}

	var retryStatus, pendingStatus string

	if err := db.QueryRow(t.Context(), `
		SELECT
			max(status) FILTER (WHERE message_id = 'old-retry'),
			max(status) FILTER (WHERE message_id = 'newer-pending')
		FROM webhook_inbox
	`).Scan(&retryStatus, &pendingStatus); err != nil {
		t.Fatalf("read cross-status results: %v", err)
	}

	if retryStatus != "stale" || pendingStatus != "pending" {
		t.Fatalf("cross-status results = retry %q, pending %q; want global oldest retry only", retryStatus, pendingStatus)
	}
}

func TestRepositoryMaintenancePlansStayIndexBoundedAtScale(t *testing.T) {
	_, db := newTestRepository(t)
	now := time.Now().UTC()

	if _, err := db.Exec(t.Context(), `
		INSERT INTO webhook_inbox (
			message_id, ordering_key, ordering_partition, payload, status, attempts,
			available_at, claimed_at, created_at, updated_at
		)
		SELECT
			'plan-' || value, 'plan-order-' || value, 'plan-partition-' || value, '{}'::jsonb,
			CASE value % 3 WHEN 0 THEN 'processing' WHEN 1 THEN 'pending' ELSE 'retry' END,
			1, $1::timestamptz + (value * INTERVAL '1 millisecond'),
			CASE WHEN value % 3 = 0 THEN $1::timestamptz + (value * INTERVAL '1 millisecond') ELSE NULL END,
			$1::timestamptz + (value * INTERVAL '1 millisecond'), $1::timestamptz
		FROM generate_series(1, 100000) AS value
	`, now.Add(-2*time.Hour)); err != nil {
		t.Fatalf("insert maintenance plan fixture: %v", err)
	}

	if _, err := db.Exec(t.Context(), "ANALYZE webhook_inbox"); err != nil {
		t.Fatalf("analyze maintenance plan fixture: %v", err)
	}

	stalePlan := explainMaintenanceQuery(
		t,
		db,
		queryMarkStaleBefore,
		now.Add(-time.Minute),
		1000,
	)
	assertBoundedMaintenancePlan(t, stalePlan, "idx_webhook_inbox_backlog_snapshot", 2)

	recoveryPlan := explainMaintenanceQuery(
		t,
		db,
		queryRecoverExpiredClaims,
		now.Add(-time.Minute),
		3,
		1000,
	)
	assertBoundedMaintenancePlan(t, recoveryPlan, "idx_webhook_inbox_processing_lease", 1)
}

func TestRepositoryStaleCandidateScansStopAtLimitForEqualTimestamps(t *testing.T) {
	_, db := newTestRepository(t)
	now := time.Now().UTC()

	const limit = 1000

	if _, err := db.Exec(t.Context(), `
		INSERT INTO webhook_inbox (
			message_id, ordering_key, ordering_partition, payload, status, created_at, updated_at
		)
		SELECT
			'equal-time-' || value,
			'equal-order-' || value,
			'equal-partition-' || value,
			'{}'::jsonb,
			CASE WHEN value <= 50000 THEN 'pending' ELSE 'retry' END,
			$1,
			$1
		FROM generate_series(1, 100000) AS value
	`, now.Add(-2*time.Hour)); err != nil {
		t.Fatalf("insert equal-timestamp maintenance fixture: %v", err)
	}

	if _, err := db.Exec(t.Context(), "ANALYZE webhook_inbox"); err != nil {
		t.Fatalf("analyze equal-timestamp maintenance fixture: %v", err)
	}

	plan := explainMaintenanceJSON(t, db, queryMarkStaleBefore, now.Add(-time.Minute), limit)
	assertEqualTimestampStalePlan(t, plan, limit)
}

type explainPlanDocument struct {
	Plan explainPlanNode `json:"Plan"`
}

type explainPlanNode struct {
	NodeType    string            `json:"Node Type"`
	IndexName   string            `json:"Index Name"`
	ActualRows  float64           `json:"Actual Rows"`
	ActualLoops float64           `json:"Actual Loops"`
	Plans       []explainPlanNode `json:"Plans"`
}

func explainMaintenanceJSON(t *testing.T, db *pgxpool.Pool, query string, args ...any) explainPlanNode {
	t.Helper()

	var raw []byte

	if err := db.QueryRow(
		t.Context(),
		"EXPLAIN (ANALYZE, BUFFERS, COSTS OFF, SUMMARY OFF, FORMAT JSON) "+query,
		args...,
	).Scan(&raw); err != nil {
		t.Fatalf("explain maintenance query as JSON: %v", err)
	}

	var documents []explainPlanDocument

	if err := jsonv2.Unmarshal(raw, &documents); err != nil {
		t.Fatalf("decode maintenance JSON plan: %v", err)
	}

	if len(documents) != 1 {
		t.Fatalf("maintenance plan documents = %d, want 1", len(documents))
	}

	return documents[0].Plan
}

func assertEqualTimestampStalePlan(t *testing.T, plan explainPlanNode, limit int) {
	t.Helper()

	var candidateScans int

	visitExplainPlan(plan, func(node explainPlanNode) {
		if node.NodeType == "Incremental Sort" {
			t.Fatalf("equal-timestamp stale plan contains Incremental Sort: %#v", node)
		}

		if node.NodeType == "Sort" && node.ActualRows*node.ActualLoops > float64(2*limit) {
			t.Fatalf("equal-timestamp stale sort rows x loops = %.0f, want <= %d", node.ActualRows*node.ActualLoops, 2*limit)
		}

		if node.IndexName != "idx_webhook_inbox_backlog_snapshot" {
			return
		}

		candidateScans++
		t.Logf(
			"candidate index scan %d actual_rows=%.0f actual_loops=%.0f rows_x_loops=%.0f",
			candidateScans,
			node.ActualRows,
			node.ActualLoops,
			node.ActualRows*node.ActualLoops,
		)

		if scanned := node.ActualRows * node.ActualLoops; scanned > float64(limit) {
			t.Fatalf("candidate index rows x loops = %.0f, want <= %d", scanned, limit)
		}
	})

	if candidateScans != 2 {
		t.Fatalf("candidate index scans = %d, want one pending and one retry scan", candidateScans)
	}
}

func visitExplainPlan(node explainPlanNode, visit func(explainPlanNode)) {
	visit(node)

	for _, child := range node.Plans {
		visitExplainPlan(child, visit)
	}
}

func explainMaintenanceQuery(t *testing.T, db *pgxpool.Pool, query string, args ...any) string {
	t.Helper()

	rows, err := db.Query(t.Context(), "EXPLAIN (ANALYZE, BUFFERS, COSTS OFF, SUMMARY OFF) "+query, args...)
	if err != nil {
		t.Fatalf("explain maintenance query: %v", err)
	}
	defer rows.Close()

	var plan strings.Builder

	for rows.Next() {
		var line string

		if err := rows.Scan(&line); err != nil {
			t.Fatalf("scan maintenance plan: %v", err)
		}

		plan.WriteString(line)
		plan.WriteByte('\n')
	}

	if err := rows.Err(); err != nil {
		t.Fatalf("iterate maintenance plan: %v", err)
	}

	return plan.String()
}

func assertBoundedMaintenancePlan(t *testing.T, plan, candidateIndex string, minimumCandidateScans int) {
	t.Helper()

	if got := strings.Count(plan, candidateIndex); got < minimumCandidateScans {
		t.Fatalf("maintenance plan uses %s %d times, want at least %d:\n%s", candidateIndex, got, minimumCandidateScans, plan)
	}

	if !strings.Contains(plan, "webhook_inbox_pkey") {
		t.Fatalf("maintenance plan lacks bounded primary-key lookup:\n%s", plan)
	}

	for _, forbidden := range []string{"Seq Scan on webhook_inbox", "external merge"} {
		if strings.Contains(plan, forbidden) {
			t.Fatalf("maintenance plan contains %q:\n%s", forbidden, plan)
		}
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
