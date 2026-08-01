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
		errorCode  string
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
			errorCode:  iris.HTTPErrorCodeClientRequestIDPayloadMismatch,
			want:       DeliveryConflict,
		},
	}

	for _, replyKind := range []string{testReplyTypeText, replyKindMarkdown} {
		for _, testCase := range cases {
			t.Run(replyKind+"/"+testCase.name, func(t *testing.T) {
				t.Parallel()

				server, requests := newDeliveryOutcomeServer(t, testCase.statusCode, testCase.duplicate, testCase.errorCode)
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

			server, requests := newDeliveryOutcomeServer(t, http.StatusConflict, nil, "")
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

func TestConfirmedReplyRecognizesOnlyValidatedClientRequestIDConflictCodes(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name          string
		statusCode    int
		code          string
		wantConflict  bool
		retryAttempts int
		wantRequests  int32
	}{
		{name: "payload mismatch", statusCode: http.StatusConflict, code: iris.HTTPErrorCodeClientRequestIDPayloadMismatch, wantConflict: true, retryAttempts: 1, wantRequests: 1},
		// FAILED는 pre-handoff 실패라 재발급 사다리를 다 쓴 뒤에야 terminal로 종결한다.
		{name: "failed", statusCode: http.StatusConflict, code: iris.HTTPErrorCodeClientRequestIDFailed, wantConflict: true, retryAttempts: 1, wantRequests: 3},
		{name: "outcome unknown", statusCode: http.StatusConflict, code: iris.HTTPErrorCodeClientRequestIDOutcomeUnknown, wantConflict: true, retryAttempts: 1, wantRequests: 1},
		{name: "already exists", statusCode: http.StatusConflict, code: iris.HTTPErrorCodeClientRequestIDAlreadyExists, wantConflict: true, retryAttempts: 1, wantRequests: 1},
		{name: "unknown", statusCode: http.StatusConflict, code: "UNRECOGNIZED_CONFLICT", retryAttempts: 2, wantRequests: 2},
		{name: "missing", statusCode: http.StatusConflict, retryAttempts: 2, wantRequests: 2},
		{name: "known code under service unavailable", statusCode: http.StatusServiceUnavailable, code: iris.HTTPErrorCodeClientRequestIDPayloadMismatch, retryAttempts: 2, wantRequests: 2},
	}

	for _, testCase := range cases {
		t.Run(testCase.name, func(t *testing.T) {
			t.Parallel()

			server, requests := newDeliveryOutcomeServer(t, testCase.statusCode, nil, testCase.code)
			defer server.Close()

			sender := NewSender(iris.NewH2CClient(server.URL, "", iris.WithTransport("http1")))

			sender.retry.maxAttempts = testCase.retryAttempts
			sender.retry.baseDelay = 0
			sender.retry.maxDelay = 0

			outcome, err := sender.SendReplyConfirmed(t.Context(), confirmedReplyCommand())

			if testCase.wantConflict {
				require.NoError(t, err)
				require.Equal(t, DeliveryConflict, outcome)
			} else {
				require.Error(t, err)
				require.Equal(t, DeliveryUnknown, outcome)
			}

			require.Equal(t, testCase.wantRequests, requests.Load())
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
	errorCode string,
) (*httptest.Server, *atomic.Int32) {
	t.Helper()

	requests := &atomic.Int32{}
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		requests.Add(1)

		if statusCode >= http.StatusBadRequest {
			w.WriteHeader(statusCode)

			response := map[string]string{"message": "clientRequestId conflict"}

			if errorCode != "" {
				response["code"] = errorCode
			}

			if err := json.NewEncoder(w).Encode(response); err != nil {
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
