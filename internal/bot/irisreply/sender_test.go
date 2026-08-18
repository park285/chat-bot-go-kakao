package irisreply

import (
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"
	json "github.com/park285/shared-go/pkg/json"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	captureTestRoomID = "room-1"
	testHello         = "hello"
	testReqText       = "req-text"

	testReplyKindImage = "image"
	testReplyTypeText  = "text"
)

type fakeIrisClient struct {
	sentMessages       []fakeSentMessage
	sentImages         []fakeSentImage
	sentMultipleImages []fakeSentMultipleImage
	statusRequests     []string
	sendErr            error
	sendMessageErrs    []error
	sendMarkdownErrs   []error
	sendImageErrs      []error
	sendAccepted       *iris.ReplyAcceptedResponse
	status             *iris.ReplyStatusSnapshot
	statuses           []*iris.ReplyStatusSnapshot
	statusErr          error
}

type fakeSentMultipleImage struct {
	room   string
	images [][]byte
	opts   []iris.SendOption
}

type fakeSentMessage struct {
	room    string
	message string
	opts    []iris.SendOption
}

type fakeSentImage struct {
	room      string
	imageData []byte
	opts      []iris.SendOption
}

func TestSendImageReply_WithThread(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{}
	sender := NewSender(fake)

	err := sender.SendImageReply(t.Context(), draw.ImageReplyCommand{
		RoomID:      captureTestRoomID,
		ImageData:   []byte("base64data"),
		ThreadID:    "42",
		ThreadScope: 2,
	})

	require.NoError(t, err)
	require.Len(t, fake.sentImages, 1)
	assert.Equal(t, captureTestRoomID, fake.sentImages[0].room)
	assert.Equal(t, []byte("base64data"), fake.sentImages[0].imageData)
	assert.GreaterOrEqual(t, len(fake.sentImages[0].opts), 2)
}

//nolint:maintidx // multipart metadata와 MIME part 검증을 한 회귀 테스트에서 함께 확인한다.
func TestSendImageReplyPreservesMIMEType(t *testing.T) {
	t.Parallel()

	var (
		gotMetadata struct {
			Images []struct {
				ContentType string `json:"contentType"`
			} `json:"images"`
		}
		gotPartContentType string
	)

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path != iris.PathReply {
			t.Errorf("path = %s, want %s", r.URL.Path, iris.PathReply)
			http.Error(w, "bad path", http.StatusBadRequest)

			return
		}

		r.Body = http.MaxBytesReader(w, r.Body, 1<<20)
		if err := r.ParseMultipartForm(1 << 20); err != nil { //nolint:gosec // MaxBytesReader가 이미 body를 상한 처리한다.
			t.Errorf("ParseMultipartForm() error = %v", err)
			http.Error(w, "bad multipart", http.StatusBadRequest)

			return
		}

		metadata := r.MultipartForm.Value["metadata"]
		if len(metadata) == 0 {
			t.Error("missing metadata")
			http.Error(w, "missing metadata", http.StatusBadRequest)

			return
		}

		if err := json.Unmarshal([]byte(metadata[0]), &gotMetadata); err != nil {
			t.Errorf("decode metadata: %v", err)
			http.Error(w, "bad metadata", http.StatusBadRequest)

			return
		}

		files := r.MultipartForm.File["image"]
		if len(files) != 1 {
			t.Errorf("image files = %d, want 1", len(files))
			http.Error(w, "missing image", http.StatusBadRequest)

			return
		}

		gotPartContentType = files[0].Header.Get("Content-Type")

		if err := json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "sent",
			RequestID: "req-image",
			Room:      captureTestRoomID,
			Type:      "image",
		}); err != nil {
			t.Errorf("encode response: %v", err)
		}
	}))
	defer server.Close()

	client := iris.NewH2CClient(server.URL, "", iris.WithTransport("http1"))
	sender := NewSender(client)

	err := sender.SendImageReply(t.Context(), draw.ImageReplyCommand{
		RoomID:    captureTestRoomID,
		ImageData: []byte("profile-media-without-mp4-signature"),
		MIMEType:  "video/mp4",
	})

	require.NoError(t, err)
	require.Len(t, gotMetadata.Images, 1)
	assert.Equal(t, "video/mp4", gotMetadata.Images[0].ContentType)
	assert.Equal(t, "video/mp4", gotPartContentType)
}

func TestSendImageReply_WithoutThread(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{}
	sender := NewSender(fake)

	err := sender.SendImageReply(t.Context(), draw.ImageReplyCommand{
		RoomID:    captureTestRoomID,
		ImageData: []byte("base64data"),
	})

	require.NoError(t, err)
	require.Len(t, fake.sentImages, 1)
	assert.Empty(t, fake.sentImages[0].opts)
}

func TestSendImageReply_Error(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{sendErr: assert.AnError}
	sender := NewSender(fake)

	err := sender.SendImageReply(t.Context(), draw.ImageReplyCommand{
		RoomID:    captureTestRoomID,
		ImageData: []byte("data"),
	})

	require.Error(t, err)
}

func TestIrisReplySenderSendsClientRequestID(t *testing.T) {
	t.Parallel()

	var got struct {
		ClientRequestID string `json:"clientRequestId"`
	}

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assert.Equal(t, iris.PathReply, r.URL.Path)
		assert.NoError(t, json.NewDecoder(r.Body).Decode(&got))
		assert.NoError(t, json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "sent",
			RequestID: "req-1",
			Room:      captureTestRoomID,
			Type:      testReplyTypeText,
		}))
	}))

	defer server.Close()

	client := iris.NewH2CClient(server.URL, "", iris.WithTransport("http1"))
	sender := NewSender(client)

	_, err := sender.SendReplyConfirmed(t.Context(), bottypes.ReplyCommand{
		RoomID:          captureTestRoomID,
		Message:         testHello,
		ClientRequestID: "chatbotgo:log-42:reply-v1",
	})

	require.NoError(t, err)
	require.Equal(t, "chatbotgo:log-42:reply-v1", got.ClientRequestID)
}

func TestIrisReplySenderSendsMarkdownMention(t *testing.T) {
	t.Parallel()

	var got iris.ReplyRequest

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		assert.Equal(t, iris.PathReply, r.URL.Path)
		assert.NoError(t, json.NewDecoder(r.Body).Decode(&got))
		assert.NoError(t, json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
			Success: true, Delivery: testFileDeliverySent, RequestID: "req-markdown-mention",
			Room: captureTestRoomID, Type: "markdown",
		}))
	}))

	defer server.Close()

	client := iris.NewH2CClient(server.URL, "", iris.WithTransport("http1"))
	sender := NewSender(client)
	_, err := sender.SendMarkdownReplyConfirmed(t.Context(), bottypes.MarkdownReplyCommand{
		RoomID: captureTestRoomID, Markdown: "@홍길동\n\n**hello**",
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

	for _, replyKind := range []string{replyKindMessage, replyKindMarkdown, testReplyKindImage} {
		t.Run(replyKind, func(t *testing.T) {
			t.Parallel()

			fake := &fakeIrisClient{}

			setupConnectionRefusedReplyAttempt(fake, replyKind)

			sender := newFastRetryIrisReplySender(fake)

			err := sendTestReply(t.Context(), sender, replyKind)

			require.NoError(t, err)
			require.Equal(t, 2, fakeReplyAttempts(fake, replyKind))
		})
	}
}

func TestIrisReplySender_DoesNotRetryPermanentMessageError(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{sendMessageErrs: []error{assert.AnError, nil}}
	sender := newFastRetryIrisReplySender(fake)

	_, err := sender.SendReplyConfirmed(t.Context(), bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello})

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
			{RequestID: testReqText, State: "handoff_completed"},
		},
	}
	sender := NewSender(fake)

	sender.pollInterval = 5 * time.Millisecond
	sender.pollTimeout = time.Second

	_, err := sender.SendReplyConfirmed(t.Context(), bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello})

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

	_, err := sender.SendReplyConfirmed(t.Context(), bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello})

	require.Error(t, err)
	require.ErrorContains(t, err, "platform callback returned failure")
	require.Equal(t, []string{testReqText}, fake.statusRequests)
}
