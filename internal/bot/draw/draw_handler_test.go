package draw

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/workercontract"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type drawHandlerHarness struct {
	ctrl         Controller
	creator      *stubImageCreator
	imageCreator ImageCreator
	replier      *recordingImageReplier
	imageReplier types.ReplySender
	queue        *asyncTaskQueue
	guard        *drawTestGuard
	metrics      *drawTestMetrics
	drawStates   StateRepository
	logger       *slog.Logger

	mu                sync.Mutex
	replies           []string
	finalized         []drawFinalizedAnswer
	downloadFailures  []string
	heldLocks         map[string]bool
	blockedScopes     map[types.LockScope]bool
	bannedUsers       map[string]bool
	quotaExemptRooms  map[string]bool
	quotaExemptUsers  map[string]bool
	ignored           int
	alreadyProcessing int

	downloadImage        func(context.Context, string) (*types.ImageDownloadResult, error)
	reserveQuota         func(context.Context, string) (QuotaReservation, *QuotaExceeded, bool, error)
	releaseQuota         func(context.Context, string, QuotaReservation) bool
	resolveActiveSession func(context.Context, *types.MessageContext) bool
	newDependencyContext func(context.Context) (context.Context, context.CancelFunc)
	newGenerationContext func(context.Context, time.Duration) (context.Context, context.CancelFunc)
}

type drawFinalizedAnswer struct {
	prompt string
	answer string
}

func newDrawHandlerHarness(t *testing.T, opts ...func(*drawHandlerHarness)) *drawHandlerHarness {
	t.Helper()

	creator := &stubImageCreator{result: &DrawImageResult{Text: "generated", ImageData: []byte("img"), MIMEType: testImageMimePng}}
	replier := &recordingImageReplier{sent: make(chan struct{}, 4)}
	h := &drawHandlerHarness{
		creator:       creator,
		imageCreator:  creator,
		replier:       replier,
		imageReplier:  replier,
		queue:         &asyncTaskQueue{},
		guard:         &drawTestGuard{},
		metrics:       &drawTestMetrics{},
		heldLocks:     map[string]bool{},
		blockedScopes: map[types.LockScope]bool{},
		bannedUsers:   map[string]bool{},
		downloadImage: func(context.Context, string) (*types.ImageDownloadResult, error) {
			return &types.ImageDownloadResult{Data: []byte("downloaded-image"), MIMEType: "image/jpeg"}, nil
		},
	}

	for _, opt := range opts {
		opt(h)
	}

	identity, err := workercontract.KnownIdentity("chatbotgo", "bot")
	require.NoError(t, err)

	profile, err := workercontract.LoadProfileFile("../../config/testdata/stack-worker-profile.json", identity)
	require.NoError(t, err)

	policy := profile.Profile.Workers[config.WorkerDraw]
	jobTimeout, fixed := policy.Executor.AttemptTimeout.FixedDuration()
	require.True(t, fixed)

	maxQueueAge, fixed := policy.Queue.MaxAge.FixedDuration()
	require.True(t, fixed)

	h.ctrl = Controller{Deps: Deps{
		Runtime:        drawRuntimeStub{h},
		Operations:     &testDrawOperations{runtime: drawRuntimeStub{h}},
		QuotaLimit:     5,
		AskLockTimeout: jobTimeout,
		JobTimeout:     jobTimeout,
		MaxQueueAge:    maxQueueAge,

		Sessions:     &drawTestSessionStore{},
		ImageCreator: h.imageCreator,
		ImageReplier: h.imageReplier,
		Guard:        h.guard,
		Messages:     testDrawMessages(t),
		Prompts:      testDrawPrompts(t),
		Metrics:      h.metrics,
		Logger:       h.logger,
		DrawPool:     h.queue,
		DrawStates:   h.drawStates,
	}}

	return h
}

func testDrawMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	provider, err := messageprovider.NewFromYAML(`
bot:
  errors:
    safety_blocked: "safety_blocked"
  draw:
    accepted: "draw_accepted"
    edit_accepted: "draw_edit_accepted"
    failed: "draw_failed"
    outcome_unknown: "draw_outcome_unknown"
    no_image: "draw_no_image"
    queue_full: "draw_queue_full"
    quota_exceeded: "quota_exceeded"
    quota_remaining: "quota_remaining:{Remaining}"
    quota_unavailable: "quota_unavailable"
    unavailable: "draw_unavailable"
    usage: "draw_usage"
  image:
    download_failed: "image_download_failed"
`)
	require.NoError(t, err)

	return provider
}

func testDrawPrompts(t *testing.T) *prompt.Store {
	t.Helper()

	store, err := prompt.NewStoreFromYAML(`
image_generation:
  system: "test system"
  edit_refresh_user: "Create a fresh, clean image from {previous} and {latest}"
`)
	require.NoError(t, err)

	return store
}

func (h *drawHandlerHarness) handleDraw(t *testing.T, promptText string, meta *types.MessageContext) {
	t.Helper()

	h.ctrl.HandleDrawImageCommand(t.Context(), meta, parse.ParsedCommand{Accepted: true, Kind: parse.CommandDrawImage, Prompt: promptText})
}

func (h *drawHandlerHarness) handleParsedDraw(t *testing.T, raw string, meta *types.MessageContext) {
	t.Helper()

	parsed := parse.ParseCommand(raw)
	require.Equal(t, parse.CommandDrawImage, parsed.Kind)
	h.ctrl.HandleDrawImageCommand(t.Context(), meta, parsed)
}

func (h *drawHandlerHarness) wait(t *testing.T) {
	t.Helper()
	h.queue.wait(t)
}

func (h *drawHandlerHarness) replySnapshot() []string {
	h.mu.Lock()
	defer h.mu.Unlock()

	return append([]string(nil), h.replies...)
}

func (h *drawHandlerHarness) acquireUserLock(_ context.Context, meta *types.MessageContext, scope types.LockScope, _ time.Duration) (func(), bool) {
	h.mu.Lock()
	defer h.mu.Unlock()

	if h.blockedScopes[scope] {
		h.replies = append(h.replies, testAlreadyProcessing)
		h.alreadyProcessing++

		return nil, false
	}

	key := drawHandlerLockKey(meta, scope)
	if h.heldLocks[key] {
		h.replies = append(h.replies, testAlreadyProcessing)
		h.alreadyProcessing++

		return nil, false
	}

	h.heldLocks[key] = true

	return func() {
		h.mu.Lock()
		delete(h.heldLocks, key)
		h.mu.Unlock()
	}, true
}

func drawHandlerLockKey(meta *types.MessageContext, scope types.LockScope) string {
	if meta == nil {
		return string(scope)
	}

	roomID := meta.RoomID
	threadID := meta.ThreadID

	if meta.ActiveSessionID != "" {
		roomID = meta.ActiveSessionID
		threadID = ""
	}

	return fmt.Sprintf("%s:%s:%s:%s", scope, roomID, threadID, meta.UserID)
}

func (h *drawHandlerHarness) rejectIfBanned(meta *types.MessageContext) bool {
	if meta != nil && h.bannedUsers[meta.UserID] {
		h.observeIgnoredCommand()

		return true
	}

	return false
}

func (h *drawHandlerHarness) resolveActiveSessionUnderLock(ctx context.Context, meta *types.MessageContext) bool {
	if h.resolveActiveSession != nil {
		return h.resolveActiveSession(ctx, meta)
	}

	return true
}

func (h *drawHandlerHarness) observeIgnoredCommand() {
	h.mu.Lock()

	h.ignored++
	h.mu.Unlock()
}

func (h *drawHandlerHarness) sendReplyWithPolicy(_ context.Context, _ *types.MessageContext, message string, _ types.ReplyPolicy) bool {
	h.mu.Lock()

	h.replies = append(h.replies, message)
	h.mu.Unlock()

	return true
}

func (h *drawHandlerHarness) sendResponseMention(ctx context.Context, meta *types.MessageContext, _ string) {
	if meta == nil || strings.TrimSpace(meta.SenderName) == "" {
		return
	}

	h.sendReplyWithPolicy(ctx, meta, "@"+meta.SenderName+" ", types.ReplyPolicy{})
}

func (h *drawHandlerHarness) handleGuardFailure(ctx context.Context, _ *types.MessageContext, _ error) {
	h.sendReplyWithPolicy(ctx, nil, "safety_blocked", types.ReplyPolicy{})
}

func (h *drawHandlerHarness) finalizeAnswer(_ context.Context, _ *types.MessageContext, promptText, answer string, _ cliproxy.TokenUsage, _ string) bool {
	h.mu.Lock()

	h.finalized = append(h.finalized, drawFinalizedAnswer{prompt: promptText, answer: answer})
	h.mu.Unlock()

	return true
}

func (h *drawHandlerHarness) logImageDownloadFailure(_ string, err error, imageURL string) {
	h.mu.Lock()

	h.downloadFailures = append(h.downloadFailures, imageURL+":"+err.Error())
	h.mu.Unlock()
}

func (h *drawHandlerHarness) isImageQuotaExemptRoom(meta *types.MessageContext) bool {
	return meta != nil && h.quotaExemptRooms[meta.RoomID]
}

func (h *drawHandlerHarness) isImageQuotaExemptUser(meta *types.MessageContext) bool {
	return meta != nil && h.quotaExemptUsers[meta.UserID]
}

func assertDrawImageCommandSuccess(t *testing.T, commandText string) {
	t.Helper()

	imageData := []byte("fake-png-data")
	h := newDrawHandlerHarness(t)

	h.creator.result = &DrawImageResult{Text: "고양이 이미지", ImageData: imageData, MIMEType: testImageMimePng}

	h.handleParsedDraw(t, commandText, &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, 1, h.creator.calls)
	assert.Equal(t, []string{testDrawAccepted}, h.replySnapshot())
	require.Len(t, h.replier.snapshot(), 1)
	assert.Equal(t, imageData, h.replier.snapshot()[0].ImageData)
	assert.Equal(t, testRoomID, h.replier.snapshot()[0].RoomID)
}

func TestHandleDrawImageSendsMentionBeforeImage(t *testing.T) {
	imageData := []byte("fake-png-data")
	h := newDrawHandlerHarness(t)

	h.creator.result = &DrawImageResult{Text: "고양이 이미지", ImageData: imageData, MIMEType: testImageMimePng}

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testMentionUserID, SenderName: testMentionNickname})
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted, testMentionMessage}, h.replySnapshot())
	require.Len(t, h.replier.snapshot(), 1)
	assert.Equal(t, imageData, h.replier.snapshot()[0].ImageData)
}

func TestHandleDrawImageTip(t *testing.T) {
	h := newDrawHandlerHarness(t)

	h.ctrl.HandleDrawImageTipCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: testUserID}, parse.ParsedCommand{Kind: parse.CommandDrawImageTip})

	assert.Equal(t, []string{"draw_usage"}, h.replySnapshot())
}

func TestHandleDrawImageTip_BannedUser(t *testing.T) {
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.bannedUsers["banned"] = true
	})

	h.ctrl.HandleDrawImageTipCommand(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: "banned"}, parse.ParsedCommand{Kind: parse.CommandDrawImageTip})

	assert.Empty(t, h.replySnapshot())
	assert.Equal(t, 1, h.ignored)
}

func TestHandleDrawImage_Success_TextAndImage(t *testing.T) {
	assertDrawImageCommandSuccess(t, "!그림 귀여운 고양이")
}

func TestHandleQuestionDrawImage_Success(t *testing.T) {
	assertDrawImageCommandSuccess(t, "!질문 그림 귀여운 고양이")
}

func TestHandleQuestionImageGenerationIntent_Success(t *testing.T) {
	assertDrawImageCommandSuccess(t, "!질문 이미지 생성 귀여운 고양이")
}

func TestHandleQuestionImageGenerationRequestPhrase_Success(t *testing.T) {
	assertDrawImageCommandSuccess(t, "!질문 이미지 생성해줘 귀여운 고양이")
}
