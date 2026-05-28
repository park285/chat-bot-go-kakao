package bot

import (
	"errors"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestHandleDrawImage_RejectedWhileAskInSameRoomThreadProcessing(t *testing.T) {
	t.Parallel()

	started := make(chan struct{})
	unblock := make(chan struct{})
	gen := &blockingGenerator{reply: testActionAnswer, started: started, unblock: unblock}
	imgCreator := newBlockingImageCreator(&DrawImageResult{
		ImageData: []byte("img"), MIMEType: testMIMEImagePNG,
	})
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, gen, replier, allowGuard{}, metrics, opts)
	t.Cleanup(func() {
		imgCreator.Release()

		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	done := make(chan struct{})

	go func() {
		svc.HandleIncoming(t.Context(), &IncomingMessage{
			Text: "!질문 캐릭터 설정을 만들어줘", RoomID: captureTestRoomID, UserID: captureTestUserID,
			ThreadID: captureTestThreadID, ThreadScope: 2,
		})
		close(done)
	}()

	<-started

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 그 캐릭터를 그려줘", RoomID: captureTestRoomID, UserID: captureTestUserID,
		ThreadID: captureTestThreadID, ThreadScope: 2,
	})

	assert.Equal(t, []string{testActionAlreadyProcessing}, replier.messages)
	assert.Equal(t, 1, metrics.alreadyProcessing)
	assert.Empty(t, imgReplier.commands)

	close(unblock)
	<-done
}

func TestHandleDrawImage_RejectedWhileImageQuestionInSameRoomThreadProcessing(t *testing.T) {
	t.Parallel()

	locker := newInMemoryUserLocker()
	meta := &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, ThreadID: captureTestThreadID}
	handle := locker.MustAcquireForTest(t.Context(), userLockKey(meta, userLockScopeImage), time.Second)
	t.Cleanup(func() {
		if err := handle.Release(t.Context()); err != nil {
			t.Fatalf("Release() error = %v", err)
		}
	})

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, metrics, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true}, UserLocker: locker,
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 그 사진 내용으로 그려줘", RoomID: captureTestRoomID, UserID: captureTestUserID,
		ThreadID: captureTestThreadID, ThreadScope: 2,
	})

	assert.Equal(t, []string{testActionAlreadyProcessing}, replier.messages)
	assert.Equal(t, 1, metrics.alreadyProcessing)
	assert.Equal(t, 0, imgCreator.calls)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_RejectedWhileImageQuestionInSameActiveSessionProcessing(t *testing.T) {
	t.Parallel()

	const sessionID = "SID-IMAGE"

	locker := newInMemoryUserLocker()
	meta := &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, ThreadID: "other-thread", ActiveSessionID: sessionID}
	handle := locker.MustAcquireForTest(t.Context(), userLockKey(meta, userLockScopeImage), time.Second)
	t.Cleanup(func() {
		if err := handle.Release(t.Context()); err != nil {
			t.Fatalf("Release() error = %v", err)
		}
	})

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, metrics, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true}, UserLocker: locker,
	})

	svc.catalog = &stubCatalogForResolve{activeSessionID: sessionID}

	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 그 사진 내용으로 그려줘", RoomID: captureTestRoomID, UserID: captureTestUserID,
		ThreadID: captureTestThreadID,
	})

	assert.Equal(t, []string{testActionAlreadyProcessing}, replier.messages)
	assert.Equal(t, 1, metrics.alreadyProcessing)
	assert.Equal(t, 0, imgCreator.calls)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_DuplicateSameRoomThreadUserAlreadyProcessingWhileDrawRuns(t *testing.T) {
	t.Parallel()

	imgCreator := newBlockingImageCreator(&DrawImageResult{
		ImageData: []byte("img"), MIMEType: testMIMEImagePNG,
	})
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond,
		DrawWorkers: 1}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, metrics, opts)
	t.Cleanup(func() {
		imgCreator.Release()

		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	msg := &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
		ThreadID: captureTestThreadID, ThreadScope: 2,
	}

	svc.HandleIncoming(t.Context(), msg)
	waitForBlockingImageCreatorStarted(t, imgCreator)
	assert.Equal(t, []string{testActionDrawAccepted}, replier.messages)

	svc.HandleIncoming(t.Context(), msg)
	assert.Equal(t, []string{testActionDrawAccepted, testActionAlreadyProcessing}, replier.messages)
	assert.Equal(t, 1, metrics.askAccepted)
	assert.Equal(t, 1, metrics.alreadyProcessing)

	imgCreator.Release()

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}

	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, captureTestThreadID, imgReplier.commands[0].ThreadID)
}

func TestHandleDrawImage_SameUserDifferentRoomThreadsAcceptedSeparately(t *testing.T) {
	t.Parallel()

	imgCreator := newBlockingImageCreator(&DrawImageResult{
		ImageData: []byte("img"), MIMEType: testMIMEImagePNG,
	})
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond,
		DrawWorkers: 1}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, metrics, opts)
	t.Cleanup(func() {
		imgCreator.Release()

		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
		ThreadID: captureTestThreadID, ThreadScope: 2,
	})
	waitForBlockingImageCreatorStarted(t, imgCreator)

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 dog", RoomID: "room-2", UserID: captureTestUserID,
		ThreadID: "thread-2", ThreadScope: 2,
	})
	assert.Equal(t, []string{testActionDrawAccepted, testActionDrawAccepted}, replier.messages)
	assert.Equal(t, 2, metrics.askAccepted)
	assert.Equal(t, 0, metrics.alreadyProcessing)

	imgCreator.Release()

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}

	require.Len(t, imgReplier.commands, 2)
	assert.Equal(t, captureTestRoomID, imgReplier.commands[0].RoomID)
	assert.Equal(t, captureTestThreadID, imgReplier.commands[0].ThreadID)
	assert.Equal(t, "room-2", imgReplier.commands[1].RoomID)
	assert.Equal(t, "thread-2", imgReplier.commands[1].ThreadID)
}

func TestHandleDrawImage_UsesTenMinuteGenerationTimeout(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	if !imgCreator.hasDeadline {
		t.Fatal("image generation context deadline missing")
	}

	remaining := time.Until(imgCreator.deadline)
	if remaining <= 9*time.Minute || remaining > 10*time.Minute {
		t.Fatalf("image generation timeout remaining = %v, want 9m < remaining <= 10m", remaining)
	}
}

func TestHandleDrawImage_GuardBlocked(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: testMIMEImagePNG}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, blockedGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 bad", RoomID: captureTestRoomID, UserID: captureTestUserID,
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
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assert.Equal(t, []string{testActionDrawAccepted, "draw_failed"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_ImageCreatorNil(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newDrawTestService(t, replier, nil, &stubImageReplier{}, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assertSingleReply(t, replier.messages, "draw_unavailable")
}

func TestHandleDrawImage_ImageReplierNil(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: testMIMEImagePNG}}
	replier := &stubReplier{}
	svc := newDrawTestService(t, replier, imgCreator, nil, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assertSingleReply(t, replier.messages, "draw_unavailable")
}

func TestHandleDrawImage_ImageSendFails(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "desc", ImageData: []byte("img"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{err: errors.New("send failed")}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assert.Equal(t, []string{testActionDrawAccepted, "image_send_failed"}, replier.messages)
}
