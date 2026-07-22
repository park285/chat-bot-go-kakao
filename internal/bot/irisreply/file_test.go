package irisreply

import (
	"bytes"
	"context"
	"fmt"
	"io"
	"net/http"
	"sync/atomic"
	"testing"

	iris "github.com/park285/iris-client-go/iris"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const testFileDeliverySent = "sent"

type fakeFileCapableClient struct {
	*fakeIrisClient

	fileCalls        int
	filePathCalls    int
	lastRoom         string
	lastFile         iris.ReplyFile
	lastPath         string
	lastContentType  string
	lastOpts         []iris.SendOption
	fileAccepted     *iris.ReplyAcceptedResponse
	fileErr          error
	filePathAccepted *iris.ReplyAcceptedResponse
	filePathErr      error
}

func (f *fakeFileCapableClient) SendFile(
	_ context.Context,
	room string,
	file iris.ReplyFile,
	opts ...iris.SendOption,
) (*iris.ReplyAcceptedResponse, error) {
	f.fileCalls++

	f.lastRoom = room
	f.lastFile = file
	f.lastOpts = opts

	if f.fileErr != nil {
		return nil, f.fileErr
	}

	return f.fileAccepted, nil
}

func (f *fakeFileCapableClient) SendFilePath(
	_ context.Context,
	room string,
	path string,
	contentType string,
	opts ...iris.SendOption,
) (*iris.ReplyAcceptedResponse, error) {
	f.filePathCalls++

	f.lastRoom = room
	f.lastPath = path
	f.lastContentType = contentType
	f.lastOpts = opts

	if f.filePathErr != nil {
		return nil, f.filePathErr
	}

	return f.filePathAccepted, nil
}

func TestSendFileReplyRejectsMissingCapability(t *testing.T) {
	t.Parallel()

	sender := NewSender(&fakeIrisClient{})
	err := sender.SendFileReply(t.Context(), validFileReplyCommand())

	require.ErrorIs(t, err, ErrFileReplyCapabilityUnavailable)
}

func TestSendFileReplyRequiresClientRequestID(t *testing.T) {
	t.Parallel()

	client := newFakeFileCapableClient()
	sender := NewSender(client)
	command := validFileReplyCommand()

	command.ClientRequestID = ""

	err := sender.SendFileReply(t.Context(), command)

	require.ErrorIs(t, err, ErrFileReplyClientRequestIDRequired)
	assert.Zero(t, client.fileCalls)
}

func TestSendFileReplyRejectsTypedNilReaderAt(t *testing.T) {
	t.Parallel()

	client := newFakeFileCapableClient()
	sender := NewSender(client)
	command := validFileReplyCommand()

	var source *bytes.Reader

	command.ReaderAt = source

	err := sender.SendFileReply(t.Context(), command)

	require.ErrorContains(t, err, "ReaderAt is required")
	assert.Zero(t, client.fileCalls)
}

func TestSendFileReplyPreservesCallerOwnedReader(t *testing.T) {
	t.Parallel()

	source := &closableReaderAt{reader: bytes.NewReader([]byte("payload"))}
	client := newFakeFileCapableClient()
	sender := NewSender(client)
	command := validFileReplyCommand()

	command.ReaderAt = source

	require.NoError(t, sender.SendFileReply(t.Context(), command))
	assert.False(t, source.closed.Load())
	assert.Equal(t, "report.pdf", client.lastFile.FileName)
	assert.Equal(t, "application/pdf", client.lastFile.ContentType)
	assert.Equal(t, int64(len("payload")), client.lastFile.ByteLength)
}

func TestSendFileReplyDoesNotAddDownstreamHTTPRetries(t *testing.T) {
	t.Parallel()

	for _, statusCode := range []int{http.StatusConflict, http.StatusTooManyRequests} {
		t.Run(http.StatusText(statusCode), func(t *testing.T) {
			t.Parallel()

			client := newFakeFileCapableClient()

			client.fileErr = &iris.HTTPError{StatusCode: statusCode, URL: iris.PathReply}

			sender := NewSender(client)

			err := sender.SendFileReply(t.Context(), validFileReplyCommand())

			require.Error(t, err)
			assert.Equal(t, 1, client.fileCalls)
		})
	}
}

func TestSendFileReplyRejectsMissingAcceptedResponse(t *testing.T) {
	t.Parallel()

	client := newFakeFileCapableClient()

	client.fileAccepted = nil

	sender := NewSender(client)

	err := sender.SendFileReply(t.Context(), validFileReplyCommand())

	require.ErrorContains(t, err, "missing accepted response")
	assert.Equal(t, 1, client.fileCalls)
}

func TestSendFileReplyConfirmedReportsAdmissionOutcome(t *testing.T) {
	t.Parallel()

	duplicate := true
	tests := []struct {
		name      string
		accepted  *iris.ReplyAcceptedResponse
		sendErr   error
		want      DeliveryOutcome
		wantError bool
	}{
		{
			name:     "fresh",
			accepted: newFakeFileCapableClient().fileAccepted,
			want:     DeliveryFresh,
		},
		{
			name: "duplicate",
			accepted: &iris.ReplyAcceptedResponse{
				Success: true, Delivery: testFileDeliverySent, RequestID: "file-duplicate-1", Duplicate: &duplicate,
			},
			want: DeliveryDuplicate,
		},
		{
			name:    "conflict",
			sendErr: &iris.HTTPError{StatusCode: http.StatusConflict, URL: iris.PathReply},
			want:    DeliveryConflict,
		},
		{
			name:      "missing accepted response",
			want:      DeliveryUnknown,
			wantError: true,
		},
	}

	for _, testCase := range tests {
		t.Run(testCase.name, func(t *testing.T) {
			t.Parallel()

			client := newFakeFileCapableClient()

			client.fileAccepted = testCase.accepted
			client.fileErr = testCase.sendErr

			sender := NewSender(client)

			outcome, err := sender.SendFileReplyConfirmed(t.Context(), validFileReplyCommand())

			if testCase.wantError {
				require.Error(t, err)
			} else {
				require.NoError(t, err)
			}

			assert.Equal(t, testCase.want, outcome)
			assert.Equal(t, 1, client.fileCalls)
		})
	}
}

func newFakeFileCapableClient() *fakeFileCapableClient {
	return &fakeFileCapableClient{
		fakeIrisClient: &fakeIrisClient{},
		fileAccepted: &iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  testFileDeliverySent,
			RequestID: "file-fake-1",
			Room:      captureTestRoomID,
			Type:      replyKindFile,
		},
		filePathAccepted: &iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  testFileDeliverySent,
			RequestID: "file-path-fake-1",
			Room:      captureTestRoomID,
			Type:      replyKindFile,
		},
	}
}

func validFileReplyCommand() bottypes.FileReplyCommand {
	payload := []byte("payload")

	return bottypes.FileReplyCommand{
		RoomID:          captureTestRoomID,
		FileName:        "report.pdf",
		ContentType:     "application/pdf",
		ByteLength:      int64(len(payload)),
		ReaderAt:        bytes.NewReader(payload),
		ClientRequestID: "chatbotgo:file:test-1",
	}
}

type closableReaderAt struct {
	reader *bytes.Reader
	closed atomic.Bool
}

func (r *closableReaderAt) ReadAt(payload []byte, offset int64) (int, error) {
	read, err := r.reader.ReadAt(payload, offset)
	if err != nil {
		return read, fmt.Errorf("read closable test source: %w", err)
	}

	return read, nil
}

func (r *closableReaderAt) Close() error {
	r.closed.Store(true)

	return nil
}

var (
	_ io.ReaderAt     = (*closableReaderAt)(nil)
	_ io.Closer       = (*closableReaderAt)(nil)
	_ iris.FileSender = (*fakeFileCapableClient)(nil)
	_ filePathSender  = (*fakeFileCapableClient)(nil)
)
