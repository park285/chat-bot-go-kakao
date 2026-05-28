package bot

import (
	"context"
	"fmt"
	"net/http"
	"net/http/httptest"
	"sync"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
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

func (s *contextRecordingDrawStateStore) Store(ctx context.Context, state *drawImageState, _ *draw.MessageMeta) error {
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

func (s *contextRecordingDrawStateStore) Get(ctx context.Context, _ *draw.MessageMeta) (*drawImageState, bool, error) {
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

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier: imgReplier},
	}

	return newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, guard, metrics, opts)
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
		Text: "고양이 이미지", ImageData: imageData, MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 2)}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: commandText, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assert.Equal(t, 1, imgCreator.calls)
	assertSingleReply(t, replier.messages, testActionDrawAccepted)
	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, imageData, imgReplier.commands[0].ImageData)
	assert.Equal(t, captureTestRoomID, imgReplier.commands[0].RoomID)
}

func TestHandleDrawImageSendsMentionBeforeImage(t *testing.T) {
	t.Parallel()

	imageData := []byte("fake-png-data")
	imgCreator := &stubImageCreator{result: &DrawImageResult{
		Text: "고양이 이미지", ImageData: imageData, MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 2)}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: testMentionUserID, SenderName: testMentionNickname,
	})

	if got, want := replier.messages, []string{testActionDrawAccepted, testMentionMessage}; !equalStringSlices(got, want) {
		t.Fatalf("messages = %#v, want %#v", got, want)
	}

	assertMentionReplyCommand(t, replier.commands[1], captureTestRoomID, testMentionNickname, testMentionUserIDInt)

	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, imageData, imgReplier.commands[0].ImageData)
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
	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: imageData, MIMEType: testMIMEImagePNG}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier: imgReplier}, QuotaEnforcer: NewQuotaEnforcer(&stubQuotaRepo{usage: 5}, 5, nullLogger()),
	}

	tc.options(&opts)

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, opts)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: tc.roomID, UserID: tc.userID,
	})

	assert.Equal(t, 1, imgCreator.calls, "imageCreator must be called for exempt "+tc.want)
	require.Len(t, imgReplier.commands, 1, "image must be sent")
	assertSingleReply(t, replier.messages, testActionDrawAccepted)
}
