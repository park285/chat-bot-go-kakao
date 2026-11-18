package irisreply

import (
	jsonv2 "encoding/json/v2"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestConfirmedReplyRejectsUnrelatedStatusReceipt(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		name      string
		requestID string
	}{
		{name: "missing identity"},
		{name: "different identity", requestID: "another-request"},
	} {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			var admissions, statusReads atomic.Int32

			server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
				switch r.URL.Path {
				case iris.PathReply:
					admissions.Add(1)
					w.WriteHeader(http.StatusAccepted)

					err := jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
						Success: true, Delivery: testImageDeliveryQueued, RequestID: "expected-request", Room: captureTestRoomID, Type: testReplyTypeText,
					})
					assert.NoError(t, err)
				case iris.PathReplyStatus + "/expected-request":
					statusReads.Add(1)

					err := jsonv2.MarshalWrite(w, iris.ReplyStatusSnapshot{RequestID: test.requestID, State: "handoff_completed"})
					assert.NoError(t, err)
				default:
					http.NotFound(w, r)
				}
			})))
			defer server.Close()

			sender := NewSender(testutil.NewIrisClient(t, server, ""))
			outcome, err := sender.SendReplyConfirmed(t.Context(), confirmedReplyCommand())

			require.Error(t, err)
			require.Equal(t, DeliveryUnknown, outcome)
			require.EqualValues(t, 1, admissions.Load())
			require.EqualValues(t, 1, statusReads.Load())
		})
	}
}
