package bot

import (
	"context"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"syscall"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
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

const (
	testReplyKindMessage  = "message"
	testReplyKindMarkdown = "markdown"
	testReplyKindImage    = "image"
)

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
	sender := NewIrisReplySender(fake)

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:      "room-1",
		ImageData:   []byte("base64data"),
		ThreadID:    "thread-42",
		ThreadScope: 2,
	})

	require.NoError(t, err)
	require.Len(t, fake.sentImages, 1)
	assert.Equal(t, "room-1", fake.sentImages[0].room)
	assert.Equal(t, []byte("base64data"), fake.sentImages[0].imageData)
	assert.GreaterOrEqual(t, len(fake.sentImages[0].opts), 2)
}

func TestSendImageReply_WithoutThread(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{}
	sender := NewIrisReplySender(fake)

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:    "room-1",
		ImageData: []byte("base64data"),
	})

	require.NoError(t, err)
	require.Len(t, fake.sentImages, 1)
	assert.Empty(t, fake.sentImages[0].opts)
}

func TestSendImageReply_Error(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{sendErr: assert.AnError}
	sender := NewIrisReplySender(fake)

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:    "room-1",
		ImageData: []byte("data"),
	})

	require.Error(t, err)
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

	err := sender.SendReply(t.Context(), ReplyCommand{RoomID: "room-1", Message: "hello"})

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
			RequestID: "req-text",
			Room:      "room-1",
			Type:      "text",
		},
		statuses: []*iris.ReplyStatusSnapshot{
			{RequestID: "req-text", State: "sending"},
			{RequestID: "req-text", State: "handoff_completed"},
		},
	}
	sender := NewIrisReplySender(fake)

	sender.pollInterval = 5 * time.Millisecond
	sender.pollTimeout = time.Second

	err := sender.SendReply(t.Context(), ReplyCommand{RoomID: "room-1", Message: "hello"})

	require.NoError(t, err)
	require.Equal(t, []string{"req-text", "req-text"}, fake.statusRequests)
}

func TestIrisReplySender_ReturnsMessageReplyFailureStatus(t *testing.T) {
	t.Parallel()

	detail := "platform callback returned failure"
	fake := &fakeIrisClient{
		sendAccepted: &iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "queued",
			RequestID: "req-text",
			Room:      "room-1",
			Type:      "text",
		},
		status: &iris.ReplyStatusSnapshot{
			RequestID: "req-text",
			State:     "failed",
			Detail:    &detail,
		},
	}
	sender := NewIrisReplySender(fake)

	sender.pollInterval = 5 * time.Millisecond
	sender.pollTimeout = time.Second

	err := sender.SendReply(t.Context(), ReplyCommand{RoomID: "room-1", Message: "hello"})

	require.Error(t, err)
	require.ErrorContains(t, err, "platform callback returned failure")
	require.Equal(t, []string{"req-text"}, fake.statusRequests)
}

func transientReplyConnectionRefusedErr() error {
	return fmt.Errorf("post /reply: %w", syscall.ECONNREFUSED)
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

func sendTestReply(ctx context.Context, sender *irisReplySender, replyKind string) error {
	switch replyKind {
	case testReplyKindMessage:
		if err := sender.SendReply(ctx, ReplyCommand{RoomID: "room-1", Message: "hello"}); err != nil {
			return fmt.Errorf("send test message reply: %w", err)
		}
	case testReplyKindMarkdown:
		if err := sender.SendMarkdownReply(ctx, MarkdownReplyCommand{RoomID: "room-1", Markdown: "**hello**"}); err != nil {
			return fmt.Errorf("send test markdown reply: %w", err)
		}
	case testReplyKindImage:
		if err := sender.SendImageReply(ctx, ImageReplyCommand{RoomID: "room-1", ImageData: []byte("image")}); err != nil {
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

func newFastRetryIrisReplySender(fake *fakeIrisClient) *irisReplySender {
	sender := NewIrisReplySender(fake)

	sender.retry = irisReplyRetryPolicy{maxAttempts: 2}

	return sender
}

type confirmedImageReplyServerState struct {
	postCount   int
	statusCount int
}

func assertConfirmedImageReplyRequest(t *testing.T, w http.ResponseWriter, r *http.Request) bool {
	t.Helper()

	if !assertConfirmedImageReplyHeaders(t, w, r) {
		return false
	}

	if !assertConfirmedImageReplyMultipart(t, w, r) {
		return false
	}

	return true
}

func assertConfirmedImageReplyHeaders(t *testing.T, w http.ResponseWriter, r *http.Request) bool {
	t.Helper()

	if r.Method != http.MethodPost {
		t.Errorf("method = %s, want %s", r.Method, http.MethodPost)
		http.Error(w, "bad method", http.StatusBadRequest)

		return false
	}

	if r.URL.Path != iris.PathReply {
		t.Errorf("path = %s, want %s", r.URL.Path, iris.PathReply)
		http.Error(w, "bad path", http.StatusBadRequest)

		return false
	}

	if got := r.Header.Get(iris.HeaderIrisTimestamp); got == "" {
		t.Errorf("missing %s header", iris.HeaderIrisTimestamp)
		http.Error(w, "missing timestamp", http.StatusBadRequest)

		return false
	}

	if got := r.Header.Get(iris.HeaderIrisNonce); got == "" {
		t.Errorf("missing %s header", iris.HeaderIrisNonce)
		http.Error(w, "missing nonce", http.StatusBadRequest)

		return false
	}

	if got := r.Header.Get(iris.HeaderIrisSignature); got == "" {
		t.Errorf("missing %s header", iris.HeaderIrisSignature)
		http.Error(w, "missing signature", http.StatusBadRequest)

		return false
	}

	if got := r.Header.Get("X-Bot-Token"); got != "" {
		t.Errorf("X-Bot-Token = %q, want empty when HMAC signing is active", got)
		http.Error(w, "unexpected bot token header", http.StatusBadRequest)

		return false
	}

	contentType := r.Header.Get("Content-Type")
	if !strings.HasPrefix(contentType, "multipart/form-data") {
		t.Errorf("Content-Type = %q, want multipart/form-data", contentType)
		http.Error(w, "bad content type", http.StatusBadRequest)

		return false
	}

	return true
}

func assertConfirmedImageReplyMultipart(t *testing.T, w http.ResponseWriter, r *http.Request) bool {
	t.Helper()

	r.Body = http.MaxBytesReader(w, r.Body, 1<<20)
	if err := r.ParseMultipartForm(1 << 20); err != nil {
		t.Errorf("ParseMultipartForm() error = %v", err)
		http.Error(w, "bad multipart", http.StatusBadRequest)

		return false
	}

	metadata, ok := assertConfirmedImageReplyMetadata(t, w, r)
	if !ok {
		return false
	}

	return assertConfirmedImageReplyImage(t, w, r, metadata)
}

func assertConfirmedImageReplyMetadata(t *testing.T, w http.ResponseWriter, r *http.Request) (iris.ReplyRequest, bool) {
	t.Helper()

	metadata := r.MultipartForm.Value["metadata"]
	if len(metadata) == 0 || metadata[0] == "" {
		t.Error("missing metadata field")
		http.Error(w, "missing metadata", http.StatusBadRequest)

		return iris.ReplyRequest{}, false
	}

	var req iris.ReplyRequest
	if err := jsonx.Unmarshal([]byte(metadata[0]), &req); err != nil {
		t.Errorf("decode metadata: %v", err)
		http.Error(w, "bad metadata", http.StatusBadRequest)

		return iris.ReplyRequest{}, false
	}

	if req.Type != "image" || req.Room != "room-1" {
		t.Errorf("unexpected metadata: %+v", req)
		http.Error(w, "bad metadata", http.StatusBadRequest)

		return iris.ReplyRequest{}, false
	}

	return req, true
}

func assertConfirmedImageReplyImage(t *testing.T, w http.ResponseWriter, r *http.Request, _ iris.ReplyRequest) bool {
	t.Helper()

	file, _, err := r.FormFile("image")
	if err != nil {
		t.Errorf("FormFile(image) error = %v", err)
		http.Error(w, "missing image", http.StatusBadRequest)

		return false
	}

	closeFile := func() {
		if closeErr := file.Close(); closeErr != nil {
			t.Errorf("Close(image) error = %v", closeErr)
		}
	}
	defer closeFile()

	body, err := io.ReadAll(file)
	if err != nil {
		t.Errorf("ReadAll(image) error = %v", err)
		http.Error(w, "bad image", http.StatusBadRequest)

		return false
	}

	if string(body) != "base64data" {
		t.Errorf("image body = %q, want %q", string(body), "base64data")
		http.Error(w, "bad image", http.StatusBadRequest)

		return false
	}

	return true
}

func writeConfirmedImageReplyJSON(t *testing.T, w http.ResponseWriter, payload any) {
	t.Helper()

	if err := jsonx.NewEncoder(w).Encode(payload); err != nil {
		t.Errorf("encode response: %v", err)
	}
}

func newConfirmedImageReplyTestServer(t *testing.T, requestID string, statusFn func(call int) iris.ReplyStatusSnapshot) (*httptest.Server, *confirmedImageReplyServerState) {
	t.Helper()

	state := &confirmedImageReplyServerState{}

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReply:
			state.postCount++

			if !assertConfirmedImageReplyRequest(t, w, r) {
				return
			}

			writeConfirmedImageReplyJSON(t, w, iris.ReplyAcceptedResponse{
				Success:   true,
				Delivery:  "async",
				RequestID: requestID,
				Room:      "room-1",
				Type:      "image",
			})
		case iris.PathReplyStatus + "/" + requestID:
			state.statusCount++

			if got := r.Header.Get(iris.HeaderIrisTimestamp); got == "" {
				t.Errorf("missing %s header on status poll", iris.HeaderIrisTimestamp)
				http.Error(w, "missing timestamp", http.StatusBadRequest)

				return
			}

			if got := r.Header.Get(iris.HeaderIrisSignature); got == "" {
				t.Errorf("missing %s header on status poll", iris.HeaderIrisSignature)
				http.Error(w, "missing signature", http.StatusBadRequest)

				return
			}

			writeConfirmedImageReplyJSON(t, w, statusFn(state.statusCount))
		default:
			http.NotFound(w, r)
		}
	}))

	return server, state
}

func runConfirmedImageReplySenderTest(t *testing.T, requestID string, statusFn func(call int) iris.ReplyStatusSnapshot, wantPolls int) {
	t.Helper()

	server, state := newConfirmedImageReplyTestServer(t, requestID, statusFn)
	defer server.Close()

	client := iris.NewH2CClient(server.URL, "bot-token",
		iris.WithHTTPClient(server.Client()),
		iris.WithHMACSecret("bot-token"),
	)
	sender := NewConfirmedIrisImageReplySender(client, slog.New(slog.NewTextHandler(io.Discard, nil)))

	sender.pollInterval = 5 * time.Millisecond
	sender.pollTimeout = time.Second

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:    "room-1",
		ImageData: []byte("base64data"),
	})

	require.NoError(t, err)
	assert.Equal(t, 1, state.postCount)
	assert.GreaterOrEqual(t, state.statusCount, wantPolls)
}

func TestConfirmedImageReplySender_PollsUntilDelivered(t *testing.T) {
	t.Parallel()

	runConfirmedImageReplySenderTest(t, "req-1", func(call int) iris.ReplyStatusSnapshot {
		replyState := "pending"

		if call > 1 {
			replyState = "delivered"
		}

		return iris.ReplyStatusSnapshot{
			RequestID:        "req-1",
			State:            replyState,
			UpdatedAtEpochMs: time.Now().UnixMilli(),
		}
	}, 2)
}

func TestConfirmedImageReplySender_TreatsOmittedAcceptedDefaultsAsQueued(t *testing.T) {
	t.Parallel()

	state := &confirmedImageReplyServerState{}

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReply:
			state.postCount++

			if !assertConfirmedImageReplyRequest(t, w, r) {
				return
			}

			writeConfirmedImageReplyJSON(t, w, map[string]any{
				"requestId": "req-omitted",
				"room":      "room-1",
				"type":      "image",
			})
		case iris.PathReplyStatus + "/req-omitted":
			state.statusCount++

			writeConfirmedImageReplyJSON(t, w, iris.ReplyStatusSnapshot{
				RequestID:        "req-omitted",
				State:            "delivered",
				UpdatedAtEpochMs: time.Now().UnixMilli(),
			})
		default:
			http.NotFound(w, r)
		}
	}))
	defer server.Close()

	client := iris.NewH2CClient(server.URL, "bot-token",
		iris.WithHTTPClient(server.Client()),
		iris.WithHMACSecret("bot-token"),
	)
	sender := NewConfirmedIrisImageReplySender(client, slog.New(slog.NewTextHandler(io.Discard, nil)))

	sender.pollInterval = 5 * time.Millisecond
	sender.pollTimeout = time.Second

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:    "room-1",
		ImageData: []byte("base64data"),
	})

	require.NoError(t, err)
	assert.Equal(t, 1, state.postCount)
	assert.Equal(t, 1, state.statusCount)
}

func TestConfirmedImageReplySender_TreatsPreparingStateAsPending(t *testing.T) {
	t.Parallel()

	runConfirmedImageReplySenderTest(t, "req-preparing", func(call int) iris.ReplyStatusSnapshot {
		replyState := "preparing"

		if call > 1 {
			replyState = "handoff_completed"
		}

		return iris.ReplyStatusSnapshot{
			RequestID:        "req-preparing",
			State:            replyState,
			UpdatedAtEpochMs: time.Now().UnixMilli(),
		}
	}, 2)
}

func TestConfirmedImageReplySender_ReturnsFailureStatus(t *testing.T) {
	t.Parallel()

	server, _ := newConfirmedImageReplyTestServer(t, "req-2", func(_ int) iris.ReplyStatusSnapshot {
		detail := "upload rejected"

		return iris.ReplyStatusSnapshot{
			RequestID:        "req-2",
			State:            "failed",
			UpdatedAtEpochMs: time.Now().UnixMilli(),
			Detail:           &detail,
		}
	})
	defer server.Close()

	client := iris.NewH2CClient(server.URL, "bot-token",
		iris.WithHTTPClient(server.Client()),
		iris.WithHMACSecret("bot-token"),
	)
	sender := NewConfirmedIrisImageReplySender(client, slog.New(slog.NewTextHandler(io.Discard, nil)))

	sender.pollInterval = 5 * time.Millisecond
	sender.pollTimeout = time.Second

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:    "room-1",
		ImageData: []byte("base64data"),
	})

	require.Error(t, err)
	assert.ErrorContains(t, err, "upload rejected")
}
