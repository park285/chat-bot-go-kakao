package irisreply

import (
	jsonv2 "encoding/json/v2"
	"net/http"
	"net/http/httptest"
	"testing"

	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestSenderExposesOrderedImageReplyCapability(t *testing.T) {
	t.Parallel()

	var sender bottypes.ReplySender = NewSender(&fakeIrisClient{})

	_, ok := sender.(bottypes.OrderedImageReplySender)
	require.True(t, ok)
}

func TestSendImageRepliesSendsGroupedAlbumInOrder(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{}
	sender := NewSender(fake)
	commands := orderedImageReplyCommands()

	require.NoError(t, sender.SendImageReplies(t.Context(), commands))
	require.Empty(t, fake.sentImages)
	require.Len(t, fake.sentMultipleImages, 1)

	call := fake.sentMultipleImages[0]
	require.Equal(t, captureTestRoomID, call.room)
	require.Equal(t, [][]byte{
		commands[0].ImageData,
		commands[1].ImageData,
		commands[2].ImageData,
	}, call.images)
	require.NotEmpty(t, draw.BatchClientRequestID(commands))
	require.NotEmpty(t, call.opts)
}

func TestSendImageRepliesSendsGroupedAlbumMetadata(t *testing.T) {
	t.Parallel()

	type imageMetadata struct {
		Type            string `json:"type"`
		ClientRequestID string `json:"clientRequestId"`
		Images          []any  `json:"images"`
	}

	var (
		gotMetadata []imageMetadata
		postCount   int
	)

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		postCount++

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

		if err := jsonv2.Unmarshal([]byte(metadataValues[0]), &metadata); err != nil {
			t.Errorf("decode metadata: %v", err)
			http.Error(w, "bad metadata", http.StatusBadRequest)

			return
		}

		gotMetadata = append(gotMetadata, metadata)

		if err := jsonv2.MarshalWrite(w, iris.ReplyAcceptedResponse{
			Success:   true,
			Delivery:  "sent",
			RequestID: "request-id",
			Room:      captureTestRoomID,
			Type:      "image_multiple",
		}); err != nil {
			t.Errorf("encode response: %v", err)
		}
	}))

	defer server.Close()

	commands := orderedImageReplyCommands()
	sender := NewSender(iris.NewAPIClient(server.URL, "", iris.WithTransport("http1")))

	require.NoError(t, sender.SendImageReplies(t.Context(), commands))
	require.Equal(t, 1, postCount)
	require.Len(t, gotMetadata, 1)
	require.Equal(t, "image_multiple", gotMetadata[0].Type)
	require.Len(t, gotMetadata[0].Images, len(commands))
	require.Equal(t, draw.BatchClientRequestID(commands), gotMetadata[0].ClientRequestID)
}

func TestSendImageRepliesDelegatesSingleCommandToImageReply(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{}
	sender := NewSender(fake)
	commands := orderedImageReplyCommands()[:1]

	require.NoError(t, sender.SendImageReplies(t.Context(), commands))
	require.Len(t, fake.sentImages, 1)
	require.Empty(t, fake.sentMultipleImages)
	require.Equal(t, commands[0].ImageData, fake.sentImages[0].imageData)
}

func TestSendImageRepliesRetriesWholeGroupedAlbum(t *testing.T) {
	t.Parallel()

	transientErr := &iris.HTTPError{StatusCode: http.StatusServiceUnavailable}
	fake := &fakeIrisClient{sendImageErrs: []error{transientErr, nil}}
	sender := newFastRetryIrisReplySender(fake)
	commands := orderedImageReplyCommands()

	require.NoError(t, sender.SendImageReplies(t.Context(), commands))
	require.Empty(t, fake.sentImages)
	require.Len(t, fake.sentMultipleImages, 2)
	require.Equal(t, fake.sentMultipleImages[0].images, fake.sentMultipleImages[1].images)
	require.Equal(t, [][]byte{
		commands[0].ImageData,
		commands[1].ImageData,
		commands[2].ImageData,
	}, fake.sentMultipleImages[0].images)
}

func orderedImageReplyCommands() []bottypes.ImageReplyCommand {
	return []bottypes.ImageReplyCommand{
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
