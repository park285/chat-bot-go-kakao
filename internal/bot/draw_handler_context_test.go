package bot

import (
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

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

	pending, ok, err := svc.pendingImages.Take(t.Context(), imageMetaFromMessageContext(&messageContext{roomID: "room-1", userID: "user-1"}))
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
	if err := svc.pendingImages.StoreWithKind(t.Context(), "표정을 밝게 바꿔줘", parse.CommandDrawImageEdit, imageMetaFromMessageContext(meta)); err != nil {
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

	pending, ok, err := svc.pendingImages.Take(t.Context(), imageMetaFromMessageContext(meta))
	require.NoError(t, err)
	require.True(t, ok, "pending draw edit should remain unused")
	require.NotNil(t, pending)
	assert.Equal(t, parse.CommandDrawImageEdit, pending.Kind)
	assert.Equal(t, "표정을 밝게 바꿔줘", pending.Prompt)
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

func TestHandleIncomingReferencedImage_WithOpenChatDrawCommandReplyUsesReferenceImage(t *testing.T) {
	t.Parallel()

	server := newStaticImageServer(t, "image/jpeg", "referenced-openchat-image")
	defer server.Close()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("edited-openchat-image"), MIMEType: "image/png",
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
		Text:       "!그림 배경을 밤하늘로 바꿔줘",
		RoomID:     "room-1",
		UserID:     "user-1",
		ChatLogID:  "reply-chat-log-1",
		RoomType:   "OM",
		RoomLinkID: "open-chat-1",
		Type:       "26",
		Attachment: referencedImageAttachment(server.URL + "/openchat.jpg"),
	})

	waitForImageReply(t, imgReplier)

	assertSingleReply(t, replier.messages, "draw_edit_accepted")
	assert.Equal(t, 0, imgCreator.calls)
	assert.Equal(t, 1, imgCreator.editCalls)
	require.Len(t, imgCreator.editRequests, 1)
	assert.Equal(t, "배경을 밤하늘로 바꿔줘", imgCreator.editRequests[0].Prompt)
	assert.Equal(t, "referenced-openchat-image", string(imgCreator.editRequests[0].BaseImage.Data))
	assert.Equal(t, "image/jpeg", imgCreator.editRequests[0].BaseImage.MIMEType)
	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, "reply-chat-log-1", imgReplier.commands[0].ThreadID)
	assert.Equal(t, 2, imgReplier.commands[0].ThreadScope)
}

func TestHandleIncomingThreadDrawCommandUsesObservedRootImage(t *testing.T) {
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

	assertSingleReply(t, replier.messages, "draw_edit_accepted")
	assert.Equal(t, 0, imgCreator.calls)
	assert.Equal(t, 1, imgCreator.editCalls)
	require.Len(t, imgCreator.editRequests, 1)
	assert.Equal(t, "이 문제 풀이를 설명하는 만화를 그려줘", imgCreator.editRequests[0].Prompt)
	assert.Equal(t, "observed-problem", string(imgCreator.editRequests[0].BaseImage.Data))
	assert.Equal(t, "image/jpeg", imgCreator.editRequests[0].BaseImage.MIMEType)
	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, "image-chat-log-1", imgReplier.commands[0].ThreadID)
	assert.Equal(t, 3, imgReplier.commands[0].ThreadScope)
}
