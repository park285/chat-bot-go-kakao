package irisreply

import (
	"bytes"
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"testing"

	iris "github.com/park285/iris-client-go/v2/iris"
	json "github.com/park285/shared-go/pkg/json"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestSendFileReplyNormalizesInboundThreadScopeToKakaoFileScope(t *testing.T) {
	t.Parallel()

	payload := []byte("attachment")

	server := newFileThreadScopeServer(t, payload)
	defer server.Close()

	client := iris.NewH2CClient(server.URL, "bot-token", iris.WithTransport("http1"))
	sender := NewSender(client)

	err := sender.SendFileReply(t.Context(), bottypes.FileReplyCommand{
		RoomID:          captureTestRoomID,
		FileName:        "attachment.txt",
		ContentType:     "text/plain",
		ByteLength:      int64(len(payload)),
		ReaderAt:        bytes.NewReader(payload),
		ClientRequestID: "chatbotgo:file:thread-scope",
		ThreadID:        "12345",
		ThreadScope:     3,
	})

	require.NoError(t, err)
}

func TestSendFilePathReplyNormalizesInboundThreadScopeToKakaoFileScope(t *testing.T) {
	t.Parallel()

	payload := []byte("path-attachment")
	path := filepath.Join(t.TempDir(), "attachment.txt")
	require.NoError(t, os.WriteFile(path, payload, 0o600))

	server := newFileThreadScopeServer(t, payload)
	defer server.Close()

	client := iris.NewH2CClient(server.URL, "bot-token", iris.WithTransport("http1"))
	sender := NewSender(client)

	err := sender.SendFilePathReply(t.Context(), bottypes.FilePathReplyCommand{
		RoomID:          captureTestRoomID,
		Path:            path,
		ContentType:     "text/plain",
		ClientRequestID: "chatbotgo:file:path-thread-scope",
		ThreadID:        "12345",
		ThreadScope:     3,
	})

	require.NoError(t, err)
}

func newFileThreadScopeServer(t *testing.T, wantPayload []byte) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		metadata, _, _, payload, err := readFileReplyRequest(r)
		if !assert.NoError(t, err) {
			return
		}

		assert.Equal(t, "12345", metadata.ThreadID)
		assert.Equal(t, irisFileThreadScope, metadata.ThreadScope)
		assert.Equal(t, wantPayload, payload)
		assert.NoError(t, json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  testFileDeliverySent,
			RequestID: "file-thread-scope",
			Room:      captureTestRoomID,
			Type:      replyKindFile,
		}))
	}))
}
