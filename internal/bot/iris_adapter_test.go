package bot

import (
	"context"
	"testing"

	iris "github.com/park285/iris-client-go/iris"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

type fakeIrisClient struct {
	sentMessages []fakeSentMessage
	sentImages   []fakeSentImage
	sendErr      error
}

type fakeSentMessage struct {
	room    string
	message string
	opts    []iris.SendOption
}

type fakeSentImage struct {
	room        string
	imageBase64 string
	opts        []iris.SendOption
}

func (f *fakeIrisClient) SendMessage(_ context.Context, room, message string, opts ...iris.SendOption) error {
	f.sentMessages = append(f.sentMessages, fakeSentMessage{room: room, message: message, opts: opts})

	return f.sendErr
}

func (f *fakeIrisClient) SendImage(_ context.Context, room, imageBase64 string, opts ...iris.SendOption) error {
	f.sentImages = append(f.sentImages, fakeSentImage{room: room, imageBase64: imageBase64, opts: opts})

	return f.sendErr
}

func TestSendImageReply_WithThread(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{}
	sender := NewIrisReplySender(fake)

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:      "room-1",
		ImageBase64: "base64data",
		ThreadID:    "thread-42",
		ThreadScope: 2,
	})

	require.NoError(t, err)
	require.Len(t, fake.sentImages, 1)
	assert.Equal(t, "room-1", fake.sentImages[0].room)
	assert.Equal(t, "base64data", fake.sentImages[0].imageBase64)
	assert.GreaterOrEqual(t, len(fake.sentImages[0].opts), 2)
}

func TestSendImageReply_WithoutThread(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{}
	sender := NewIrisReplySender(fake)

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:      "room-1",
		ImageBase64: "base64data",
	})

	require.NoError(t, err)
	require.Len(t, fake.sentImages, 1)
	assert.Empty(t, fake.sentImages[0].opts)
}

func TestSendImageReply_Error(t *testing.T) {
	t.Parallel()

	fake := &fakeIrisClient{sendErr: assert.AnError}
	sender := NewIrisReplySender(fake)

	err := sender.SendImageReply(t.Context(), ImageReplyCommand{
		RoomID:      "room-1",
		ImageBase64: "data",
	})

	require.Error(t, err)
}
