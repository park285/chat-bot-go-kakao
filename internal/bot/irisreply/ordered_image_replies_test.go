package irisreply

import (
	"encoding/json"
	"errors"
	"net/http"
	"net/http/httptest"
	"testing"

	iris "github.com/park285/iris-client-go/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
)

func TestSenderExposesOrderedImageReplyCapability(t *testing.T) {
	t.Parallel()

	var sender draw.ReplySender = NewSender(&fakeIrisClient{})

	_, ok := sender.(draw.OrderedImageReplySender)
	require.True(t, ok)
}

func TestSendImageRepliesPreservesSeparateReplyOrder(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{}
	sender := NewSender(fake)
	commands := orderedImageReplyCommands()

	require.NoError(t, sender.SendImageReplies(t.Context(), commands))
	require.Len(t, fake.sentImages, len(commands))

	for index, call := range fake.sentImages {
		require.Equal(t, commands[index].RoomID, call.room)
		require.Equal(t, commands[index].ImageData, call.imageData)
		require.NotEmpty(t, call.opts)
	}
}

func TestSendImageRepliesPreservesPerReplyClientRequestIDs(t *testing.T) {
	t.Parallel()

	type imageMetadata struct {
		ClientRequestID string `json:"clientRequestId"`
		Images          []any  `json:"images"`
	}

	var gotMetadata []imageMetadata

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		r.Body = http.MaxBytesReader(w, r.Body, 1<<20)
		if err := r.ParseMultipartForm(1 << 20); err != nil { //nolint:gosec // MaxBytesReader가 body 상한을 적용한다.
			t.Errorf("ParseMultipartForm() error = %v", err)
			http.Error(w, "bad multipart", http.StatusBadRequest)

			return
		}

		metadataValues := r.MultipartForm.Value["metadata"]
		if len(metadataValues) != 1 {
			t.Errorf("metadata values = %d, want 1", len(metadataValues))
			http.Error(w, "bad metadata", http.StatusBadRequest)

			return
		}

		var metadata imageMetadata

		if err := json.Unmarshal([]byte(metadataValues[0]), &metadata); err != nil {
			t.Errorf("decode metadata: %v", err)
			http.Error(w, "bad metadata", http.StatusBadRequest)

			return
		}

		gotMetadata = append(gotMetadata, metadata)

		if err := json.NewEncoder(w).Encode(iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "sent",
			RequestID: "request-id",
			Room:      captureTestRoomID,
			Type:      testReplyKindImage,
		}); err != nil {
			t.Errorf("encode response: %v", err)
		}
	}))

	defer server.Close()

	commands := orderedImageReplyCommands()
	sender := NewSender(iris.NewH2CClient(server.URL, "", iris.WithTransport("http1")))

	require.NoError(t, sender.SendImageReplies(t.Context(), commands))
	require.Len(t, gotMetadata, len(commands))

	for index, metadata := range gotMetadata {
		require.Equal(t, commands[index].ClientRequestID, metadata.ClientRequestID)
		require.Len(t, metadata.Images, 1)
	}
}

func TestSendImageRepliesStopsAtFirstFailure(t *testing.T) {
	t.Parallel()

	permanentErr := errors.New("permanent image send failure")
	fake := &fakeIrisClient{sendImageErrs: []error{nil, permanentErr}}
	sender := NewSender(fake)

	sender.retry.maxAttempts = 1

	commands := orderedImageReplyCommands()

	err := sender.SendImageReplies(t.Context(), commands)

	require.ErrorIs(t, err, permanentErr)
	require.ErrorContains(t, err, "2 of 3")
	require.Len(t, fake.sentImages, 2)
	require.Equal(t, commands[0].ImageData, fake.sentImages[0].imageData)
	require.Equal(t, commands[1].ImageData, fake.sentImages[1].imageData)
}

func TestSendImageRepliesRetriesCurrentReplyBeforeAdvancing(t *testing.T) {
	t.Parallel()

	transientErr := &iris.HTTPError{StatusCode: http.StatusServiceUnavailable}
	fake := &fakeIrisClient{sendImageErrs: []error{nil, transientErr, nil, nil}}
	sender := newFastRetryIrisReplySender(fake)
	commands := orderedImageReplyCommands()

	require.NoError(t, sender.SendImageReplies(t.Context(), commands))
	require.Len(t, fake.sentImages, 4)
	require.Equal(t, commands[0].ImageData, fake.sentImages[0].imageData)
	require.Equal(t, commands[1].ImageData, fake.sentImages[1].imageData)
	require.Equal(t, commands[1].ImageData, fake.sentImages[2].imageData)
	require.Equal(t, commands[2].ImageData, fake.sentImages[3].imageData)
}

func orderedImageReplyCommands() []draw.ImageReplyCommand {
	return []draw.ImageReplyCommand{
		{
			RoomID:          captureTestRoomID,
			ImageData:       []byte("first-card"),
			MIMEType:        "image/png",
			ClientRequestID: "help-card-1",
		},
		{
			RoomID:          captureTestRoomID,
			ImageData:       []byte("second-card"),
			MIMEType:        "image/png",
			ClientRequestID: "help-card-2",
		},
		{
			RoomID:          captureTestRoomID,
			ImageData:       []byte("third-card"),
			MIMEType:        "image/png",
			ClientRequestID: "help-card-3",
		},
	}
}
