package app

import (
	"context"
	jsonv2 "encoding/json/v2"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"sync/atomic"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const (
	testIrisBotToken       = "bot-token"
	testIrisQueuedDelivery = "queued"
)

func TestBuildReplyRuntime_UsesIrisBaseURLWhenConfigured(t *testing.T) {
	t.Parallel()

	var called bool

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReply:
			called = true

			if err := jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
				Success:   true,
				Delivery:  testIrisQueuedDelivery,
				RequestID: "reply-1",
				Room:      testRoomID,
				Type:      "text",
			}); err != nil {
				t.Fatalf("Encode(reply accepted) error = %v", err)
			}
		case iris.PathReplyStatus + "/reply-1":
			if err := jsonv2.MarshalWrite(w, iris.ReplyStatusSnapshot{
				RequestID: "reply-1",
				State:     string(iris.ReplyStatusHandoffCompleted),
			}); err != nil {
				t.Fatalf("Encode(reply status) error = %v", err)
			}
		default:
			t.Fatalf("path = %q, want %q or reply status", r.URL.Path, iris.PathReply)
		}
	})))
	defer server.Close()

	cfg := newBotHTTPTransportConfig(repoFilePaths{})

	cfg.IrisBaseURL = server.URL
	cfg.IrisBotToken = testIrisBotToken
	cfg.IrisWebhookToken = "webhook-token"

	replys, err := buildReplyRuntime(&botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.DiscardHandler),
	}, testutil.NewIrisClient(t, server, testIrisBotToken))
	if err != nil {
		t.Fatalf("buildReplyRuntime() error = %v", err)
	}

	if _, err := replys.ReplySender.SendReplyConfirmed(t.Context(), types.ReplyCommand{RoomID: testRoomID, Message: "hello", ClientRequestID: "chatbotgo:v1:app-runtime-test:reply:0"}); err != nil {
		t.Fatalf("SendReplyConfirmed() error = %v", err)
	}

	if !called {
		t.Fatal("reply sender did not use configured IRIS_BASE_URL")
	}
}

func TestBuildIrisClientLeavesReplyRetryToApplicationSender(t *testing.T) {
	t.Parallel()

	var attempts atomic.Int32

	firstAttempt := make(chan struct{})

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		if attempts.Add(1) == 1 {
			close(firstAttempt)
		}

		http.Error(w, "busy", http.StatusTooManyRequests)
	})))
	defer server.Close()

	cfg := newBotHTTPTransportConfig(repoFilePaths{})

	cfg.IrisBaseURL = server.URL
	cfg.IrisBotToken = testIrisBotToken

	client := newProductionIrisTestClient(t, server)

	replies, err := buildReplyRuntime(&botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.DiscardHandler),
	}, client)
	require.NoError(t, err)

	ctx, cancel := context.WithCancel(t.Context())
	errCh := make(chan error, 1)

	go func() {
		_, sendErr := replies.ReplySender.SendReplyConfirmed(ctx, types.ReplyCommand{
			RoomID:          testRoomID,
			Message:         "hello",
			ClientRequestID: "chatbotgo:v1:app-retry-test:reply:0",
		})
		errCh <- sendErr
	}()

	select {
	case <-firstAttempt:
	case <-time.After(time.Second):
		t.Fatal("first Iris reply attempt was not observed")
	}

	timer := time.NewTimer(120 * time.Millisecond)
	defer timer.Stop()

	select {
	case err = <-errCh:
		t.Fatalf("SendReply() returned before the application retry delay: %v", err)
	case <-timer.C:
	}

	cancel()
	require.Error(t, <-errCh)
	require.Equal(t, int32(1), attempts.Load(), "the SDK must not add attempts inside the application retry attempt")
}

func TestBuildReplyRuntimeRetriesConfirmedImageAsOneOperation(t *testing.T) {
	t.Parallel()

	var sendAttempts atomic.Int32

	var statusAttempts atomic.Int32

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReply:
			sendAttempts.Add(1)

			if err := jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
				Success:   true,
				Delivery:  testIrisQueuedDelivery,
				RequestID: "image-reply-1",
				Room:      testRoomID,
				Type:      "image",
			}); err != nil {
				t.Errorf("encode image reply acceptance: %v", err)
			}
		case iris.PathReplyStatus + "/image-reply-1":
			if statusAttempts.Add(1) == 1 {
				http.Error(w, "temporary status failure", http.StatusServiceUnavailable)

				return
			}

			if err := jsonv2.MarshalWrite(w, iris.ReplyStatusSnapshot{
				RequestID: "image-reply-1",
				State:     string(iris.ReplyStatusHandoffCompleted),
			}); err != nil {
				t.Errorf("encode image reply status: %v", err)
			}
		default:
			t.Errorf("unexpected path %q", r.URL.Path)
			http.Error(w, "unexpected path", http.StatusNotFound)
		}
	})))
	defer server.Close()

	cfg := newBotHTTPTransportConfig(repoFilePaths{})

	cfg.IrisBaseURL = server.URL
	cfg.IrisBotToken = testIrisBotToken

	client := newProductionIrisTestClient(t, server)

	replies, err := buildReplyRuntime(&botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.DiscardHandler),
	}, client)
	require.NoError(t, err)

	err = replies.ImageReplier.SendImageReply(t.Context(), types.ImageReplyCommand{
		RoomID:          testRoomID,
		ImageData:       []byte("\x89PNG\r\n\x1a\npayload"),
		MIMEType:        "image/png",
		ClientRequestID: "chatbotgo:image:runtime-1",
	})
	require.NoError(t, err)
	require.Equal(t, int32(2), sendAttempts.Load(), "the complete confirmed operation must be retried")
	require.Equal(t, int32(2), statusAttempts.Load(), "each send attempt must retain delivery confirmation")
}

func TestBuildReplyRuntimeRetriesUnconfirmableImageAdmission(t *testing.T) {
	t.Parallel()

	for _, tc := range []struct {
		delivery string
		retry    bool
	}{
		{testIrisQueuedDelivery, true},
		{"preparing", true},
		{"prepared", true},
		{"sending", true},
		{"async", false},
		{"pending", false},
		{"accepted", false},
		{"sent", false},
		{"", false},
	} {
		t.Run(tc.delivery, func(t *testing.T) {
			t.Parallel()

			server, sendAttempts := unconfirmableImageAdmissionPeer(t, tc.delivery)
			defer server.Close()

			cfg := newBotHTTPTransportConfig(repoFilePaths{})

			cfg.IrisBaseURL = server.URL
			cfg.IrisBotToken = testIrisBotToken

			client := newProductionIrisTestClient(t, server)

			replies, err := buildReplyRuntime(&botBuildInput{
				Cfg:    cfg,
				Logger: slog.New(slog.DiscardHandler),
			}, client)
			require.NoError(t, err)

			err = replies.ImageReplier.SendImageReply(t.Context(), types.ImageReplyCommand{
				RoomID:          testRoomID,
				ImageData:       []byte("\x89PNG\r\n\x1a\npayload"),
				MIMEType:        "image/png",
				ClientRequestID: "chatbotgo:image:runtime-missing-request-id",
			})

			if tc.retry {
				require.NoError(t, err)
				require.Equal(t, int32(2), sendAttempts.Load())
			} else {
				require.Error(t, err)
				require.NotErrorIs(t, err, iris.ErrRetryable)
				require.Equal(t, int32(1), sendAttempts.Load())
			}
		})
	}
}

func unconfirmableImageAdmissionPeer(t *testing.T, delivery string) (*httptest.Server, *atomic.Int32) {
	t.Helper()

	var sendAttempts atomic.Int32

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != iris.PathReply {
			t.Errorf("unexpected path %q", r.URL.Path)
			http.Error(w, "unexpected path", http.StatusNotFound)

			return
		}

		accepted := iris.ReplyAcceptedResponse{
			Success: true, Delivery: delivery, Room: testRoomID, Type: "image",
		}

		if sendAttempts.Add(1) > 1 {
			accepted.Delivery = string(iris.ReplyStatusHandoffCompleted)
			accepted.RequestID = "image-reply-confirmed"
		}

		if err := jsonv2.MarshalWrite(w, accepted); err != nil {
			t.Errorf("encode image reply acceptance: %v", err)
		}
	})))

	return server, &sendAttempts
}

// newProductionIrisTestClient는 운영 buildIrisClient와 같은 SDK 재시도 설정으로 httptest 서버를 친다.
// SDK 소유 http1 transport는 loopback probe 전용이라 보호 route 테스트는 server.Client()를 넘긴다.
func newProductionIrisTestClient(t *testing.T, server *httptest.Server) *iris.APIClient {
	t.Helper()

	return testutil.NewIrisClient(t, server, testIrisBotToken, iris.WithReplyRetry(irisReplyRetryAttempts))
}
