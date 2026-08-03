package webhookinbox

import (
	"database/sql"
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"
)

func TestRepositoryMarkRetryReturnsTypedTransitions(t *testing.T) {
	repo, db := newTestRepository(t)
	admitTransitionRows(t, repo, "permanent", "exhausted", "retryable")

	claim, err := repo.Claim(t.Context(), 3)
	if err != nil || len(claim.Items) != 3 {
		t.Fatalf("Claim() items=%d error=%v, want 3", len(claim.Items), err)
	}

	items := indexTransitionItems(claim.Items)

	permanent, err := repo.MarkRetry(t.Context(), items["permanent"], string(JobOutcomePermanentFailure), time.Now(), 6)
	if err != nil || permanent != (Transition{Kind: TransitionDead, DeadReason: DeadReasonPermanent}) {
		t.Fatalf("MarkRetry(permanent) = %#v, %v, want dead/permanent", permanent, err)
	}

	exhausted, err := repo.MarkRetry(t.Context(), items["exhausted"], "failed", time.Now(), 1)
	if err != nil || exhausted != (Transition{Kind: TransitionDead, DeadReason: DeadReasonMaxAttempts}) {
		t.Fatalf("MarkRetry(exhausted) = %#v, %v, want dead/max_attempts", exhausted, err)
	}

	retryable, err := repo.MarkRetry(t.Context(), items["retryable"], "failed", time.Now().Add(time.Hour), 6)
	if err != nil || retryable != (Transition{Kind: TransitionRetry}) {
		t.Fatalf("MarkRetry(retryable) = %#v, %v, want retry", retryable, err)
	}

	assertInboxStatusCount(t, db, "dead", 2)
	assertInboxStatusCount(t, db, "retry", 1)
}

func TestRepositoryMarkTransitionsReportLostClaim(t *testing.T) {
	repo, _ := newTestRepository(t)
	admitTransitionRows(t, repo, "lost")

	claim, err := repo.Claim(t.Context(), 1)
	if err != nil || len(claim.Items) != 1 {
		t.Fatalf("Claim() items=%d error=%v, want 1", len(claim.Items), err)
	}

	if transition, markErr := repo.MarkSucceeded(t.Context(), claim.Items[0]); markErr != nil ||
		transition != (Transition{Kind: TransitionSucceeded}) {
		t.Fatalf("MarkSucceeded() = %#v, %v, want succeeded", transition, markErr)
	}

	transition, err := repo.MarkSucceeded(t.Context(), claim.Items[0])
	if !errors.Is(err, ErrClaimLost) || transition != (Transition{Kind: TransitionClaimLost}) {
		t.Fatalf("second MarkSucceeded() = %#v, %v, want claim_lost with ErrClaimLost", transition, err)
	}

	staleTransition, staleErr := repo.MarkStaleClaim(t.Context(), claim.Items[0])
	if !errors.Is(staleErr, ErrClaimLost) || staleTransition != (Transition{Kind: TransitionClaimLost}) {
		t.Fatalf("MarkStaleClaim() = %#v, %v, want claim_lost with ErrClaimLost", staleTransition, staleErr)
	}
}

func TestRepositoryClaimReportsDecodeFailuresAsDeadLetters(t *testing.T) {
	repo, db := newTestRepository(t)
	admitTransitionRows(t, repo, "corrupt", "healthy")

	if _, err := db.ExecContext(
		t.Context(),
		`UPDATE webhook_inbox SET payload = '{"msg": 123}'::jsonb WHERE message_id = 'message:corrupt'`,
	); err != nil {
		t.Fatalf("corrupt payload: %v", err)
	}

	claim, err := repo.Claim(t.Context(), 5)
	if err != nil {
		t.Fatalf("Claim() error = %v", err)
	}

	if len(claim.DecodeFailedRowIDs) != 1 {
		t.Fatalf("Claim() decode failures = %#v, want exactly one dead row id", claim.DecodeFailedRowIDs)
	}

	if len(claim.Items) != 1 || claim.Items[0].MessageID != "message:healthy" {
		t.Fatalf("Claim() = %#v, want only the decodable row", claim.Items)
	}

	assertInboxStatusCount(t, db, "dead", 1)
}

func TestRepositoryBacklogSnapshotSeparatesDeadFromBacklog(t *testing.T) {
	repo, db := newTestRepository(t)
	admitTransitionRows(t, repo, "dead-row", "retry-row", "pending-row")

	claim, err := repo.Claim(t.Context(), 2)
	if err != nil || len(claim.Items) != 2 {
		t.Fatalf("Claim() items=%d error=%v, want 2", len(claim.Items), err)
	}

	items := indexTransitionItems(claim.Items)

	if _, markErr := repo.MarkRetry(t.Context(), items["dead-row"], string(JobOutcomePermanentFailure), time.Now(), 6); markErr != nil {
		t.Fatalf("MarkRetry(dead) error = %v", markErr)
	}

	if _, markErr := repo.MarkRetry(t.Context(), items["retry-row"], "failed", time.Now().Add(time.Hour), 6); markErr != nil {
		t.Fatalf("MarkRetry(retry) error = %v", markErr)
	}

	ageBacklogRows(t, db)

	snapshot, err := repo.ReadBacklogSnapshot(t.Context())
	if err != nil {
		t.Fatalf("ReadBacklogSnapshot() error = %v", err)
	}

	assertBacklogSnapshot(t, snapshot)
}

func TestRepositoryBacklogSnapshotUsesPartialCoveringIndex(t *testing.T) {
	_, db := newTestRepository(t)

	if _, err := db.ExecContext(t.Context(), `
		INSERT INTO webhook_inbox (
			message_id, ordering_key, payload, status, completed_at
		)
		SELECT 'terminal-' || value, 'room:terminal', '{}'::jsonb, 'succeeded', NOW()
		FROM generate_series(1, 20000) AS value`); err != nil {
		t.Fatalf("seed terminal rows: %v", err)
	}

	if _, err := db.ExecContext(t.Context(), `
		INSERT INTO webhook_inbox (message_id, ordering_key, payload, status)
		VALUES
			('active-pending', 'room:active', '{}'::jsonb, 'pending'),
			('active-retry', 'room:active', '{}'::jsonb, 'retry'),
			('active-processing', 'room:active', '{}'::jsonb, 'processing'),
			('active-dead', 'room:active', '{}'::jsonb, 'dead')`); err != nil {
		t.Fatalf("seed active rows: %v", err)
	}

	if _, err := db.ExecContext(t.Context(), `ANALYZE webhook_inbox`); err != nil {
		t.Fatalf("analyze webhook_inbox: %v", err)
	}

	rows, err := db.QueryContext(t.Context(), `EXPLAIN (COSTS OFF) `+queryReadBacklogSnapshot)
	if err != nil {
		t.Fatalf("explain backlog snapshot: %v", err)
	}

	defer func() { _ = rows.Close() }()

	var plan strings.Builder

	for rows.Next() {
		var line string

		if scanErr := rows.Scan(&line); scanErr != nil {
			t.Fatalf("scan explain plan: %v", scanErr)
		}

		plan.WriteString(line)
		plan.WriteByte('\n')
	}

	if rows.Err() != nil {
		t.Fatalf("iterate explain plan: %v", rows.Err())
	}

	if !strings.Contains(plan.String(), "Index Only Scan using idx_webhook_inbox_backlog_snapshot") {
		t.Fatalf("backlog snapshot plan did not use covering index:\n%s", plan.String())
	}
}

func assertBacklogSnapshot(t *testing.T, snapshot BacklogSnapshot) {
	t.Helper()

	if snapshot.Pending != 2 || snapshot.Processing != 0 {
		t.Fatalf("ReadBacklogSnapshot() = %#v, want pending+retry=2 processing=0", snapshot)
	}

	if snapshot.Dead != 1 {
		t.Fatalf("ReadBacklogSnapshot() dead = %d, want 1", snapshot.Dead)
	}

	if snapshot.OldestRetryAge < 2*time.Minute {
		t.Fatalf("ReadBacklogSnapshot() oldest retry age = %v, want >= 2m", snapshot.OldestRetryAge)
	}

	if snapshot.OldestDeadAge < time.Hour {
		t.Fatalf("ReadBacklogSnapshot() oldest dead age = %v, want >= 1h", snapshot.OldestDeadAge)
	}

	if snapshot.OldestAge < 2*time.Minute || snapshot.OldestAge > time.Hour {
		t.Fatalf("ReadBacklogSnapshot() oldest age = %v, want backlog-only age unaffected by the dead row", snapshot.OldestAge)
	}
}

func ageBacklogRows(t *testing.T, db *sql.DB) {
	t.Helper()

	statements := []string{
		`UPDATE webhook_inbox SET created_at = NOW() - INTERVAL '2 minutes' WHERE message_id = 'message:retry-row'`,
		`UPDATE webhook_inbox SET created_at = NOW() - INTERVAL '10 hours', completed_at = NOW() - INTERVAL '1 hour'
		 WHERE message_id = 'message:dead-row'`,
	}

	for _, statement := range statements {
		if _, err := db.ExecContext(t.Context(), statement); err != nil {
			t.Fatalf("age backlog rows: %v", err)
		}
	}
}

func admitTransitionRows(t *testing.T, repo *Repository, ids ...string) {
	t.Helper()

	for _, id := range ids {
		if err := repo.Admit(t.Context(), &webhook.Message{
			Msg:  id,
			Room: testInboxRoom,
			JSON: &webhook.MessageJSON{MessageID: id, ThreadID: &id},
		}); err != nil {
			t.Fatalf("Admit(%s) error = %v", id, err)
		}
	}
}

func indexTransitionItems(items []Item) map[string]Item {
	indexed := make(map[string]Item, len(items))
	for _, item := range items {
		indexed[item.Message.Msg] = item
	}

	return indexed
}
