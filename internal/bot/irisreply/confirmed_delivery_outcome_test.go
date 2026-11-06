package irisreply

import (
	jsonv2 "encoding/json/v2"
	"fmt"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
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

	for _, richText := range []bool{false, true} {
		for _, testCase := range cases {
			t.Run(fmt.Sprintf("%s/richtext=%t", testCase.name, richText), func(t *testing.T) {
				t.Parallel()

				server, requests := newDeliveryOutcomeServer(t, testCase.statusCode, testCase.duplicate, testCase.errorCode)
				defer server.Close()

				sender := NewSender(testutil.NewIrisClient(t, server, ""))
				outcome, err := sendConfirmedReply(t, sender, richText)

				require.NoError(t, err)
				require.Equal(t, testCase.want, outcome)
				require.Equal(t, int32(1), requests.Load(), "terminal admission outcome must not resend")
			})
		}
	}
}

func TestDeliveryOutcomeStringReturnsBoundedLabels(t *testing.T) {
	t.Parallel()

	tests := []struct {
		outcome DeliveryOutcome
		want    string
	}{
		{outcome: DeliveryUnknown, want: "unknown"},
		{outcome: DeliveryFresh, want: "fresh"},
		{outcome: DeliveryDuplicate, want: "duplicate"},
		{outcome: DeliveryConflict, want: "conflict"},
		{outcome: DeliveryOutcome(255), want: "unknown"},
	}

	for _, test := range tests {
		if got := test.outcome.String(); got != test.want {
			t.Errorf("DeliveryOutcome(%d).String() = %q, want %q", test.outcome, got, test.want)
		}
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
		// code가 없거나 계약 밖인 409는 재전송하지 않고 결과 불명으로 끝난다.
		{name: "unknown", statusCode: http.StatusConflict, code: "UNRECOGNIZED_CONFLICT", retryAttempts: 2, wantRequests: 1},
		{name: "missing", statusCode: http.StatusConflict, retryAttempts: 2, wantRequests: 1},
		{name: "known code under service unavailable", statusCode: http.StatusServiceUnavailable, code: iris.HTTPErrorCodeClientRequestIDPayloadMismatch, retryAttempts: 2, wantRequests: 2},
	}

	for _, richText := range []bool{false, true} {
		for _, testCase := range cases {
			t.Run(fmt.Sprintf("%s/richtext=%t", testCase.name, richText), func(t *testing.T) {
				t.Parallel()

				server, requests := newDeliveryOutcomeServer(t, testCase.statusCode, nil, testCase.code)
				defer server.Close()

				sender := NewSender(testutil.NewIrisClient(t, server, ""))

				sender.retry.maxAttempts = testCase.retryAttempts
				sender.retry.baseDelay = 0
				sender.retry.maxDelay = 0

				outcome, err := sendConfirmedReply(t, sender, richText)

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
}

func sendConfirmedReply(t *testing.T, sender *Sender, richText bool) (DeliveryOutcome, error) {
	t.Helper()

	if richText {
		command := confirmedReplyCommand()

		return sender.SendMarkdownReplyConfirmed(t.Context(), bottypes.MarkdownReplyCommand{
			RoomID: command.RoomID, Markdown: command.Message, ClientRequestID: command.ClientRequestID,
		})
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
	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		requests.Add(1)

		if statusCode >= http.StatusBadRequest {
			w.WriteHeader(statusCode)

			response := map[string]string{"message": "clientRequestId conflict"}

			if errorCode != "" {
				response["code"] = errorCode
			}

			if err := jsonv2.MarshalWrite(w, response); err != nil {
				t.Errorf("encode conflict response: %v", err)
			}

			return
		}

		w.WriteHeader(statusCode)

		if err := jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  string(iris.ReplyStatusHandoffCompleted),
			RequestID: "reply-request-1",
			Room:      captureTestRoomID,
			Type:      testReplyTypeText,
			Duplicate: duplicate,
		}); err != nil {
			t.Errorf("encode accepted response: %v", err)
		}
	})))

	return server, requests
}

func confirmedReplyCommand() bottypes.ReplyCommand {
	return bottypes.ReplyCommand{
		RoomID:          captureTestRoomID,
		Message:         "confirmed reply",
		ClientRequestID: "confirmed-reply-1",
	}
}
