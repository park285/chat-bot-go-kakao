package draw

import (
	"context"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type recordingDrawSessionStore struct {
	sess       session.Session
	loads      int
	lastRoom   string
	lastThread string
	lastUser   string
}

func (s *recordingDrawSessionStore) Load(_ context.Context, roomID, threadID, userID string) (session.Session, error) {
	s.loads++

	s.lastRoom = roomID
	s.lastThread = threadID
	s.lastUser = userID

	return s.sess, nil
}

func TestHandleDrawImage_EditRequestUsesPreviousGeneratedImage(t *testing.T) {
	stateStore := NewInMemoryStateStore()
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.drawStates = stateStore
	})

	h.creator.result = &DrawImageResult{Text: "생성 완료", ImageData: []byte("first-image"), MIMEType: testImageMimePng}

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID}

	h.handleDraw(t, "파란 고양이", meta)
	h.wait(t)

	h.creator.result = &DrawImageResult{Text: "수정 완료", ImageData: []byte("edited-image"), MIMEType: testImageMimePng}
	h.handleDraw(t, "방금 이미지에서 배경만 밤하늘로 수정해줘", meta)
	h.wait(t)

	require.Equal(t, 1, h.creator.editCalls)
	require.Len(t, h.creator.editRequests, 1)

	editReq := h.creator.editRequests[0]
	assert.Equal(t, "방금 이미지에서 배경만 밤하늘로 수정해줘", editReq.Prompt)
	assert.Equal(t, "first-image", string(editReq.BaseImage.Data))
	assert.Equal(t, testImageMimePng, editReq.BaseImage.MIMEType)
}

func TestHandleDrawImage_EditRequestRefreshesAfterRepeatedEdits(t *testing.T) {
	stateStore := NewInMemoryStateStore()
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2}
	require.NoError(t, stateStore.Store(t.Context(), &ImageState{
		Prompt:    "previous consolidated prompt",
		Image:     types.ImageDownloadResult{Data: []byte("noisy-image"), MIMEType: testImageMimePng},
		EditCount: drawImageRefreshAfterEdits,
	}, meta))

	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.drawStates = stateStore
	})

	h.creator.result = &DrawImageResult{Text: "재생성 완료", ImageData: []byte("fresh-image"), MIMEType: testImageMimePng}

	h.handleDraw(t, "방금 이미지의 표정을 더 밝게 수정해줘", meta)
	h.wait(t)

	require.Equal(t, 1, h.creator.editCalls)
	require.Len(t, h.creator.editRequests, 1)

	editReq := h.creator.editRequests[0]
	assert.True(t, editReq.Refresh)
	assert.Contains(t, editReq.Prompt, "fresh, clean image")
}

func TestBuildDrawGenerationRequest_ThreadContextUsesPreviousStateWithoutEditToken(t *testing.T) {
	stateStore := &contextRecordingDrawStateStore{
		getOK: true,
		getState: &ImageState{
			Prompt:    "잠자는 캐릭터와 인형",
			Image:     types.ImageDownloadResult{Data: []byte("previous-image"), MIMEType: testImageMimePng},
			EditCount: 1,
		},
	}
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.drawStates = stateStore
		h.newDependencyContext = func(ctx context.Context) (context.Context, context.CancelFunc) {
			return context.WithTimeout(context.WithoutCancel(ctx), 10*time.Second)
		}
	})
	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2}

	request, err := h.ctrl.buildDrawGenerationRequestForTest(t.Context(), meta, "같은 장면에서 인형이 훨씬 많게")
	require.NoError(t, err)

	require.NotNil(t, request.Edit())
	assert.Equal(t, "같은 장면에서 인형이 훨씬 많게", request.Edit().Prompt)
	assert.Equal(t, "previous-image", string(request.Edit().BaseImage.Data))
	assert.Equal(t, testImageMimePng, request.Edit().BaseImage.MIMEType)

	snapshot := stateStore.snapshot()
	assert.Equal(t, 1, snapshot.getCalls)
	require.NoError(t, snapshot.getCtxErr)
	require.True(t, snapshot.getHasDeadline)
	assert.Positive(t, time.Until(snapshot.getDeadline))
	assert.LessOrEqual(t, time.Until(snapshot.getDeadline), 10*time.Second)
}

func TestBuildDrawGenerationRequest_PreviousStateEditIncludesSessionContext(t *testing.T) {
	stateStore := &contextRecordingDrawStateStore{
		getOK: true,
		getState: &ImageState{
			Prompt:    "잠자는 캐릭터와 인형",
			Image:     types.ImageDownloadResult{Data: []byte("previous-image"), MIMEType: testImageMimePng},
			EditCount: 1,
		},
	}
	sessions := &recordingDrawSessionStore{sess: session.Session{Turns: []session.Turn{
		{Role: "user", Content: "캐릭터는 은색 머리와 청록색 코트를 입는다."},
		{Role: messageRoleAssistant, Content: "이 캐릭터는 작은 별 모양 브로치를 단 탐정입니다."},
	}}}
	h := newDrawHandlerHarness(t, func(h *drawHandlerHarness) {
		h.drawStates = stateStore
	})

	h.ctrl.Deps.Sessions = sessions

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2}

	request, err := h.ctrl.buildDrawGenerationRequestForTest(t.Context(), meta, "같은 캐릭터의 표정을 밝게 바꿔줘")
	require.NoError(t, err)

	require.NotNil(t, request.Edit())
	assert.Contains(t, request.Edit().Prompt, "Conversation context")
	assert.Contains(t, request.Edit().Prompt, "작은 별 모양 브로치를 단 탐정")
	assert.Contains(t, request.Edit().Prompt, "Latest image request")
	assert.Contains(t, request.Edit().Prompt, "같은 캐릭터의 표정을 밝게 바꿔줘")
	assert.Equal(t, "previous-image", string(request.Edit().BaseImage.Data))
	assert.Equal(t, testImageMimePng, request.Edit().BaseImage.MIMEType)
}

func TestBuildDrawGenerationRequest_IncludesSessionContext(t *testing.T) {
	sessions := &recordingDrawSessionStore{sess: session.Session{Turns: []session.Turn{
		{Role: "user", Content: "캐릭터는 은색 머리와 청록색 코트를 입는다."},
		{Role: messageRoleAssistant, Content: "이 캐릭터는 작은 별 모양 브로치를 단 탐정입니다."},
	}}}
	h := newDrawHandlerHarness(t)

	h.ctrl.Deps.Sessions = sessions

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ThreadID: testThreadID, ThreadScope: 2, ActiveSessionID: "resolved-draw-session"}

	request, err := h.ctrl.buildDrawGenerationRequestForTest(t.Context(), meta, "그 캐릭터를 전신 일러스트로 그려줘")
	require.NoError(t, err)

	require.Nil(t, request.Edit())
	assert.Contains(t, request.Prompt(), "Conversation context")
	assert.Contains(t, request.Prompt(), "캐릭터는 은색 머리와 청록색 코트를 입는다.")
	assert.Contains(t, request.Prompt(), "작은 별 모양 브로치를 단 탐정")
	assert.Contains(t, request.Prompt(), "Latest image request")
	assert.Contains(t, request.Prompt(), "그 캐릭터를 전신 일러스트로 그려줘")
	assert.Equal(t, "resolved-draw-session", sessions.lastRoom)
	assert.Empty(t, sessions.lastThread)
	assert.Empty(t, sessions.lastUser)
}

func TestBuildDrawGenerationRequest_IncludesActiveSessionContext(t *testing.T) {
	sessions := &recordingDrawSessionStore{sess: session.Session{Turns: []session.Turn{
		{Role: messageRoleAssistant, Content: "active session character has a red scarf."},
	}}}
	h := newDrawHandlerHarness(t)

	h.ctrl.Deps.Sessions = sessions

	meta := &types.MessageContext{RoomID: testRoomID, UserID: testUserID, ActiveSessionID: "active-session"}

	request, err := h.ctrl.buildDrawGenerationRequestForTest(t.Context(), meta, "draw them again")
	require.NoError(t, err)

	require.Nil(t, request.Edit())
	assert.Contains(t, request.Prompt(), "active session character has a red scarf.")
	assert.Equal(t, "active-session", sessions.lastRoom)
	assert.Empty(t, sessions.lastThread)
	assert.Empty(t, sessions.lastUser)
}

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
	h := newDrawHandlerHarness(t, withDownload("inline-upload"))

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
	h := newDrawHandlerHarness(t, withDownload("referenced-problem"))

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
	h := newDrawHandlerHarness(t, withDownload("referenced-openchat-image"))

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
	h := newDrawHandlerHarness(t, withDownload("observed-problem"))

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
	h := newDrawHandlerHarness(t, withDownload("thread-source-image"))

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
	h := newDrawHandlerHarness(t, withDownload("observed-root"), func(h *drawHandlerHarness) {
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

func withDownload(data string) func(*drawHandlerHarness) {
	return func(h *drawHandlerHarness) {
		h.downloadImage = func(context.Context, string) (*types.ImageDownloadResult, error) {
			return &types.ImageDownloadResult{Data: []byte(data), MIMEType: "image/jpeg"}, nil
		}
	}
}
