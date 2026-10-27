package image

import (
	"bytes"
	"context"
	"log/slog"
	"sync"
	"testing"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const (
	testImageAnswer           = "vision answer"
	testImageQuestionCommand  = "!질문 이 사진 뭐야?"
	testPromptQuestionCommand = "!질문 prompt"
	testMIMEImagePNG          = "image/png"
	testOpenChatID            = "open-chat-1"
	testAnchorID              = "anchor-1"
	testImageChatLogID        = "image-chat-log-1"
	testBannedUser            = "banned-user"
)

const testControllerMessagesYAML = `
bot:
  image:
    usage: "image_usage"
    download_failed: "image_download_failed"
    file_analysis_unsupported: "file_analysis_unsupported"
    reference_unavailable: "image_reference_unavailable"
  draw:
    reference_unavailable: "reference_unavailable"
    multiple_references_unsupported: "multiple_references_unsupported"
  errors:
    generation_failed: "generation_failed"
    queue_full: "queue_full"
    safety_blocked: "safety_blocked"
    already_processing: "already_processing"
`

type imageControllerHarness struct {
	observed *observed.ValkeyStore
	metrics  *stubImageMetrics
	draw     *stubImageDrawBridge
	answer   *stubImageAnswerBridge
	locks    *stubImageLocks

	messages *messageprovider.Provider
	logger   *slog.Logger
	logs     bytes.Buffer

	replies          []string
	replyPolicies    []types.ReplyPolicy
	ignoredCommands  int
	rejectedCommands int
	resolveCalls     int
	resolveOK        bool
	resolveFn        func(context.Context, *types.MessageContext) bool
	queueReject      bool
	inlineJobs       bool
	jobWG            sync.WaitGroup
	guardErr         error
	guardInputs      []string
	downloadResult   *types.ImageDownloadResult
	downloadErr      error
	downloadFn       func(context.Context, string) (*types.ImageDownloadResult, error)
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
		observed:       observed.NewValkeyStore(testutil.NewValkeyClient(t), 0, nil),
		metrics:        &stubImageMetrics{},
		draw:           &stubImageDrawBridge{},
		answer:         &stubImageAnswerBridge{},
		locks:          newStubImageLocks(),
		messages:       messages,
		resolveOK:      true,
		inlineJobs:     true,
		downloadResult: &types.ImageDownloadResult{Data: []byte("image-bytes"), MIMEType: "image/jpeg"},
	}

	h.answer.sendNotice = func(message string) { h.replies = append(h.replies, message) }

	h.logger = slog.New(slog.NewJSONHandler(&h.logs, &slog.HandlerOptions{Level: slog.LevelDebug}))

	return h
}

func (h *imageControllerHarness) controller() Controller {
	return Controller{Deps: Deps{
		Runtime:        imageRuntimeStub{h},
		ObservedImages: h.observed,
		Metrics:        h.metrics,
		Messages:       h.messages,
		Logger:         h.logger,
		Draw:           h.draw,
		DrawState:      h.draw,
		Answer:         h.answer,
	}}
}

type imageRuntimeStub struct {
	h *imageControllerHarness
}

var _ Runtime = imageRuntimeStub{}

func (r imageRuntimeStub) RejectIfBanned(meta *types.MessageContext) bool {
	if meta != nil && meta.UserID == testBannedUser {
		r.h.rejectedCommands++

		return true
	}

	return false
}

func (r imageRuntimeStub) ObserveIgnoredCommand() {
	r.h.ignoredCommands++
}

func (r imageRuntimeStub) SendReplyWithPolicy(_ context.Context, _ *types.MessageContext, message string, policy types.ReplyPolicy) bool {
	r.h.replies = append(r.h.replies, message)
	r.h.replyPolicies = append(r.h.replyPolicies, policy)

	return true
}

func (r imageRuntimeStub) NotifyQueueFull(ctx context.Context, meta *types.MessageContext, failureLog string) {
	r.SendReplyWithPolicy(ctx, meta, r.h.messages.Get("bot.errors.queue_full"), types.ReplyPolicy{FailureLog: failureLog})
}

func (r imageRuntimeStub) ResolveImageSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool {
	r.h.resolveCalls++
	if r.h.resolveFn != nil {
		return r.h.resolveFn(ctx, meta)
	}

	return r.h.resolveOK
}

func (r imageRuntimeStub) NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return context.WithCancel(ctx)
}

func (r imageRuntimeStub) AcquireUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool) {
	return r.h.locks.acquire(ctx, meta, scope, ttl, func() {
		r.h.replies = append(r.h.replies, r.h.messages.Get("bot.errors.already_processing"))
	})
}

func (r imageRuntimeStub) ImageLockTimeout() time.Duration {
	return time.Minute
}

func (r imageRuntimeStub) EnqueueImageJob(ctx context.Context, _ *types.MessageContext, release func(), task func(jobCtx context.Context)) bool {
	if r.h.queueReject {
		release()

		return false
	}

	if r.h.inlineJobs {
		defer release()

		task(ctx)

		return true
	}

	r.h.jobWG.Go(func() {
		defer release()

		task(ctx)
	})

	return true
}

func (r imageRuntimeStub) HandleGuardFailure(_ context.Context, _ *types.MessageContext, _ error) {
	r.h.replies = append(r.h.replies, r.h.messages.Get("bot.errors.safety_blocked"))
}

func (r imageRuntimeStub) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	r.h.guardInputs = append(r.h.guardInputs, req.Text+"|"+string(req.Source))
	if r.h.guardErr != nil {
		return promptguard.Evaluation{}, r.h.guardErr
	}

	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

func (r imageRuntimeStub) DownloadImage(ctx context.Context, imageURL string) (*types.ImageDownloadResult, error) {
	r.h.downloadURLs = append(r.h.downloadURLs, imageURL)
	if r.h.downloadFn != nil {
		return r.h.downloadFn(ctx, imageURL)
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

type stubImageMetrics struct {
	askAccepted int
}

func (m *stubImageMetrics) ObserveBotAskAccepted() {
	m.askAccepted++
}

type imageDrawEditCall struct {
	meta            types.MessageContext
	imageURL        string
	source          media.ImageSource
	hasSource       bool
	prompt          string
	observeAccepted bool
}

type stubImageDrawBridge struct {
	editCalls            []imageDrawEditCall
	threadReferenceCalls []imageDrawEditCall
	drawCommandCalls     []parse.ParsedCommand
	hasPreviousState     bool
}

func (d *stubImageDrawBridge) HandleIncomingDrawImageEdit(_ context.Context, meta *types.MessageContext, imageURL, prompt string, observeAccepted bool) {
	d.editCalls = append(d.editCalls, imageDrawEditCall{
		meta:            *meta,
		imageURL:        imageURL,
		prompt:          prompt,
		observeAccepted: observeAccepted,
	})
}

func (d *stubImageDrawBridge) HandleIncomingDrawImageEditSource(_ context.Context, meta *types.MessageContext, source media.ImageSource, prompt string, observeAccepted bool) {
	d.editCalls = append(d.editCalls, imageDrawEditCall{
		meta:            *meta,
		source:          source,
		hasSource:       true,
		prompt:          prompt,
		observeAccepted: observeAccepted,
	})
}

func (d *stubImageDrawBridge) HandleIncomingThreadReferencedDrawImage(_ context.Context, meta *types.MessageContext, imageURL, prompt string) {
	d.threadReferenceCalls = append(d.threadReferenceCalls, imageDrawEditCall{
		meta:     *meta,
		imageURL: imageURL,
		prompt:   prompt,
	})
}

func (d *stubImageDrawBridge) HandleIncomingThreadReferencedDrawImageSource(_ context.Context, meta *types.MessageContext, source media.ImageSource, prompt string) {
	d.threadReferenceCalls = append(d.threadReferenceCalls, imageDrawEditCall{
		meta:      *meta,
		source:    source,
		hasSource: true,
		prompt:    prompt,
	})
}

func (d *stubImageDrawBridge) LoadPreviousDrawState(_ context.Context, _ *types.MessageContext) bool {
	return d.hasPreviousState
}

func (d *stubImageDrawBridge) HandleDrawImageCommand(_ context.Context, _ *types.MessageContext, parsed parse.ParsedCommand) {
	d.drawCommandCalls = append(d.drawCommandCalls, parsed)
}

type imageAnswerCall struct {
	meta     types.MessageContext
	prompt   string
	data     []byte
	mimeType string
	images   []types.ImageDownloadResult
}

type stubImageAnswerBridge struct {
	mu         sync.Mutex
	calls      []imageAnswerCall
	started    chan struct{}
	block      chan struct{}
	noVision   bool
	sendNotice func(string)
}

func (a *stubImageAnswerBridge) SupportsVision() bool {
	return !a.noVision
}

func (a *stubImageAnswerBridge) RunImageAnswerPipeline(ctx context.Context, meta *types.MessageContext, prompt string, prepare PrepareAnswerImages) {
	prepared := prepare(ctx)
	if !prepared.Ready {
		if a.sendNotice != nil {
			a.sendNotice(prepared.ReplyText)
		}

		return
	}

	images := prepared.Images

	a.mu.Lock()

	var (
		data     []byte
		mimeType string
	)

	if len(images) > 0 {
		data = append([]byte(nil), images[0].Data...)
		mimeType = images[0].MIMEType
	}

	a.calls = append(a.calls, imageAnswerCall{
		meta:     *meta,
		prompt:   prompt,
		data:     data,
		mimeType: mimeType,
		images:   append([]types.ImageDownloadResult(nil), images...),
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
