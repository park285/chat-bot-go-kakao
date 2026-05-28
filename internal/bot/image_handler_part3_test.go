package bot

import (
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestHandleIncomingImage_WithQuestionCommandMainGeneratorSuccess(t *testing.T) {
	t.Parallel()

	const promptText = "이 사진 설명해줘"

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	sessions := &stubSessionStore{session: testPromptSession()}
	memoryClient := &stubMemoryContextClient{memoryEnabled: true, context: testMemoryContext()}
	publisher := &stubPublisher{}
	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testImageAnswer}
	mainGen := &stubGenerator{reply: testImageAnswer}
	svc := newTestImageServiceWithGenerator(t, sessions, memoryClient, publisher, replier, mainGen, imageGen, nil)
	withFixedPromptClock(t, fixedTestPromptTime())

	msg := newTestImageMessage(server.URL, captureTestUserID)

	msg.Text = "!질문 " + promptText

	svc.HandleIncoming(t.Context(), msg)

	assertSingleReply(t, replier.messages, testImageAnswer)

	assertImageCompletionInput(t, mainGen, "image-bytes", "image/jpeg")

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}

	if sessions.appendedPrompt != promptText || sessions.appendedAnswer != testImageAnswer {
		t.Fatalf("appended state = %#v", sessions)
	}

	waitForPublisherRequests(t, publisher, 1)

	requests := publisher.snapshotRequests()
	if requests[0].Prompt != promptText || requests[0].Answer != testImageAnswer {
		t.Fatalf("publisher.requests = %#v", requests)
	}
}

func TestHandleIncomingImage_WithQuestionCommandSendsMentionBeforeAnswer(t *testing.T) {
	t.Parallel()

	const promptText = "이 사진 설명해줘"

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &stubReplier{}
	mainGen := &stubGenerator{reply: testImageAnswer}
	svc := newTestImageServiceWithGenerator(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, mainGen, nil, nil)

	msg := newTestImageMessage(server.URL, testMentionUserID)

	msg.SenderName = testMentionNickname
	msg.Text = "!질문 " + promptText

	svc.HandleIncoming(t.Context(), msg)

	if got, want := replier.messages, []string{testMentionMessage, testImageAnswer}; !equalStringSlices(got, want) {
		t.Fatalf("messages = %#v, want %#v", got, want)
	}

	assertMentionReplyCommand(t, replier.commands[0], captureTestRoomID, testMentionNickname, testMentionUserIDInt)

	if replier.commands[1].Mention != nil {
		t.Fatalf("answer command mention = %+v, want nil", replier.commands[1].Mention)
	}

	assertImageCompletionInput(t, mainGen, "image-bytes", "image/jpeg")
}

func TestHandleIncomingImage_WithQuestionCommandSendsProgressNotifyWhileGenerating(t *testing.T) {
	t.Parallel()

	const promptText = "이 사진 설명해줘"

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &concurrentImageNotifyReplier{}
	mainGen := &stubStreamGenerator{answer: testImageAnswer, delay: 40 * time.Millisecond}
	svc := newTestImageServiceWithGenerator(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, mainGen, nil, nil)

	svc.streamNotifyFirstDelay = 10 * time.Millisecond
	svc.streamNotifySecondDelay = time.Second

	msg := newTestImageMessage(server.URL, captureTestUserID)

	msg.Text = "!질문 " + promptText

	svc.HandleIncoming(t.Context(), msg)

	messages := replier.snapshotMessages()
	if len(messages) != 2 || messages[0] != "notify_progress" || messages[1] != testImageAnswer {
		t.Fatalf("messages = %#v, want progress notify followed by image answer", messages)
	}

	if len(mainGen.input.InputImages) != 1 {
		t.Fatalf("len(generator.input.InputImages) = %d, want 1", len(mainGen.input.InputImages))
	}
}

func TestHandleIncomingReferencedImage_WithImageCommandMainGeneratorSuccess(t *testing.T) {
	t.Parallel()

	const promptText = "이 문제 풀이를 설명해줘"

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("referenced-image")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	sessions := &stubSessionStore{session: testPromptSession()}
	memoryClient := &stubMemoryContextClient{memoryEnabled: true, context: testMemoryContext()}
	publisher := &stubPublisher{}
	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testImageAnswer}
	mainGen := &stubGenerator{reply: testImageAnswer}
	svc := newTestImageServiceWithGenerator(t, sessions, memoryClient, publisher, replier, mainGen, imageGen, nil)
	withFixedPromptClock(t, fixedTestPromptTime())

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID:     captureTestRoomID,
		UserID:     captureTestUserID,
		Type:       "26",
		Attachment: referencedImageAttachment(server.URL + "/image.jpg"),
		Text:       "!이미지 " + promptText,
	})

	assertSingleReply(t, replier.messages, testImageAnswer)

	assertImageCompletionInput(t, mainGen, "referenced-image", "image/jpeg")

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}

	if sessions.appendedPrompt != promptText || sessions.appendedAnswer != testImageAnswer {
		t.Fatalf("appended state = %#v", sessions)
	}

	waitForPublisherRequests(t, publisher, 1)

	requests := publisher.snapshotRequests()
	if requests[0].Prompt != promptText || requests[0].Answer != testImageAnswer {
		t.Fatalf("publisher.requests = %#v", requests)
	}
}

func TestHandleIncomingThreadAskUsesObservedRootImage(t *testing.T) {
	t.Parallel()

	const promptText = "해당이미지를 분석해줘"

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", testMIMEImagePNG)

		if _, err := w.Write([]byte("thread-root-image")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	sessions := &stubSessionStore{session: testPromptSession()}
	memoryClient := &stubMemoryContextClient{memoryEnabled: true, context: testMemoryContext()}
	publisher := &stubPublisher{}
	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testImageAnswer}
	mainGen := &stubGenerator{reply: testImageAnswer}
	svc := newTestImageServiceWithGenerator(t, sessions, memoryClient, publisher, replier, mainGen, imageGen, nil)
	withFixedPromptClock(t, fixedTestPromptTime())

	imageMsg := newTestOpenChatImageMessage(server.URL, captureTestUserID, testImageChatLogID)

	imageMsg.Text = "사진"
	svc.HandleIncoming(t.Context(), imageMsg)

	assertNoReplies(t, replier.messages)

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls after image = %d, want 0", imageGen.calls)
	}

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID:      captureTestRoomID,
		UserID:      captureTestUserID,
		ChatLogID:   "ask-chat-log-1",
		RoomType:    "OD",
		RoomLinkID:  testOpenChatID,
		ThreadID:    testImageChatLogID,
		ThreadScope: 3,
		Type:        "1",
		Text:        "!질문 " + promptText,
	})

	assertSingleReply(t, replier.messages, testImageAnswer)

	assertImageCompletionInput(t, mainGen, "thread-root-image", testMIMEImagePNG)

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}

	if sessions.appendedPrompt != promptText || sessions.appendedAnswer != testImageAnswer {
		t.Fatalf("appended state = %#v", sessions)
	}

	waitForPublisherRequests(t, publisher, 1)
}

func TestHandleIncomingImage_WithQuestionCommandUsesActiveSession(t *testing.T) {
	t.Parallel()

	const promptText = "이 사진 설명해줘"

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	sessions := &stubSessionStore{session: testPromptSession()}
	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testImageAnswer}
	mainGen := &stubGenerator{reply: testImageAnswer}
	svc := newTestImageServiceWithGenerator(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, replier, mainGen, imageGen, nil)

	svc.catalog = &stubCatalogForResolve{activeSessionID: "SID-IMAGE"}
	svc.metadataRepo = &stubMetadataRepoForResolve{
		metas: []session.SessionMetadata{{SessionID: "SID-IMAGE", ThreadID: "thread-active"}},
	}

	withFixedPromptClock(t, fixedTestPromptTime())

	msg := newTestImageMessage(server.URL, captureTestUserID)

	msg.Text = "!질문 " + promptText

	svc.HandleIncoming(t.Context(), msg)

	assertSingleReply(t, replier.messages, testImageAnswer)

	assertImageCompletionInput(t, mainGen, "image-bytes", "image/jpeg")

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}

	if !sessions.appendManaged || sessions.appendSession != "SID-IMAGE" {
		t.Fatalf("appendManaged=%v appendSession=%q, want managed SID-IMAGE", sessions.appendManaged, sessions.appendSession)
	}

	if sessions.appendedPrompt != promptText || sessions.appendedAnswer != testImageAnswer {
		t.Fatalf("appended state = %#v", sessions)
	}
}

func TestHandleIncomingImage_WithQuestionCommandBannedUserIgnored(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	imageGen := &stubImageGenerator{reply: testImageAnswer}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, metrics, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}, BannedUserIDs: []string{testBannedUser}})

	svc.imageGen = imageGen

	msg := newTestImageMessage(server.URL, testBannedUser)

	msg.Text = "!질문 이 사진 설명해줘"

	svc.HandleIncoming(t.Context(), msg)

	if imageGen.calls != 0 || len(replier.messages) != 0 || metrics.ignored != 1 || metrics.askAccepted != 0 {
		t.Fatalf("imageGen.calls=%d messages=%#v ignored=%d askAccepted=%d", imageGen.calls, replier.messages, metrics.ignored, metrics.askAccepted)
	}
}
