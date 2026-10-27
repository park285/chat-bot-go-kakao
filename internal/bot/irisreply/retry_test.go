package irisreply

import (
	"context"
	"fmt"
	"net/http"
	"sync/atomic"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v4/iris"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestWithTransientReplyRetry_RetriesOnIrisErrRetryable(t *testing.T) {
	t.Parallel()

	var attempts atomic.Int32

	sender := newFastRetryIrisReplySender(&fakeIrisClient{})

	err := sender.withTransientReplyRetry(t.Context(), func(context.Context) error {
		attempts.Add(1)

		return fmt.Errorf("wrap: %w", &iris.HTTPError{StatusCode: http.StatusServiceUnavailable, URL: "x"})
	})

	require.Error(t, err)
	require.GreaterOrEqual(t, attempts.Load(), int32(2), "expected retry on ErrRetryable")
}

func TestWithTransientReplyRetry_DoesNotRetryOnIrisErrAuthFailed(t *testing.T) {
	t.Parallel()

	var attempts atomic.Int32

	sender := newFastRetryIrisReplySender(&fakeIrisClient{})

	err := sender.withTransientReplyRetry(t.Context(), func(context.Context) error {
		attempts.Add(1)

		return fmt.Errorf("wrap: %w", &iris.HTTPError{StatusCode: http.StatusUnauthorized, URL: "x"})
	})

	require.Error(t, err)
	require.ErrorIs(t, err, iris.ErrAuthFailed)
	require.Equal(t, int32(1), attempts.Load(), "401 must not retry")
}

func TestWithTransientReplyRetry_DoesNotRetryOnIrisErrPermanent(t *testing.T) {
	t.Parallel()

	var attempts atomic.Int32

	sender := newFastRetryIrisReplySender(&fakeIrisClient{})

	err := sender.withTransientReplyRetry(t.Context(), func(context.Context) error {
		attempts.Add(1)

		return fmt.Errorf("wrap: %w", &iris.HTTPError{StatusCode: http.StatusBadRequest, URL: "x"})
	})

	require.Error(t, err)
	require.ErrorIs(t, err, iris.ErrPermanent)
	require.Equal(t, int32(1), attempts.Load(), "400 must not retry")
}

func TestWithTransientReplyRetry_DoesNotRetryCodelessConflict(t *testing.T) {
	t.Parallel()

	var attempts atomic.Int32

	sender := newFastRetryIrisReplySender(&fakeIrisClient{})

	err := sender.withTransientReplyRetry(t.Context(), func(context.Context) error {
		if attempts.Add(1) == 1 {
			return fmt.Errorf("wrap: %w", &iris.HTTPError{StatusCode: http.StatusConflict, URL: "x"})
		}

		return nil
	})

	require.Error(t, err)
	require.Equal(t, int32(1), attempts.Load(), "code-less 409 must end without resending")
}

func TestWithTransientReplyRetry_UsesHTTPRetryAfterDelayWhenLonger(t *testing.T) {
	t.Parallel()

	for _, statusCode := range []int{http.StatusTooManyRequests, http.StatusServiceUnavailable} {
		t.Run(http.StatusText(statusCode), func(t *testing.T) {
			t.Parallel()

			delays := make([]time.Duration, 0, 1)
			sender := NewSender(&fakeIrisClient{})

			sender.retry = retryPolicy{
				maxAttempts: 2,
				baseDelay:   200 * time.Millisecond,
				maxDelay:    5 * time.Second,
				sleep: func(_ context.Context, delay time.Duration) bool {
					delays = append(delays, delay)

					return true
				},
			}

			attempts := 0
			err := sender.withTransientReplyRetry(t.Context(), func(context.Context) error {
				attempts++
				if attempts == 1 {
					return fmt.Errorf("wrap: %w", &iris.HTTPError{
						StatusCode: statusCode,
						URL:        "x",
						RetryAfter: 2 * time.Second,
					})
				}

				return nil
			})

			require.NoError(t, err)
			require.Equal(t, []time.Duration{2 * time.Second}, delays)
		})
	}
}

func TestWithTransientReplyRetry_KeepsPolicyDelayWhenHTTPRetryAfterIsShorter(t *testing.T) {
	t.Parallel()

	delays := make([]time.Duration, 0, 1)
	sender := NewSender(&fakeIrisClient{})

	sender.retry = retryPolicy{
		maxAttempts: 2,
		baseDelay:   200 * time.Millisecond,
		maxDelay:    5 * time.Second,
		sleep: func(_ context.Context, delay time.Duration) bool {
			delays = append(delays, delay)

			return true
		},
	}

	attempts := 0
	err := sender.withTransientReplyRetry(t.Context(), func(context.Context) error {
		attempts++
		if attempts == 1 {
			return fmt.Errorf("wrap: %w", &iris.HTTPError{
				StatusCode: http.StatusTooManyRequests,
				URL:        "x",
				RetryAfter: 50 * time.Millisecond,
			})
		}

		return nil
	})

	require.NoError(t, err)
	require.Equal(t, []time.Duration{200 * time.Millisecond}, delays)
}

func TestWithTransientReplyRetry_CapsHTTPRetryAfterDelayAtPolicyMax(t *testing.T) {
	t.Parallel()

	delays := make([]time.Duration, 0, 1)
	sender := NewSender(&fakeIrisClient{})

	sender.retry = retryPolicy{
		maxAttempts: 2,
		baseDelay:   200 * time.Millisecond,
		maxDelay:    time.Second,
		sleep: func(_ context.Context, delay time.Duration) bool {
			delays = append(delays, delay)

			return true
		},
	}

	attempts := 0
	err := sender.withTransientReplyRetry(t.Context(), func(context.Context) error {
		attempts++
		if attempts == 1 {
			return fmt.Errorf("wrap: %w", &iris.HTTPError{
				StatusCode: http.StatusServiceUnavailable,
				URL:        "x",
				RetryAfter: 2 * time.Second,
			})
		}

		return nil
	})

	require.NoError(t, err)
	require.Equal(t, []time.Duration{time.Second}, delays)
}

func TestIsRetryableReplyError_UnrecoverableConflictCodesDoNotRetry(t *testing.T) {
	t.Parallel()

	for _, code := range []string{
		iris.HTTPErrorCodeClientRequestIDFailed,
		iris.HTTPErrorCodeClientRequestIDPayloadMismatch,
		iris.HTTPErrorCodeClientRequestIDOutcomeUnknown,
		iris.HTTPErrorCodeClientRequestIDAlreadyExists,
	} {
		err := fmt.Errorf("wrap: %w", sdkCodedHTTPError(t, http.StatusConflict, code))
		require.False(t, isRetryableReplyError(err), "coded 409 %s must fail fast", code)
	}
}

func TestIsRetryableReplyError_CodelessConflictDoesNotRetry(t *testing.T) {
	t.Parallel()

	err := fmt.Errorf("wrap: %w", &iris.HTTPError{StatusCode: http.StatusConflict})
	require.False(t, isRetryableReplyError(err), "code-less 409 lost its code and must end as outcome unknown")
}

func TestConfirmAcceptedDelivery_AuthFailureDoesNotRetry(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{
		sendAccepted: &iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "queued",
			RequestID: "req-auth",
			Room:      captureTestRoomID,
			Type:      testReplyTypeText,
		},
		statusErr: fmt.Errorf("poll failed: %w", &iris.HTTPError{StatusCode: http.StatusUnauthorized, URL: "x"}),
	}
	sender := newFastRetryIrisReplySender(fake)

	_, err := sender.SendReplyConfirmed(t.Context(), bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello, ClientRequestID: testReplyClientRequestID})

	require.Error(t, err)
	require.ErrorIs(t, err, iris.ErrAuthFailed)
	require.Len(t, fake.sentMessages, 1, "auth failure while polling must not retry send")
	require.Equal(t, []string{"req-auth"}, fake.statusRequests)
	require.NotContains(t, err.Error(), "confirm iris message delivery")
}

func TestRetryPreservesAttemptErrorWhenCanceledDuringDelay(t *testing.T) {
	ctx, cancel := context.WithCancel(t.Context())
	attemptErr := &iris.HTTPError{StatusCode: http.StatusServiceUnavailable}
	err := retryTransient(ctx, retryPolicy{
		maxAttempts: 2, baseDelay: time.Millisecond, maxDelay: time.Millisecond,
		sleep: func(context.Context, time.Duration) bool {
			cancel()

			return false
		},
	}, func(context.Context) error { return attemptErr })
	require.ErrorIs(t, err, context.Canceled)
	require.ErrorIs(t, err, attemptErr)
}
