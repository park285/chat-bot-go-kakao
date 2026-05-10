package bot

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

func TestHandleDrawImage_BackgroundJobStoresStateAfterRequestContextCanceled(t *testing.T) {
	t.Parallel()

	imgCreator := newBlockingImageCreator(&DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	})
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}
	stateStore := &contextRecordingDrawStateStore{}

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
		DrawStateStore:        stateStore,
	})
	t.Cleanup(func() {
		imgCreator.Release()

		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	ctx, cancel := context.WithCancel(t.Context())
	done := make(chan struct{})

	go func() {
		svc.HandleIncoming(ctx, &IncomingMessage{
			Text: "!그림 잠자는 캐릭터", RoomID: "room-1", UserID: "user-1",
			ThreadID: "thread-1", ThreadScope: 2,
		})
		close(done)
	}()

	select {
	case <-done:
	case <-time.After(time.Second):
		t.Fatal("HandleIncoming did not return")
	}

	waitForBlockingImageCreatorStarted(t, imgCreator)
	cancel()
	imgCreator.Release()
	waitForImageReply(t, imgReplier)

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}

	snapshot := stateStore.snapshot()
	assert.Equal(t, 1, snapshot.storeCalls)
	require.NoError(t, snapshot.storeCtxErr)
	require.True(t, snapshot.storeHasDeadline)
	assert.Positive(t, time.Until(snapshot.storeDeadline))
	assert.LessOrEqual(t, time.Until(snapshot.storeDeadline), 10*time.Second)
	require.NotNil(t, snapshot.stored)
	assert.Equal(t, "img", string(snapshot.stored.Image.Data))
}

func TestHandleDrawImage_AppendsGeneratedImageToSession(t *testing.T) {
	t.Parallel()

	sessionStore := &stubSessionStore{}
	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "생성 완료", ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 2)}

	svc := newTestService(t, sessionStore, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
	})

	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 파란 고양이", RoomID: "room-1", UserID: "user-1", ThreadID: "thread-1",
	})

	if sessionStore.appendCalls != 1 {
		t.Fatalf("appendCalls = %d, want 1", sessionStore.appendCalls)
	}

	if sessionStore.appendedPrompt != "파란 고양이" {
		t.Fatalf("appendedPrompt = %q, want %q", sessionStore.appendedPrompt, "파란 고양이")
	}

	if !strings.Contains(sessionStore.appendedAnswer, "이미지 생성 완료") {
		t.Fatalf("appendedAnswer = %q, want draw completion marker", sessionStore.appendedAnswer)
	}
}

func TestHandleDrawImage_EditRequestUsesPreviousGeneratedImage(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "생성 완료", ImageData: []byte("first-image"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 2)}
	stateStore := newInMemoryDrawStateStore()
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
		DrawStateStore:        stateStore,
	})

	defer func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	}()

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 파란 고양이", RoomID: "room-1", UserID: "user-1", ThreadID: "thread-1",
	})

	waitForImageReply(t, imgReplier)
	waitForDrawState(t, stateStore, &messageContext{roomID: "room-1", userID: "user-1", threadID: "thread-1"})

	imgCreator.result = &DrawImageResult{Text: "수정 완료", ImageData: []byte("edited-image"), MIMEType: "image/png"}

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 방금 이미지에서 배경만 밤하늘로 수정해줘", RoomID: "room-1", UserID: "user-1", ThreadID: "thread-1",
	})

	waitForImageReply(t, imgReplier)

	if imgCreator.editCalls != 1 {
		t.Fatalf("editCalls = %d, want 1", imgCreator.editCalls)
	}

	require.Len(t, imgCreator.editRequests, 1)

	editReq := imgCreator.editRequests[0]

	if editReq.Prompt != "방금 이미지에서 배경만 밤하늘로 수정해줘" {
		t.Fatalf("edit prompt = %q, want user edit prompt", editReq.Prompt)
	}

	if string(editReq.BaseImage.Data) != "first-image" || editReq.BaseImage.MIMEType != "image/png" {
		t.Fatalf("base image = (%q, %q), want previous generated image", string(editReq.BaseImage.Data), editReq.BaseImage.MIMEType)
	}
}

func waitForDrawState(t *testing.T, store drawStateRepository, meta *messageContext) {
	t.Helper()

	require.Eventually(t, func() bool {
		state, ok, err := store.Get(t.Context(), meta)
		return err == nil && ok && state != nil && len(state.Image.Data) > 0
	}, time.Second, 10*time.Millisecond, "draw state was not stored")
}

func TestHandleDrawImage_EditRequestRefreshesAfterRepeatedEdits(t *testing.T) {
	t.Parallel()

	stateStore := newInMemoryDrawStateStore()
	meta := &messageContext{roomID: "room-1", userID: "user-1"}

	if err := stateStore.Store(t.Context(), &drawImageState{
		Prompt:    "previous consolidated prompt",
		Image:     DrawImageBlob{Data: []byte("noisy-image"), MIMEType: "image/png"},
		EditCount: drawImageRefreshAfterEdits,
	}, meta); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "재생성 완료", ImageData: []byte("fresh-image"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		DrawStateStore: stateStore,
	})

	defer func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	}()

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 방금 이미지의 표정을 더 밝게 수정해줘", RoomID: "room-1", UserID: "user-1",
	})

	waitForImageReply(t, imgReplier)

	if imgCreator.editCalls != 1 {
		t.Fatalf("editCalls = %d, want 1", imgCreator.editCalls)
	}

	require.Len(t, imgCreator.editRequests, 1)

	editReq := imgCreator.editRequests[0]

	if !editReq.Refresh {
		t.Fatal("edit request Refresh = false, want true after repeated edits")
	}

	if !strings.Contains(editReq.Prompt, "fresh, clean image") {
		t.Fatalf("refresh prompt = %q, want fresh clean regeneration guidance", editReq.Prompt)
	}
}

func TestHandleDrawImage_ReturnsBeforeGenerationCompletes(t *testing.T) {
	t.Parallel()

	imageData := []byte("img")
	imgCreator := newBlockingImageCreator(&DrawImageResult{
		ImageData: imageData, MIMEType: "image/png",
	})
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	opts := Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	t.Cleanup(func() {
		imgCreator.Release()

		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	done := make(chan struct{})

	go func() {
		svc.HandleIncoming(t.Context(), &IncomingMessage{
			Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
			ThreadID: "thread-99", ThreadScope: 2,
		})
		close(done)
	}()

	select {
	case <-done:
	case <-time.After(100 * time.Millisecond):
		t.Fatal("HandleIncoming blocked until image generation completed")
	}

	assertSingleReply(t, replier.messages, "draw_accepted")
	assert.Empty(t, imgReplier.commands)

	imgCreator.Release()

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}

	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, "room-1", imgReplier.commands[0].RoomID)
	assert.Equal(t, "thread-99", imgReplier.commands[0].ThreadID)
	assert.Equal(t, 2, imgReplier.commands[0].ThreadScope)
	assert.Equal(t, imageData, imgReplier.commands[0].ImageData)
}

func TestHandleDrawImage_DoesNotBlockBareAskUsageInSameRoomThread(t *testing.T) {
	t.Parallel()

	imgCreator := newBlockingImageCreator(&DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	})
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}

	opts := Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, opts)
	t.Cleanup(func() {
		imgCreator.Release()

		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
		ThreadID: "thread-1", ThreadScope: 2,
	})
	waitForBlockingImageCreatorStarted(t, imgCreator)
	assert.Equal(t, []string{"draw_accepted"}, replier.messages)

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!질문", RoomID: "room-1", UserID: "user-1",
		ThreadID: "thread-1", ThreadScope: 2,
	})

	assert.Equal(t, []string{"draw_accepted", "usage"}, replier.messages)
	assert.Equal(t, 2, metrics.askAccepted)
	assert.Equal(t, 1, metrics.usageReplies)
	assert.Empty(t, imgReplier.commands)

	imgCreator.Release()

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}

	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, "thread-1", imgReplier.commands[0].ThreadID)
}

func TestHandleDrawImage_RejectedWhileAskInSameRoomThreadProcessing(t *testing.T) {
	t.Parallel()

	started := make(chan struct{})
	unblock := make(chan struct{})
	gen := &blockingGenerator{reply: "answer", started: started, unblock: unblock}
	imgCreator := newBlockingImageCreator(&DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	})
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}

	opts := Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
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
			Text: "!질문 캐릭터 설정을 만들어줘", RoomID: "room-1", UserID: "user-1",
			ThreadID: "thread-1", ThreadScope: 2,
		})
		close(done)
	}()

	<-started

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 그 캐릭터를 그려줘", RoomID: "room-1", UserID: "user-1",
		ThreadID: "thread-1", ThreadScope: 2,
	})

	assert.Equal(t, []string{"already_processing"}, replier.messages)
	assert.Equal(t, 1, metrics.alreadyProcessing)
	assert.Empty(t, imgReplier.commands)

	close(unblock)
	<-done
}

func TestHandleDrawImage_RejectedWhileImageQuestionInSameRoomThreadProcessing(t *testing.T) {
	t.Parallel()

	locker := newInMemoryUserLocker()
	meta := &messageContext{roomID: "room-1", userID: "user-1", threadID: "thread-1"}
	handle := locker.mustAcquireForTest(t.Context(), userLockKey(meta, userLockScopeImage), time.Second)
	t.Cleanup(func() {
		if err := handle.Release(t.Context()); err != nil {
			t.Fatalf("Release() error = %v", err)
		}
	})

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
		UserLocker:            locker,
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 그 사진 내용으로 그려줘", RoomID: "room-1", UserID: "user-1",
		ThreadID: "thread-1", ThreadScope: 2,
	})

	assert.Equal(t, []string{"already_processing"}, replier.messages)
	assert.Equal(t, 1, metrics.alreadyProcessing)
	assert.Equal(t, 0, imgCreator.calls)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_RejectedWhileImageQuestionInSameActiveSessionProcessing(t *testing.T) {
	t.Parallel()

	const sessionID = "SID-IMAGE"

	locker := newInMemoryUserLocker()
	meta := &messageContext{roomID: "room-1", userID: "user-1", threadID: "other-thread", activeSessionID: sessionID}
	handle := locker.mustAcquireForTest(t.Context(), userLockKey(meta, userLockScopeImage), time.Second)
	t.Cleanup(func() {
		if err := handle.Release(t.Context()); err != nil {
			t.Fatalf("Release() error = %v", err)
		}
	})

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
		UserLocker:            locker,
	})

	svc.catalog = &stubCatalogForResolve{activeSessionID: sessionID}

	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 그 사진 내용으로 그려줘", RoomID: "room-1", UserID: "user-1",
		ThreadID: "thread-1",
	})

	assert.Equal(t, []string{"already_processing"}, replier.messages)
	assert.Equal(t, 1, metrics.alreadyProcessing)
	assert.Equal(t, 0, imgCreator.calls)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_DuplicateSameRoomThreadUserAlreadyProcessingWhileDrawRuns(t *testing.T) {
	t.Parallel()

	imgCreator := newBlockingImageCreator(&DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	})
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}

	opts := Options{
		CaptureTimeout:        50 * time.Millisecond,
		DrawWorkers:           1,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, opts)
	t.Cleanup(func() {
		imgCreator.Release()

		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	msg := &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
		ThreadID: "thread-1", ThreadScope: 2,
	}

	svc.HandleIncoming(t.Context(), msg)
	waitForBlockingImageCreatorStarted(t, imgCreator)
	assert.Equal(t, []string{"draw_accepted"}, replier.messages)

	svc.HandleIncoming(t.Context(), msg)
	assert.Equal(t, []string{"draw_accepted", "already_processing"}, replier.messages)
	assert.Equal(t, 1, metrics.askAccepted)
	assert.Equal(t, 1, metrics.alreadyProcessing)

	imgCreator.Release()

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}

	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, "thread-1", imgReplier.commands[0].ThreadID)
}

func TestHandleDrawImage_SameUserDifferentRoomThreadsAcceptedSeparately(t *testing.T) {
	t.Parallel()

	imgCreator := newBlockingImageCreator(&DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	})
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}

	opts := Options{
		CaptureTimeout:        50 * time.Millisecond,
		DrawWorkers:           1,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, opts)
	t.Cleanup(func() {
		imgCreator.Release()

		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
		ThreadID: "thread-1", ThreadScope: 2,
	})
	waitForBlockingImageCreatorStarted(t, imgCreator)

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 dog", RoomID: "room-2", UserID: "user-1",
		ThreadID: "thread-2", ThreadScope: 2,
	})
	assert.Equal(t, []string{"draw_accepted", "draw_accepted"}, replier.messages)
	assert.Equal(t, 2, metrics.askAccepted)
	assert.Equal(t, 0, metrics.alreadyProcessing)

	imgCreator.Release()

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}

	require.Len(t, imgReplier.commands, 2)
	assert.Equal(t, "room-1", imgReplier.commands[0].RoomID)
	assert.Equal(t, "thread-1", imgReplier.commands[0].ThreadID)
	assert.Equal(t, "room-2", imgReplier.commands[1].RoomID)
	assert.Equal(t, "thread-2", imgReplier.commands[1].ThreadID)
}

func TestHandleDrawImage_UsesTenMinuteGenerationTimeout(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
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

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: "image/png"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, blockedGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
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
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, []string{"draw_accepted", "draw_failed"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_ImageCreatorNil(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newDrawTestService(t, replier, nil, &stubImageReplier{}, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "draw_unavailable")
}

func TestHandleDrawImage_ImageReplierNil(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: "image/png"}}
	replier := &stubReplier{}
	svc := newDrawTestService(t, replier, imgCreator, nil, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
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
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, []string{"draw_accepted", "image_send_failed"}, replier.messages)
}

func TestHandleDrawImage_NoImageData(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "text only",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, []string{"draw_accepted", "draw_no_image"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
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
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, []string{"draw_accepted", "draw_no_image"}, replier.messages)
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

	if entry["room"] != "room-1" {
		t.Fatalf("room = %#v", entry["room"])
	}

	if _, exists := entry["error"]; exists {
		t.Fatalf("error should be absent: %#v", entry["error"])
	}
}

func TestHandleDrawImage_AlreadyProcessing(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}
	locker := newInMemoryUserLocker()
	handle := locker.mustAcquireForTest(t.Context(), userLockKey(&messageContext{roomID: "room-1", userID: "user-1"}, userLockScopeDraw), drawImageTimeout+userLockSlack)
	t.Cleanup(func() {
		if err := handle.Release(t.Context()); err != nil {
			t.Fatalf("Release() error = %v", err)
		}
	})

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		UserLocker:     locker,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, opts)

	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 0, imgCreator.calls)
	assertSingleReply(t, replier.messages, "already_processing")
	assert.Equal(t, 1, metrics.alreadyProcessing)
	assert.Equal(t, 0, metrics.askAccepted)
}

func TestHandleDrawImage_QueueFullReleasesLock(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}
	locker := newInMemoryUserLocker()

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		UserLocker:     locker,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, opts)

	svc.drawPool = rejectingTaskQueue{}

	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 0, imgCreator.calls)
	assert.Empty(t, imgReplier.commands)
	assertSingleReply(t, replier.messages, "draw_queue_full")
	assert.Equal(t, 0, metrics.askAccepted)

	key := userLockKey(&messageContext{roomID: "room-1", userID: "user-1"}, userLockScopeDraw)
	handle, ok, err := locker.Acquire(t.Context(), key, time.Second)
	require.NoError(t, err)
	require.True(t, ok, "draw lock should be released when enqueue fails")

	require.NoError(t, handle.Release(t.Context()))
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
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "banned",
	})

	assert.Equal(t, 0, imgCreator.calls)
	assert.Empty(t, replier.messages)
	assert.Equal(t, 1, metrics.ignored)
}

func TestHandleDrawImage_ThreadedSkippedWhenGraftNotReady(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}
	metrics := &stubMetrics{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, metrics)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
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
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	opts := Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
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
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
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
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림", RoomID: "room-1", UserID: "banned",
	})

	assert.Empty(t, replier.messages)
	assert.Equal(t, 1, metrics.ignored)
}
