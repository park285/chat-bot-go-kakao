package irisreply

import (
	"encoding/json"
	"fmt"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"

	iris "github.com/park285/iris-client-go/iris"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestConfirmedReplyMethodsReportIrisAdmissionOutcome(t *testing.T) {
	t.Parallel()

	duplicate := true
	cases := []struct {
		name       string
		statusCode int
		duplicate  *bool
		want       DeliveryOutcome
	}{
		{
			name:       "fresh acceptance",
			statusCode: http.StatusAccepted,
			want:       DeliveryFresh,
		},
		{
			name:       "duplicate acceptance",
			statusCode: http.StatusAccepted,
			duplicate:  &duplicate,
			want:       DeliveryDuplicate,
		},
		{
			name:       "different payload already admitted",
			statusCode: http.StatusConflict,
			want:       DeliveryConflict,
		},
	}

	for _, replyKind := range []string{testReplyTypeText, replyKindMarkdown} {
		for _, testCase := range cases {
			t.Run(replyKind+"/"+testCase.name, func(t *testing.T) {
				t.Parallel()

				server, requests := newDeliveryOutcomeServer(t, testCase.statusCode, testCase.duplicate)
				defer server.Close()

				sender := NewSender(iris.NewH2CClient(server.URL, "", iris.WithTransport("http1")))
				outcome, err := sendConfirmedReply(t, sender, replyKind)

				require.NoError(t, err)
				require.Equal(t, testCase.want, outcome)
				require.Equal(t, int32(1), requests.Load(), "terminal admission outcome must not resend")
			})
		}
	}
}

func TestLegacyReplyMethodsStillReturnConflictError(t *testing.T) {
	t.Parallel()

	for _, replyKind := range []string{testReplyTypeText, replyKindMarkdown} {
		t.Run(replyKind, func(t *testing.T) {
			t.Parallel()

			server, requests := newDeliveryOutcomeServer(t, http.StatusConflict, nil)
			defer server.Close()

			sender := NewSender(iris.NewH2CClient(server.URL, "", iris.WithTransport("http1")))

			sender.retry.maxAttempts = 1

			var err error

			if replyKind == replyKindMarkdown {
				err = sender.SendMarkdownReply(t.Context(), confirmedMarkdownCommand())
			} else {
				err = sender.SendReply(t.Context(), confirmedReplyCommand())
			}

			require.Error(t, err)

			var httpErr *iris.HTTPError

			require.ErrorAs(t, err, &httpErr)
			require.Equal(t, http.StatusConflict, httpErr.StatusCode)
			require.Equal(t, int32(1), requests.Load())
		})
	}
}

func sendConfirmedReply(t *testing.T, sender *Sender, replyKind string) (DeliveryOutcome, error) {
	t.Helper()

	if replyKind == replyKindMarkdown {
		outcome, err := sender.SendMarkdownReplyConfirmed(t.Context(), confirmedMarkdownCommand())
		if err != nil {
			return DeliveryUnknown, fmt.Errorf("send confirmed markdown test reply: %w", err)
		}

		return outcome, nil
	}

	outcome, err := sender.SendReplyConfirmed(t.Context(), confirmedReplyCommand())
	if err != nil {
		return DeliveryUnknown, fmt.Errorf("send confirmed text test reply: %w", err)
	}

	return outcome, nil
}

func newDeliveryOutcomeServer(
	t *testing.T,
	statusCode int,
	duplicate *bool,
) (*httptest.Server, *atomic.Int32) {
	t.Helper()

	requests := &atomic.Int32{}
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		requests.Add(1)

		if statusCode == http.StatusConflict {
			w.WriteHeader(http.StatusConflict)

			if err := json.NewEncoder(w).Encode(map[string]string{
				"message": "clientRequestId already exists with different payload",
			}); err != nil {
				t.Errorf("encode conflict response: %v", err)
			}

			return
		}

		w.WriteHeader(statusCode)

		if err := json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "sent",
			RequestID: "reply-request-1",
			Room:      captureTestRoomID,
			Type:      testReplyTypeText,
			Duplicate: duplicate,
		}); err != nil {
			t.Errorf("encode accepted response: %v", err)
		}
	}))

	return server, requests
}

func confirmedReplyCommand() bottypes.ReplyCommand {
	return bottypes.ReplyCommand{
		RoomID:          captureTestRoomID,
		Message:         "confirmed reply",
		ClientRequestID: "confirmed-reply-1",
	}
}

func confirmedMarkdownCommand() bottypes.MarkdownReplyCommand {
	return bottypes.MarkdownReplyCommand{
		RoomID:          captureTestRoomID,
		Markdown:        "**confirmed reply**",
		ClientRequestID: "confirmed-markdown-1",
	}
}
