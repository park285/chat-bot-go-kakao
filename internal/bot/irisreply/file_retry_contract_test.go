package irisreply

import (
	"bytes"
	jsonv2 "encoding/json/v2"
	"net/http"
	"net/http/httptest"
	"sync"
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

	_, err := sender.SendFileReplyConfirmed(t.Context(), bottypes.FileReplyCommand{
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
