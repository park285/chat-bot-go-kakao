package irisreply

import (
	jsonv2 "encoding/json/v2"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v6/iris"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const (
	captureTestRoomID = "room-1"
	testHello         = "hello"
	testReqText       = "req-text"

	testReplyTypeText = "text"

	testReplyClientRequestID = "chatbotgo:v1:test-message:reply:0"
)

type fakeIrisClient struct {
	sentMessages    []fakeSentMessage
	statusRequests  []string
	sendErr         error
	sendMessageErrs []error
	sendAccepted    *iris.ReplyAcceptedResponse
	status          *iris.ReplyStatusSnapshot
	statuses        []*iris.ReplyStatusSnapshot
	statusErr       error
}

type fakeSentMessage struct {
	room    string
	message string
	opts    []iris.SendOption
}

func TestIrisReplySenderRejectsMissingClientRequestID(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{}
	sender := NewSender(fake)

	_, err := sender.SendReplyConfirmed(t.Context(), bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello})
	require.ErrorIs(t, err, ErrReplyClientRequestIDRequired)

	require.Empty(t, fake.sentMessages)
}

func TestIrisReplySenderSendsClientRequestID(t *testing.T) {
	t.Parallel()

	var got struct {
		ClientRequestID string `json:"clientRequestId"`
	}

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assert.Equal(t, iris.PathReply, r.URL.Path)
		assert.NoError(t, jsonv2.UnmarshalRead(r.Body, &got))
		assert.NoError(t, jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  string(iris.ReplyStatusHandoffCompleted),
			RequestID: "req-1",
			Room:      captureTestRoomID,
			Type:      testReplyTypeText,
		}))
	})))

	defer server.Close()

	client := testutil.NewIrisClient(t, server, "")
	sender := NewSender(client)

	_, err := sender.SendReplyConfirmed(t.Context(), bottypes.ReplyCommand{
		RoomID:          captureTestRoomID,
		Message:         testHello,
		ClientRequestID: "chatbotgo:log-42:reply-v1",
	})

	require.NoError(t, err)
	require.Equal(t, "chatbotgo:log-42:reply-v1", got.ClientRequestID)
}

func TestIrisReplySenderSendsMention(t *testing.T) {
	t.Parallel()

	var got testutil.IrisReplyWire

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assert.Equal(t, iris.PathReply, r.URL.Path)
		assert.NoError(t, jsonv2.UnmarshalRead(r.Body, &got))
		assert.NoError(t, jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
			Success: true, Delivery: testFileDeliverySent, RequestID: "req-mention",
			Room: captureTestRoomID, Type: testReplyTypeText,
		}))
	})))

	defer server.Close()

	client := testutil.NewIrisClient(t, server, "")
	sender := NewSender(client)
	_, err := sender.SendReplyConfirmed(t.Context(), bottypes.ReplyCommand{
		RoomID: captureTestRoomID, Message: "@홍길동\n\nhello", ClientRequestID: testReplyClientRequestID,
		Mention: &bottypes.MentionTarget{UserID: 123456789, Nickname: "홍길동"},
	})

	require.NoError(t, err)
	require.Len(t, got.Mentions, 1)
	assert.Equal(t, int64(123456789), got.Mentions[0].UserID)
	assert.Equal(t, "홍길동", got.Mentions[0].Nickname)
}

func TestValidReplyThreadID(t *testing.T) {
	t.Parallel()

	tests := []struct {
		value string
		want  bool
	}{
		{value: "0", want: true},
		{value: "3796822474849894401", want: true},
		{value: "9223372036854775807", want: true},
		{value: ""},
		{value: "thread-alpha"},
		{value: "9223372036854775808"},
	}

	for _, test := range tests {
		t.Run(test.value, func(t *testing.T) {
			t.Parallel()

			if got := validReplyThreadID(test.value); got != test.want {
				t.Fatalf("validReplyThreadID(%q) = %v, want %v", test.value, got, test.want)
			}
		})
	}
}

func TestIrisReplySender_RetriesConnectionRefused(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{}

	setupConnectionRefusedReplyAttempt(fake)

	sender := newFastRetryIrisReplySender(fake)

	err := sendTestReply(t.Context(), sender)

	require.NoError(t, err)
	require.Len(t, fake.sentMessages, 2)
}

func TestIrisReplySender_DoesNotRetryPermanentMessageError(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{sendMessageErrs: []error{assert.AnError, nil}}
	sender := newFastRetryIrisReplySender(fake)

	_, err := sender.SendReplyConfirmed(t.Context(), bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello, ClientRequestID: testReplyClientRequestID})

	require.Error(t, err)
	require.ErrorIs(t, err, assert.AnError)
	require.Len(t, fake.sentMessages, 1)
}

func TestIrisReplySender_PollsMessageReplyUntilDelivered(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{
		sendAccepted: &iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "queued",
			RequestID: testReqText,
			Room:      captureTestRoomID,
			Type:      testReplyTypeText,
		},
		statuses: []*iris.ReplyStatusSnapshot{
			{RequestID: testReqText, State: "sending"},
			{RequestID: testReqText, State: string(iris.ReplyStatusHandoffCompleted)},
		},
	}
	sender := NewSender(fake)

	sender.pollInterval = 5 * time.Millisecond
	sender.pollTimeout = time.Second

	_, err := sender.SendReplyConfirmed(t.Context(), bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello, ClientRequestID: testReplyClientRequestID})

	require.NoError(t, err)
	require.Equal(t, []string{testReqText, testReqText}, fake.statusRequests)
}

func TestIrisReplySender_ReturnsMessageReplyFailureStatus(t *testing.T) {
	t.Parallel()

	detail := "platform callback returned failure"
	fake := &fakeIrisClient{
		sendAccepted: &iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "queued",
			RequestID: testReqText,
			Room:      captureTestRoomID,
			Type:      testReplyTypeText,
		},
		status: &iris.ReplyStatusSnapshot{
			RequestID: testReqText,
			State:     "failed",
			Detail:    &detail,
		},
	}
	sender := NewSender(fake)

	sender.pollInterval = 5 * time.Millisecond
	sender.pollTimeout = time.Second

	_, err := sender.SendReplyConfirmed(t.Context(), bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello, ClientRequestID: testReplyClientRequestID})

	require.Error(t, err)
	require.ErrorContains(t, err, "platform callback returned failure")
	require.Equal(t, []string{testReqText}, fake.statusRequests)
}

func TestIrisReplySender_RoomNotJoinedFailureIsPermanent(t *testing.T) {
	t.Parallel()

	reason := iris.ReplyFailureReasonRoomNotJoined
	fake := &fakeIrisClient{
		sendAccepted: &iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  testImageDeliveryQueued,
			RequestID: testReqText,
			Room:      captureTestRoomID,
			Type:      testReplyTypeText,
		},
		status: &iris.ReplyStatusSnapshot{
			RequestID: testReqText,
			State:     "failed",
			Reason:    &reason,
		},
	}
	sender := NewSender(fake)

	sender.pollInterval = 5 * time.Millisecond
	sender.pollTimeout = time.Second

	_, err := sender.SendReplyConfirmed(t.Context(), bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello, ClientRequestID: testReplyClientRequestID})

	require.ErrorIs(t, err, iris.ErrPermanent)
	require.False(t, isRetryableReplyError(err))
	require.Equal(t, []string{testReqText}, fake.statusRequests)
}
