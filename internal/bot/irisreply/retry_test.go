package irisreply

import (
	"context"
	"fmt"
	"net/http"
	"sync/atomic"
	"testing"

	iris "github.com/park285/iris-client-go/iris"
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

func TestConfirmAcceptedDelivery_AuthFailureDoesNotRetry(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{
		sendAccepted: &iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "queued",
			RequestID: "req-auth",
			Room:      captureTestRoomID,
			Type:      "text",
		},
		statusErr: fmt.Errorf("poll failed: %w", &iris.HTTPError{StatusCode: http.StatusUnauthorized, URL: "x"}),
	}
	sender := newFastRetryIrisReplySender(fake)

	err := sender.SendReply(t.Context(), bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello})

	require.Error(t, err)
	require.ErrorIs(t, err, iris.ErrAuthFailed)
	require.Len(t, fake.sentMessages, 1, "auth failure while polling must not retry send")
	require.Equal(t, []string{"req-auth"}, fake.statusRequests)
	require.NotContains(t, err.Error(), "confirm iris message delivery")
}
