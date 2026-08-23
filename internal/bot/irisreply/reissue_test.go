package irisreply

import (
	jsonv2 "encoding/json/v2"
	"io"
	"net/http"
	"net/http/httptest"
	"sync"
	"testing"

	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type reissueResponse struct {
	statusCode int
	code       string
	duplicate  bool
}

type reissueRequest struct {
	clientRequestID string
	room            string
	data            string
	replyType       string
	payload         []byte
}

type reissueRecorder struct {
	mu       sync.Mutex
	requests []reissueRequest
}

func (r *reissueRecorder) record(request reissueRequest) {
	r.mu.Lock()
	defer r.mu.Unlock()

	r.requests = append(r.requests, request)
}

func (r *reissueRecorder) snapshot() []reissueRequest {
	r.mu.Lock()
	defer r.mu.Unlock()

	return append([]reissueRequest(nil), r.requests...)
}

func (r *reissueRecorder) clientRequestIDs() []string {
	requests := r.snapshot()
	ids := make([]string, 0, len(requests))

	for _, request := range requests {
		ids = append(ids, request.clientRequestID)
	}

	return ids
}

func newReissueTextServer(
	t *testing.T,
	respond func(clientRequestID string) reissueResponse,
) (*httptest.Server, *reissueRecorder) {
	t.Helper()

	recorder := &reissueRecorder{}
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body, err := io.ReadAll(r.Body)
		if err != nil {
			t.Errorf("read reply request body: %v", err)

			return
		}

		var request iris.ReplyRequest

		if decodeErr := jsonv2.Unmarshal(body, &request); decodeErr != nil {
			t.Errorf("decode reply request body: %v", decodeErr)

			return
		}

		clientRequestID := ""

		if request.ClientRequestID != nil {
			clientRequestID = *request.ClientRequestID
		}

		recorder.record(reissueRequest{
			clientRequestID: clientRequestID,
			room:            request.Room,
			data:            request.Data,
			replyType:       request.Type,
		})
		writeReissueResponse(t, w, respond(clientRequestID))
	}))

	return server, recorder
}

func writeReissueResponse(t *testing.T, w http.ResponseWriter, response reissueResponse) {
	t.Helper()

	if response.statusCode >= http.StatusBadRequest {
		w.WriteHeader(response.statusCode)

		payload := map[string]string{"message": "clientRequestId conflict"}

		if response.code != "" {
			payload["code"] = response.code
		}

		if err := jsonv2.MarshalWrite(w, payload); err != nil {
			t.Errorf("encode conflict response: %v", err)
		}

		return
	}

	accepted := iris.ReplyAcceptedResponse{
		Success:   true,
		Delivery:  testFileDeliverySent,
		RequestID: "reply-request-1",
		Room:      captureTestRoomID,
		Type:      testReplyTypeText,
	}

	if response.duplicate {
		duplicate := true

		accepted.Duplicate = &duplicate
	}

	w.WriteHeader(http.StatusAccepted)

	if err := jsonv2.MarshalWrite(w, accepted); err != nil {
		t.Errorf("encode accepted response: %v", err)
	}
}

func respondConflict(failed map[string]string, duplicate map[string]bool) func(string) reissueResponse {
	return func(clientRequestID string) reissueResponse {
		if code, ok := failed[clientRequestID]; ok {
			return reissueResponse{statusCode: http.StatusConflict, code: code}
		}

		return reissueResponse{statusCode: http.StatusAccepted, duplicate: duplicate[clientRequestID]}
	}
}

func TestPreHandoffConflictReissuesClientRequestIDWithSamePayload(t *testing.T) {
	t.Parallel()

	base := confirmedReplyCommand().ClientRequestID
	failed := iris.HTTPErrorCodeClientRequestIDFailed

	cases := []struct {
		name        string
		failed      map[string]string
		duplicate   map[string]bool
		wantOutcome DeliveryOutcome
		wantIDs     []string
	}{
		{
			name:        "first reissue accepted",
			failed:      map[string]string{base: failed},
			wantOutcome: DeliveryFresh,
			wantIDs:     []string{base, base + ":r1"},
		},
		{
			name:        "second reissue accepted",
			failed:      map[string]string{base: failed, base + ":r1": failed},
			wantOutcome: DeliveryFresh,
			wantIDs:     []string{base, base + ":r1", base + ":r2"},
		},
		{
			name: "generations exhausted stays terminal conflict",
			failed: map[string]string{
				base:            failed,
				base + ":r1":    failed,
				base + ":r2":    failed,
				base + ":r3":    failed,
				base + ":r1:r1": failed,
				base + ":r2:r1": failed,
			},
			wantOutcome: DeliveryConflict,
			wantIDs:     []string{base, base + ":r1", base + ":r2"},
		},
		{
			name:        "reissued generation already admitted by earlier replay",
			failed:      map[string]string{base: failed},
			duplicate:   map[string]bool{base + ":r1": true},
			wantOutcome: DeliveryDuplicate,
			wantIDs:     []string{base, base + ":r1"},
		},
	}

	for _, testCase := range cases {
		t.Run(testCase.name, func(t *testing.T) {
			t.Parallel()

			server, recorder := newReissueTextServer(t, respondConflict(testCase.failed, testCase.duplicate))
			defer server.Close()

			sender := NewSender(iris.NewH2CClient(server.URL, "", iris.WithTransport("http1")))

			sender.retry.maxAttempts = 1

			outcome, err := sender.SendReplyConfirmed(t.Context(), confirmedReplyCommand())

			require.NoError(t, err)
			require.Equal(t, testCase.wantOutcome, outcome)
			require.Equal(t, testCase.wantIDs, recorder.clientRequestIDs())
			requireStableReissuePayload(t, recorder.snapshot(), confirmedReplyCommand())
		})
	}
}

func requireStableReissuePayload(t *testing.T, requests []reissueRequest, command bottypes.ReplyCommand) {
	t.Helper()

	require.NotEmpty(t, requests)

	for _, request := range requests {
		require.Equal(t, command.RoomID, request.room)
		require.Equal(t, command.Message, request.data)
		require.Equal(t, requests[0].replyType, request.replyType)
	}
}

func TestReissuedClientRequestIDKeepsNonPreHandoffConflictsTerminal(t *testing.T) {
	t.Parallel()

	base := confirmedReplyCommand().ClientRequestID

	for _, code := range []string{
		iris.HTTPErrorCodeClientRequestIDAlreadyExists,
		iris.HTTPErrorCodeClientRequestIDOutcomeUnknown,
		iris.HTTPErrorCodeClientRequestIDPayloadMismatch,
	} {
		t.Run(code, func(t *testing.T) {
			t.Parallel()

			server, recorder := newReissueTextServer(t, respondConflict(map[string]string{
				base:         iris.HTTPErrorCodeClientRequestIDFailed,
				base + ":r1": code,
			}, nil))
			defer server.Close()

			sender := NewSender(iris.NewH2CClient(server.URL, "", iris.WithTransport("http1")))

			sender.retry.maxAttempts = 1

			outcome, err := sender.SendReplyConfirmed(t.Context(), confirmedReplyCommand())

			require.NoError(t, err)
			require.Equal(t, DeliveryConflict, outcome)
			require.Equal(t, []string{base, base + ":r1"}, recorder.clientRequestIDs())
		})
	}
}

func TestMarkdownAndLegacyTextRepliesShareClientRequestIDReissue(t *testing.T) {
	t.Parallel()

	t.Run("markdown confirmed", func(t *testing.T) {
		t.Parallel()

		base := confirmedMarkdownCommand().ClientRequestID
		server, recorder := newReissueTextServer(t, respondConflict(map[string]string{
			base: iris.HTTPErrorCodeClientRequestIDFailed,
		}, nil))

		defer server.Close()

		sender := NewSender(iris.NewH2CClient(server.URL, "", iris.WithTransport("http1")))

		sender.retry.maxAttempts = 1

		outcome, err := sender.SendMarkdownReplyConfirmed(t.Context(), confirmedMarkdownCommand())

		require.NoError(t, err)
		require.Equal(t, DeliveryFresh, outcome)
		require.Equal(t, []string{base, base + ":r1"}, recorder.clientRequestIDs())
	})

	t.Run("legacy text", func(t *testing.T) {
		t.Parallel()

		base := confirmedReplyCommand().ClientRequestID
		server, recorder := newReissueTextServer(t, respondConflict(map[string]string{
			base: iris.HTTPErrorCodeClientRequestIDFailed,
		}, nil))

		defer server.Close()

		sender := NewSender(iris.NewH2CClient(server.URL, "", iris.WithTransport("http1")))

		sender.retry.maxAttempts = 1

		outcome, err := sender.SendReplyConfirmed(t.Context(), confirmedReplyCommand())
		require.NoError(t, err)
		require.Equal(t, DeliveryFresh, outcome)
		require.Equal(t, []string{base, base + ":r1"}, recorder.clientRequestIDs())
	})
}
