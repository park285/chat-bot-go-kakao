package app

import (
	"bytes"
	"context"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"testing"

	iris "github.com/park285/iris-client-go/iris"
	json "github.com/park285/shared-go/pkg/json"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type runtimeFileReplier interface {
	SendFileReply(context.Context, types.FileReplyCommand) error
	SendFilePathReply(context.Context, types.FilePathReplyCommand) error
}

func TestBuildReplyRuntimeExposesIrisFileCapability(t *testing.T) {
	t.Parallel()

	payload := []byte("runtime-file")
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		gotPayload, requestErr := readRuntimeFilePayload(r)
		if !assert.NoError(t, requestErr) {
			return
		}

		assert.Equal(t, payload, gotPayload)

		assert.NoError(t, json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "sent",
			RequestID: "runtime-file-1",
			Room:      testRoomID,
			Type:      "file",
		}))
	}))

	defer server.Close()

	cfg := newBotHTTPTransportConfig(repoFilePaths{})

	cfg.IrisBaseURL = server.URL
	cfg.IrisBotToken = "bot-token"
	cfg.IrisWebhookToken = "webhook-token"

	replies, err := buildReplyRuntime(&botBuildInput{
		Cfg:    cfg,
		Logger: slog.New(slog.DiscardHandler),
	}, iris.NewH2CClient(server.URL, "bot-token", iris.WithTransport("http1")))
	require.NoError(t, err)

	fileReplier, ok := replies.ReplySender.(runtimeFileReplier)
	require.True(t, ok, "production reply sender must expose the optional Iris file capability")

	err = fileReplier.SendFileReply(t.Context(), types.FileReplyCommand{
		RoomID:          testRoomID,
		FileName:        "runtime.bin",
		ContentType:     "application/octet-stream",
		ByteLength:      int64(len(payload)),
		ReaderAt:        bytes.NewReader(payload),
		ClientRequestID: "chatbotgo:file:runtime-1",
	})
	require.NoError(t, err)
}

func readRuntimeFilePayload(r *http.Request) ([]byte, error) {
	reader, err := r.MultipartReader()
	if err != nil {
		return nil, fmt.Errorf("create runtime multipart reader: %w", err)
	}

	metadataPart, err := reader.NextPart()
	if err != nil {
		return nil, fmt.Errorf("read runtime metadata part: %w", err)
	}

	if metadataPart.FormName() != "metadata" {
		return nil, fmt.Errorf("runtime metadata form name: %q", metadataPart.FormName())
	}

	if _, copyErr := io.Copy(io.Discard, metadataPart); copyErr != nil {
		return nil, fmt.Errorf("discard runtime metadata: %w", copyErr)
	}

	if closeErr := metadataPart.Close(); closeErr != nil {
		return nil, fmt.Errorf("close runtime metadata part: %w", closeErr)
	}

	filePart, err := reader.NextPart()
	if err != nil {
		return nil, fmt.Errorf("read runtime file part: %w", err)
	}

	payload, err := io.ReadAll(filePart)
	if err != nil {
		return nil, fmt.Errorf("read runtime file payload: %w", err)
	}

	if closeErr := filePart.Close(); closeErr != nil {
		return nil, fmt.Errorf("close runtime file part: %w", closeErr)
	}

	return payload, nil
}
