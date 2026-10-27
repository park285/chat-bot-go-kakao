package draw

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const testDrawNoImage = "draw_no_image"

type contextRecordingDrawStateStore struct {
	mu               sync.Mutex
	storeCalls       int
	storeCtxErr      error
	storeDeadline    time.Time
	storeHasDeadline bool
	stored           *ImageState
	storeErr         error
	getCalls         int
	getCtxErr        error
	getDeadline      time.Time
	getHasDeadline   bool
	getState         *ImageState
	getOK            bool
	getErr           error
}

type contextRecordingDrawStateSnapshot struct {
	storeCalls       int
	storeCtxErr      error
	storeDeadline    time.Time
	storeHasDeadline bool
	stored           *ImageState
	getCalls         int
	getCtxErr        error
	getDeadline      time.Time
	getHasDeadline   bool
}

func (s *contextRecordingDrawStateStore) Store(ctx context.Context, state *ImageState, _ *types.MessageContext) error {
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

func (s *contextRecordingDrawStateStore) Get(ctx context.Context, _ *types.MessageContext) (*ImageState, bool, error) {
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
		return &ImageState{}, false, nil
	}

	if s.getState == nil {
		return &ImageState{}, true, nil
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

func TestHandleDrawImage_BackgroundJobStoresStateAfterRequestContextCanceled(t *testing.T) {
	imgCreator := newBlockingImageCreator(&DrawImageResult{ImageData: []byte("img"), MIMEType: testImageMimePng})
	stateStore := &contextRecordingDrawStateStore{}
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.imageCreator = imgCreator
		h.drawStates = stateStore
		h.newDependencyContext = func(ctx context.Context) (context.Context, context.CancelFunc) {
			return context.WithTimeout(context.WithoutCancel(ctx), 10*time.Second)
		}
	})

	ctx, cancel := context.WithCancel(t.Context())
	done := make(chan struct{})

	go func() {
		h.ctrl.HandleDrawImageCommand(ctx, &types.MessageContext{
			RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2,
		}, parseDrawCommand("잠자는 캐릭터"))
		close(done)
	}()

	select {
	case <-done:
	case <-time.After(time.Second):
		t.Fatal("HandleDrawImageCommand did not return")
	}

	waitForBlockingImageCreatorStarted(t, imgCreator)
	cancel()
	imgCreator.Release()
	h.wait(t)

	snapshot := stateStore.snapshot()
	assert.Equal(t, 1, snapshot.storeCalls)
	require.NoError(t, snapshot.storeCtxErr)
	require.True(t, snapshot.storeHasDeadline)
	assert.Positive(t, time.Until(snapshot.storeDeadline))
	assert.LessOrEqual(t, time.Until(snapshot.storeDeadline), 10*time.Second)
	require.NotNil(t, snapshot.stored)
	assert.Equal(t, "img", string(snapshot.stored.Image.Data))
}

func TestHandleDrawImage_GuardBlocked(t *testing.T) {
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.guard = &drawTestGuard{errBySource: map[string]error{"image_prompt": errors.New("blocked")}}
	})

	h.handleDraw(t, "bad", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, 0, h.creator.calls)
	assert.Equal(t, []string{"safety_blocked"}, h.replySnapshot())
	assert.Empty(t, h.replier.snapshot())
}

func TestHandleDrawImage_GenerationFailed(t *testing.T) {
	h := newDrawHandlerHarness(t)
	operations := &recordingFinalDrawOperations{DrawOperations: h.ctrl.Deps.Operations}

	h.ctrl.Deps.Operations = operations

	h.creator.err = errors.New("gen failed")

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, quota.DrawUnknown, operations.state)
	assert.Equal(t, 1, h.creator.calls)
	assert.Len(t, h.replySnapshot(), 2, "one admission and one terminal notice")
	assert.Empty(t, h.replier.snapshot())
}

func TestHandleDrawImage_GenerationRefusedRepliesSafetyMessage(t *testing.T) {
	var buf bytes.Buffer

	h := newDrawHandlerHarness(t)

	h.creator.err = fmt.Errorf("generate image: %w", ErrImageGenerationRefused)
	h.ctrl.Deps.Logger = slog.New(slog.NewJSONHandler(&buf, nil))

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted, "safety_blocked"}, h.replySnapshot())
	assert.Empty(t, h.replier.snapshot())

	entries := drawLogEntries(t, &buf)
	require.NotEmpty(t, entries)

	entry := entries[len(entries)-1]
	assert.Equal(t, "draw_generation_refused", entry["msg"])
	assert.Equal(t, "provider_safety_refusal", entry["reason"])
	assert.Equal(t, testRoomID, entry["room"])
	assert.NotContains(t, entry, "error")
}

func TestHandleDrawImage_ImageCreatorNil(t *testing.T) {
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.creator = nil
		h.imageCreator = (*stubImageCreator)(nil)
	})

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})

	assert.Equal(t, []string{"draw_unavailable"}, h.replySnapshot())
}

func TestHandleDrawImage_ImageReplierNil(t *testing.T) {
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.replier = nil
		h.imageReplier = (*recordingImageReplier)(nil)
	})

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})

	assert.Equal(t, []string{"draw_unavailable"}, h.replySnapshot())
}

func TestHandleDrawImage_ImageSendFails(t *testing.T) {
	h := newDrawHandlerHarness(t)
	operations := &recordingFinalDrawOperations{DrawOperations: h.ctrl.Deps.Operations}

	h.ctrl.Deps.Operations = operations

	h.replier.err = errors.New("send failed")

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, quota.DrawUnknown, operations.state)
	assert.Equal(t, 1, h.creator.calls)
	assert.Len(t, h.replySnapshot(), 2, "one admission and one terminal notice")
}

func TestHandleDrawImage_NoImageData(t *testing.T) {
	h := newDrawHandlerHarness(t)
	operations := &recordingFinalDrawOperations{DrawOperations: h.ctrl.Deps.Operations}

	h.ctrl.Deps.Operations = operations

	h.creator.result = &DrawImageResult{Text: "text only"}

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, quota.DrawFailed, operations.state)
	assert.Len(t, h.replySnapshot(), 2, "one admission and one terminal notice")
	assert.Empty(t, h.replier.snapshot())
	assert.Equal(t, 1, h.metrics.drawAccepted)
}

func TestHandleDrawImage_NoImagePartIsDefinitiveFailure(t *testing.T) {
	h := newDrawHandlerHarness(t)
	operations := &recordingFinalDrawOperations{DrawOperations: h.ctrl.Deps.Operations}

	h.ctrl.Deps.Operations = operations
	h.creator.err = fmt.Errorf("generate image: %w", ErrNoImageGenerated)

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, quota.DrawFailed, operations.state)
	assert.Equal(t, 1, h.creator.calls)
	assert.Equal(t, 1, h.metrics.generationFailures)
	assert.Empty(t, h.replier.snapshot())
	assert.Len(t, h.replySnapshot(), 2, "one admission and one terminal notice")
}

func TestHandleIncomingImageDrawEdit_DownloadFailed(t *testing.T) {
	downloadErr := errors.New("download failed")
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.downloadImage = func(context.Context, string) (*types.ImageDownloadResult, error) {
			return nil, downloadErr
		}
	})

	h.ctrl.HandleIncomingDrawImageEdit(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: testUserID}, "https://example.invalid/image.png", "더 선명하게", true)
	h.wait(t)

	assert.Equal(t, []string{"image_download_failed"}, h.replySnapshot())
	assert.Equal(t, 0, h.creator.editCalls)
	assert.Empty(t, h.replier.snapshot())
	require.Len(t, h.downloadFailures, 1)
	assert.Contains(t, h.downloadFailures[0], "https://example.invalid/image.png")
}

func TestHandleDrawImage_PaidWorkGateDeniedRepliesFailure(t *testing.T) {
	releaseCalls := 0
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.reserveQuota = func(context.Context, string) (QuotaReservation, *QuotaExceeded, bool, error) {
			return QuotaReservation{Remaining: 3}, nil, false, nil //nolint:nilnil // reserveQuota 계약: 한도 미초과 시 detail nil + err nil.
		}
		h.releaseQuota = func(context.Context, string, QuotaReservation) bool {
			releaseCalls++

			return true
		}
	})

	h.ctrl.Deps.AcquirePaidWork = func(context.Context, *types.MessageContext) (func(), bool) {
		return nil, false
	}

	h.handleDraw(t, "cat", meta)
	h.wait(t)

	assert.Equal(t, []string{"draw_failed"}, h.replySnapshot())
	assert.Equal(t, 0, h.creator.calls)
	assert.Empty(t, h.replier.snapshot())
	assert.Equal(t, 0, h.metrics.drawAccepted)
	assert.Equal(t, 1, releaseCalls)

	releaseDraw, ok := h.ctrl.Deps.Runtime.AcquireUserLock(t.Context(), meta, types.LockScopeDraw, time.Second)
	require.True(t, ok, "draw lock should be released when the paid work gate denies admission")
	releaseDraw()
}

func TestHandleDrawImage_PaidWorkGateAdmittedKeepsAcceptedFlow(t *testing.T) {
	released := false
	h := newDrawHandlerHarness(t)

	h.ctrl.Deps.AcquirePaidWork = func(context.Context, *types.MessageContext) (func(), bool) {
		return func() { released = true }, true
	}

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted}, h.replySnapshot())
	assert.Len(t, h.replier.snapshot(), 1)
	assert.True(t, released)
}

func TestSendDrawResult_NilResultRepliesNoImage(t *testing.T) {
	h := newDrawHandlerHarness(t)

	assert.False(t, h.ctrl.sendDrawResult(t.Context(), &types.MessageContext{RoomID: testRoomID, UserID: testUserID}, nil))
	assert.Equal(t, []string{testDrawNoImage}, h.replySnapshot())
	assert.Empty(t, h.replier.snapshot())
}

func TestHandleDrawImage_NilResultWithoutErrorDoesNotPanicJob(t *testing.T) {
	h := newDrawHandlerHarness(t)

	h.creator.result = nil

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted, testDrawNoImage}, h.replySnapshot())
	assert.Empty(t, h.replier.snapshot())
	assert.Equal(t, 0, h.metrics.generationFailures)
}

func parseDrawCommand(promptText string) parse.ParsedCommand {
	return parse.ParsedCommand{Accepted: true, Kind: parse.CommandDrawImage, Prompt: promptText}
}

func TestHandleDrawImage_AppendsGeneratedImageToSession(t *testing.T) {
	h := newDrawHandlerHarness(t)

	h.creator.result = &DrawImageResult{Text: "생성 완료", ImageData: []byte("img"), MIMEType: testImageMimePng}

	h.handleDraw(t, "파란 고양이", &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID})
	h.wait(t)

	require.Len(t, h.finalized, 1)
	assert.Equal(t, "파란 고양이", h.finalized[0].prompt)
	assert.Contains(t, h.finalized[0].answer, "이미지 생성 완료")
	assert.Contains(t, h.finalized[0].answer, "생성 완료")
}

func TestHandleDrawImage_ReturnsBeforeGenerationCompletes(t *testing.T) {
	imageData := []byte("img")
	imgCreator := newBlockingImageCreator(&DrawImageResult{ImageData: imageData, MIMEType: testImageMimePng})
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.imageCreator = imgCreator
	})

	done := make(chan struct{})

	go func() {
		h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: "thread-99", ThreadScope: 2})
		close(done)
	}()

	select {
	case <-done:
	case <-time.After(100 * time.Millisecond):
		t.Fatal("HandleDrawImageCommand blocked until image generation completed")
	}

	require.Eventually(t, func() bool { return len(h.replySnapshot()) == 1 }, time.Second, time.Millisecond)
	assert.Equal(t, []string{testDrawAccepted}, h.replySnapshot())
	assert.Empty(t, h.replier.snapshot())

	imgCreator.Release()
	h.wait(t)

	require.Len(t, h.replier.snapshot(), 1)
	assert.Equal(t, testRoomID, h.replier.snapshot()[0].RoomID)
	assert.Equal(t, "thread-99", h.replier.snapshot()[0].ThreadID)
	assert.Equal(t, 2, h.replier.snapshot()[0].ThreadScope)
	assert.Equal(t, imageData, h.replier.snapshot()[0].ImageData)
}

func TestHandleDrawImage_DoesNotBlockBareAskUsageInSameRoomThread(t *testing.T) {
	imgCreator := newBlockingImageCreator(&DrawImageResult{ImageData: []byte("img"), MIMEType: testImageMimePng})
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2}
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.imageCreator = imgCreator
	})

	h.handleDraw(t, "cat", meta)
	waitForBlockingImageCreatorStarted(t, imgCreator)

	releaseAsk, ok := h.ctrl.Deps.Runtime.AcquireUserLock(t.Context(), meta, types.LockScopeAsk, time.Second)
	require.True(t, ok, "draw generation should not hold the ask lock after snapshot")
	releaseAsk()

	imgCreator.Release()
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted}, h.replySnapshot())
	require.Len(t, h.replier.snapshot(), 1)
}

func TestHandleDrawImage_RejectedWhileAskInSameRoomThreadProcessing(t *testing.T) {
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2}
	h := newDrawHandlerHarness(t)
	releaseAsk, ok := h.acquireUserLock(t.Context(), meta, types.LockScopeAsk, time.Second)
	require.True(t, ok)

	defer releaseAsk()

	h.handleDraw(t, "그 캐릭터를 그려줘", meta)
	h.wait(t)

	assert.Equal(t, []string{testAlreadyProcessing}, h.replySnapshot())
	assert.Equal(t, 1, h.alreadyProcessing)
	assert.Equal(t, 0, h.creator.calls)
	assert.Empty(t, h.replier.snapshot())
}

func TestHandleDrawImage_RejectedWhileImageQuestionInSameRoomThreadProcessing(t *testing.T) {
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2}
	h := newDrawHandlerHarness(t)
	releaseImage, ok := h.acquireUserLock(t.Context(), meta, types.LockScopeImage, time.Second)
	require.True(t, ok)

	defer releaseImage()

	h.handleDraw(t, "그 사진 내용으로 그려줘", meta)
	h.wait(t)

	assert.Equal(t, []string{testAlreadyProcessing}, h.replySnapshot())
	assert.Equal(t, 1, h.alreadyProcessing)
	assert.Equal(t, 0, h.creator.calls)
	assert.Empty(t, h.replier.snapshot())
}

func TestHandleDrawImage_RejectedWhileImageQuestionInSameActiveSessionProcessing(t *testing.T) {
	const sessionID = "SID-IMAGE"

	activeMeta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ActiveSessionID: sessionID}
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.resolveActiveSession = func(_ context.Context, meta *types.MessageContext) bool {
			meta.ActiveSessionID = sessionID
			return true
		}
	})
	releaseImage, ok := h.acquireUserLock(t.Context(), activeMeta, types.LockScopeImage, time.Second)
	require.True(t, ok)

	defer releaseImage()

	h.handleDraw(t, "그 사진 내용으로 그려줘", &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: "other-thread"})
	h.wait(t)

	assert.Equal(t, []string{testAlreadyProcessing}, h.replySnapshot())
	assert.Equal(t, 1, h.alreadyProcessing)
	assert.Equal(t, 0, h.creator.calls)
	assert.Empty(t, h.replier.snapshot())
}

func TestHandleDrawImage_DuplicateSameRoomThreadUserAlreadyProcessingWhileDrawRuns(t *testing.T) {
	imgCreator := newBlockingImageCreator(&DrawImageResult{ImageData: []byte("img"), MIMEType: testImageMimePng})
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2}
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.imageCreator = imgCreator
	})

	h.handleDraw(t, "cat", meta)
	waitForBlockingImageCreatorStarted(t, imgCreator)
	h.handleDraw(t, "cat", meta)

	assert.Equal(t, []string{testDrawAccepted, testAlreadyProcessing}, h.replySnapshot())
	assert.Equal(t, 1, h.metrics.accepted)
	assert.Equal(t, 1, h.alreadyProcessing)

	imgCreator.Release()
	h.wait(t)

	require.Len(t, h.replier.snapshot(), 1)
	assert.Equal(t, testThreadID, h.replier.snapshot()[0].ThreadID)
}

func TestHandleDrawImage_SameUserDifferentRoomThreadsAcceptedSeparately(t *testing.T) {
	imgCreator := newBlockingImageCreator(&DrawImageResult{ImageData: []byte("img"), MIMEType: testImageMimePng})
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.imageCreator = imgCreator
	})

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2})
	waitForBlockingImageCreatorStarted(t, imgCreator)
	h.handleDraw(t, "dog", &types.MessageContext{RoomID: "room-2", UserID: testUserID, ThreadID: "thread-2", ThreadScope: 2})

	require.Eventually(t, func() bool { return len(h.replySnapshot()) == 2 }, time.Second, time.Millisecond)
	assert.Equal(t, []string{testDrawAccepted, testDrawAccepted}, h.replySnapshot())
	assert.Equal(t, 2, h.metrics.accepted)
	assert.Equal(t, 0, h.alreadyProcessing)

	imgCreator.Release()
	h.wait(t)

	commands := h.replier.snapshot()
	require.Len(t, commands, 2)

	got := []string{commands[0].RoomID + "/" + commands[0].ThreadID, commands[1].RoomID + "/" + commands[1].ThreadID}
	assert.ElementsMatch(t, []string{testRoomID + "/" + testThreadID, "room-2/thread-2"}, got)
}

func TestHandleDrawImage_UsesTenMinuteGenerationTimeout(t *testing.T) {
	h := newDrawHandlerHarness(t)

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	require.True(t, h.creator.hasDeadline)

	remaining := time.Until(h.creator.deadline)
	assert.Greater(t, remaining, 9*time.Minute)
	assert.LessOrEqual(t, remaining, 10*time.Minute)
}

func TestHandleDrawImage_AlreadyProcessing(t *testing.T) {
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	h := newDrawHandlerHarness(t)
	releaseDraw, ok := h.acquireUserLock(t.Context(), meta, types.LockScopeDraw, h.ctrl.Deps.JobTimeout+lockSlack)
	require.True(t, ok)

	defer releaseDraw()

	h.handleDraw(t, "cat", meta)
	h.wait(t)

	assert.Equal(t, 0, h.creator.calls)
	assert.Equal(t, []string{testAlreadyProcessing}, h.replySnapshot())
	assert.Equal(t, 1, h.alreadyProcessing)
	assert.Equal(t, 0, h.metrics.accepted)
}

func TestHandleDrawImage_QueueFullReleasesLock(t *testing.T) {
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.queue = &asyncTaskQueue{reject: true}
	})

	h.handleDraw(t, "cat", meta)

	assert.Equal(t, 0, h.creator.calls)
	assert.Empty(t, h.replier.snapshot())
	assert.Equal(t, []string{"draw_queue_full"}, h.replySnapshot())
	assert.Equal(t, 0, h.metrics.accepted)
	assert.Equal(t, 1, h.metrics.drawQueueFull)

	releaseDraw, ok := h.ctrl.Deps.Runtime.AcquireUserLock(t.Context(), meta, types.LockScopeDraw, time.Second)
	require.True(t, ok, "draw lock should be released when enqueue fails")
	releaseDraw()
}

func TestHandleDrawImage_QueueFullLogsWarn(t *testing.T) {
	var buf bytes.Buffer

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID}
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.queue = &asyncTaskQueue{reject: true}
		h.logger = slog.New(slog.NewJSONHandler(&buf, nil))
	})

	h.handleDraw(t, "cat", meta)

	entries := testutil.DecodeJSONLogLines(t, buf.String())
	require.Len(t, entries, 1)
	assert.Equal(t, "draw_queue_full", entries[0]["msg"])
	assert.Equal(t, "WARN", entries[0]["level"])
	assert.Equal(t, testRoomID, entries[0]["room"])
	assert.Equal(t, privacylog.Ref(testUserID), entries[0]["user_id"])
}

func TestHandleDrawImage_BannedUser(t *testing.T) {
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.bannedUsers["banned"] = true
	})

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: "banned"})
	h.wait(t)

	assert.Equal(t, 0, h.creator.calls)
	assert.Empty(t, h.replySnapshot())
	assert.Equal(t, 1, h.ignored)
}

// thread 이미지는 Iris graft 경로로 thread를 보존한다.
func TestHandleDrawImage_ThreadPropagation(t *testing.T) {
	h := newDrawHandlerHarness(t)

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: "thread-99", ThreadScope: 2})
	h.wait(t)

	require.Len(t, h.replier.snapshot(), 1)
	assert.Equal(t, "thread-99", h.replier.snapshot()[0].ThreadID)
	assert.Equal(t, 2, h.replier.snapshot()[0].ThreadScope)
}

func TestHandleDrawImage_Success_ImageOnly(t *testing.T) {
	h := newDrawHandlerHarness(t)

	h.creator.result = &DrawImageResult{ImageData: []byte("img"), MIMEType: testImageMimePng}

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted}, h.replySnapshot())
	require.Len(t, h.replier.snapshot(), 1)
}

func TestHandleDrawImage_LongEnglishGraphicSpecWithEditWordsGenerates(t *testing.T) {
	h := newDrawHandlerHarness(t)

	h.creator.result = &DrawImageResult{ImageData: []byte("generated"), MIMEType: testImageMimePng}

	h.handleDraw(t, strings.TrimSpace(`Scene: A precise, high-fidelity 2D flat graphic design of a computer system error screen interface.
Background: A completely flat, solid, untextured background.
Typography and Layout: All text is rendered in a clean, modern, flat sans-serif font. It should add a top section, change the spacing for readability, and remove decorative texture.`), &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted}, h.replySnapshot())
	assert.Equal(t, 1, h.creator.calls)
	assert.Equal(t, 0, h.creator.editCalls)
	require.Len(t, h.replier.snapshot(), 1)
}

func TestHandleDrawImage_KoreanGraphicSpecWithChangeWordsGenerates(t *testing.T) {
	h := newDrawHandlerHarness(t)

	h.creator.result = &DrawImageResult{ImageData: []byte("generated"), MIMEType: testImageMimePng}

	h.handleDraw(t, "현재 반도체 시장과 하이닉스 삼성 마이크론의 주가 예측, 반도체 업계와 애플간 갈등을 정리해서 html js css 단일 파일로 제공하되, 확장자를 jpg로 변경하여 제공", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted}, h.replySnapshot())
	assert.Equal(t, 1, h.creator.calls)
	assert.Equal(t, 0, h.creator.editCalls)
	require.Len(t, h.replier.snapshot(), 1)
}

func TestHandleDrawImage_EditWordsWithoutImageGenerateNewImage(t *testing.T) {
	h := newDrawHandlerHarness(t)

	h.creator.result = &DrawImageResult{ImageData: []byte("generated"), MIMEType: testImageMimePng}

	h.handleDraw(t, "배경을 밤하늘로 바꿔줘", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted}, h.replySnapshot())
	assert.Equal(t, 1, h.creator.calls)
	assert.Equal(t, 0, h.creator.editCalls)
	require.Len(t, h.replier.snapshot(), 1)
}
