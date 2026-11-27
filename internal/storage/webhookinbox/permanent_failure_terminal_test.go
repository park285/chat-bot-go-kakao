package webhookinbox_test

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestPermanentFailureRowCannotBeClaimedAgain(t *testing.T) {
	t.Parallel()

	pool := statedbtest.Open(t)

	repository, repositoryErr := webhookinbox.NewRepository(pool, webhookinbox.TestInboxPolicy, quota.InboxDrawReconciler{})
	if repositoryErr != nil {
		t.Fatal(repositoryErr)
	}

	if err := webhookinbox.AdmitTestMessage(t.Context(), t, repository, durableWebhook("terminal-timeout-test")); err != nil {
		t.Fatalf("Admit() error = %v", err)
	}

	items, claimErr := repository.Claim(t.Context(), 1)
	if claimErr != nil {
		t.Fatalf("Claim() error = %v", claimErr)
	}

	if len(items.Items) != 1 {
		t.Fatalf("Claim() item count = %d, want 1", len(items.Items))
	}

	if _, markErr := repository.MarkRetry(
		t.Context(),
		items.Items[0],
		string(webhookinbox.JobOutcomePermanentFailure),
		time.Now().UTC(),
		6,
	); markErr != nil {
		t.Fatalf("MarkRetry(permanent) error = %v", markErr)
	}

	var status string

	if queryErr := pool.Reader().QueryRowContext(
		t.Context(),
		"SELECT status FROM iris_webhook_inbox WHERE message_id = 'message:terminal-timeout-test'",
	).Scan(&status); queryErr != nil {
		t.Fatalf("load permanent webhook status: %v", queryErr)
	}

	if status != "manual_review" {
		t.Fatalf("permanent webhook status = %q, want dead", status)
	}

	reclaimed, reclaimErr := repository.Claim(t.Context(), 1)
	if reclaimErr != nil {
		t.Fatalf("Claim(after permanent failure) error = %v", reclaimErr)
	}

	if len(reclaimed.Items) != 0 {
		t.Fatalf("Claim(after permanent failure) returned %#v, want no provider re-execution", reclaimed)
	}
}

func TestOutcomeUnknownRequiresManualReviewWithoutRetry(t *testing.T) {
	t.Parallel()

	pool := statedbtest.Open(t)

	repository, err := webhookinbox.NewRepository(pool, webhookinbox.TestInboxPolicy, quota.InboxDrawReconciler{})
	if err != nil {
		t.Fatal(err)
	}

	if admitErr := webhookinbox.AdmitTestMessage(t.Context(), t, repository, durableWebhook("draw-unknown")); admitErr != nil {
		t.Fatal(admitErr)
	}

	items, err := repository.Claim(t.Context(), 1)
	if err != nil || len(items.Items) != 1 {
		t.Fatalf("claims=%+v err=%v", items, err)
	}

	transition, err := repository.MarkRetry(t.Context(), items.Items[0], string(webhookinbox.JobOutcomeUnknown), time.Now(), 6)
	if err != nil || transition.DeadReason != webhookinbox.DeadReasonUnknown {
		t.Fatalf("transition=%+v err=%v", transition, err)
	}

	var status string

	if lookupErr := pool.Reader().QueryRowContext(t.Context(), "SELECT status FROM iris_webhook_inbox WHERE message_id='message:draw-unknown'").Scan(&status); lookupErr != nil || status != "manual_review" {
		t.Fatalf("status=%s err=%v", status, lookupErr)
	}

	reclaimed, err := repository.Claim(t.Context(), 1)
	if err != nil || len(reclaimed.Items) != 0 {
		t.Fatalf("unexpected replay=%+v err=%v", reclaimed, err)
	}
}
