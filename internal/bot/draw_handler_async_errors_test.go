package bot

import (
	"context"
	"strings"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

func TestHandleDrawImage_BackgroundJobStoresStateAfterRequestContextCanceled(t *testing.T) {
	t.Parallel()

	imgCreator := newBlockingImageCreator(&DrawImageResult{
		ImageData: []byte("img"), MIMEType: testMIMEImagePNG,
	})
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}
	stateStore := &contextRecordingDrawStateStore{}

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
		DrawStateStore:        stateStore},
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
			Text: "!그림 잠자는 캐릭터", RoomID: captureTestRoomID, UserID: captureTestUserID,
			ThreadID: captureTestThreadID, ThreadScope: 2,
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
		Text: "생성 완료", ImageData: []byte("img"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 2)}

	svc := newTestService(t, sessionStore, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true},
	})

	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 파란 고양이", RoomID: captureTestRoomID, UserID: captureTestUserID, ThreadID: captureTestThreadID,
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
		Text: "생성 완료", ImageData: []byte("first-image"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 2)}
	stateStore := newInMemoryDrawStateStore()
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
		DrawStateStore:        stateStore},
	})

	defer func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	}()

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 파란 고양이", RoomID: captureTestRoomID, UserID: captureTestUserID, ThreadID: captureTestThreadID,
	})

	waitForImageReply(t, imgReplier)
	waitForDrawState(t, stateStore, &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, ThreadID: captureTestThreadID})

	imgCreator.result = &DrawImageResult{Text: "수정 완료", ImageData: []byte("edited-image"), MIMEType: testMIMEImagePNG}

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 방금 이미지에서 배경만 밤하늘로 수정해줘", RoomID: captureTestRoomID, UserID: captureTestUserID, ThreadID: captureTestThreadID,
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

	if string(editReq.BaseImage.Data) != "first-image" || editReq.BaseImage.MIMEType != testMIMEImagePNG {
		t.Fatalf("base image = (%q, %q), want previous generated image", string(editReq.BaseImage.Data), editReq.BaseImage.MIMEType)
	}
}

func waitForDrawState(t *testing.T, store drawStateRepository, meta *messageContext) {
	t.Helper()

	require.Eventually(t, func() bool {
		state, ok, err := store.Get(t.Context(), drawMetaFromMessageContext(meta))
		return err == nil && ok && state != nil && len(state.Image.Data) > 0
	}, time.Second, 10*time.Millisecond, "draw state was not stored")
}

func TestHandleDrawImage_EditRequestRefreshesAfterRepeatedEdits(t *testing.T) {
	t.Parallel()

	stateStore := newInMemoryDrawStateStore()
	meta := &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}

	if err := stateStore.Store(t.Context(), &drawImageState{
		Prompt:    "previous consolidated prompt",
		Image:     DrawImageBlob{Data: []byte("noisy-image"), MIMEType: testMIMEImagePNG},
		EditCount: drawImageRefreshAfterEdits,
	}, drawMetaFromMessageContext(meta)); err != nil {
		t.Fatalf("Store() error = %v", err)
	}

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "재생성 완료", ImageData: []byte("fresh-image"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:   imgReplier,
		DrawStateStore: stateStore},
	})

	defer func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	}()

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림 방금 이미지의 표정을 더 밝게 수정해줘", RoomID: captureTestRoomID, UserID: captureTestUserID,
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
		ImageData: imageData, MIMEType: testMIMEImagePNG,
	})
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true},
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, opts)
	t.Cleanup(func() {
		imgCreator.Release()

		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	done := make(chan struct{})

	go func() {
		svc.HandleIncoming(t.Context(), &IncomingMessage{
			Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
			ThreadID: "thread-99", ThreadScope: 2,
		})
		close(done)
	}()

	select {
	case <-done:
	case <-time.After(100 * time.Millisecond):
		t.Fatal("HandleIncoming blocked until image generation completed")
	}

	assertSingleReply(t, replier.messages, testActionDrawAccepted)
	assert.Empty(t, imgReplier.commands)

	imgCreator.Release()

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}

	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, captureTestRoomID, imgReplier.commands[0].RoomID)
	assert.Equal(t, "thread-99", imgReplier.commands[0].ThreadID)
	assert.Equal(t, 2, imgReplier.commands[0].ThreadScope)
	assert.Equal(t, imageData, imgReplier.commands[0].ImageData)
}

func TestHandleDrawImage_DoesNotBlockBareAskUsageInSameRoomThread(t *testing.T) {
	t.Parallel()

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
	assert.Equal(t, []string{testActionDrawAccepted}, replier.messages)

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!질문", RoomID: captureTestRoomID, UserID: captureTestUserID,
		ThreadID: captureTestThreadID, ThreadScope: 2,
	})

	assert.Equal(t, []string{testActionDrawAccepted, "usage"}, replier.messages)
	assert.Equal(t, 2, metrics.askAccepted)
	assert.Equal(t, 1, metrics.usageReplies)
	assert.Empty(t, imgReplier.commands)

	imgCreator.Release()

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}

	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, captureTestThreadID, imgReplier.commands[0].ThreadID)
}
