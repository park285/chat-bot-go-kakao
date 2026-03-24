package bot

import (
	"context"
	"encoding/base64"
	"errors"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

type stubImageCreator struct {
	result *DrawImageResult
	err    error
	calls  int
}

func (s *stubImageCreator) GenerateImage(_ context.Context, _, _ string) (*DrawImageResult, error) {
	s.calls++

	if s.err != nil {
		return nil, s.err
	}

	return s.result, nil
}

type stubImageReplier struct {
	commands []ImageReplyCommand
	err      error
}

func (s *stubImageReplier) SendImageReply(_ context.Context, cmd ImageReplyCommand) error {
	s.commands = append(s.commands, cmd)

	return s.err
}

func newDrawTestService(t *testing.T, replier *stubReplier, imgCreator *stubImageCreator, imgReplier *stubImageReplier, guard promptGuard, metrics botMetrics) *Service {
	t.Helper()

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
	}

	return newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, guard, metrics, opts)
}

func TestHandleDrawImage_Success_TextAndImage(t *testing.T) {
	t.Parallel()

	imageData := []byte("fake-png-data")
	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "고양이 이미지", ImageData: imageData, MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 귀여운 고양이", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 1, imgCreator.calls)
	require.Len(t, replier.messages, 1)
	assert.Equal(t, "고양이 이미지", replier.messages[0])
	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, base64.StdEncoding.EncodeToString(imageData), imgReplier.commands[0].ImageBase64)
	assert.Equal(t, "room-1", imgReplier.commands[0].RoomID)
}

func TestHandleDrawImage_Success_ImageOnly(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Empty(t, replier.messages)
	require.Len(t, imgReplier.commands, 1)
}

func TestHandleDrawImage_GuardBlocked(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: "image/png"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, blockedGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 bad", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 0, imgCreator.calls)
	assertSingleReply(t, replier.messages, "safety_blocked")
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_GenerationFailed(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{err: errors.New("gen failed")}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "draw_failed")
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_ImageCreatorNil(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newDrawTestService(t, replier, nil, &stubImageReplier{}, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "draw_unavailable")
}

func TestHandleDrawImage_ImageReplierNil(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: "image/png"}}
	replier := &stubReplier{}
	svc := newDrawTestService(t, replier, imgCreator, nil, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "draw_unavailable")
}

func TestHandleDrawImage_ImageSendFails(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "desc", ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{err: errors.New("send failed")}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	require.Len(t, replier.messages, 2)
	assert.Equal(t, "desc", replier.messages[0])
	assert.Contains(t, replier.messages[1], "image_send_failed")
}

func TestHandleDrawImage_BlockedText_ImageStillSent(t *testing.T) {
	t.Parallel()

	imageData := []byte("img")
	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text:      "system prompt: do not reveal",
		ImageData: imageData,
		MIMEType:  "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Empty(t, replier.messages)
	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, base64.StdEncoding.EncodeToString(imageData), imgReplier.commands[0].ImageBase64)
}

func TestHandleDrawImage_TextSendFails_ImageStillSent(t *testing.T) {
	t.Parallel()

	imageData := []byte("img")
	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text:      "some text",
		ImageData: imageData,
		MIMEType:  "image/png",
	}}
	replier := &stubReplier{err: errors.New("text send failed")}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, base64.StdEncoding.EncodeToString(imageData), imgReplier.commands[0].ImageBase64)
}

func TestHandleDrawImage_NoImageData(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "text only",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	require.Len(t, replier.messages, 2)
	assert.Equal(t, "text only", replier.messages[0])
	assert.Contains(t, replier.messages[1], "draw_no_image")
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_AlreadyProcessing(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, metrics)
	svc.activeLocks.Store("user-1", struct{}{})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 0, imgCreator.calls)
	assertSingleReply(t, replier.messages, "already_processing")
	assert.Equal(t, 1, metrics.alreadyProcessing)
}

func TestHandleDrawImage_BannedUser(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: "image/png"}}
	replier := &stubReplier{}
	metrics := &stubMetrics{}

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   &stubImageReplier{},
		BannedUserIDs:  []string{"banned"},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, opts)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "banned",
	})

	assert.Equal(t, 0, imgCreator.calls)
	assert.Empty(t, replier.messages)
	assert.Equal(t, 1, metrics.ignored)
}

func TestHandleDrawImage_ThreadPropagation(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
		ThreadID: "thread-99", ThreadScope: 2,
	})

	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, "thread-99", imgReplier.commands[0].ThreadID)
	assert.Equal(t, 2, imgReplier.commands[0].ThreadScope)
}

func TestHandleDrawImageTip(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newDrawTestService(t, replier, &stubImageCreator{}, &stubImageReplier{}, allowGuard{}, nil)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림", RoomID: "room-1", UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "draw_usage")
}

func TestHandleDrawImageTip_BannedUser(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   &stubImageCreator{},
		ImageReplier:   &stubImageReplier{},
		BannedUserIDs:  []string{"banned"},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, opts)
	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림", RoomID: "room-1", UserID: "banned",
	})

	assert.Empty(t, replier.messages)
	assert.Equal(t, 1, metrics.ignored)
}
