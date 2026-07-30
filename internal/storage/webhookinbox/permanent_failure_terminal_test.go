package webhookinbox_test

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func TestPermanentFailureRowCannotBeClaimedAgain(t *testing.T) {
	pool := newWebhookInboxTestPool(t)
	repository := webhookinbox.NewRepository(pool)

	if err := repository.Admit(t.Context(), durableWebhook("terminal-timeout-test")); err != nil {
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

	if queryErr := pool.QueryRow(
		t.Context(),
		"SELECT status FROM webhook_inbox WHERE message_id = 'message:terminal-timeout-test'",
	).Scan(&status); queryErr != nil {
		t.Fatalf("load permanent webhook status: %v", queryErr)
	}

	if status != "dead" {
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
