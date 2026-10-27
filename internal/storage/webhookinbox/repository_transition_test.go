package webhookinbox

import (
	"errors"
	"testing"
	"time"

	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v4/webhook"
)

func TestRepositoryMarkRetryReturnsTypedTransitions(t *testing.T) {
	t.Parallel()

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
	t.Parallel()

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
	t.Parallel()

	repo, db := newTestRepository(t)
	admitTransitionRows(t, repo, "corrupt", "healthy")

	if _, err := db.Exec(
		t.Context(),
		`UPDATE iris_webhook_inbox SET payload = '{"msg": 123}'::jsonb WHERE message_id = 'message:corrupt'`,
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

func ageBacklogRows(t *testing.T, db *pgxpool.Pool) {
	t.Helper()

	statements := []string{
		`UPDATE iris_webhook_inbox SET created_at = NOW() - INTERVAL '2 minutes' WHERE message_id = 'message:retry-row'`,
		`UPDATE iris_webhook_inbox SET created_at = NOW() - INTERVAL '10 hours', terminal_at = NOW() - INTERVAL '1 hour'
		 WHERE message_id = 'message:dead-row'`,
	}

	for _, statement := range statements {
		if _, err := db.Exec(t.Context(), statement); err != nil {
			t.Fatalf("age backlog rows: %v", err)
		}
	}
}

func admitTransitionRows(t *testing.T, repo *Repository, ids ...string) {
	t.Helper()

	for _, id := range ids {
		if err := admitTestMessage(t.Context(), t, repo, &webhook.Message{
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
	for index := range items {
		indexed[items[index].Message.Msg] = items[index]
	}

	return indexed
}
