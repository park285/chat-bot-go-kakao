package irisreply

import (
	"bytes"
	"context"
	"errors"
	"fmt"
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

func TestSendFileReplyUsesMultipartThreadAndReplyStatusContracts(t *testing.T) {
	t.Parallel()

	payload := []byte("quarterly-report")

	var statusCalls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReply:
			metadata, fileName, contentType, gotPayload, requestErr := readFileReplyRequest(r)
			if !assert.NoError(t, requestErr) {
				return
			}

			assert.Equal(t, "chatbotgo:file:log-42:v1", metadata.ClientRequestID)
			assert.Equal(t, "file", metadata.Type)
			assert.Equal(t, captureTestRoomID, metadata.Room)
			assert.Equal(t, "12345", metadata.ThreadID)
			assert.Equal(t, 2, metadata.ThreadScope)

			if !assert.Len(t, metadata.Files, 1) {
				return
			}

			assert.Equal(t, 0, metadata.Files[0].Index)
			assert.Equal(t, "report.pdf", metadata.Files[0].FileName)
			assert.Equal(t, "application/pdf", metadata.Files[0].ContentType)
			assert.Equal(t, int64(len(payload)), metadata.Files[0].ByteLength)
			assert.Equal(t, "report.pdf", fileName)
			assert.Equal(t, "application/pdf", contentType)
			assert.Equal(t, payload, gotPayload)

			assert.NoError(t, json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
				Success:   true,
				Delivery:  "queued",
				RequestID: "file-request-1",
				Room:      captureTestRoomID,
				Type:      replyKindFile,
			}))
		case iris.PathReplyStatus + "/file-request-1":
			statusCalls.Add(1)

			assert.NoError(t, json.NewEncoder(w).Encode(iris.ReplyStatusSnapshot{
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

func TestSendFileReplyDowngradesInvalidThreadToRoomRoot(t *testing.T) {
	t.Parallel()

	payload := []byte("html-artifact")
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		metadata, _, _, gotPayload, requestErr := readFileReplyRequest(r)
		if !assert.NoError(t, requestErr) {
			return
		}

		assert.Empty(t, metadata.ThreadID)
		assert.Zero(t, metadata.ThreadScope)
		assert.Equal(t, payload, gotPayload)
		assert.NoError(t, json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
			Success: true, Delivery: testFileDeliverySent, RequestID: "file-root-1",
			Room: captureTestRoomID, Type: replyKindFile,
		}))
	}))

	defer server.Close()

	client := iris.NewH2CClient(server.URL, "bot-token", iris.WithTransport("http1"))
	sender := NewSender(client)

	err := sender.SendFileReply(t.Context(), bottypes.FileReplyCommand{
		RoomID: captureTestRoomID, FileName: "artifact.html", ContentType: "text/html",
		ByteLength: int64(len(payload)), ReaderAt: bytes.NewReader(payload),
		ClientRequestID: "chatbotgo:file:invalid-thread", ThreadID: "thread-alpha", ThreadScope: 2,
	})

	require.NoError(t, err)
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
		if !assert.NoError(t, err) {
			return
		}

		mu.Lock()

		bodies = append(bodies, append([]byte(nil), body...))

		attempt := len(bodies)
		mu.Unlock()

		if attempt == 1 {
			http.Error(w, "rate limited", http.StatusTooManyRequests)

			return
		}

		assert.NoError(t, json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  testFileDeliverySent,
			RequestID: "file-retry-1",
			Room:      captureTestRoomID,
			Type:      replyKindFile,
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

func TestSendFileReplyRejectsUnsafeFileNameBeforeNetwork(t *testing.T) {
	command := invalidFileReplyCommand("../report.pdf", "application/pdf", 1, "invalid-name")

	assertFileReplyRejectedBeforeNetwork(t.Context(), t, command)
}

func TestSendFileReplyRejectsInvalidMIMEBeforeNetwork(t *testing.T) {
	command := invalidFileReplyCommand("report.txt", "text/plain; charset=utf-8", 1, "invalid-mime")

	assertFileReplyRejectedBeforeNetwork(t.Context(), t, command)
}

func TestSendFileReplyRejectsOversizedFileBeforeNetwork(t *testing.T) {
	command := invalidFileReplyCommand("large.bin", "application/octet-stream", 30*1024*1024+1, "oversized")

	assertFileReplyRejectedBeforeNetwork(t.Context(), t, command)
}

func TestSendFileReplyRejectsShortSourceBeforeNetwork(t *testing.T) {
	command := invalidFileReplyCommand("short.bin", "application/octet-stream", 2, "short-source")

	assertFileReplyRejectedBeforeNetwork(t.Context(), t, command)
}

func TestSendFileReplyRejectsCanceledContextBeforeNetwork(t *testing.T) {
	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	command := invalidFileReplyCommand("cancel.bin", "application/octet-stream", 1, "canceled")

	assertFileReplyRejectedBeforeNetwork(ctx, t, command)
}

func invalidFileReplyCommand(fileName, contentType string, byteLength int64, requestSuffix string) bottypes.FileReplyCommand {
	return bottypes.FileReplyCommand{
		RoomID:          captureTestRoomID,
		FileName:        fileName,
		ContentType:     contentType,
		ByteLength:      byteLength,
		ReaderAt:        bytes.NewReader([]byte("x")),
		ClientRequestID: "chatbotgo:file:" + requestSuffix,
	}
}

func assertFileReplyRejectedBeforeNetwork(
	ctx context.Context,
	t *testing.T,
	command bottypes.FileReplyCommand,
) {
	t.Helper()

	var networkCalls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		networkCalls.Add(1)
		w.WriteHeader(http.StatusInternalServerError)
	}))
	defer server.Close()

	client := iris.NewH2CClient(server.URL, "bot-token", iris.WithTransport("http1"))
	sender := NewSender(client)

	err := sender.SendFileReply(ctx, command)

	require.Error(t, err)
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
		_, _, _, payload, requestErr := readFileReplyRequest(r)
		if !assert.NoError(t, requestErr) {
			return
		}

		assert.Equal(t, []byte("path-payload"), payload)
		assert.NoError(t, json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  testFileDeliverySent,
			RequestID: "file-path-1",
			Room:      captureTestRoomID,
			Type:      replyKindFile,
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

func readFileReplyRequest(r *http.Request) (fileReplyMetadata, string, string, []byte, error) {
	reader, err := r.MultipartReader()
	if err != nil {
		return fileReplyMetadata{}, "", "", nil, fmt.Errorf("create multipart reader: %w", err)
	}

	metadataPart, err := reader.NextPart()
	if err != nil {
		return fileReplyMetadata{}, "", "", nil, fmt.Errorf("read metadata part: %w", err)
	}

	if metadataPart.FormName() != "metadata" {
		return fileReplyMetadata{}, "", "", nil, fmt.Errorf("metadata form name: %q", metadataPart.FormName())
	}

	var metadata fileReplyMetadata

	if decodeErr := json.NewDecoder(metadataPart).Decode(&metadata); decodeErr != nil {
		return fileReplyMetadata{}, "", "", nil, fmt.Errorf("decode metadata part: %w", decodeErr)
	}

	if closeErr := metadataPart.Close(); closeErr != nil {
		return fileReplyMetadata{}, "", "", nil, fmt.Errorf("close metadata part: %w", closeErr)
	}

	filePart, err := reader.NextPart()
	if err != nil {
		return fileReplyMetadata{}, "", "", nil, fmt.Errorf("read file part: %w", err)
	}

	if filePart.FormName() != replyKindFile {
		return fileReplyMetadata{}, "", "", nil, fmt.Errorf("file form name: %q", filePart.FormName())
	}

	fileName := filePart.FileName()
	contentType := filePart.Header.Get("Content-Type")

	payload, err := io.ReadAll(filePart)
	if err != nil {
		return fileReplyMetadata{}, "", "", nil, fmt.Errorf("read file payload: %w", err)
	}

	if closeErr := filePart.Close(); closeErr != nil {
		return fileReplyMetadata{}, "", "", nil, fmt.Errorf("close file part: %w", closeErr)
	}

	_, err = reader.NextPart()
	if errors.Is(err, io.EOF) {
		return metadata, fileName, contentType, payload, nil
	}

	if err != nil {
		return fileReplyMetadata{}, "", "", nil, fmt.Errorf("read multipart terminator: %w", err)
	}

	return fileReplyMetadata{}, "", "", nil, errors.New("unexpected extra multipart part")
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
