package draw

import (
	"bytes"
	"context"
	"log/slog"
	"strings"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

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
	releaseDraw, ok := h.acquireUserLock(t.Context(), meta, types.LockScopeDraw, drawImageTimeout+lockSlack)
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
	assert.Equal(t, testUserID, entries[0]["user_id"])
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

func TestHandleDrawImage_ThreadedSkippedWhenGraftNotReady(t *testing.T) {
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.graftReady = false
	})

	h.handleDraw(t, "cat", &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: "thread-99", ThreadScope: 2})
	h.wait(t)

	assert.Equal(t, 0, h.creator.calls)
	assert.Empty(t, h.replySnapshot())
	assert.Empty(t, h.replier.snapshot())
	assert.Equal(t, 0, h.ignored)
}

func TestHandleDrawImage_ThreadPropagationWhenGraftReady(t *testing.T) {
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
