package app

import (
	"bytes"
	"context"
	jsonv2 "encoding/json/v2"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"sync"
	"sync/atomic"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

type runtimeFileReplier interface {
	SendFileReplyConfirmed(context.Context, types.FileReplyCommand) (irisreply.DeliveryOutcome, error)
}

func TestBuildReplyRuntimeExposesIrisFileCapability(t *testing.T) {
	t.Parallel()

	payload := []byte("runtime-file")
	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		gotPayload, requestErr := readRuntimeFilePayload(r)
		if !assert.NoError(t, requestErr) {
			return
		}

		assert.Equal(t, payload, gotPayload)

		assert.NoError(t, jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  string(iris.ReplyStatusHandoffCompleted),
			RequestID: "runtime-file-1",
			Room:      testRoomID,
			Type:      "file",
		}))
	})))

	defer server.Close()

	cfg := newBotHTTPTransportConfig(repoFilePaths{})

	cfg.IrisBaseURL = server.URL
	cfg.IrisBotToken = testIrisBotToken
	cfg.IrisWebhookToken = "webhook-token"

	replies, err := buildReplyRuntime(&botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.DiscardHandler),
	}, testutil.NewIrisClient(t, server, testIrisBotToken))
	require.NoError(t, err)

	fileReplier, ok := replies.ReplySender.(runtimeFileReplier)
	require.True(t, ok, "production reply sender must expose the optional Iris file capability")

	_, err = fileReplier.SendFileReplyConfirmed(t.Context(), types.FileReplyCommand{
		RoomID:          testRoomID,
		FileName:        "runtime.bin",
		ContentType:     "application/octet-stream",
		ByteLength:      int64(len(payload)),
		ReaderAt:        bytes.NewReader(payload),
		ClientRequestID: "chatbotgo:file:runtime-1",
	})
	require.NoError(t, err)
}

func TestBuildReplyRuntimeRetriesFileAdmissionAfterSDKSingleAttempt(t *testing.T) {
	t.Parallel()

	payload := []byte("runtime-file-retry")

	var (
		attempts atomic.Int32
		mu       sync.Mutex
		requests []runtimeFileRequest
	)

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		request, requestErr := readRuntimeFileRequest(r)
		if requestErr != nil {
			t.Errorf("read runtime file request: %v", requestErr)
			http.Error(w, "bad multipart", http.StatusBadRequest)

			return
		}

		mu.Lock()

		requests = append(requests, request)

		mu.Unlock()

		if attempts.Add(1) == 1 {
			http.Error(w, "rate limited", http.StatusTooManyRequests)

			return
		}

		assert.NoError(t, jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  string(iris.ReplyStatusHandoffCompleted),
			RequestID: "runtime-file-retry-1",
			Room:      testRoomID,
			Type:      "file",
		}))
	})))
	defer server.Close()

	fileReplier := buildProductionRuntimeFileReplier(t, server)
	outcome, err := fileReplier.SendFileReplyConfirmed(t.Context(), runtimeFileReplyCommand(payload, "admission-retry-1"))

	require.NoError(t, err)
	assert.Equal(t, irisreply.DeliveryFresh, outcome)
	assert.Equal(t, int32(2), attempts.Load(), "application retry must add the second attempt")
	assertRuntimeFileRequestsSemanticallyEqual(t, requests, payload)
}

func TestBuildReplyRuntimeRetriesFileStatusWithoutReadmitting(t *testing.T) {
	t.Parallel()

	payload := []byte("runtime-file-status-retry")

	var (
		sendAttempts   atomic.Int32
		statusAttempts atomic.Int32
		mu             sync.Mutex
		requests       []runtimeFileRequest
	)

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case iris.PathReply:
			request, requestErr := readRuntimeFileRequest(r)
			if requestErr != nil {
				t.Errorf("read runtime file request: %v", requestErr)
				http.Error(w, "bad multipart", http.StatusBadRequest)

				return
			}

			mu.Lock()

			requests = append(requests, request)

			mu.Unlock()

			sendAttempts.Add(1)

			assert.NoError(t, jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
				Success:   true,
				Delivery:  "queued",
				RequestID: "runtime-file-status-retry-1",
				Room:      testRoomID,
				Type:      "file",
				Duplicate: new(false),
			}))
		case iris.PathReplyStatus + "/runtime-file-status-retry-1":
			if statusAttempts.Add(1) == 1 {
				http.Error(w, "temporary status failure", http.StatusServiceUnavailable)

				return
			}

			assert.NoError(t, jsonv2.MarshalWrite(w, iris.ReplyStatusSnapshot{
				RequestID: "runtime-file-status-retry-1",
				State:     string(iris.ReplyStatusHandoffCompleted),
			}))
		default:
			t.Errorf("unexpected path %q", r.URL.Path)
			http.Error(w, "unexpected path", http.StatusNotFound)
		}
	})))
	defer server.Close()

	fileReplier := buildProductionRuntimeFileReplier(t, server)
	outcome, err := fileReplier.SendFileReplyConfirmed(t.Context(), runtimeFileReplyCommand(payload, "status-retry-1"))

	require.NoError(t, err)
	assert.Equal(t, irisreply.DeliveryFresh, outcome)
	assert.Equal(t, int32(1), sendAttempts.Load(), "status retry must retain the accepted file request")
	assert.Equal(t, int32(2), statusAttempts.Load())

	mu.Lock()
	defer mu.Unlock()

	require.Len(t, requests, 1)
	assert.Equal(t, "chatbotgo:file:runtime:status-retry-1", requests[0].Metadata.ClientRequestID)
	assertRuntimeFileRequest(t, requests[0], payload)
}

func buildProductionRuntimeFileReplier(t *testing.T, server *httptest.Server) runtimeFileReplier {
	t.Helper()

	cfg := newBotHTTPTransportConfig(repoFilePaths{})

	cfg.IrisBaseURL = server.URL
	cfg.IrisBotToken = testIrisBotToken

	client := newProductionIrisTestClient(t, server)

	replies, err := buildReplyRuntime(&botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.DiscardHandler),
	}, client)
	require.NoError(t, err)

	fileReplier, ok := replies.ReplySender.(runtimeFileReplier)
	require.True(t, ok, "production reply sender must expose the optional Iris file capability")

	return fileReplier
}

func runtimeFileReplyCommand(payload []byte, requestSuffix string) types.FileReplyCommand {
	return types.FileReplyCommand{
		RoomID:          testRoomID,
		FileName:        "runtime.bin",
		ContentType:     "application/octet-stream",
		ByteLength:      int64(len(payload)),
		ReaderAt:        bytes.NewReader(payload),
		ClientRequestID: "chatbotgo:file:runtime:" + requestSuffix,
		ThreadID:        "12345",
	}
}

func assertRuntimeFileRequestsSemanticallyEqual(
	t *testing.T,
	requests []runtimeFileRequest,
	wantPayload []byte,
) {
	t.Helper()

	require.Len(t, requests, 2)
	assert.Equal(t, requests[0].Metadata, requests[1].Metadata)
	assert.Equal(t, requests[0].FileName, requests[1].FileName)
	assert.Equal(t, requests[0].ContentType, requests[1].ContentType)
	assert.Equal(t, requests[0].Payload, requests[1].Payload)
	assertRuntimeFileRequest(t, requests[0], wantPayload)
}

func assertRuntimeFileRequest(t *testing.T, request runtimeFileRequest, wantPayload []byte) {
	t.Helper()

	assert.Equal(t, wantPayload, request.Payload)
	assert.Equal(t, "runtime.bin", request.FileName)
	assert.Equal(t, "application/octet-stream", request.ContentType)
	assert.NotEmpty(t, request.Metadata.ClientRequestID)
	assert.Equal(t, "file", request.Metadata.Type)
	assert.Equal(t, testRoomID, request.Metadata.Room)
	assert.Equal(t, "12345", request.Metadata.ThreadID)
	require.Len(t, request.Metadata.Files, 1)
	assert.Equal(t, "runtime.bin", request.Metadata.Files[0].FileName)
	assert.Equal(t, "application/octet-stream", request.Metadata.Files[0].ContentType)
	assert.Equal(t, int64(len(wantPayload)), request.Metadata.Files[0].ByteLength)
}

type runtimeFileRequest struct {
	Metadata    runtimeFileMetadata
	FileName    string
	ContentType string
	Payload     []byte
}

type runtimeFileMetadata struct {
	ClientRequestID string `json:"clientRequestId"`
	Type            string `json:"type"`
	Room            string `json:"room"`
	ThreadID        string `json:"threadId"`
	Files           []struct {
		Index       int    `json:"index"`
		SHA256Hex   string `json:"sha256Hex"`
		ByteLength  int64  `json:"byteLength"`
		ContentType string `json:"contentType"`
		FileName    string `json:"fileName"`
	} `json:"files"`
}

func readRuntimeFilePayload(r *http.Request) ([]byte, error) {
	request, err := readRuntimeFileRequest(r)
	if err != nil {
		return nil, fmt.Errorf("read runtime file payload: %w", err)
	}

	return request.Payload, nil
}

func readRuntimeFileRequest(r *http.Request) (runtimeFileRequest, error) {
	reader, err := r.MultipartReader()
	if err != nil {
		return runtimeFileRequest{}, fmt.Errorf("create runtime multipart reader: %w", err)
	}

	metadataPart, err := reader.NextPart()
	if err != nil {
		return runtimeFileRequest{}, fmt.Errorf("read runtime metadata part: %w", err)
	}

	if metadataPart.FormName() != "metadata" {
		return runtimeFileRequest{}, fmt.Errorf("runtime metadata form name: %q", metadataPart.FormName())
	}

	var metadata runtimeFileMetadata

	if decodeErr := jsonv2.UnmarshalRead(metadataPart, &metadata); decodeErr != nil {
		return runtimeFileRequest{}, fmt.Errorf("decode runtime metadata: %w", decodeErr)
	}

	if closeErr := metadataPart.Close(); closeErr != nil {
		return runtimeFileRequest{}, fmt.Errorf("close runtime metadata part: %w", closeErr)
	}

	filePart, err := reader.NextPart()
	if err != nil {
		return runtimeFileRequest{}, fmt.Errorf("read runtime file part: %w", err)
	}

	fileName := filePart.FileName()
	contentType := filePart.Header.Get("Content-Type")

	payload, err := io.ReadAll(filePart)
	if err != nil {
		return runtimeFileRequest{}, fmt.Errorf("read runtime file payload: %w", err)
	}

	if closeErr := filePart.Close(); closeErr != nil {
		return runtimeFileRequest{}, fmt.Errorf("close runtime file part: %w", closeErr)
	}

	return runtimeFileRequest{
		Metadata:    metadata,
		FileName:    fileName,
		ContentType: contentType,
		Payload:     payload,
	}, nil
}
