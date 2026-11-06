package irisreply

import (
	"bytes"
	"context"
	jsonv2 "encoding/json/v2"
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"sync"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

type inPlaceSnapshotRetryServer struct {
	t              *testing.T
	path           string
	originalInfo   os.FileInfo
	mutatedPayload []byte
	mu             sync.Mutex
	payloads       [][]byte
}

func (s *inPlaceSnapshotRetryServer) ServeHTTP(w http.ResponseWriter, r *http.Request) {
	_, _, _, payload, err := readFileReplyRequest(r)
	if !assert.NoError(s.t, err) {
		return
	}

	attempt := s.record(payload)
	if attempt == 1 {
		s.mutateAndReject(w)

		return
	}

	assert.NoError(s.t, jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
		Success:   true,
		Delivery:  testFileDeliverySent,
		RequestID: "file-path-in-place-retry-1",
		Room:      captureTestRoomID,
		Type:      replyKindFile,
	}))
}

func (s *inPlaceSnapshotRetryServer) record(payload []byte) int {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.payloads = append(s.payloads, append([]byte(nil), payload...))

	return len(s.payloads)
}

func (s *inPlaceSnapshotRetryServer) mutateAndReject(w http.ResponseWriter) {
	if err := os.WriteFile(s.path, s.mutatedPayload, 0o600); err != nil {
		s.t.Errorf("mutate path in place between attempts: %v", err)
		http.Error(w, "mutation failed", http.StatusInternalServerError)

		return
	}

	mutatedInfo, err := os.Stat(s.path)
	if err != nil || !os.SameFile(s.originalInfo, mutatedInfo) {
		s.t.Errorf("path mutation did not preserve inode: %v", err)
		http.Error(w, "inode changed", http.StatusInternalServerError)

		return
	}

	http.Error(w, "rate limited", http.StatusTooManyRequests)
}

func (s *inPlaceSnapshotRetryServer) capturedPayloads() [][]byte {
	s.mu.Lock()
	defer s.mu.Unlock()

	return append([][]byte(nil), s.payloads...)
}

func TestSendFilePathReplyReplaysSnapshotAfterInPlaceMutation(t *testing.T) {
	path := filepath.Join(t.TempDir(), "report.txt")
	originalPayload := []byte("original-path-payload")
	mutatedPayload := bytes.Repeat([]byte("x"), len(originalPayload))

	require.NoError(t, os.WriteFile(path, originalPayload, 0o600))

	originalInfo, err := os.Stat(path)
	require.NoError(t, err)

	handler := &inPlaceSnapshotRetryServer{
		t: t, path: path, originalInfo: originalInfo, mutatedPayload: mutatedPayload,
	}
	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, handler))

	defer server.Close()

	client := testutil.NewIrisClient(t, server, "bot-token", iris.WithReplyRetry(1))
	sender := NewSender(client)

	sender.retry = retryPolicy{maxAttempts: 2}

	err = sender.SendFilePathReply(t.Context(), bottypes.FilePathReplyCommand{
		RoomID: captureTestRoomID, Path: path, ClientRequestID: "chatbotgo:file:path-in-place-retry-1",
	})

	require.NoError(t, err)
	assert.Equal(t, mutatedPayload, mustReadFile(t, path))

	payloads := handler.capturedPayloads()
	require.Len(t, payloads, 2)
	assert.Equal(t, originalPayload, payloads[0])
	assert.Equal(t, originalPayload, payloads[1])
}

func TestSnapshotFilePathReplyRejectsOversizedFileBeforeAllocation(t *testing.T) {
	path := filepath.Join(t.TempDir(), "oversized.bin")
	require.NoError(t, os.WriteFile(path, []byte("x"), 0o600))
	require.NoError(t, os.Truncate(path, maxFilePathReplyBytes+1))

	_, err := snapshotFilePathReply(t.Context(), bottypes.FilePathReplyCommand{Path: path})

	require.ErrorContains(t, err, "exceeds")
}

func TestSnapshotFilePathReplyStopsBeforeOpenWhenContextCanceled(t *testing.T) {
	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	_, err := snapshotFilePathReply(ctx, bottypes.FilePathReplyCommand{Path: filepath.Join(t.TempDir(), "missing.bin")})

	require.ErrorIs(t, err, context.Canceled)
}
