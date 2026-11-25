package irisreply

import (
	"context"
	"log/slog"
	"testing"

	iris "github.com/park285/iris-client-go/v6/iris"
	"github.com/stretchr/testify/require"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const testImageDeliveryQueued = "queued"

type fakeConfirmedIrisSender struct {
	sentImages         []fakeConfirmedSentImage
	sentMultipleImages []fakeConfirmedSentMultipleImage
	statusRequests     []string
	imageAccepted      *iris.ReplyAcceptedResponse
	useImageAccepted   bool
}

type fakeConfirmedSentImage struct {
	room      string
	imageData []byte
	opts      []iris.SendOption
}

type fakeConfirmedSentMultipleImage struct {
	room   string
	images [][]byte
	opts   []iris.SendOption
}

func (f *fakeConfirmedIrisSender) SendMessage(_ context.Context, _, _ string, _ ...iris.SendOption) error {
	return nil
}

func (f *fakeConfirmedIrisSender) SendMessageAccepted(_ context.Context, room, _ string, _ ...iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
	return fakeConfirmedAccepted(room, "text"), nil
}

func (f *fakeConfirmedIrisSender) SendImage(_ context.Context, room string, imageData []byte, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
	f.sentImages = append(f.sentImages, fakeConfirmedSentImage{
		room:      room,
		imageData: append([]byte(nil), imageData...),
		opts:      opts,
	})

	if f.useImageAccepted {
		return f.imageAccepted, nil
	}

	return fakeConfirmedAccepted(room, "image"), nil
}

func (f *fakeConfirmedIrisSender) SendMultipleImages(_ context.Context, room string, images [][]byte, opts ...iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
	copiedImages := make([][]byte, len(images))
	for i, image := range images {
		copiedImages[i] = append([]byte(nil), image...)
	}

	f.sentMultipleImages = append(f.sentMultipleImages, fakeConfirmedSentMultipleImage{
		room:   room,
		images: copiedImages,
		opts:   opts,
	})

	return fakeConfirmedAccepted(room, "image_multiple"), nil
}

func (f *fakeConfirmedIrisSender) SendMarkdown(_ context.Context, room, _ string, _ ...iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
	return fakeConfirmedAccepted(room, "markdown"), nil
}

func (f *fakeConfirmedIrisSender) GetReplyStatus(_ context.Context, requestID string) (*iris.ReplyStatusSnapshot, error) {
	f.statusRequests = append(f.statusRequests, requestID)

	return &iris.ReplyStatusSnapshot{RequestID: requestID, State: testFileDeliverySent}, nil
}

func fakeConfirmedAccepted(room, replyType string) *iris.ReplyAcceptedResponse {
	return &iris.ReplyAcceptedResponse{
		Success:   true,
		Delivery:  testFileDeliverySent,
		RequestID: "req-confirmed",
		Room:      room,
		Type:      replyType,
	}
}

func TestConfirmedIrisImageReplySenderSendsGroupedAlbum(t *testing.T) {
	t.Parallel()

	fake := &fakeConfirmedIrisSender{}
	sender := NewConfirmedIrisImageReplySender(fake, slog.New(slog.DiscardHandler))
	commands := confirmedBatchImageReplyCommands()

	require.NoError(t, sender.SendImageReplies(t.Context(), commands))
	require.Empty(t, fake.sentImages)
	require.Len(t, fake.sentMultipleImages, 1)
	require.Equal(t, [][]byte{
		commands[0].ImageData,
		commands[1].ImageData,
		commands[2].ImageData,
	}, fake.sentMultipleImages[0].images)
	require.Empty(t, fake.statusRequests)
}

func TestConfirmedIrisImageReplySenderDelegatesSingleCommand(t *testing.T) {
	t.Parallel()

	fake := &fakeConfirmedIrisSender{}
	sender := NewConfirmedIrisImageReplySender(fake, slog.New(slog.DiscardHandler))
	commands := confirmedBatchImageReplyCommands()[:1]

	require.NoError(t, sender.SendImageReplies(t.Context(), commands))
	require.Len(t, fake.sentImages, 1)
	require.Empty(t, fake.sentMultipleImages)
	require.Equal(t, commands[0].ImageData, fake.sentImages[0].imageData)
	require.Empty(t, fake.statusRequests)
}

func TestConfirmedIrisImageReplySenderRejectsUnconfirmableAdmissionAsRetryable(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name     string
		accepted *iris.ReplyAcceptedResponse
	}{
		{name: "missing accepted response"},
		{name: "queued without request id", accepted: &iris.ReplyAcceptedResponse{Success: true, Delivery: testImageDeliveryQueued}},
		{name: "preparing without request id", accepted: &iris.ReplyAcceptedResponse{Success: true, Delivery: "preparing"}},
		{name: "prepared without request id", accepted: &iris.ReplyAcceptedResponse{Success: true, Delivery: "prepared"}},
		{name: "sending without request id", accepted: &iris.ReplyAcceptedResponse{Success: true, Delivery: "sending"}},
	}

	for _, testCase := range tests {
		t.Run(testCase.name, func(t *testing.T) {
			t.Parallel()

			fake := &fakeConfirmedIrisSender{
				imageAccepted:    testCase.accepted,
				useImageAccepted: true,
			}
			sender := NewConfirmedIrisImageReplySender(fake, slog.New(slog.DiscardHandler))

			err := sender.SendImageReply(t.Context(), confirmedBatchImageReplyCommands()[0])

			require.ErrorIs(t, err, iris.ErrRetryable)
			require.Len(t, fake.sentImages, 1)
			require.Empty(t, fake.statusRequests)
		})
	}
}

func confirmedBatchImageReplyCommands() []bottypes.ImageReplyCommand {
	const roomID = "confirmed-batch-room"

	return []bottypes.ImageReplyCommand{
		{
			RoomID:          roomID,
			ImageData:       []byte("first-card"),
			MIMEType:        testMIMEImagePNG,
			ClientRequestID: "help-card-1",
		},
		{
			RoomID:          roomID,
			ImageData:       []byte("second-card"),
			MIMEType:        testMIMEImagePNG,
			ClientRequestID: "help-card-2",
		},
		{
			RoomID:          roomID,
			ImageData:       []byte("third-card"),
			MIMEType:        testMIMEImagePNG,
			ClientRequestID: "help-card-3",
		},
	}
}
