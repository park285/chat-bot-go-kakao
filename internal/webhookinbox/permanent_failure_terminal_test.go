package webhookinbox_test

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/webhookinbox"
)

func TestPermanentFailureRowCannotBeClaimedAgain(t *testing.T) {
	pool := newWebhookInboxTestPool(t)
	repository := webhookinbox.NewRepository(pool)

	if err := repository.Admit(t.Context(), durableWebhook("terminal-timeout-test")); err != nil {
		t.Fatalf("Admit() error = %v", err)
	}

	items, err := repository.Claim(t.Context(), 1)
	if err != nil {
		t.Fatalf("Claim() error = %v", err)
	}
	if len(items) != 1 {
		t.Fatalf("Claim() item count = %d, want 1", len(items))
	}

	if err := repository.MarkRetry(
		t.Context(),
		items[0],
		string(webhookinbox.JobOutcomePermanentFailure),
		time.Now().UTC(),
		6,
	); err != nil {
		t.Fatalf("MarkRetry(permanent) error = %v", err)
	}

	var status string
	if err := pool.QueryRow(
		t.Context(),
		"SELECT status FROM webhook_inbox WHERE message_id = 'message:terminal-timeout-test'",
	).Scan(&status); err != nil {
		t.Fatalf("load permanent webhook status: %v", err)
	}
	if status != "dead" {
		t.Fatalf("permanent webhook status = %q, want dead", status)
	}

	reclaimed, err := repository.Claim(t.Context(), 1)
	if err != nil {
		t.Fatalf("Claim(after permanent failure) error = %v", err)
	}
	if len(reclaimed) != 0 {
		t.Fatalf("Claim(after permanent failure) returned %#v, want no provider re-execution", reclaimed)
	}
}
