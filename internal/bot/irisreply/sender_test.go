package irisreply

import (
	"context"
	"fmt"
	"net/http"
	"net/http/httptest"
	"syscall"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"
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

	testReplyKindMessage  = "message"
	testReplyKindMarkdown = "markdown"
	testReplyKindImage    = "image"
)

type fakeIrisClient struct {
	sentMessages     []fakeSentMessage
	sentImages       []fakeSentImage
	statusRequests   []string
	sendErr          error
	sendMessageErrs  []error
	sendMarkdownErrs []error
	sendImageErrs    []error
	sendAccepted     *iris.ReplyAcceptedResponse
	status           *iris.ReplyStatusSnapshot
	statuses         []*iris.ReplyStatusSnapshot
	statusErr        error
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

func (f *fakeIrisClient) SendMessage(_ context.Context, room, message string, opts ...iris.SendOption) error {
	f.sentMessages = append(f.sentMessages, fakeSentMessage{room: room, message: message, opts: opts})

	if err := f.nextSendMessageErr(); err != nil {
		return fmt.Errorf("send fake iris message: %w", err)
	}

	return nil
}

func (f *fakeIrisClient) SendMessageAccepted(_ context.Context, room, message string, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
	accepted, err := f.sendAcceptedMessage(room, message, f.nextSendMessageErr, "message", opts...)
	if err != nil {
		return nil, fmt.Errorf("send fake iris message accepted: %w", err)
	}

	return accepted, nil
}

func (f *fakeIrisClient) SendImage(_ context.Context, room string, imageData []byte, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
	f.sentImages = append(f.sentImages, fakeSentImage{room: room, imageData: append([]byte(nil), imageData...), opts: opts})

	if err := f.nextSendImageErr(); err != nil {
		return nil, fmt.Errorf("send fake iris image: %w", err)
	}

	return f.sendAccepted, nil
}

func (f *fakeIrisClient) SendMarkdown(_ context.Context, room, markdown string, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
	accepted, err := f.sendAcceptedMessage(room, markdown, f.nextSendMarkdownErr, "markdown", opts...)
	if err != nil {
		return nil, fmt.Errorf("send fake iris markdown accepted: %w", err)
	}

	return accepted, nil
}

func (f *fakeIrisClient) sendAcceptedMessage(
	room string,
	message string,
	nextErr func() error,
	replyKind string,
	opts ...iris.SendOption,
) (*iris.ReplyAcceptedResponse, error) {
	f.sentMessages = append(f.sentMessages, fakeSentMessage{room: room, message: message, opts: opts})

	if err := nextErr(); err != nil {
		return nil, fmt.Errorf("send fake iris %s: %w", replyKind, err)
	}

	return f.sendAccepted, nil
}

func (f *fakeIrisClient) nextSendMessageErr() error {
	if len(f.sendMessageErrs) == 0 {
		return f.sendErr
	}

	err := f.sendMessageErrs[0]

	f.sendMessageErrs = f.sendMessageErrs[1:]

	return err
}

func (f *fakeIrisClient) nextSendMarkdownErr() error {
	if len(f.sendMarkdownErrs) == 0 {
		return f.sendErr
	}

	err := f.sendMarkdownErrs[0]

	f.sendMarkdownErrs = f.sendMarkdownErrs[1:]

	return err
}

func (f *fakeIrisClient) nextSendImageErr() error {
	if len(f.sendImageErrs) == 0 {
		return f.sendErr
	}

	err := f.sendImageErrs[0]

	f.sendImageErrs = f.sendImageErrs[1:]

	return err
}

func (f *fakeIrisClient) GetReplyStatus(_ context.Context, requestID string) (*iris.ReplyStatusSnapshot, error) {
	f.statusRequests = append(f.statusRequests, requestID)

	if f.statusErr != nil {
		return nil, f.statusErr
	}

	if len(f.statuses) > 0 {
		status := f.statuses[0]
		if len(f.statuses) > 1 {
			f.statuses = f.statuses[1:]
		}

		return status, nil
	}

	return f.status, nil
}

func TestSendImageReply_WithThread(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{}
	sender := NewSender(fake)

	err := sender.SendImageReply(t.Context(), draw.ImageReplyCommand{
		RoomID:      captureTestRoomID,
		ImageData:   []byte("base64data"),
		ThreadID:    "thread-42",
		ThreadScope: 2,
	})

	require.NoError(t, err)
	require.Len(t, fake.sentImages, 1)
	assert.Equal(t, captureTestRoomID, fake.sentImages[0].room)
	assert.Equal(t, []byte("base64data"), fake.sentImages[0].imageData)
	assert.GreaterOrEqual(t, len(fake.sentImages[0].opts), 2)
}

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
		require.Equal(t, iris.PathReply, r.URL.Path)
		require.NoError(t, r.ParseMultipartForm(1<<20))

		metadata := r.MultipartForm.Value["metadata"]
		require.NotEmpty(t, metadata)
		require.NoError(t, json.Unmarshal([]byte(metadata[0]), &gotMetadata))

		files := r.MultipartForm.File["image"]
		require.Len(t, files, 1)
		gotPartContentType = files[0].Header.Get("Content-Type")

		require.NoError(t, json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "sent",
			RequestID: "req-image",
			Room:      captureTestRoomID,
			Type:      "image",
		}))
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
			Type:      "text",
		}))
	}))

	defer server.Close()

	client := iris.NewH2CClient(server.URL, "", iris.WithTransport("http1"))
	sender := NewSender(client)

	err := sender.SendReply(t.Context(), bottypes.ReplyCommand{
		RoomID:          captureTestRoomID,
		Message:         testHello,
		ClientRequestID: "chatbotgo:log-42:reply-v1",
	})

	require.NoError(t, err)
	require.Equal(t, "chatbotgo:log-42:reply-v1", got.ClientRequestID)
}

func TestIrisReplySender_RetriesConnectionRefused(t *testing.T) {
	t.Parallel()

	for _, replyKind := range []string{testReplyKindMessage, testReplyKindMarkdown, testReplyKindImage} {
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

	err := sender.SendReply(t.Context(), bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello})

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
			Type:      "text",
		},
		statuses: []*iris.ReplyStatusSnapshot{
			{RequestID: testReqText, State: "sending"},
			{RequestID: testReqText, State: "handoff_completed"},
		},
	}
	sender := NewSender(fake)

	sender.pollInterval = 5 * time.Millisecond
	sender.pollTimeout = time.Second

	err := sender.SendReply(t.Context(), bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello})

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
			Type:      "text",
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

	err := sender.SendReply(t.Context(), bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello})

	require.Error(t, err)
	require.ErrorContains(t, err, "platform callback returned failure")
	require.Equal(t, []string{testReqText}, fake.statusRequests)
}

func transientReplyConnectionRefusedErr() error {
	return fmt.Errorf("post /reply: %w", &iris.TransportError{
		Op:  "dial",
		URL: "/reply",
		Err: syscall.ECONNREFUSED,
	})
}

func setupConnectionRefusedReplyAttempt(fake *fakeIrisClient, replyKind string) {
	errs := []error{transientReplyConnectionRefusedErr(), nil}

	switch replyKind {
	case testReplyKindMessage:
		fake.sendMessageErrs = errs
	case testReplyKindMarkdown:
		fake.sendMarkdownErrs = errs
	case testReplyKindImage:
		fake.sendImageErrs = errs
	}
}

func sendTestReply(ctx context.Context, sender *Sender, replyKind string) error {
	switch replyKind {
	case testReplyKindMessage:
		if err := sender.SendReply(ctx, bottypes.ReplyCommand{RoomID: captureTestRoomID, Message: testHello}); err != nil {
			return fmt.Errorf("send test message reply: %w", err)
		}
	case testReplyKindMarkdown:
		if err := sender.SendMarkdownReply(ctx, bottypes.MarkdownReplyCommand{RoomID: captureTestRoomID, Markdown: "**hello**"}); err != nil {
			return fmt.Errorf("send test markdown reply: %w", err)
		}
	case testReplyKindImage:
		if err := sender.SendImageReply(ctx, draw.ImageReplyCommand{RoomID: captureTestRoomID, ImageData: []byte("image")}); err != nil {
			return fmt.Errorf("send test image reply: %w", err)
		}
	default:
		return fmt.Errorf("unknown test reply kind: %s", replyKind)
	}

	return nil
}

func fakeReplyAttempts(fake *fakeIrisClient, replyKind string) int {
	switch replyKind {
	case testReplyKindImage:
		return len(fake.sentImages)
	default:
		return len(fake.sentMessages)
	}
}

func newFastRetryIrisReplySender(fake *fakeIrisClient) *Sender {
	sender := NewSender(fake)

	sender.retry = retryPolicy{maxAttempts: 2}

	return sender
}
