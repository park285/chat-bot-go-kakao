package bot

import (
	"strings"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestHandleIncomingThreadDrawCommandUsesInlineSourceAttachment(t *testing.T) {
	t.Parallel()

	server := newStaticImageServer(t, "image/jpeg", "thread-source-image")
	defer server.Close()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("thread-edit"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true},
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:        "!그림 배경만 밤하늘로 수정해줘",
		RoomID:      captureTestRoomID,
		UserID:      captureTestUserID,
		ChatLogID:   "ask-chat-log-1",
		RoomType:    "OD",
		RoomLinkID:  testOpenChatID,
		ThreadID:    testImageChatLogID,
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
	assert.Equal(t, testImageChatLogID, imgReplier.commands[0].ThreadID)
	assert.Equal(t, 3, imgReplier.commands[0].ThreadScope)
}

func TestHandleIncomingThreadDrawCommandUsesLatestGeneratedStateAfterObservedRoot(t *testing.T) {
	t.Parallel()

	server := newStaticImageServer(t, "image/jpeg", "observed-root")
	defer server.Close()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("first-edit"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 2)}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier:          imgReplier,
		ImageThreadGraftReady: true},
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	rootMessage := newTestOpenChatImageMessage(server.URL, captureTestUserID, testImageChatLogID)

	rootMessage.Text = "사진"
	svc.HandleIncoming(t.Context(), rootMessage)

	svc.HandleIncoming(t.Context(), newTestOpenChatThreadDrawMessage(
		"!그림 배경을 밤하늘로 바꿔줘",
		"first-edit-chat-log",
	))

	waitForImageReply(t, imgReplier)

	imgCreator.result = &DrawImageResult{ImageData: []byte("second-edit"), MIMEType: testMIMEImagePNG}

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
		RoomID:      captureTestRoomID,
		UserID:      captureTestUserID,
		ChatLogID:   chatLogID,
		RoomType:    "OD",
		RoomLinkID:  testOpenChatID,
		ThreadID:    testImageChatLogID,
		ThreadScope: 3,
		Type:        "1",
	}
}

func TestHandleDrawImage_Success_ImageOnly(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("img"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 2)}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: testDrawCommand, RoomID: captureTestRoomID, UserID: captureTestUserID,
	})

	assertSingleReply(t, replier.messages, testActionDrawAccepted)
	require.Len(t, imgReplier.commands, 1)
}

func TestHandleDrawImage_LongEnglishGraphicSpecWithEditWordsGenerates(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("generated"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}

	svc := newDrawTestService(t, replier, imgCreator, imgReplier, allowGuard{}, nil)
	handleDrawIncomingAndWait(t, svc, &IncomingMessage{
		Text: strings.TrimSpace(`!그림
Scene: A precise, high-fidelity 2D flat graphic design of a computer system error screen interface, composed in a wide 16:9 aspect ratio.

Background: A completely flat, solid, untextured background. The background color is exactly "Dark Blue".

Typography and Layout: All text is rendered in a clean, modern, flat sans-serif font. It should add a top section, change the spacing for readability, and remove decorative texture.`),
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
	})

	assertSingleReply(t, replier.messages, testActionDrawAccepted)
	assert.Equal(t, 1, imgCreator.calls)
	assert.Equal(t, 0, imgCreator.editCalls)
	require.Len(t, imgReplier.commands, 1)
}

func TestHandleDrawImage_EditPromptWithoutReferenceWaitsForImage(t *testing.T) {
	t.Parallel()

	imgCreator := &stubImageCreator{result: &DrawImageResult{
		ImageData: []byte("generated"), MIMEType: testMIMEImagePNG,
	}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{}

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: imgCreator,
		ImageReplier: imgReplier},
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:   "!그림 배경을 밤하늘로 바꿔줘",
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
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
			Image:     DrawImageBlob{Data: []byte("previous-image"), MIMEType: testMIMEImagePNG},
			EditCount: 1,
		},
	}

	meta := &messageContext{
		RoomID:      captureTestRoomID,
		UserID:      captureTestUserID,
		ThreadID:    captureTestThreadID,
		ThreadScope: 2,
	}

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, &stubReplier{}, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: &stubImageCreator{},
		ImageReplier:          &stubImageReplier{},
		ImageThreadGraftReady: true,
		DrawStateStore:        stateStore},
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	request := (drawController{svc}).buildDrawGenerationRequest(t.Context(), meta, "같은 장면에서 인형이 훨씬 많게", testRoleSystem)

	require.NotNil(t, request.Edit())
	assert.Equal(t, "같은 장면에서 인형이 훨씬 많게", request.Edit().Prompt)
	assert.Equal(t, "previous-image", string(request.Edit().BaseImage.Data))
	assert.Equal(t, testMIMEImagePNG, request.Edit().BaseImage.MIMEType)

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
			Image:     DrawImageBlob{Data: []byte("previous-image"), MIMEType: testMIMEImagePNG},
			EditCount: 1,
		},
	}
	sessions := &stubSessionStore{session: session.Session{
		Turns: []session.Turn{
			{Role: testRoleUser, Content: "캐릭터는 은색 머리와 청록색 코트를 입는다."},
			{Role: testRoleAssistant, Content: "이 캐릭터는 작은 별 모양 브로치를 단 탐정입니다."},
		},
	}}
	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, &stubReplier{}, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: &stubImageCreator{},
		ImageReplier:          &stubImageReplier{},
		ImageThreadGraftReady: true,
		DrawStateStore:        stateStore},
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	meta := &messageContext{
		RoomID:      captureTestRoomID,
		UserID:      captureTestUserID,
		ThreadID:    captureTestThreadID,
		ThreadScope: 2,
	}

	request := (drawController{svc}).buildDrawGenerationRequest(t.Context(), meta, "같은 캐릭터의 표정을 밝게 바꿔줘", testRoleSystem)

	require.NotNil(t, request.Edit())
	assert.Contains(t, request.Edit().Prompt, "Conversation context")
	assert.Contains(t, request.Edit().Prompt, "작은 별 모양 브로치를 단 탐정")
	assert.Contains(t, request.Edit().Prompt, "Latest image request")
	assert.Contains(t, request.Edit().Prompt, "같은 캐릭터의 표정을 밝게 바꿔줘")
	assert.Equal(t, "previous-image", string(request.Edit().BaseImage.Data))
	assert.Equal(t, testMIMEImagePNG, request.Edit().BaseImage.MIMEType)
}

func TestBuildDrawGenerationRequest_IncludesSessionContext(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{session: session.Session{
		Turns: []session.Turn{
			{Role: testRoleUser, Content: "캐릭터는 은색 머리와 청록색 코트를 입는다."},
			{Role: testRoleAssistant, Content: "이 캐릭터는 작은 별 모양 브로치를 단 탐정입니다."},
		},
	}}
	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, &stubReplier{}, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{ImageCreator: &stubImageCreator{},
		ImageReplier: &stubImageReplier{}},
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	})

	meta := &messageContext{
		RoomID:      captureTestRoomID,
		UserID:      captureTestUserID,
		ThreadID:    captureTestThreadID,
		ThreadScope: 2,
	}

	request := (drawController{svc}).buildDrawGenerationRequest(t.Context(), meta, "그 캐릭터를 전신 일러스트로 그려줘", testRoleSystem)

	require.Nil(t, request.Edit())
	assert.Contains(t, request.Prompt(), "Conversation context")
	assert.Contains(t, request.Prompt(), "캐릭터는 은색 머리와 청록색 코트를 입는다.")
	assert.Contains(t, request.Prompt(), "작은 별 모양 브로치를 단 탐정")
	assert.Contains(t, request.Prompt(), "Latest image request")
	assert.Contains(t, request.Prompt(), "그 캐릭터를 전신 일러스트로 그려줘")
	assert.Equal(t, captureTestThreadID, sessions.loadThread)
	assert.Equal(t, captureTestUserID, sessions.loadUser)
}
