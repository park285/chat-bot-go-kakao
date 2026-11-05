package irisreply

import (
	"net/http"
	"net/http/httptest"
	"os"
	"path/filepath"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func newReissueFileServer(
	t *testing.T,
	respond func(clientRequestID string) reissueResponse,
) (*httptest.Server, *reissueRecorder) {
	t.Helper()

	recorder := &reissueRecorder{}
	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		metadata, _, _, payload, err := readFileReplyRequest(r)
		if err != nil {
			t.Errorf("read file reply request: %v", err)

			return
		}

		recorder.record(reissueRequest{
			clientRequestID: metadata.ClientRequestID,
			room:            metadata.Room,
			replyType:       metadata.Type,
			payload:         payload,
		})
		writeReissueResponse(t, w, respond(metadata.ClientRequestID))
	})))

	return server, recorder
}

func TestFileReplyPreHandoffConflictReissuesClientRequestID(t *testing.T) {
	t.Parallel()

	command := validFileReplyCommand()
	base := command.ClientRequestID
	payload := []byte("payload")

	server, recorder := newReissueFileServer(t, respondConflict(map[string]string{
		base: iris.HTTPErrorCodeClientRequestIDFailed,
	}, nil))

	defer server.Close()

	sender := NewSender(testutil.NewIrisClient(t, server, ""))

	sender.retry.maxAttempts = 1

	outcome, err := sender.SendFileReplyConfirmed(t.Context(), command)

	require.NoError(t, err)
	require.Equal(t, DeliveryFresh, outcome)
	require.Equal(t, []string{base, base + ":r1"}, recorder.clientRequestIDs())

	for _, request := range recorder.snapshot() {
		require.Equal(t, command.RoomID, request.room)
		require.Equal(t, payload, request.payload)
	}
}

func TestFilePathReplyPreHandoffConflictReissuesClientRequestID(t *testing.T) {
	t.Parallel()

	payload := []byte("file-path-payload")
	path := filepath.Join(t.TempDir(), "report.bin")

	require.NoError(t, os.WriteFile(path, payload, 0o600))

	const base = "chatbotgo:filepath:test-1"

	server, recorder := newReissueFileServer(t, respondConflict(map[string]string{
		base:         iris.HTTPErrorCodeClientRequestIDFailed,
		base + ":r1": iris.HTTPErrorCodeClientRequestIDFailed,
	}, nil))

	defer server.Close()

	sender := NewSender(testutil.NewIrisClient(t, server, ""))

	sender.retry.maxAttempts = 1

	require.NoError(t, sender.SendFilePathReply(t.Context(), bottypes.FilePathReplyCommand{
		RoomID:          captureTestRoomID,
		Path:            path,
		ClientRequestID: base,
	}))
	require.Equal(t, []string{base, base + ":r1", base + ":r2"}, recorder.clientRequestIDs())

	for _, request := range recorder.snapshot() {
		require.Equal(t, captureTestRoomID, request.room)
		require.Equal(t, payload, request.payload)
	}
}

func TestFilePathReplyKeepsNonPreHandoffConflictsTerminal(t *testing.T) {
	t.Parallel()

	path := filepath.Join(t.TempDir(), "report.bin")

	require.NoError(t, os.WriteFile(path, []byte("file-path-payload"), 0o600))

	const base = "chatbotgo:filepath:test-2"

	server, recorder := newReissueFileServer(t, respondConflict(map[string]string{
		base: iris.HTTPErrorCodeClientRequestIDOutcomeUnknown,
	}, nil))

	defer server.Close()

	sender := NewSender(testutil.NewIrisClient(t, server, ""))

	sender.retry.maxAttempts = 1

	err := sender.SendFilePathReply(t.Context(), bottypes.FilePathReplyCommand{
		RoomID:          captureTestRoomID,
		Path:            path,
		ClientRequestID: base,
	})

	require.Error(t, err)
	require.Equal(t, []string{base}, recorder.clientRequestIDs())
}
