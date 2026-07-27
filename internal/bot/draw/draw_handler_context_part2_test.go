package draw

import (
	"context"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestHandleDrawImageEditCommandSyntax_DoesNotStorePendingImageEdit(t *testing.T) {
	h := newDrawHandlerHarness(t)

	parsed := parse.ParseCommand("!그림(수정) 배경을 밤하늘로 바꿔줘")

	assert.False(t, parsed.Accepted)
	assert.Empty(t, h.replySnapshot())
	assert.Equal(t, 0, h.creator.calls)
	assert.Equal(t, 0, h.creator.editCalls)
}

func TestHandleIncomingImage_WithoutCommandDoesNotUsePendingDrawImageEdit(t *testing.T) {
	h := newDrawHandlerHarness(t)

	parsed := parse.ParseCommand("사진")

	assert.False(t, parsed.Accepted)
	assert.Empty(t, h.replySnapshot())
	assert.Equal(t, 0, h.creator.editCalls)
	assert.Empty(t, h.creator.editRequests)
	assert.Empty(t, h.replier.snapshot())
}

func TestHandleIncomingImage_WithInlineDrawCommandUsesUploadedImage(t *testing.T) {
	h := newDrawHandlerHarness(t, withDownload("inline-upload", "image/jpeg"))

	h.creator.result = &DrawImageResult{ImageData: []byte("inline-edited"), MIMEType: testImageMimePng}

	h.ctrl.HandleIncomingDrawImageEdit(t.Context(), &types.MessageContext{
		RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2,
	}, "https://example.test/image.jpg", "더 선명하게", true)
	h.wait(t)

	assert.Equal(t, []string{testDrawEditAccepted}, h.replySnapshot())
	assert.Equal(t, 1, h.creator.editCalls)
	require.Len(t, h.creator.editRequests, 1)
	assert.Equal(t, "더 선명하게", h.creator.editRequests[0].Prompt)
	assert.Equal(t, "inline-upload", string(h.creator.editRequests[0].BaseImage.Data))
	assert.Equal(t, "image/jpeg", h.creator.editRequests[0].BaseImage.MIMEType)
}

func TestHandleIncomingReferencedImage_WithDrawCommandUsesReferenceImage(t *testing.T) {
	h := newDrawHandlerHarness(t, withDownload("referenced-problem", "image/jpeg"))

	h.creator.result = &DrawImageResult{ImageData: []byte("comic-image"), MIMEType: testImageMimePng}

	h.ctrl.HandleIncomingDrawImageEdit(t.Context(), &types.MessageContext{
		RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2,
	}, "https://example.test/problem.jpg", "이 문제 풀이를 설명하는 만화를 그려줘", true)
	h.wait(t)

	assert.Equal(t, []string{testDrawEditAccepted}, h.replySnapshot())
	assert.Equal(t, 0, h.creator.calls)
	assert.Equal(t, 1, h.creator.editCalls)
	require.Len(t, h.creator.editRequests, 1)
	assert.Equal(t, "이 문제 풀이를 설명하는 만화를 그려줘", h.creator.editRequests[0].Prompt)
	assert.Equal(t, "referenced-problem", string(h.creator.editRequests[0].BaseImage.Data))
	assert.Equal(t, "image/jpeg", h.creator.editRequests[0].BaseImage.MIMEType)
	require.Len(t, h.replier.snapshot(), 1)
	assert.Equal(t, testThreadID, h.replier.snapshot()[0].ThreadID)
	assert.Equal(t, 2, h.replier.snapshot()[0].ThreadScope)
}

func TestHandleIncomingReferencedImage_WithOpenChatDrawCommandReplyUsesReferenceImage(t *testing.T) {
	h := newDrawHandlerHarness(t, withDownload("referenced-openchat-image", "image/jpeg"))

	h.creator.result = &DrawImageResult{ImageData: []byte("edited-openchat-image"), MIMEType: testImageMimePng}

	h.ctrl.HandleIncomingDrawImageEdit(t.Context(), &types.MessageContext{
		RoomID:      testRoomID,
		UserID:      testUserID,
		ChatLogID:   "reply-chat-log-1",
		RoomType:    "OM",
		RoomLinkID:  testOpenChatID,
		ThreadID:    "reply-chat-log-1",
		ThreadScope: 2,
	}, "https://example.test/openchat.jpg", "배경을 밤하늘로 바꿔줘", true)
	h.wait(t)

	assert.Equal(t, []string{testDrawEditAccepted}, h.replySnapshot())
	assert.Equal(t, 0, h.creator.calls)
	assert.Equal(t, 1, h.creator.editCalls)
	require.Len(t, h.creator.editRequests, 1)
	assert.Equal(t, "배경을 밤하늘로 바꿔줘", h.creator.editRequests[0].Prompt)
	assert.Equal(t, "referenced-openchat-image", string(h.creator.editRequests[0].BaseImage.Data))
	require.Len(t, h.replier.snapshot(), 1)
	assert.Equal(t, "reply-chat-log-1", h.replier.snapshot()[0].ThreadID)
	assert.Equal(t, 2, h.replier.snapshot()[0].ThreadScope)
}

func TestHandleIncomingThreadDrawCommandUsesObservedRootImage(t *testing.T) {
	h := newDrawHandlerHarness(t, withDownload("observed-problem", "image/jpeg"))

	h.creator.result = &DrawImageResult{ImageData: []byte("observed-comic"), MIMEType: testImageMimePng}

	h.ctrl.HandleIncomingDrawImageEdit(t.Context(), &types.MessageContext{
		RoomID: testRoomID, UserID: testUserID, ThreadID: testImageChatLogID, ThreadScope: 3,
		ChatLogID: "ask-chat-log-1", RoomType: "OD", RoomLinkID: testOpenChatID,
	}, "https://example.test/problem.jpg", "이 문제 풀이를 설명하는 만화를 그려줘", true)
	h.wait(t)

	assert.Equal(t, []string{testDrawEditAccepted}, h.replySnapshot())
	assert.Equal(t, 0, h.creator.calls)
	assert.Equal(t, 1, h.creator.editCalls)
	require.Len(t, h.creator.editRequests, 1)
	assert.Equal(t, "observed-problem", string(h.creator.editRequests[0].BaseImage.Data))
	require.Len(t, h.replier.snapshot(), 1)
	assert.Equal(t, testImageChatLogID, h.replier.snapshot()[0].ThreadID)
	assert.Equal(t, 3, h.replier.snapshot()[0].ThreadScope)
}

func TestHandleIncomingThreadDrawCommandUsesInlineSourceAttachment(t *testing.T) {
	h := newDrawHandlerHarness(t, withDownload("thread-source-image", "image/jpeg"))

	h.creator.result = &DrawImageResult{ImageData: []byte("thread-edit"), MIMEType: testImageMimePng}

	h.ctrl.HandleIncomingDrawImageEdit(t.Context(), &types.MessageContext{
		RoomID: testRoomID, UserID: testUserID, ThreadID: testImageChatLogID, ThreadScope: 3,
		ChatLogID: "ask-chat-log-1", RoomType: "OD", RoomLinkID: testOpenChatID,
	}, "https://example.test/source.jpg", "배경만 밤하늘로 수정해줘", true)
	h.wait(t)

	assert.Equal(t, []string{testDrawEditAccepted}, h.replySnapshot())
	assert.Equal(t, 0, h.creator.calls)
	assert.Equal(t, 1, h.creator.editCalls)
	require.Len(t, h.creator.editRequests, 1)
	assert.Equal(t, "배경만 밤하늘로 수정해줘", h.creator.editRequests[0].Prompt)
	assert.Equal(t, "thread-source-image", string(h.creator.editRequests[0].BaseImage.Data))
	require.Len(t, h.replier.snapshot(), 1)
	assert.Equal(t, testImageChatLogID, h.replier.snapshot()[0].ThreadID)
	assert.Equal(t, 3, h.replier.snapshot()[0].ThreadScope)
}

func TestHandleIncomingThreadDrawCommandUsesLatestGeneratedStateAfterObservedRoot(t *testing.T) {
	stateStore := NewInMemoryStateStore()
	h := newDrawHandlerHarness(t, withDownload("observed-root", "image/jpeg"), func(h *drawHandlerHarness) {
		h.drawStates = stateStore
	})
	meta := &types.MessageContext{
		RoomID: testRoomID, UserID: testUserID, ThreadID: testImageChatLogID, ThreadScope: 3,
		ChatLogID: "first-edit-chat-log", RoomType: "OD", RoomLinkID: testOpenChatID,
	}

	h.creator.result = &DrawImageResult{ImageData: []byte("first-edit"), MIMEType: testImageMimePng}

	h.ctrl.HandleIncomingDrawImageEdit(t.Context(), meta, "https://example.test/root.jpg", "배경을 밤하늘로 바꿔줘", true)
	h.wait(t)

	h.creator.result = &DrawImageResult{ImageData: []byte("second-edit"), MIMEType: testImageMimePng}
	meta.ChatLogID = "second-edit-chat-log"
	h.handleDraw(t, "표정을 더 밝게 수정해줘", meta)
	h.wait(t)

	require.Len(t, h.creator.editRequests, 2)
	assert.Equal(t, []string{testDrawEditAccepted, testDrawEditAccepted}, h.replySnapshot())
	assert.Equal(t, "observed-root", string(h.creator.editRequests[0].BaseImage.Data))
	assert.Equal(t, "first-edit", string(h.creator.editRequests[1].BaseImage.Data))
}

func withDownload(data, mime string) func(*drawHandlerHarness) {
	return func(h *drawHandlerHarness) {
		h.downloadImage = func(context.Context, string) (*ImageDownloadResult, error) {
			return &ImageDownloadResult{Data: []byte(data), MIMEType: mime}, nil
		}
	}
}
