package cliproxy

import (
	"context"
	"errors"
	"fmt"
	"net/url"
	"testing"
	"time"
)

func TestBreakerCountsProviderAvailabilityFailuresButNotCallerCancellation(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name      string
		ctx       func() context.Context
		err       error
		wantState responseBreakerState
	}{
		{
			name:      "transport",
			ctx:       t.Context,
			err:       errors.New("connection reset"),
			wantState: responseBreakerStateOpen,
		},
		{
			name: "provider timeout",
			ctx:  t.Context,
			err: fmt.Errorf("provider request: %w", &url.Error{
				Op:  "POST",
				URL: "https://provider.invalid/responses",
				Err: context.DeadlineExceeded,
			}),
			wantState: responseBreakerStateOpen,
		},
		{
			name:      "retryable 503",
			ctx:       t.Context,
			err:       fmt.Errorf("provider status %d", 503),
			wantState: responseBreakerStateOpen,
		},
		{
			name: "caller cancellation",
			ctx: func() context.Context {
				ctx, cancel := context.WithCancel(t.Context())
				cancel()

				return ctx
			},
			err:       context.Canceled,
			wantState: responseBreakerStateClosed,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			breaker := newTestBreaker(1, 1, time.Second)

			_, err := executeWithBreaker(tt.ctx(), breaker, func() (struct{}, error) {
				return struct{}{}, tt.err
			})
			if err == nil {
				t.Fatal("executeWithBreaker() error = nil")
			}

			breaker.mu.Lock()

			state := breaker.state
			breaker.mu.Unlock()

			if state != tt.wantState {
				t.Fatalf("state = %q, want %q", state, tt.wantState)
			}
		})
	}
}

func TestBreakerOldGenerationTimeoutCannotReleaseCurrentPermit(t *testing.T) {
	t.Parallel()

	breaker := newTestBreaker(1, 1, time.Second)
	tripBreakerOpen(breaker, 1)
	expireBreakerOpenCycle(breaker)

	oldToken, err := breaker.beforeExecute()
	if err != nil {
		t.Fatalf("old half-open probe: %v", err)
	}

	oldGeneration := oldToken.generation

	breaker.mu.Lock()

	breaker.halfOpenedAt = time.Now().UTC().Add(-2 * breaker.openTimeout)
	breaker.mu.Unlock()

	if _, nextErr := breaker.beforeExecute(); !errors.Is(nextErr, errResponseBreakerOpen) {
		t.Fatalf("expire old half-open cycle error = %v", nextErr)
	}

	expireBreakerOpenCycle(breaker)

	currentToken, err := breaker.beforeExecute()
	if err != nil {
		t.Fatalf("current half-open probe: %v", err)
	}

	if currentToken.generation == oldGeneration {
		t.Fatalf("generation did not advance: old=%d current=%d", oldGeneration, currentToken.generation)
	}

	breaker.afterExecute(t.Context(), oldToken, context.DeadlineExceeded)

	breaker.mu.Lock()

	requestsAfterOldTimeout := breaker.halfOpenRequests
	_, currentOutstanding := breaker.halfOpenPermits[currentToken.permitID]
	breaker.mu.Unlock()

	if requestsAfterOldTimeout != 1 || !currentOutstanding {
		t.Fatalf(
			"old timeout changed current permit: requests=%d outstanding=%t",
			requestsAfterOldTimeout,
			currentOutstanding,
		)
	}

	breaker.afterExecute(t.Context(), currentToken, context.DeadlineExceeded)
	breaker.mu.Lock()

	requestsAfterOwnerRelease := breaker.halfOpenRequests
	breaker.mu.Unlock()

	if requestsAfterOwnerRelease != 0 {
		t.Fatalf("current permit release left %d requests", requestsAfterOwnerRelease)
	}
}

func expireBreakerOpenCycle(breaker *responseBreaker) {
	breaker.mu.Lock()

	breaker.openedAt = time.Now().UTC().Add(-2 * breaker.openTimeout)
	breaker.mu.Unlock()
}
