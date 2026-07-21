package irisreply

import (
	"bytes"
	"context"
	"io"
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"runtime"
	"sync"
	"sync/atomic"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"
	json "github.com/park285/shared-go/pkg/json"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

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

	return f.fileAccepted, f.fileErr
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

	return f.filePathAccepted, f.filePathErr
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

func TestSendFileReplyUsesMultipartThreadAndReplyStatusContracts(t *testing.T) {
	t.Parallel()

	payload := []byte("quarterly-report")
	var statusCalls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReply:
			metadata, fileName, contentType, gotPayload := readFileReplyRequest(t, r)
			assert.Equal(t, "chatbotgo:file:log-42:v1", metadata.ClientRequestID)
			assert.Equal(t, "file", metadata.Type)
			assert.Equal(t, captureTestRoomID, metadata.Room)
			assert.Equal(t, "12345", metadata.ThreadID)
			assert.Equal(t, 2, metadata.ThreadScope)
			require.Len(t, metadata.Files, 1)
			assert.Equal(t, 0, metadata.Files[0].Index)
			assert.Equal(t, "report.pdf", metadata.Files[0].FileName)
			assert.Equal(t, "application/pdf", metadata.Files[0].ContentType)
			assert.Equal(t, int64(len(payload)), metadata.Files[0].ByteLength)
			assert.Equal(t, "report.pdf", fileName)
			assert.Equal(t, "application/pdf", contentType)
			assert.Equal(t, payload, gotPayload)

			require.NoError(t, json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
				Success:   true,
				Delivery:  "queued",
				RequestID: "file-request-1",
				Room:      captureTestRoomID,
				Type:      "file",
			}))
		case iris.PathReplyStatus + "/file-request-1":
			statusCalls.Add(1)
			require.NoError(t, json.NewEncoder(w).Encode(iris.ReplyStatusSnapshot{
				RequestID: "file-request-1",
				State:     "handoff_completed",
			}))
		default:
			http.Error(w, "unexpected path", http.StatusNotFound)
		}
	}))
	defer server.Close()

	client := iris.NewH2CClient(server.URL, "bot-token", iris.WithTransport("http1"))
	sender := NewSender(client)
	sender.pollInterval = time.Millisecond
	sender.pollTimeout = time.Second

	err := sender.SendFileReply(t.Context(), bottypes.FileReplyCommand{
		RoomID:          captureTestRoomID,
		FileName:        "report.pdf",
		ContentType:     "application/pdf",
		ByteLength:      int64(len(payload)),
		ReaderAt:        bytes.NewReader(payload),
		ClientRequestID: "chatbotgo:file:log-42:v1",
		ThreadID:        "12345",
		ThreadScope:     2,
	})

	require.NoError(t, err)
	assert.Equal(t, int32(1), statusCalls.Load())
}

func TestSendFileReplyDelegatesRetryToIrisClient(t *testing.T) {
	t.Parallel()

	payload := []byte("retry-payload")
	var (
		mu     sync.Mutex
		bodies [][]byte
	)

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		body, err := io.ReadAll(r.Body)
		require.NoError(t, err)

		mu.Lock()
		bodies = append(bodies, append([]byte(nil), body...))
		attempt := len(bodies)
		mu.Unlock()

		if attempt == 1 {
			http.Error(w, "rate limited", http.StatusTooManyRequests)
			return
		}

		require.NoError(t, json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "sent",
			RequestID: "file-retry-1",
			Room:      captureTestRoomID,
			Type:      "file",
		}))
	}))
	defer server.Close()

	client := iris.NewH2CClient(
		server.URL,
		"bot-token",
		iris.WithTransport("http1"),
		iris.WithReplyRetry(2),
	)
	sender := NewSender(client)

	err := sender.SendFileReply(t.Context(), bottypes.FileReplyCommand{
		RoomID:          captureTestRoomID,
		FileName:        "retry.bin",
		ContentType:     "application/octet-stream",
		ByteLength:      int64(len(payload)),
		ReaderAt:        bytes.NewReader(payload),
		ClientRequestID: "chatbotgo:file:retry-1",
	})

	require.NoError(t, err)
	mu.Lock()
	defer mu.Unlock()
	require.Len(t, bodies, 2)
	assert.Equal(t, bodies[0], bodies[1])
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

func TestSendFileReplyPropagatesSDKValidationBeforeNetwork(t *testing.T) {
	var networkCalls atomic.Int32
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		networkCalls.Add(1)
		w.WriteHeader(http.StatusInternalServerError)
	}))
	defer server.Close()

	client := iris.NewH2CClient(server.URL, "bot-token", iris.WithTransport("http1"))
	sender := NewSender(client)

	tests := []struct {
		name    string
		ctx     func() context.Context
		command bottypes.FileReplyCommand
	}{
		{
			name: "unsafe file name",
			ctx:  t.Context,
			command: bottypes.FileReplyCommand{
				RoomID:          captureTestRoomID,
				FileName:        "../report.pdf",
				ContentType:     "application/pdf",
				ByteLength:      1,
				ReaderAt:        bytes.NewReader([]byte("x")),
				ClientRequestID: "chatbotgo:file:invalid-name",
			},
		},
		{
			name: "invalid MIME",
			ctx:  t.Context,
			command: bottypes.FileReplyCommand{
				RoomID:          captureTestRoomID,
				FileName:        "report.txt",
				ContentType:     "text/plain; charset=utf-8",
				ByteLength:      1,
				ReaderAt:        bytes.NewReader([]byte("x")),
				ClientRequestID: "chatbotgo:file:invalid-mime",
			},
		},
		{
			name: "oversized file",
			ctx:  t.Context,
			command: bottypes.FileReplyCommand{
				RoomID:          captureTestRoomID,
				FileName:        "large.bin",
				ContentType:     "application/octet-stream",
				ByteLength:      30*1024*1024 + 1,
				ReaderAt:        bytes.NewReader([]byte("x")),
				ClientRequestID: "chatbotgo:file:oversized",
			},
		},
		{
			name: "short source",
			ctx:  t.Context,
			command: bottypes.FileReplyCommand{
				RoomID:          captureTestRoomID,
				FileName:        "short.bin",
				ContentType:     "application/octet-stream",
				ByteLength:      2,
				ReaderAt:        bytes.NewReader([]byte("x")),
				ClientRequestID: "chatbotgo:file:short-source",
			},
		},
		{
			name: "canceled context",
			ctx: func() context.Context {
				ctx, cancel := context.WithCancel(t.Context())
				cancel()
				return ctx
			},
			command: bottypes.FileReplyCommand{
				RoomID:          captureTestRoomID,
				FileName:        "cancel.bin",
				ContentType:     "application/octet-stream",
				ByteLength:      1,
				ReaderAt:        bytes.NewReader([]byte("x")),
				ClientRequestID: "chatbotgo:file:canceled",
			},
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			err := sender.SendFileReply(test.ctx(), test.command)
			require.Error(t, err)
		})
	}

	assert.Zero(t, networkCalls.Load())
}

func TestSendFilePathReplyDelegatesDescriptorLifetimeToSDK(t *testing.T) {
	if runtime.GOOS != "linux" {
		t.Skip("descriptor verification requires /proc/self/fd")
	}

	path := filepath.Join(t.TempDir(), "report.txt")
	require.NoError(t, os.WriteFile(path, []byte("path-payload"), 0o600))
	before := openFileDescriptorCount(t, path)

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		_, _, _, payload := readFileReplyRequest(t, r)
		assert.Equal(t, []byte("path-payload"), payload)
		require.NoError(t, json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "sent",
			RequestID: "file-path-1",
			Room:      captureTestRoomID,
			Type:      "file",
		}))
	}))
	defer server.Close()

	client := iris.NewH2CClient(server.URL, "bot-token", iris.WithTransport("http1"))
	sender := NewSender(client)

	err := sender.SendFilePathReply(t.Context(), bottypes.FilePathReplyCommand{
		RoomID:          captureTestRoomID,
		Path:            path,
		ClientRequestID: "chatbotgo:file:path-1",
	})

	require.NoError(t, err)
	assert.Equal(t, before, openFileDescriptorCount(t, path))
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

type fileReplyMetadata struct {
	ClientRequestID string `json:"clientRequestId"`
	Type            string `json:"type"`
	Room            string `json:"room"`
	ThreadID        string `json:"threadId"`
	ThreadScope     int    `json:"threadScope"`
	Files           []struct {
		Index       int    `json:"index"`
		SHA256Hex   string `json:"sha256Hex"`
		ByteLength  int64  `json:"byteLength"`
		ContentType string `json:"contentType"`
		FileName    string `json:"fileName"`
	} `json:"files"`
}

func readFileReplyRequest(t *testing.T, r *http.Request) (fileReplyMetadata, string, string, []byte) {
	t.Helper()

	reader, err := r.MultipartReader()
	require.NoError(t, err)

	metadataPart, err := reader.NextPart()
	require.NoError(t, err)
	assert.Equal(t, "metadata", metadataPart.FormName())

	var metadata fileReplyMetadata
	require.NoError(t, json.NewDecoder(metadataPart).Decode(&metadata))
	require.NoError(t, metadataPart.Close())

	filePart, err := reader.NextPart()
	require.NoError(t, err)
	assert.Equal(t, "file", filePart.FormName())
	fileName := filePart.FileName()
	contentType := filePart.Header.Get("Content-Type")
	payload, err := io.ReadAll(filePart)
	require.NoError(t, err)
	require.NoError(t, filePart.Close())

	_, err = reader.NextPart()
	require.ErrorIs(t, err, io.EOF)

	return metadata, fileName, contentType, payload
}

func newFakeFileCapableClient() *fakeFileCapableClient {
	return &fakeFileCapableClient{
		fakeIrisClient: &fakeIrisClient{},
		fileAccepted: &iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "sent",
			RequestID: "file-fake-1",
			Room:      captureTestRoomID,
			Type:      "file",
		},
		filePathAccepted: &iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "sent",
			RequestID: "file-path-fake-1",
			Room:      captureTestRoomID,
			Type:      "file",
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
	return r.reader.ReadAt(payload, offset)
}

func (r *closableReaderAt) Close() error {
	r.closed.Store(true)
	return nil
}

func openFileDescriptorCount(t *testing.T, path string) int {
	t.Helper()

	entries, err := os.ReadDir("/proc/self/fd")
	require.NoError(t, err)

	count := 0
	for _, entry := range entries {
		target, readErr := os.Readlink(filepath.Join("/proc/self/fd", entry.Name()))
		if readErr == nil && target == path {
			count++
		}
	}

	return count
}

var _ io.ReaderAt = (*closableReaderAt)(nil)
var _ io.Closer = (*closableReaderAt)(nil)
var _ iris.FileSender = (*fakeFileCapableClient)(nil)
var _ filePathSender = (*fakeFileCapableClient)(nil)
