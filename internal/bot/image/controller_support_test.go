package image

import (
	"bytes"
	"context"
	"log/slog"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	testImageAnswer           = "vision answer"
	testImageQuestionCommand  = "!질문 이 사진 뭐야?"
	testPromptQuestionCommand = "!질문 prompt"
	testMIMEImagePNG          = "image/png"
	testOpenChatID            = "open-chat-1"
	testAnchorID              = "anchor-1"
	testBannedUser            = "banned-user"
)

const testControllerMessagesYAML = `
bot:
  image:
    usage: "image_usage"
    download_failed: "image_download_failed"
  errors:
    generation_failed: "generation_failed"
    queue_full: "queue_full"
    safety_blocked: "safety_blocked"
    already_processing: "already_processing"
`

type imageControllerHarness struct {
	pending  PendingRepository
	observed *InMemoryObservedStore
	sessions *stubImageSessionStore
	metrics  *stubImageMetrics
	draw     *stubImageDrawBridge
	answer   *stubImageAnswerBridge
	locks    *stubImageLocks

	messages *messageprovider.Provider
	logger   *slog.Logger
	logs     bytes.Buffer

	replies          []string
	replyPolicies    []ReplyPolicy
	ignoredCommands  int
	rejectedCommands int
	resolveCalls     int
	resolveOK        bool
	resolveFn        func(context.Context, *MessageMeta) bool
	queueReject      bool
	inlineJobs       bool
	jobWG            sync.WaitGroup
	guardErr         error
	guardInputs      []string
	downloadResult   *ImageDownloadResult
	downloadErr      error
	downloadFn       func(context.Context, string) (*ImageDownloadResult, error)
	downloadURLs     []string
	downloadFailures []string
}

func newImageControllerHarness(t *testing.T) *imageControllerHarness {
	t.Helper()

	messages, err := messageprovider.NewFromYAML(testControllerMessagesYAML)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	h := &imageControllerHarness{
		pending:        NewInMemoryPendingStore(),
		observed:       NewInMemoryObservedStore(),
		sessions:       &stubImageSessionStore{},
		metrics:        &stubImageMetrics{},
		draw:           &stubImageDrawBridge{},
		answer:         &stubImageAnswerBridge{},
		locks:          newStubImageLocks(),
		messages:       messages,
		resolveOK:      true,
		inlineJobs:     true,
		downloadResult: &ImageDownloadResult{Data: []byte("image-bytes"), MIMEType: "image/jpeg"},
	}

	h.logger = slog.New(slog.NewJSONHandler(&h.logs, &slog.HandlerOptions{Level: slog.LevelDebug}))

	return h
}

func (h *imageControllerHarness) controller() Controller {
	return Controller{Deps: Deps{
		Runtime:        imageRuntimeStub{h},
		PendingImages:  h.pending,
		ObservedImages: h.observed,
		Sessions:       h.sessions,
		Metrics:        h.metrics,
		Messages:       h.messages,
		Logger:         h.logger,
		Draw:           h.draw,
		Answer:         h.answer,
	}}
}

type imageRuntimeStub struct {
	h *imageControllerHarness
}

var _ Runtime = imageRuntimeStub{}

func (r imageRuntimeStub) RejectIfBanned(meta *MessageMeta) bool {
	if meta != nil && meta.UserID == testBannedUser {
		r.h.rejectedCommands++

		return true
	}

	return false
}

func (r imageRuntimeStub) ObserveIgnoredCommand() {
	r.h.ignoredCommands++
}

func (r imageRuntimeStub) SendReplyWithPolicy(_ context.Context, _ *MessageMeta, message string, policy ReplyPolicy) bool {
	r.h.replies = append(r.h.replies, message)
	r.h.replyPolicies = append(r.h.replyPolicies, policy)

	return true
}

func (r imageRuntimeStub) ResolveActiveSessionUnderLock(ctx context.Context, meta *MessageMeta) bool {
	r.h.resolveCalls++
	if r.h.resolveFn != nil {
		return r.h.resolveFn(ctx, meta)
	}

	return r.h.resolveOK
}

func (r imageRuntimeStub) NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return context.WithCancel(ctx)
}

func (r imageRuntimeStub) AcquireUserLock(ctx context.Context, meta *MessageMeta, scope LockScope, ttl time.Duration) (func(), bool) {
	return r.h.locks.acquire(ctx, meta, scope, ttl, func() {
		r.h.replies = append(r.h.replies, r.h.messages.Get("bot.errors.already_processing"))
	})
}

func (r imageRuntimeStub) ImageLockTimeout() time.Duration {
	return time.Minute
}

func (r imageRuntimeStub) EnqueueCommandJob(ctx context.Context, _ *MessageMeta, task func(jobCtx context.Context)) bool {
	if r.h.queueReject {
		return false
	}

	if r.h.inlineJobs {
		task(ctx)

		return true
	}

	r.h.jobWG.Go(func() {
		task(ctx)
	})

	return true
}

func (r imageRuntimeStub) HandleGuardFailure(_ context.Context, _ *MessageMeta, _ error) {
	r.h.replies = append(r.h.replies, r.h.messages.Get("bot.errors.safety_blocked"))
}

func (r imageRuntimeStub) EnsureSafeFrom(input, source string) error {
	r.h.guardInputs = append(r.h.guardInputs, input+"|"+source)

	return r.h.guardErr
}

func (r imageRuntimeStub) DownloadImage(ctx context.Context, imageURL string) (*ImageDownloadResult, error) {
	r.h.downloadURLs = append(r.h.downloadURLs, imageURL)
	if r.h.downloadFn != nil {
		return r.h.downloadFn(ctx, imageURL) //nolint:wrapcheck // test double은 주입된 error를 그대로 반환해 호출측 계약을 보존한다.
	}

	if r.h.downloadErr != nil {
		return nil, r.h.downloadErr
	}

	return r.h.downloadResult, nil
}

func (r imageRuntimeStub) LogImageDownloadFailure(userID string, _ error, imageURL string) {
	r.h.downloadFailures = append(r.h.downloadFailures, userID+"|"+imageURL)
}

func (h *imageControllerHarness) waitForJobs(t *testing.T) {
	t.Helper()

	done := make(chan struct{})

	go func() {
		h.jobWG.Wait()
		close(done)
	}()

	select {
	case <-done:
	case <-time.After(time.Second):
		t.Fatal("command jobs did not finish")
	}
}

type stubImageSessionStore struct {
	session    session.Session
	err        error
	loadCalls  int
	loadRoom   string
	loadThread string
	loadUser   string
}

func (s *stubImageSessionStore) Load(_ context.Context, roomID, threadID, userID string) (session.Session, error) {
	s.loadCalls++

	s.loadRoom = roomID
	s.loadThread = threadID
	s.loadUser = userID

	return s.session, s.err
}

type stubImageMetrics struct {
	askAccepted int
}

func (m *stubImageMetrics) ObserveBotAskAccepted() {
	m.askAccepted++
}

type imageDrawEditCall struct {
	meta            MessageMeta
	imageURL        string
	prompt          string
	observeAccepted bool
}

type stubImageDrawBridge struct {
	editCalls        []imageDrawEditCall
	drawCommandCalls []parse.ParsedCommand
	hasPreviousState bool
}

func (d *stubImageDrawBridge) HandleIncomingDrawImageEdit(_ context.Context, meta *MessageMeta, imageURL, prompt string, observeAccepted bool) {
	d.editCalls = append(d.editCalls, imageDrawEditCall{
		meta:            *meta,
		imageURL:        imageURL,
		prompt:          prompt,
		observeAccepted: observeAccepted,
	})
}

func (d *stubImageDrawBridge) LoadPreviousDrawState(_ context.Context, _ *MessageMeta, _ string) bool {
	return d.hasPreviousState
}

func (d *stubImageDrawBridge) HandleDrawImageCommand(_ context.Context, _ *MessageMeta, parsed parse.ParsedCommand) {
	d.drawCommandCalls = append(d.drawCommandCalls, parsed)
}

type imageAnswerCall struct {
	meta     MessageMeta
	prompt   string
	data     []byte
	mimeType string
}

type stubImageAnswerBridge struct {
	mu       sync.Mutex
	calls    []imageAnswerCall
	started  chan struct{}
	block    chan struct{}
	noVision bool
}

func (a *stubImageAnswerBridge) SupportsVision() bool {
	return !a.noVision
}

func (a *stubImageAnswerBridge) RunImageAnswerPipeline(_ context.Context, meta *MessageMeta, prompt string, imageData []byte, mimeType string) {
	a.mu.Lock()

	a.calls = append(a.calls, imageAnswerCall{
		meta:     *meta,
		prompt:   prompt,
		data:     append([]byte(nil), imageData...),
		mimeType: mimeType,
	})
	a.mu.Unlock()

	if a.started != nil {
		select {
		case a.started <- struct{}{}:
		default:
		}
	}

	if a.block != nil {
		<-a.block
	}
}

func (a *stubImageAnswerBridge) snapshotCalls() []imageAnswerCall {
	a.mu.Lock()
	defer a.mu.Unlock()

	return append([]imageAnswerCall(nil), a.calls...)
}

type stubImageLocks struct {
	mu   sync.Mutex
	held map[string]bool
	fail map[LockScope]bool
}

func newStubImageLocks() *stubImageLocks {
	return &stubImageLocks{
		held: make(map[string]bool),
		fail: make(map[LockScope]bool),
	}
}

func (l *stubImageLocks) acquire(_ context.Context, meta *MessageMeta, scope LockScope, _ time.Duration, onBusy func()) (func(), bool) {
	key := string(scope) + ":" + meta.RoomID + ":" + meta.SessionThreadKey() + ":" + meta.ActiveSessionID + ":" + meta.UserID

	l.mu.Lock()
	defer l.mu.Unlock()

	if l.fail[scope] || l.held[key] {
		onBusy()

		return nil, false
	}

	l.held[key] = true

	return func() {
		l.mu.Lock()
		defer l.mu.Unlock()

		delete(l.held, key)
	}, true
}

func testImageMeta() *MessageMeta {
	return &MessageMeta{RoomID: captureTestRoomID, UserID: captureTestUserID}
}

func testOpenChatMeta(chatLogID string) *MessageMeta {
	return &MessageMeta{
		RoomID:     captureTestRoomID,
		UserID:     captureTestUserID,
		ChatLogID:  chatLogID,
		RoomType:   "OD",
		RoomLinkID: testOpenChatID,
	}
}

func testOpenChatThreadMeta(chatLogID, threadID string) *MessageMeta {
	meta := testOpenChatMeta(chatLogID)

	meta.ThreadID = threadID
	meta.ObservedThreadID = threadID

	return meta
}

func testPromptSession() session.Session {
	return session.Session{
		Turns: []session.Turn{
			{Role: "user", Content: "previous user"},
			{Role: "assistant", Content: "previous assistant"},
		},
	}
}
