package app

import (
	"bytes"
	"context"
	"io"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"testing"

	iris "github.com/park285/iris-client-go/iris"
	json "github.com/park285/shared-go/pkg/json"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot"
)

type runtimeFileReplier interface {
	SendFileReply(context.Context, bot.FileReplyCommand) error
	SendFilePathReply(context.Context, bot.FilePathReplyCommand) error
}

func TestBuildReplyRuntimeExposesIrisFileCapability(t *testing.T) {
	t.Parallel()

	payload := []byte("runtime-file")
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		reader, err := r.MultipartReader()
		require.NoError(t, err)

		metadataPart, err := reader.NextPart()
		require.NoError(t, err)
		assert.Equal(t, "metadata", metadataPart.FormName())
		_, err = io.Copy(io.Discard, metadataPart)
		require.NoError(t, err)
		require.NoError(t, metadataPart.Close())

		filePart, err := reader.NextPart()
		require.NoError(t, err)
		gotPayload, err := io.ReadAll(filePart)
		require.NoError(t, err)
		require.NoError(t, filePart.Close())
		assert.Equal(t, payload, gotPayload)

		require.NoError(t, json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "sent",
			RequestID: "runtime-file-1",
			Room:      testRoomID,
			Type:      "file",
		}))
	}))
	defer server.Close()

	cfg := newMemoryHTTPTransportConfig(repoFilePaths{})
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

	err = fileReplier.SendFileReply(t.Context(), bot.FileReplyCommand{
		RoomID:          testRoomID,
		FileName:        "runtime.bin",
		ContentType:     "application/octet-stream",
		ByteLength:      int64(len(payload)),
		ReaderAt:        bytes.NewReader(payload),
		ClientRequestID: "chatbotgo:file:runtime-1",
	})
	require.NoError(t, err)
}
