package bot

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

type stubImageCreator struct {
	result             *DrawImageResult
	err                error
	calls              int
	prompts            []string
	systemInstructions []string
	editCalls          int
	editRequests       []DrawImageEditRequest
	deadline           time.Time
	hasDeadline        bool
}

func (s *stubImageCreator) GenerateImage(ctx context.Context, promptText, systemInstruction string) (*DrawImageResult, error) {
	s.calls++

	s.prompts = append(s.prompts, promptText)
	s.systemInstructions = append(s.systemInstructions, systemInstruction)

	s.deadline, s.hasDeadline = ctx.Deadline()

	if s.err != nil {
		return nil, s.err
	}

	return s.result, nil
}

func (s *stubImageCreator) GenerateImageEdit(ctx context.Context, req *DrawImageEditRequest) (*DrawImageResult, error) {
	s.editCalls++

	if req != nil {
		s.editRequests = append(s.editRequests, *req)
	}

	s.deadline, s.hasDeadline = ctx.Deadline()

	if s.err != nil {
		return nil, s.err
	}

	return s.result, nil
}

type stubImageReplier struct {
	commands []ImageReplyCommand
	err      error
	sent     chan struct{}
}

func (s *stubImageReplier) SendImageReply(_ context.Context, cmd ImageReplyCommand) error {
	s.commands = append(s.commands, cmd)
	if s.sent != nil {
		s.sent <- struct{}{}
	}

	return s.err
}

func waitForImageReply(t *testing.T, replier *stubImageReplier) {
	t.Helper()

	if replier.sent == nil {
		t.Fatal("stubImageReplier.sent is nil")
	}

	select {
	case <-replier.sent:
	case <-time.After(time.Second):
		t.Fatal("image reply was not sent")
	}
}

func newStaticImageServer(t *testing.T, contentType, body string) *httptest.Server {
	t.Helper()

	return httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", contentType)

		if _, err := w.Write([]byte(body)); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
}

type blockingImageCreator struct {
	result      *DrawImageResult
	started     chan struct{}
	release     chan struct{}
	startedOnce sync.Once
	releaseOnce sync.Once
}

func newBlockingImageCreator(result *DrawImageResult) *blockingImageCreator {
	return &blockingImageCreator{
		result:  result,
		started: make(chan struct{}),
		release: make(chan struct{}),
	}
}

func (s *blockingImageCreator) GenerateImage(ctx context.Context, _, _ string) (*DrawImageResult, error) {
	s.startedOnce.Do(func() {
		close(s.started)
	})

	select {
	case <-s.release:
		return s.result, nil
	case <-ctx.Done():
		return nil, fmt.Errorf("blocking image creator context done: %w", ctx.Err())
	}
}

func (s *blockingImageCreator) Release() {
	s.releaseOnce.Do(func() {
		close(s.release)
	})
}

type contextRecordingDrawStateStore struct {
	mu               sync.Mutex
	storeCalls       int
	storeCtxErr      error
	storeDeadline    time.Time
	storeHasDeadline bool
	stored           *drawImageState
	storeErr         error
	getCalls         int
	getCtxErr        error
	getDeadline      time.Time
	getHasDeadline   bool
	getState         *drawImageState
	getOK            bool
	getErr           error
}

type contextRecordingDrawStateSnapshot struct {
	storeCalls       int
	storeCtxErr      error
	storeDeadline    time.Time
	storeHasDeadline bool
	stored           *drawImageState
	getCalls         int
	getCtxErr        error
	getDeadline      time.Time
	getHasDeadline   bool
}

func (s *contextRecordingDrawStateStore) Store(ctx context.Context, state *drawImageState, _ *messageContext) error {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.storeCalls++

	s.storeCtxErr = ctx.Err()
	s.storeDeadline, s.storeHasDeadline = ctx.Deadline()

	if s.storeCtxErr != nil {
		return s.storeCtxErr
	}

	if s.storeErr != nil {
		return s.storeErr
	}

	if state != nil {
		copied := *state

		copied.Image.Data = append([]byte(nil), state.Image.Data...)
		s.stored = &copied
	}

	return nil
}

func (s *contextRecordingDrawStateStore) Get(ctx context.Context, _ *messageContext) (*drawImageState, bool, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.getCalls++

	s.getCtxErr = ctx.Err()
	s.getDeadline, s.getHasDeadline = ctx.Deadline()

	if s.getCtxErr != nil {
		return nil, false, s.getCtxErr
	}

	if s.getErr != nil {
		return nil, false, s.getErr
	}

	if !s.getOK {
		return &drawImageState{}, false, nil
	}

	if s.getState == nil {
		return &drawImageState{}, true, nil
	}

	copied := *s.getState

	copied.Image.Data = append([]byte(nil), s.getState.Image.Data...)

	return &copied, true, nil
}

func (s *contextRecordingDrawStateStore) snapshot() contextRecordingDrawStateSnapshot {
	s.mu.Lock()
	defer s.mu.Unlock()

	return contextRecordingDrawStateSnapshot{
		storeCalls:       s.storeCalls,
		storeCtxErr:      s.storeCtxErr,
		storeDeadline:    s.storeDeadline,
		storeHasDeadline: s.storeHasDeadline,
		stored:           s.stored,
		getCalls:         s.getCalls,
		getCtxErr:        s.getCtxErr,
		getDeadline:      s.getDeadline,
		getHasDeadline:   s.getHasDeadline,
	}
}

func waitForBlockingImageCreatorStarted(t *testing.T, creator *blockingImageCreator) {
	t.Helper()

	select {
	case <-creator.started:
	case <-time.After(time.Second):
		t.Fatal("image generation did not start")
	}
}

type rejectingTaskQueue struct{}

func (rejectingTaskQueue) TrySubmit(func()) bool { return false }

func (rejectingTaskQueue) StopAndWait() {}

func newDrawTestService(t *testing.T, replier *stubReplier, imgCreator *stubImageCreator, imgReplier *stubImageReplier, guard promptGuard, metrics botMetrics) *Service {
	t.Helper()

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
	}

	return newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, guard, metrics, opts)
}

func handleDrawIncomingAndWait(t *testing.T, svc *Service, msg *IncomingMessage) {
	t.Helper()

	svc.HandleIncoming(t.Context(), msg)

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}
}

func assertDrawImageCommandSuccess(t *testing.T, commandText string) {
	t.Helper()

	imageData := []byte("fake-png-data")
	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "고양이 이미지", ImageData: imageData, MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 2)}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: commandText, RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 1, imgCreator.calls)
	assertSingleReply(t, replier.messages, "draw_accepted")
	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, imageData, imgReplier.commands[0].ImageData)
	assert.Equal(t, "room-1", imgReplier.commands[0].RoomID)
}

func TestHandleDrawImage_Success_TextAndImage(t *testing.T) {
	t.Parallel()

	assertDrawImageCommandSuccess(t, "!그림 귀여운 고양이")
}

func TestHandleQuestionDrawImage_Success(t *testing.T) {
	t.Parallel()

	assertDrawImageCommandSuccess(t, "!질문 그림 귀여운 고양이")
}

func TestHandleQuestionImageGenerationIntent_Success(t *testing.T) {
	t.Parallel()

	assertDrawImageCommandSuccess(t, "!질문 이미지 생성 귀여운 고양이")
}

func TestHandleQuestionImageGenerationRequestPhrase_Success(t *testing.T) {
	t.Parallel()

	assertDrawImageCommandSuccess(t, "!질문 이미지 생성해줘 귀여운 고양이")
}

func TestHandleDrawImageEditCommandSyntax_DoesNotStorePendingImageEdit(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("edited"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}
	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text: "!그림(수정) 배경을 밤하늘로 바꿔줘", RoomID: "room-1", UserID: "user-1",
	})

	assertNoReplies(t, replier.messages)
	assert.Equal(t, 0, imgCreator.calls)
	assert.Equal(t, 0, imgCreator.editCalls)

	pending, ok, err := svc.pendingImages.Take(t.Context(), &messageContext{roomID: "room-1", userID: "user-1"})
	require.NoError(t, err)
	require.False(t, ok, "removed draw edit syntax should not store pending image")
	require.Nil(t, pending)
}

func TestHandleIncomingImage_WithoutCommandDoesNotUsePendingDrawImageEdit(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/png")

		if _, err := w.Write([]byte("uploaded-image")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "수정 완료", ImageData: []byte("edited-image"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}
	stateStore := newInMemoryDrawStateStore()
	sessionStore := &stubSessionStore{}
	svc := newTestService(t, sessionStore, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
		DrawStateStore:        stateStore,
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	meta := &messageContext{roomID: "room-1", userID: "user-1", threadID: "thread-1", observedThreadID: "thread-1", threadScope: 2}
	if err := svc.pendingImages.StoreWithKind(t.Context(), "표정을 밝게 바꿔줘", CommandDrawImageEdit, meta); err != nil {
		t.Fatalf("StoreWithKind() error = %v", err)
	}

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID:      "room-1",
		UserID:      "user-1",
		ThreadID:    "thread-1",
		ThreadScope: 2,
		Type:        imageMessageType,
		Attachment:  `{"url":"` + server.URL + `/image.png"}`,
	})

	require.NoError(t, svc.Close())

	assertNoReplies(t, replier.messages)
	assert.Equal(t, 0, imgCreator.editCalls)
	assert.Empty(t, imgCreator.editRequests)
	assert.Empty(t, imgReplier.commands)
	assert.Equal(t, 0, sessionStore.appendCalls)

	pending, ok, err := svc.pendingImages.Take(t.Context(), meta)
	require.NoError(t, err)
	require.True(t, ok, "pending draw edit should remain unused")
	require.NotNil(t, pending)
	assert.Equal(t, CommandDrawImageEdit, pending.kind)
	assert.Equal(t, "표정을 밝게 바꿔줘", pending.prompt)
}

func TestHandleIncomingImage_WithInlineDrawCommandUsesUploadedImage(t *testing.T) {
	t.Parallel()

	server := newStaticImageServer(t, "image/jpeg", "inline-upload")
	defer server.Close()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("inline-edited"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:        "!그림 더 선명하게",
		RoomID:      "room-1",
		UserID:      "user-1",
		ThreadID:    "thread-1",
		ThreadScope: 2,
		Type:        imageMessageType,
		Attachment:  `{"url":"` + server.URL + `/image.jpg"}`,
	})

	waitForImageReply(t, imgReplier)

	assertSingleReply(t, replier.messages, "draw_edit_accepted")
	assert.Equal(t, 1, imgCreator.editCalls)
	require.Len(t, imgCreator.editRequests, 1)
	assert.Equal(t, "더 선명하게", imgCreator.editRequests[0].Prompt)
	assert.Equal(t, "inline-upload", string(imgCreator.editRequests[0].BaseImage.Data))
	assert.Equal(t, "image/jpeg", imgCreator.editRequests[0].BaseImage.MIMEType)
}

func TestHandleIncomingReferencedImage_WithDrawCommandUsesReferenceImage(t *testing.T) {
	t.Parallel()

	server := newStaticImageServer(t, "image/jpeg", "referenced-problem")
	defer server.Close()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("comic-image"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:        "!그림 이 문제 풀이를 설명하는 만화를 그려줘",
		RoomID:      "room-1",
		UserID:      "user-1",
		ThreadID:    "thread-1",
		ThreadScope: 2,
		Type:        "26",
		Attachment:  referencedImageAttachment(server.URL + "/problem.jpg"),
	})

	waitForImageReply(t, imgReplier)

	assertSingleReply(t, replier.messages, "draw_edit_accepted")
	assert.Equal(t, 0, imgCreator.calls)
	assert.Equal(t, 1, imgCreator.editCalls)
	require.Len(t, imgCreator.editRequests, 1)
	assert.Equal(t, "이 문제 풀이를 설명하는 만화를 그려줘", imgCreator.editRequests[0].Prompt)
	assert.Equal(t, "referenced-problem", string(imgCreator.editRequests[0].BaseImage.Data))
	assert.Equal(t, "image/jpeg", imgCreator.editRequests[0].BaseImage.MIMEType)
	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, "thread-1", imgReplier.commands[0].ThreadID)
	assert.Equal(t, 2, imgReplier.commands[0].ThreadScope)
}

func TestHandleIncomingThreadDrawCommandDoesNotUseObservedRootImage(t *testing.T) {
	t.Parallel()

	server := newStaticImageServer(t, "image/jpeg", "observed-problem")
	defer server.Close()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("observed-comic"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:       "사진",
		RoomID:     "room-1",
		UserID:     "user-1",
		ChatLogID:  "image-chat-log-1",
		RoomType:   "OD",
		RoomLinkID: "open-chat-1",
		Type:       imageMessageType,
		Attachment: `{"url":"` + server.URL + `/problem.jpg"}`,
	})

	assertNoReplies(t, replier.messages)

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:        "!그림 이 문제 풀이를 설명하는 만화를 그려줘",
		RoomID:      "room-1",
		UserID:      "user-1",
		ChatLogID:   "ask-chat-log-1",
		RoomType:    "OD",
		RoomLinkID:  "open-chat-1",
		ThreadID:    "image-chat-log-1",
		ThreadScope: 3,
		Type:        "1",
	})

	waitForImageReply(t, imgReplier)

	assertSingleReply(t, replier.messages, "draw_accepted")
	assert.Equal(t, 1, imgCreator.calls)
	assert.Equal(t, 0, imgCreator.editCalls)
	require.Len(t, imgCreator.prompts, 1)
	assert.Equal(t, "이 문제 풀이를 설명하는 만화를 그려줘", imgCreator.prompts[0])
	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, "image-chat-log-1", imgReplier.commands[0].ThreadID)
	assert.Equal(t, 3, imgReplier.commands[0].ThreadScope)
}

func TestHandleDrawImage_Success_ImageOnly(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 2)}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "draw_accepted")
	require.Len(t, imgReplier.commands, 1)
}

func TestBuildDrawGenerationRequest_ThreadContextUsesPreviousStateWithoutEditToken(t *testing.T) {
	t.Parallel()

	stateStore := &contextRecordingDrawStateStore{
		getOK: true,
		getState: &drawImageState{
			Prompt:    "잠자는 캐릭터와 인형",
			Image:     DrawImageBlob{Data: []byte("previous-image"), MIMEType: "image/png"},
			EditCount: 1,
		},
	}

	meta := &messageContext{
		roomID:      "room-1",
		userID:      "user-1",
		threadID:    "thread-1",
		threadScope: 2,
	}

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, &stubReplier{}, allowGuard{}, nil, Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          &stubImageCreator{},
		ImageReplier:          &stubImageReplier{},
		ImageThreadGraftReady: true,
		DrawStateStore:        stateStore,
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	request := svc.buildDrawGenerationRequest(t.Context(), meta, "같은 장면에서 인형이 훨씬 많게", "system")

	require.NotNil(t, request.edit)
	assert.Equal(t, "같은 장면에서 인형이 훨씬 많게", request.edit.Prompt)
	assert.Equal(t, "previous-image", string(request.edit.BaseImage.Data))
	assert.Equal(t, "image/png", request.edit.BaseImage.MIMEType)

	snapshot := stateStore.snapshot()
	assert.Equal(t, 1, snapshot.getCalls)
	require.NoError(t, snapshot.getCtxErr)
	require.True(t, snapshot.getHasDeadline)
	assert.Positive(t, time.Until(snapshot.getDeadline))
	assert.LessOrEqual(t, time.Until(snapshot.getDeadline), 10*time.Second)
}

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
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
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

func TestHandleDrawImage_QuotaExceeded(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: "image/png"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	repo := &stubQuotaRepo{usage: 5}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		QuotaEnforcer:  enforcer,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 0, imgCreator.calls, "imageCreator must not be called when quota is exceeded")
	assert.Equal(t, []string{"quota_exceeded"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleIncomingImageDrawEdit_QuotaExceededDoesNotSendAccepted(t *testing.T) {
	t.Parallel()

	server := newStaticImageServer(t, "image/jpeg", "inline-upload")
	defer server.Close()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("inline-edited"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	repo := &stubQuotaRepo{usage: 5}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true,
		QuotaEnforcer:         enforcer,
	})

	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text:        "!그림 더 선명하게",
		RoomID:      "room-1",
		UserID:      "user-1",
		ThreadID:    "thread-1",
		ThreadScope: 2,
		Type:        imageMessageType,
		Attachment:  `{"url":"` + server.URL + `/image.jpg"}`,
	})

	assert.Equal(t, 0, imgCreator.editCalls, "image editor must not be called when quota is exceeded")
	assert.Equal(t, []string{"quota_exceeded"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_QuotaExemptRoom_BypassesQuota(t *testing.T) {
	t.Parallel()

	runQuotaExemptDrawTest(t, quotaExemptDrawCase{
		roomID: "room-exempt",
		userID: "user-1",
		want:   "rooms",
		options: func(opts *Options) {
			opts.ImageQuotaExemptRoomIDs = []string{"room-exempt"}
		},
	})
}

func TestHandleDrawImage_QuotaExemptUser_BypassesQuota(t *testing.T) {
	t.Parallel()

	runQuotaExemptDrawTest(t, quotaExemptDrawCase{
		roomID: "room-1",
		userID: "243338321",
		want:   "users",
		options: func(opts *Options) {
			opts.ImageQuotaExemptUserIDs = []string{"243338321"}
		},
	})
}

type quotaExemptDrawCase struct {
	roomID  string
	userID  string
	want    string
	options func(*Options)
}

func runQuotaExemptDrawTest(t *testing.T, tc quotaExemptDrawCase) {
	t.Helper()

	imageData := []byte("fake-png-data")
	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: imageData, MIMEType: "image/png"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		QuotaEnforcer:  NewQuotaEnforcer(&stubQuotaRepo{usage: 5}, 5, nullLogger()),
	}

	tc.options(&opts)

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: tc.roomID, UserID: tc.userID,
	})

	assert.Equal(t, 1, imgCreator.calls, "imageCreator must be called for exempt "+tc.want)
	require.Len(t, imgReplier.commands, 1, "image must be sent")
	assertSingleReply(t, replier.messages, "draw_accepted")
}

func TestHandleDrawImage_QuotaSuccess_ShowsRemaining(t *testing.T) {
	t.Parallel()

	imageData := []byte("fake-png-data")
	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: imageData, MIMEType: "image/png"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	repo := &stubQuotaRepo{usage: 2}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		QuotaEnforcer:  enforcer,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 1, imgCreator.calls)
	require.Len(t, imgReplier.commands, 1, "image must be sent")
	assert.Equal(t, []string{"draw_accepted", "quota_remaining"}, replier.messages)
}

func TestHandleDrawImage_QuotaGenerationFailed_ShowsRemaining(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{err: errors.New("gen failed")}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	repo := &stubQuotaRepo{usage: 2}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		QuotaEnforcer:  enforcer,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, []string{"draw_accepted", "draw_failed", "quota_remaining"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_QuotaImageSendFailed_ShowsRemaining(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{err: errors.New("send failed")}

	repo := &stubQuotaRepo{usage: 2}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		QuotaEnforcer:  enforcer,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, []string{"draw_accepted", "image_send_failed", "quota_remaining"}, replier.messages)
}

func TestHandleDrawImage_QuotaNoImage_ShowsRemaining(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{Text: "text only"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	repo := &stubQuotaRepo{usage: 2}
	enforcer := NewQuotaEnforcer(repo, 5, nullLogger())

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		QuotaEnforcer:  enforcer,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, []string{"draw_accepted", "draw_no_image", "quota_remaining"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
}

func TestHandleDrawImage_QuotaNil_NoQuotaLogic(t *testing.T) {
	t.Parallel()

	imageData := []byte("fake-png-data")
	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: imageData, MIMEType: "image/png"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 1, imgCreator.calls)
	assertSingleReply(t, replier.messages, "draw_accepted")
	require.Len(t, imgReplier.commands, 1)
}

func TestHandleDrawImage_QuotaBackendUnavailable_StrictMode(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("img"), MIMEType: "image/png"}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
		QuotaEnforcer:  NewUnavailableQuotaEnforcer(5, false, nullLogger()),
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assert.Equal(t, 0, imgCreator.calls)
	assert.Equal(t, []string{"quota_unavailable"}, replier.messages)
	assert.Empty(t, imgReplier.commands)
}
