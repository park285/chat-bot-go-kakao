package openaicompat

import (
	"context"
	"errors"
	"testing"
	"testing/synctest"
	"time"
)

func newTestBreaker(failureThreshold, halfOpenMax uint32, openTimeout time.Duration) *responseBreaker {
	breaker := newResponseBreaker("test", &ClientOptions{
		BreakerEnabled:      true,
		BreakerInterval:     time.Minute,
		BreakerOpenTimeout:  openTimeout,
		BreakerFailureCount: failureThreshold,
		BreakerHalfOpenMax:  halfOpenMax,
	})
	if breaker == nil {
		panic("test response breaker is nil")
	}

	return breaker
}

func tripBreakerOpen(b *responseBreaker, failureThreshold uint32) {
	for range failureThreshold {
		probeToken, err := b.beforeExecute()
		if err != nil {
			continue
		}

		b.afterExecute(context.Background(), probeToken, errors.New("backend failure"))
	}
}

func TestCB06BreakerHalfOpenRecoversAfterExcludedProbe_b0e9f218(t *testing.T) {
	synctest.Test(t, func(t *testing.T) {
		b := newTestBreaker(1, 1, 50*time.Millisecond)

		tripBreakerOpen(b, 1)

		if b.state != responseBreakerStateOpen {
			t.Fatalf("state = %q, want open", b.state)
		}

		synctest.Sleep(50*time.Millisecond - time.Nanosecond)

		if _, err := b.beforeExecute(); !errors.Is(err, errResponseBreakerOpen) {
			t.Fatalf("probe before open timeout = %v, want open rejection", err)
		}

		synctest.Sleep(time.Nanosecond)

		probeToken, err := b.beforeExecute()
		if err != nil {
			t.Fatalf("half-open probe rejected: %v", err)
		}

		b.afterExecute(t.Context(), probeToken, context.DeadlineExceeded)

		nextToken, err := b.beforeExecute()
		if err != nil {
			t.Fatalf("breaker stuck after excluded probe released slot: %v", err)
		}

		b.afterExecute(t.Context(), nextToken, nil)

		if b.state != responseBreakerStateClosed {
			t.Fatalf("state = %q, want closed after successful probe", b.state)
		}
	})
}

func TestCB06BreakerHalfOpenTimeoutFallsBackToOpen_b0e9f218(t *testing.T) {
	synctest.Test(t, func(t *testing.T) {
		b := newTestBreaker(1, 1, 50*time.Millisecond)

		tripBreakerOpen(b, 1)

		synctest.Sleep(60 * time.Millisecond)

		if _, err := b.beforeExecute(); err != nil {
			t.Fatalf("first half-open probe rejected: %v", err)
		}

		b.mu.Lock()

		if b.state != responseBreakerStateHalfOpen || len(b.halfOpenPermits) != 1 {
			b.mu.Unlock()
			t.Fatalf("not in half-open after probe: state=%q halfOpen=%d", b.state, len(b.halfOpenPermits))
		}

		b.mu.Unlock()

		if _, err := b.beforeExecute(); err == nil {
			t.Fatal("second concurrent probe should be rejected while slot consumed")
		}

		synctest.Sleep(60 * time.Millisecond)

		if _, err := b.beforeExecute(); err == nil {
			t.Fatal("expected rejection on timeout transition back to open")
		}

		b.mu.Lock()

		state := b.state
		b.mu.Unlock()

		if state != responseBreakerStateOpen {
			t.Fatalf("state = %q, want open after half-open timeout", state)
		}

		synctest.Sleep(60 * time.Millisecond)

		if _, err := b.beforeExecute(); err != nil {
			t.Fatalf("breaker did not resume retry cycle: %v", err)
		}
	})
}
