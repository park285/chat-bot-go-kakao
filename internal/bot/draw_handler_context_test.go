package bot

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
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

	pending, ok, err := svc.pendingImages.Take(t.Context(), &messageContext{roomID: "room-1", userID: "user-1"})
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
	if err := svc.pendingImages.StoreWithKind(t.Context(), "표정을 밝게 바꿔줘", CommandDrawImageEdit, meta); err != nil {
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

	pending, ok, err := svc.pendingImages.Take(t.Context(), meta)
	require.NoError(t, err)
	require.True(t, ok, "pending draw edit should remain unused")
	require.NotNil(t, pending)
	assert.Equal(t, CommandDrawImageEdit, pending.kind)
	assert.Equal(t, "표정을 밝게 바꿔줘", pending.prompt)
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

func TestHandleIncomingThreadDrawCommandUsesInlineSourceAttachment(t *testing.T) {
	t.Parallel()

	server := newStaticImageServer(t, "image/jpeg", "thread-source-image")
	defer server.Close()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("thread-edit"), MIMEType: "image/png",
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
		Text:        "!그림 배경만 밤하늘로 수정해줘",
		RoomID:      "room-1",
		UserID:      "user-1",
		ChatLogID:   "ask-chat-log-1",
		RoomType:    "OD",
		RoomLinkID:  "open-chat-1",
		ThreadID:    "image-chat-log-1",
		ThreadScope: 3,
		Type:        "1",
		Attachment:  referencedImageAttachment(server.URL + "/source.jpg"),
	})

	waitForImageReply(t, imgReplier)

	assertSingleReply(t, replier.messages, "draw_edit_accepted")
	assert.Equal(t, 0, imgCreator.calls)
	assert.Equal(t, 1, imgCreator.editCalls)
	require.Len(t, imgCreator.editRequests, 1)
	assert.Equal(t, "배경만 밤하늘로 수정해줘", imgCreator.editRequests[0].Prompt)
	assert.Equal(t, "thread-source-image", string(imgCreator.editRequests[0].BaseImage.Data))
	assert.Equal(t, "image/jpeg", imgCreator.editRequests[0].BaseImage.MIMEType)
	require.Len(t, imgReplier.commands, 1)
	assert.Equal(t, "image-chat-log-1", imgReplier.commands[0].ThreadID)
	assert.Equal(t, 3, imgReplier.commands[0].ThreadScope)
}

func TestHandleIncomingThreadDrawCommandUsesLatestGeneratedStateAfterObservedRoot(t *testing.T) {
	t.Parallel()

	server := newStaticImageServer(t, "image/jpeg", "observed-root")
	defer server.Close()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("first-edit"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 2)}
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

	rootMessage := newTestOpenChatImageMessage(server.URL, "user-1", "image-chat-log-1")

	rootMessage.Text = "사진"
	svc.HandleIncoming(t.Context(), rootMessage)

	svc.HandleIncoming(t.Context(), newTestOpenChatThreadDrawMessage(
		"!그림 배경을 밤하늘로 바꿔줘",
		"first-edit-chat-log",
	))

	waitForImageReply(t, imgReplier)

	imgCreator.result = &DrawImageResult{ImageData: []byte("second-edit"), MIMEType: "image/png"}

	svc.HandleIncoming(t.Context(), newTestOpenChatThreadDrawMessage(
		"!그림 표정을 더 밝게 수정해줘",
		"second-edit-chat-log",
	))

	waitForImageReply(t, imgReplier)

	require.Len(t, imgCreator.editRequests, 2)
	assert.Equal(t, []string{"draw_edit_accepted", "draw_edit_accepted"}, replier.messages)
	assert.Equal(t, "observed-root", string(imgCreator.editRequests[0].BaseImage.Data))
	assert.Equal(t, "first-edit", string(imgCreator.editRequests[1].BaseImage.Data))
}

func newTestOpenChatThreadDrawMessage(text, chatLogID string) *IncomingMessage {
	return &IncomingMessage{
		Text:        text,
		RoomID:      "room-1",
		UserID:      "user-1",
		ChatLogID:   chatLogID,
		RoomType:    "OD",
		RoomLinkID:  "open-chat-1",
		ThreadID:    "image-chat-log-1",
		ThreadScope: 3,
		Type:        "1",
	}
}

func TestHandleDrawImage_Success_ImageOnly(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 2)}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: "!그림 cat", RoomID: "room-1", UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "draw_accepted")
	require.Len(t, imgReplier.commands, 1)
}

func TestHandleDrawImage_LongEnglishGraphicSpecWithEditWordsGenerates(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("generated"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: strings.TrimSpace(`!그림
Scene: A precise, high-fidelity 2D flat graphic design of a computer system error screen interface, composed in a wide 16:9 aspect ratio.

Background: A completely flat, solid, untextured background. The background color is exactly "Dark Blue".

Typography and Layout: All text is rendered in a clean, modern, flat sans-serif font. It should add a top section, change the spacing for readability, and remove decorative texture.`),
		RoomID: "room-1",
		UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "draw_accepted")
	assert.Equal(t, 1, imgCreator.calls)
	assert.Equal(t, 0, imgCreator.editCalls)
	require.Len(t, imgReplier.commands, 1)
}

func TestHandleDrawImage_EditPromptWithoutReferenceWaitsForImage(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("generated"), MIMEType: "image/png",
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, nil, Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   imgCreator,
		ImageReplier:   imgReplier,
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!그림 배경을 밤하늘로 바꿔줘",
		RoomID: "room-1",
		UserID: "user-1",
	})

	assertSingleReply(t, replier.messages, "draw_edit_waiting")
	assert.Equal(t, 0, imgCreator.calls)
	assert.Equal(t, 0, imgCreator.editCalls)
	assert.Empty(t, imgReplier.commands)
}

func TestBuildDrawGenerationRequest_ThreadContextUsesPreviousStateWithoutEditToken(t *testing.T) {
	t.Parallel()

	stateStore := &contextRecordingDrawStateStore{
		getOK: true,
		getState: &drawImageState{
			Prompt:    "잠자는 캐릭터와 인형",
			Image:     DrawImageBlob{Data: []byte("previous-image"), MIMEType: "image/png"},
			EditCount: 1,
		},
	}

	meta := &messageContext{
		roomID:      "room-1",
		userID:      "user-1",
		threadID:    "thread-1",
		threadScope: 2,
	}

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, &stubReplier{}, allowGuard{}, nil, Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          &stubImageCreator{},
		ImageReplier:          &stubImageReplier{},
		ImageThreadGraftReady: true,
		DrawStateStore:        stateStore,
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	request := (drawController{svc}).buildDrawGenerationRequest(t.Context(), meta, "같은 장면에서 인형이 훨씬 많게", "system")

	require.NotNil(t, request.edit)
	assert.Equal(t, "같은 장면에서 인형이 훨씬 많게", request.edit.Prompt)
	assert.Equal(t, "previous-image", string(request.edit.BaseImage.Data))
	assert.Equal(t, "image/png", request.edit.BaseImage.MIMEType)

	snapshot := stateStore.snapshot()
	assert.Equal(t, 1, snapshot.getCalls)
	require.NoError(t, snapshot.getCtxErr)
	require.True(t, snapshot.getHasDeadline)
	assert.Positive(t, time.Until(snapshot.getDeadline))
	assert.LessOrEqual(t, time.Until(snapshot.getDeadline), 10*time.Second)
}

func TestBuildDrawGenerationRequest_PreviousStateEditIncludesSessionContext(t *testing.T) {
	t.Parallel()

	stateStore := &contextRecordingDrawStateStore{
		getOK: true,
		getState: &drawImageState{
			Prompt:    "잠자는 캐릭터와 인형",
			Image:     DrawImageBlob{Data: []byte("previous-image"), MIMEType: "image/png"},
			EditCount: 1,
		},
	}
	sessions := &stubSessionStore{session: session.Session{
		Turns: []session.Turn{
			{Role: "user", Content: "캐릭터는 은색 머리와 청록색 코트를 입는다."},
			{Role: "assistant", Content: "이 캐릭터는 작은 별 모양 브로치를 단 탐정입니다."},
		},
	}}
	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, &stubReplier{}, allowGuard{}, nil, Options{
		CaptureTimeout:        50 * time.Millisecond,
		ImageCreator:          &stubImageCreator{},
		ImageReplier:          &stubImageReplier{},
		ImageThreadGraftReady: true,
		DrawStateStore:        stateStore,
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	meta := &messageContext{
		roomID:      "room-1",
		userID:      "user-1",
		threadID:    "thread-1",
		threadScope: 2,
	}

	request := (drawController{svc}).buildDrawGenerationRequest(t.Context(), meta, "같은 캐릭터의 표정을 밝게 바꿔줘", "system")

	require.NotNil(t, request.edit)
	assert.Contains(t, request.edit.Prompt, "Conversation context")
	assert.Contains(t, request.edit.Prompt, "작은 별 모양 브로치를 단 탐정")
	assert.Contains(t, request.edit.Prompt, "Latest image request")
	assert.Contains(t, request.edit.Prompt, "같은 캐릭터의 표정을 밝게 바꿔줘")
	assert.Equal(t, "previous-image", string(request.edit.BaseImage.Data))
	assert.Equal(t, "image/png", request.edit.BaseImage.MIMEType)
}

func TestBuildDrawGenerationRequest_IncludesSessionContext(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{session: session.Session{
		Turns: []session.Turn{
			{Role: "user", Content: "캐릭터는 은색 머리와 청록색 코트를 입는다."},
			{Role: "assistant", Content: "이 캐릭터는 작은 별 모양 브로치를 단 탐정입니다."},
		},
	}}
	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, &stubReplier{}, allowGuard{}, nil, Options{
		CaptureTimeout: 50 * time.Millisecond,
		ImageCreator:   &stubImageCreator{},
		ImageReplier:   &stubImageReplier{},
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	meta := &messageContext{
		roomID:      "room-1",
		userID:      "user-1",
		threadID:    "thread-1",
		threadScope: 2,
	}

	request := (drawController{svc}).buildDrawGenerationRequest(t.Context(), meta, "그 캐릭터를 전신 일러스트로 그려줘", "system")

	require.Nil(t, request.edit)
	assert.Contains(t, request.prompt, "Conversation context")
	assert.Contains(t, request.prompt, "캐릭터는 은색 머리와 청록색 코트를 입는다.")
	assert.Contains(t, request.prompt, "작은 별 모양 브로치를 단 탐정")
	assert.Contains(t, request.prompt, "Latest image request")
	assert.Contains(t, request.prompt, "그 캐릭터를 전신 일러스트로 그려줘")
	assert.Equal(t, "thread-1", sessions.loadThread)
	assert.Equal(t, "user-1", sessions.loadUser)
}
