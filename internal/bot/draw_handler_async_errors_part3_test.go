package bot

import (
	"bytes"
	"fmt"
	"log/slog"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

func TestHandleDrawImage_NoImageData(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "text only",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, metrics)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assert.Equal(t, []string{testActionDrawAccepted, "draw_no_image"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
	assert.Equal(t, 1, metrics.drawAccepted)
}

func TestHandleDrawImage_NoImagePartLogsWarning(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	imgCreator := &stubImageCreator{err: fmt.Errorf("generate image: %w", gemini.ErrNoImagePart)}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)

	svc.logger = slog.New(slog.NewJSONHandler(&buf, nil))

	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assert.Equal(t, []string{testActionDrawAccepted, "draw_no_image"}, replier.messages)
	assert.Empty(t, imgReplier.commands)

	entries := logEntries(t, &buf)
	if len(entries) == 0 {
		t.Fatal("expected log entry")
	}

	entry := entries[len(entries)-1]
	if entry["msg"] != "draw_generation_no_image" {
		t.Fatalf("msg = %#v", entry["msg"])
	}

	if entry["reason"] != "no_image_part" {
		t.Fatalf("reason = %#v", entry["reason"])
	}

	if entry["room"] != captureTestRoomID {
		t.Fatalf("room = %#v", entry["room"])
	}

	if _, exists := entry["error"]; exists {
		t.Fatalf("error should be absent: %#v", entry["error"])
	}
}

func TestHandleDrawImage_AlreadyProcessing(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}
	locker := newInMemoryUserLocker()
	handle := locker.MustAcquireForTest(t.Context(), userLockKey(&messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}, userLockScopeDraw), drawImageTimeout+userLockSlack)
	t.Cleanup(func() {
		if err := handle.Release(t.Context()); err != nil {
			t.Fatalf("Release() error = %v", err)
		}
	})

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier: imgReplier}, UserLocker: locker,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, metrics, opts)

	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assert.Equal(t, 0, imgCreator.calls)
	assertSingleReply(t, replier.messages, testActionAlreadyProcessing)
	assert.Equal(t, 1, metrics.alreadyProcessing)
	assert.Equal(t, 0, metrics.askAccepted)
}

func TestHandleDrawImage_QueueFullReleasesLock(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}
	locker := newInMemoryUserLocker()

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier: imgReplier}, UserLocker: locker,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, metrics, opts)

	svc.drawPool = rejectingTaskQueue{}

	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assert.Equal(t, 0, imgCreator.calls)
	assert.Empty(t, imgReplier.commands)
	assertSingleReply(t, replier.messages, "draw_queue_full")
	assert.Equal(t, 0, metrics.askAccepted)
	assert.Equal(t, 1, metrics.drawQueueFull)

	key := userLockKey(&messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}, userLockScopeDraw)
	handle, ok, err := locker.Acquire(t.Context(), key, time.Second)
	require.NoError(t, err)
	require.True(t, ok, "draw lock should be released when enqueue fails")

	require.NoError(t, handle.Release(t.Context()))
}

func TestHandleDrawImage_BannedUser(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: testMIMEImagePNG}}
	replier := &stubReplier{}
	metrics := &stubMetrics{}

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier: &stubImageReplier{}}, BannedUserIDs: []string{"banned"},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, metrics, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: "banned",
	})

	assert.Equal(t, 0, imgCreator.calls)
	assert.Empty(t, replier.messages)
	assert.Equal(t, 1, metrics.ignored)
}

func TestHandleDrawImage_ThreadedSkippedWhenGraftNotReady(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, metrics)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
		ThreadID: "thread-99", ThreadScope: 2,
	})

	assert.Equal(t, 0, imgCreator.calls)
	assert.Empty(t, replier.messages)
	assert.Empty(t, imgReplier.commands)
	assert.Equal(t, 0, metrics.ignored)
}

func TestHandleDrawImage_ThreadPropagationWhenGraftReady(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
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
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림", RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assertSingleReply(t, replier.messages, "draw_usage")
}

func TestHandleDrawImageTip_BannedUser(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: &stubImageCreator{},
		ImageReplier: &stubImageReplier{}}, BannedUserIDs: []string{"banned"},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, metrics, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림", RoomID: captureTestRoomID, UserID: "banned",
	})

	assert.Empty(t, replier.messages)
	assert.Equal(t, 1, metrics.ignored)
}
