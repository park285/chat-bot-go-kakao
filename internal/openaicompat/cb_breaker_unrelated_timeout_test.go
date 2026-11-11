package openaicompat

import (
	"context"
	"testing"
	"testing/synctest"
	"time"
)

func TestBreaker_UnrelatedTimeout_4ed67a8d(t *testing.T) {
	synctest.Test(t, func(t *testing.T) {
		b := newTestBreaker(1, 1, 50*time.Millisecond)

		tripBreakerOpen(b, 1)

		synctest.Sleep(60 * time.Millisecond)

		probeToken, err := b.beforeExecute()
		if err != nil {
			t.Fatalf("half-open probe rejected: %v", err)
		}

		if probeToken.permitID == 0 {
			t.Fatal("beforeExecute in half-open did not grant a probe token")
		}

		b.mu.Lock()

		occupied := len(b.halfOpenPermits)
		b.mu.Unlock()

		if occupied != 1 {
			t.Fatalf("half-open permits = %d, want 1 after probe acquired", occupied)
		}

		unrelatedToken, err := b.beforeExecute()
		if err == nil {
			t.Fatal("second concurrent probe should be rejected while the single slot is held")
		}

		if unrelatedToken.permitID != 0 {
			t.Fatal("rejected request must not hold a probe token")
		}

		b.afterExecute(t.Context(), unrelatedToken, context.DeadlineExceeded)

		b.mu.Lock()

		after := len(b.halfOpenPermits)
		b.mu.Unlock()

		if after != 1 {
			t.Fatalf("half-open permits = %d after unrelated timeout, want 1 (probe slot must not be released by a non-probe request)", after)
		}

		b.afterExecute(t.Context(), probeToken, context.DeadlineExceeded)

		b.mu.Lock()

		released := len(b.halfOpenPermits)
		b.mu.Unlock()

		if released != 0 {
			t.Fatalf("half-open permits = %d after probe holder timeout, want 0 (probe holder must release its own slot)", released)
		}
	})
}
