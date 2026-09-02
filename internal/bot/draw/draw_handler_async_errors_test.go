package draw

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"log/slog"
	"sync"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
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

	h.creator.err = errors.New("gen failed")

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted, "draw_failed"}, h.replySnapshot())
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

	h.replier.err = errors.New("send failed")

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted, "image_send_failed"}, h.replySnapshot())
}

func TestHandleDrawImage_NoImageData(t *testing.T) {
	h := newDrawHandlerHarness(t)

	h.creator.result = &DrawImageResult{Text: "text only"}

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted, "draw_no_image"}, h.replySnapshot())
	assert.Empty(t, h.replier.snapshot())
	assert.Equal(t, 1, h.metrics.drawAccepted)
}

func TestHandleDrawImage_NoImagePartLogsWarning(t *testing.T) {
	var buf bytes.Buffer

	h := newDrawHandlerHarness(t)

	h.creator.err = fmt.Errorf("generate image: %w", ErrNoImageGenerated)
	h.ctrl.Deps.Logger = slog.New(slog.NewJSONHandler(&buf, nil))

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID})
	h.wait(t)

	assert.Equal(t, []string{testDrawAccepted, "draw_no_image"}, h.replySnapshot())
	assert.Empty(t, h.replier.snapshot())

	entries := drawLogEntries(t, &buf)
	require.NotEmpty(t, entries)

	entry := entries[len(entries)-1]
	assert.Equal(t, "draw_generation_no_image", entry["msg"])
	assert.Equal(t, "no_image_part", entry["reason"])
	assert.Equal(t, testRoomID, entry["room"])
	assert.NotContains(t, entry, "error")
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
