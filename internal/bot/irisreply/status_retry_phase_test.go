package irisreply

import (
	"context"
	jsonv2 "encoding/json/v2"
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestConfirmedDeliveryStatusRetryKeepsAcceptedRequest(t *testing.T) {
	t.Parallel()

	for _, kind := range []string{"text", "file", "image", "image_multiple"} {
		for _, test := range []struct {
			failure   string
			wantReads int32
			wantError bool
		}{
			{failure: "unavailable", wantReads: 2},
			{failure: "timeout", wantReads: 2},
			{failure: "terminal failure", wantReads: 1, wantError: true},
			{failure: "uncertain receipt", wantReads: 1, wantError: true},
			{failure: "different identity", wantReads: 1, wantError: true},
			{failure: "persistent unavailable", wantReads: 2, wantError: true},
		} {
			t.Run(kind+"/"+test.failure, func(t *testing.T) {
				t.Parallel()

				server, admissions, statusReads := statusRetryPhaseServer(t, kind, test.failure)
				defer server.Close()

				client := testutil.NewIrisClient(t, server, "", iris.WithReplyRetry(1), iris.WithHTTPClient(&http.Client{Timeout: 100 * time.Millisecond}))
				ctx, cancel := context.WithTimeout(t.Context(), 500*time.Millisecond)

				defer cancel()

				err := sendConfirmedStatusTest(ctx, client, kind)

				if test.wantError {
					require.Error(t, err)
				} else {
					require.NoError(t, err)
				}

				require.Equal(t, test.wantReads, statusReads.Load())
				require.EqualValues(t, 1, admissions.Load(), "a status read retry must retain the accepted admission")
			})
		}
	}
}

func statusRetryPhaseServer(t *testing.T, kind, failure string) (*httptest.Server, *atomic.Int32, *atomic.Int32) {
	t.Helper()

	admissions := &atomic.Int32{}
	statusReads := &atomic.Int32{}
	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReply:
			admission := admissions.Add(1)

			_, err := io.Copy(io.Discard, r.Body)
			assert.NoError(t, err)
			w.WriteHeader(http.StatusAccepted)

			accepted := iris.ReplyAcceptedResponse{
				Success: true, Delivery: testImageDeliveryQueued, RequestID: "accepted-request", Room: captureTestRoomID, Type: kind,
			}

			if admission == 1 && failure == "missing admission identity" {
				accepted.RequestID = ""
			}

			assert.NoError(t, jsonv2.MarshalWrite(w, accepted))
		case iris.PathReplyStatus + "/accepted-request":
			read := statusReads.Add(1)
			if failure == "persistent unavailable" || read == 1 && failure == "unavailable" {
				http.Error(w, "status unavailable", http.StatusServiceUnavailable)

				return
			}

			if read == 1 && failure == "timeout" {
				<-r.Context().Done()

				return
			}

			status := iris.ReplyStatusSnapshot{RequestID: "accepted-request", State: testFileDeliverySent}

			switch failure {
			case "terminal failure":
				status.State = string(iris.ReplyStatusFailed)
			case "uncertain receipt":
				status.State = string(iris.ReplyStatusUnknown)
			case "different identity":
				status.RequestID = "unrelated-request"
			}

			assert.NoError(t, jsonv2.MarshalWrite(w, status))
		default:
			http.NotFound(w, r)
		}
	})))

	return server, admissions, statusReads
}

func TestRetryingImageReplyRecoversMissingAdmissionIdentity(t *testing.T) {
	t.Parallel()

	for _, kind := range []string{"image", "image_multiple"} {
		t.Run(kind, func(t *testing.T) {
			t.Parallel()

			server, admissions, statusReads := statusRetryPhaseServer(t, kind, "missing admission identity")
			defer server.Close()

			client := testutil.NewIrisClient(t, server, "", iris.WithReplyRetry(1))
			ctx, cancel := context.WithTimeout(t.Context(), 500*time.Millisecond)

			defer cancel()

			require.NoError(t, sendConfirmedStatusTest(ctx, client, kind))
			require.EqualValues(t, 2, admissions.Load())
			require.EqualValues(t, 1, statusReads.Load())
		})
	}
}

func sendConfirmedStatusTest(ctx context.Context, client *iris.APIClient, kind string) error {
	if kind == "image" || kind == "image_multiple" {
		sender := NewRetryingImageReplier(client, slog.New(slog.DiscardHandler))
		command := reissueImageCommand()

		if kind == "image" {
			return sender.SendImageReply(ctx, command)
		}

		second := command

		second.ClientRequestID += "-second"

		return sender.SendImageReplies(ctx, []bottypes.ImageReplyCommand{command, second})
	}

	sender := NewSender(client)

	sender.retry = retryPolicy{maxAttempts: 2}

	var err error

	if kind == "file" {
		_, err = sender.SendFileReplyConfirmed(ctx, validFileReplyCommand())
	} else {
		_, err = sender.SendReplyConfirmed(ctx, confirmedReplyCommand())
	}

	return err
}
