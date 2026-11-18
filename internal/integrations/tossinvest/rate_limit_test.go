package tossinvest

import (
	"context"
	"net/http"
	"sync/atomic"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestRequestLimiterPacesCallsAndHonorsObservedCooldown(t *testing.T) {
	t.Parallel()

	now := time.Date(2026, time.August, 29, 12, 0, 0, 0, time.UTC)
	limiter := newRequestLimiter(5)

	limiter.now = func() time.Time { return now }

	waits := make([]time.Duration, 0, 2)

	limiter.wait = func(_ context.Context, duration time.Duration) error {
		waits = append(waits, duration)
		now = now.Add(duration)

		return nil
	}

	require.NoError(t, limiter.Wait(t.Context()))
	require.NoError(t, limiter.Wait(t.Context()))
	assert.Equal(t, []time.Duration{200 * time.Millisecond}, waits)

	header := http.Header{"X-Ratelimit-Remaining": {"0"}, "X-Ratelimit-Reset": {"2"}}
	limiter.Observe(http.StatusOK, header)
	require.NoError(t, limiter.Wait(t.Context()))
	assert.Equal(t, []time.Duration{200 * time.Millisecond, 2 * time.Second}, waits)
}

func TestRequestLimiterDoesNotAdvanceAfterCanceledWait(t *testing.T) {
	t.Parallel()

	limiter := newRequestLimiter(1)
	require.NoError(t, limiter.Wait(t.Context()))

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	require.ErrorIs(t, limiter.Wait(ctx), context.Canceled)
}

func TestRequestLimiterAppliesCooldownToAnAlreadyWaitingCall(t *testing.T) {
	t.Parallel()

	base := time.Date(2026, time.August, 29, 12, 0, 0, 0, time.UTC)

	var nowNanos atomic.Int64

	nowNanos.Store(base.UnixNano())

	limiter := newRequestLimiter(5)

	limiter.now = func() time.Time { return time.Unix(0, nowNanos.Load()) }

	waitStarted := make(chan struct{})
	releaseWait := make(chan struct{})
	waits := make([]time.Duration, 0, 2)

	limiter.wait = func(_ context.Context, duration time.Duration) error {
		waits = append(waits, duration)
		if len(waits) == 1 {
			close(waitStarted)
			<-releaseWait
		}

		nowNanos.Add(int64(duration))

		return nil
	}

	require.NoError(t, limiter.Wait(t.Context()))

	done := make(chan error, 1)

	go func() { done <- limiter.Wait(t.Context()) }()

	<-waitStarted
	limiter.Observe(http.StatusOK, http.Header{
		"X-Ratelimit-Remaining": {"0"},
		"X-Ratelimit-Reset":     {"2"},
	})
	close(releaseWait)

	require.NoError(t, <-done)
	assert.Equal(t, []time.Duration{200 * time.Millisecond, 1800 * time.Millisecond}, waits)
}

func TestRequestLimiterUsesOfficialGroupIntervals(t *testing.T) {
	t.Parallel()

	limiters := newRequestLimiters()
	assert.Equal(t, 200*time.Millisecond, limiterInterval(t, limiters, apiGroupStock))
	assert.Equal(t, time.Second, limiterInterval(t, limiters, apiGroupStockAll))
	assert.Equal(t, 333333334*time.Nanosecond, limiterInterval(t, limiters, apiGroupMarketInfo))
	assert.Equal(t, 66666667*time.Nanosecond, limiterInterval(t, limiters, apiGroupMarketData))
	assert.Equal(t, 50*time.Millisecond, limiterInterval(t, limiters, apiGroupMarketDataChart))
}

func limiterInterval(t *testing.T, limiters map[apiGroup]*requestLimiter, group apiGroup) time.Duration {
	t.Helper()

	limiter, ok := limiters[group]
	if !ok || limiter == nil {
		t.Fatalf("missing limiter for group %q", group)
	}

	return limiter.interval
}

func TestRequestLimiterPreservesOversizedCooldown(t *testing.T) {
	t.Parallel()

	for name, header := range map[string]http.Header{
		"retry_after":      {"Retry-After": {"9223372037"}},
		"rate_limit_reset": {"X-Ratelimit-Remaining": {"0"}, "X-Ratelimit-Reset": {"9223372037"}},
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			now := time.Date(2026, time.August, 29, 12, 0, 0, 0, time.UTC)
			limiter := newRequestLimiter(5)

			limiter.now = func() time.Time { return now }

			var waited time.Duration

			limiter.wait = func(_ context.Context, duration time.Duration) error {
				waited = duration
				return context.Canceled
			}
			limiter.Observe(http.StatusOK, header)
			require.ErrorIs(t, limiter.Wait(t.Context()), context.Canceled)
			assert.Equal(t, time.Duration(1<<63-1), waited)
		})
	}
}
