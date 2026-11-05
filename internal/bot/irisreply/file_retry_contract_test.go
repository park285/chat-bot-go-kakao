package irisreply

import (
	"bytes"
	jsonv2 "encoding/json/v2"
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"runtime"
	"strings"
	"sync"
	"sync/atomic"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

//nolint:maintidx // 한 HTTP 회귀 테스트에서 retry ownership과 multipart semantic identity를 함께 검증한다.
func TestSendFileReplyRetriesAdmissionInApplicationWithStableSemanticPayload(t *testing.T) {
	t.Parallel()

	payload := []byte("retry-payload")

	var (
		mu           sync.Mutex
		metadata     = make([]fileReplyMetadata, 0, 2)
		fileNames    = make([]string, 0, 2)
		contentTypes = make([]string, 0, 2)
		payloads     = make([][]byte, 0, 2)
	)

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		gotMetadata, fileName, contentType, gotPayload, requestErr := readFileReplyRequest(r)
		if !assert.NoError(t, requestErr) {
			return
		}

		mu.Lock()

		metadata = append(metadata, gotMetadata)
		fileNames = append(fileNames, fileName)
		contentTypes = append(contentTypes, contentType)
		payloads = append(payloads, append([]byte(nil), gotPayload...))

		attempt := len(payloads)
		mu.Unlock()

		if attempt == 1 {
			http.Error(w, "rate limited", http.StatusTooManyRequests)

			return
		}

		assert.NoError(t, jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  testFileDeliverySent,
			RequestID: "file-retry-1",
			Room:      captureTestRoomID,
			Type:      replyKindFile,
		}))
	})))
	defer server.Close()

	client := testutil.NewIrisClient(t, server, "bot-token",
		iris.WithTransport("http1"),
		iris.WithReplyRetry(1),
	)
	sender := NewSender(client)

	sender.retry = retryPolicy{maxAttempts: 2}

	source := &closableReaderAt{reader: bytes.NewReader(payload)}

	err := sender.SendFileReply(t.Context(), bottypes.FileReplyCommand{
		RoomID:          captureTestRoomID,
		FileName:        "retry.bin",
		ContentType:     "application/octet-stream",
		ByteLength:      int64(len(payload)),
		ReaderAt:        source,
		ClientRequestID: "chatbotgo:file:retry-1",
		ThreadID:        "12345",
	})

	require.NoError(t, err)
	assert.False(t, source.closed.Load(), "caller-owned ReaderAt must remain open")

	mu.Lock()
	defer mu.Unlock()

	require.Len(t, payloads, 2)
	assert.Equal(t, metadata[0], metadata[1])
	assert.Equal(t, fileNames[0], fileNames[1])
	assert.Equal(t, contentTypes[0], contentTypes[1])
	assert.Equal(t, payloads[0], payloads[1])
	assert.Equal(t, payload, payloads[0])
	assert.Equal(t, "chatbotgo:file:retry-1", metadata[0].ClientRequestID)
}

//nolint:maintidx // path 교체와 두 multipart attempt의 snapshot/metadata 불변식을 함께 검증한다.
func TestSendFilePathReplyReplaysSnapshotAfterPathReplacement(t *testing.T) {
	if runtime.GOOS != "linux" {
		t.Skip("descriptor replacement verification requires Linux file semantics")
	}

	dir := t.TempDir()
	path := filepath.Join(dir, "report.txt")
	replacementPath := filepath.Join(dir, "replacement.txt")
	originalPayload := []byte("original-path-payload")
	replacementPayload := []byte("replacement-path-payload")

	require.NoError(t, os.WriteFile(path, originalPayload, 0o600))
	require.NoError(t, os.WriteFile(replacementPath, replacementPayload, 0o600))

	before := openFileDescriptorCount(t, path)

	var (
		mu       sync.Mutex
		metadata = make([]fileReplyMetadata, 0, 2)
		payloads = make([][]byte, 0, 2)
	)

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		gotMetadata, fileName, contentType, gotPayload, requestErr := readFileReplyRequest(r)
		if !assert.NoError(t, requestErr) {
			return
		}

		assert.Equal(t, "report.txt", fileName)
		assert.Equal(t, "text/plain", contentType)

		mu.Lock()

		metadata = append(metadata, gotMetadata)
		payloads = append(payloads, append([]byte(nil), gotPayload...))

		attempt := len(payloads)
		mu.Unlock()

		if attempt == 1 {
			if renameErr := os.Rename(replacementPath, path); renameErr != nil {
				t.Errorf("replace path between attempts: %v", renameErr)
				http.Error(w, "replace failed", http.StatusInternalServerError)

				return
			}

			http.Error(w, "rate limited", http.StatusTooManyRequests)

			return
		}

		assert.NoError(t, jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  testFileDeliverySent,
			RequestID: "file-path-retry-1",
			Room:      captureTestRoomID,
			Type:      replyKindFile,
		}))
	})))
	defer server.Close()

	client := testutil.NewIrisClient(t, server, "bot-token",
		iris.WithTransport("http1"),
		iris.WithReplyRetry(1),
	)
	sender := NewSender(client)

	sender.retry = retryPolicy{maxAttempts: 2}

	err := sender.SendFilePathReply(t.Context(), bottypes.FilePathReplyCommand{
		RoomID:          captureTestRoomID,
		Path:            path,
		ClientRequestID: "chatbotgo:file:path-retry-1",
	})

	require.NoError(t, err)
	assert.Equal(t, before, openFileDescriptorCount(t, path))
	assert.Equal(t, replacementPayload, mustReadFile(t, path))

	mu.Lock()
	defer mu.Unlock()

	require.Len(t, payloads, 2)
	assert.Equal(t, metadata[0], metadata[1])
	assert.Equal(t, originalPayload, payloads[0])
	assert.Equal(t, originalPayload, payloads[1])
}

func TestSendFilePathReplyClosesDescriptorAfterRetryFailure(t *testing.T) {
	if runtime.GOOS != "linux" {
		t.Skip("descriptor verification requires /proc/self/fd")
	}

	path := filepath.Join(t.TempDir(), "report.txt")
	require.NoError(t, os.WriteFile(path, []byte("path-payload"), 0o600))

	before := openFileDescriptorCount(t, path)

	var attempts atomic.Int32

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		attempts.Add(1)
		http.Error(w, "unavailable", http.StatusServiceUnavailable)
	})))
	defer server.Close()

	client := testutil.NewIrisClient(t, server, "bot-token",
		iris.WithTransport("http1"),
		iris.WithReplyRetry(1),
	)
	sender := NewSender(client)

	sender.retry = retryPolicy{maxAttempts: 2}

	err := sender.SendFilePathReply(t.Context(), bottypes.FilePathReplyCommand{
		RoomID:          captureTestRoomID,
		Path:            path,
		ClientRequestID: "chatbotgo:file:path-failure-1",
	})

	require.Error(t, err)
	assert.Equal(t, int32(2), attempts.Load())
	assert.Equal(t, before, openFileDescriptorCount(t, path))
}

func TestSendFilePathReplyClosesDescriptorAfterPreparationFailure(t *testing.T) {
	if runtime.GOOS != "linux" {
		t.Skip("descriptor verification requires /proc/self/fd")
	}

	path := t.TempDir()
	before := openFileDescriptorCount(t, path)
	sender := NewSender(newFakeFileCapableClient())

	err := sender.SendFilePathReply(t.Context(), bottypes.FilePathReplyCommand{
		RoomID:          captureTestRoomID,
		Path:            path,
		ClientRequestID: "chatbotgo:file:path-directory-1",
	})

	require.ErrorContains(t, err, "regular file")
	assert.Equal(t, before, openFileDescriptorCount(t, path))
}

func openFileDescriptorCount(t *testing.T, path string) int {
	t.Helper()

	entries, err := os.ReadDir("/proc/self/fd")
	require.NoError(t, err)

	count := 0

	for _, entry := range entries {
		target, readErr := os.Readlink(filepath.Join("/proc/self/fd", entry.Name()))
		if readErr == nil && strings.TrimSuffix(target, " (deleted)") == path {
			count++
		}
	}

	return count
}

func mustReadFile(t *testing.T, path string) []byte {
	t.Helper()

	payload, err := os.ReadFile(path) //nolint:gosec // 테스트가 소유한 임시 디렉터리 경로만 읽는다.
	require.NoError(t, err)

	return payload
}
