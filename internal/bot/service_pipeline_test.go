package bot

import (
	"bytes"
	"context"
	"log/slog"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
)

func TestServiceSuccessBuildsMessagesAppendsSessionAndPublishesCapture(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{session: testPromptSession()}
	memoryClient := &stubMemoryContextClient{memoryEnabled: true, context: testMemoryContext()}
	publisher := &stubPublisher{}
	generator := &stubGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, memoryClient, publisher, generator, replier, allowGuard{}, nil, Options{CaptureTimeout: 50 * time.Millisecond})
	withFixedPromptClock(t, fixedTestPromptTime())

	threadID := " thread-1 "
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!질문 current prompt", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID, ThreadID: &threadID}})

	if generator.calls != 1 || len(generator.input.Messages) != 8 {
		t.Fatalf("generator calls/input = %d/%d", generator.calls, len(generator.input.Messages))
	}

	wantPrefix := []cliproxy.Message{
		{Role: messageRoleSystem, Content: testRoleSystem},
		{Role: messageRoleSystem, Content: "final output rules"},
	}
	assertMessagesPrefix(t, generator.input.Messages, wantPrefix)
	assertPromptContextMemoryBlock(t, generator.input.Messages)
	assertPenultimateUserMessage(t, generator.input.Messages, "time context 18:11")

	wantKey := "kakao:" + hashForLog("room-1:thread-1:user-1")[:32]
	if generator.input.CacheKey != wantKey {
		t.Fatalf("generator cache key = %q, want %q", generator.input.CacheKey, wantKey)
	}

	if sessions.appendedPrompt != "current prompt" || sessions.appendedAnswer != testActionAnswer || sessions.appendedThread != captureTestThreadID || sessions.appendedUser != captureTestUserID {
		t.Fatalf("appended state = %#v", sessions)
	}

	assertSingleReply(t, replier.messages, testActionAnswer)
	waitForPublisherRequests(t, publisher, 1)

	requests := publisher.snapshotRequests()
	if requests[0].Prompt != "current prompt" || requests[0].Answer != testActionAnswer || requests[0].ModelAnswer != testActionAnswer {
		t.Fatalf("publisher.requests = %#v", requests)
	}
}

func TestServiceGeneratorUsesDetachedContext(t *testing.T) {
	t.Parallel()

	generator := &ctxAwareGenerator{reply: testActionAnswer}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{GenerationTimeout: time.Second, CaptureTimeout: time.Second})

	ctx, cancel := context.WithCancel(t.Context())
	cancel()
	handleIrisMessage(ctx, svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID})

	if generator.calls != 1 || generator.ctxErr != nil {
		t.Fatalf("generator.calls=%d ctxErr=%v", generator.calls, generator.ctxErr)
	}
}

func TestServiceFinalizeAnswerPassesUsageToSessionStore(t *testing.T) {
	t.Parallel()

	usage := cliproxy.TokenUsage{
		InputTokens:     321,
		OutputTokens:    45,
		TotalTokens:     366,
		CachedInput:     12,
		ReasoningOutput: 8,
	}

	sessions := &stubSessionStore{}
	generator := &stubGenerator{reply: testActionAnswer, usage: usage}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if sessions.appendedUsage != usage {
		t.Fatalf("appendedUsage = %#v, want %#v", sessions.appendedUsage, usage)
	}

	assertSingleReply(t, replier.messages, testActionAnswer)
}

func TestServiceFinalizeAnswerStoresActualCompletionModel(t *testing.T) {
	t.Parallel()

	sessions := &stubSessionStore{}
	generator := &stubGenerator{reply: testActionAnswer, model: "gpt-5.4-mini-actual"}
	replier := &stubReplier{}
	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{})

	meta := &webhook.MessageJSON{UserID: captureTestUserID}
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID, JSON: meta})

	if got := sessions.appendedModel; got != "gpt-5.4-mini-actual" {
		t.Fatalf("appendedModel = %q, want actual completion model", got)
	}
}

func TestServiceFinalizeAnswerUsesDetachedSessionAppendContext(t *testing.T) {
	t.Parallel()

	sessions := &ctxAwareSessionStore{}
	generator := &ctxAwareGenerator{reply: testActionAnswer}
	replier := &ctxAwareReplier{}
	svc := newTestService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{GenerationTimeout: time.Second, CaptureTimeout: time.Second})

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	handleIrisMessage(ctx, svc, &webhook.Message{Msg: testAskCommand, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if sessions.appendCalls != 1 {
		t.Fatalf("appendCalls = %d, want 1", sessions.appendCalls)
	}

	if sessions.appendCtxErr != nil {
		t.Fatalf("appendCtxErr = %v, want nil", sessions.appendCtxErr)
	}

	assertSingleReply(t, replier.messages, testActionAnswer)
}

func TestServiceNewSessionAppendContextUsesDetachedBoundedTimeout(t *testing.T) {
	t.Parallel()

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, nil, Options{})

	parentCtx, cancel := context.WithCancel(t.Context())
	cancel()

	appendCtx, appendCancel := svc.newSessionAppendContext(parentCtx)
	defer appendCancel()

	if err := appendCtx.Err(); err != nil {
		t.Fatalf("appendCtx.Err() = %v, want nil", err)
	}

	deadline, ok := appendCtx.Deadline()
	if !ok {
		t.Fatal("appendCtx.Deadline() missing")
	}

	remaining := time.Until(deadline)
	if remaining <= 0 || remaining > 3200*time.Millisecond {
		t.Fatalf("session append timeout remaining = %v, want 0 < remaining <= 3.2s", remaining)
	}
}

func TestServiceLogsQuestionPreviewInsteadOfRawQuestionText(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	logger := slog.New(slog.NewJSONHandler(&buf, nil))
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, replier, allowGuard{}, nil, Options{GenerationTimeout: time.Second, CaptureTimeout: time.Second})

	svc.logger = logger

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  "!질문   안녕\n주민번호는 1234가 아니고 그냥 테스트야   ",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})

	entries := logEntries(t, &buf)
	if len(entries) == 0 {
		t.Fatal("expected log entry")
	}

	entry := entries[0]
	if entry["msg"] != "bot_message_received" {
		t.Fatalf("msg = %#v", entry["msg"])
	}

	if entry["question_received"] != true {
		t.Fatalf("question_received = %#v", entry["question_received"])
	}

	expectedHash := hashForLog("안녕\n주민번호는 1234가 아니고 그냥 테스트야")
	if entry["question_hash"] != expectedHash {
		t.Fatalf("question_hash = %#v, want %#v", entry["question_hash"], expectedHash)
	}

	if _, exists := entry["question_text"]; exists {
		t.Fatalf("question_text should not be logged: %#v", entry["question_text"])
	}

	if _, exists := entry["incoming_text"]; exists {
		t.Fatalf("incoming_text should not be logged: %#v", entry["incoming_text"])
	}

	if _, exists := entry["question_preview"]; exists {
		t.Fatalf("question_preview should not be logged: %#v", entry["question_preview"])
	}
}

func TestServiceLogsIgnoredMessageWithoutPromptPreview(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	logger := slog.New(slog.NewJSONHandler(&buf, nil))
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, nil, Options{CaptureTimeout: time.Second})

	svc.logger = logger

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "안녕", Room: captureTestRoomID})

	entries := logEntries(t, &buf)
	if len(entries) == 0 {
		t.Fatal("expected log entry")
	}

	entry := entries[0]
	if entry["question_received"] != false || entry["command_accepted"] != false {
		t.Fatalf("entry = %#v", entry)
	}

	if _, exists := entry["question_hash"]; exists {
		t.Fatalf("question_hash should be absent: %#v", entry["question_hash"])
	}
}

func TestServiceLogsPlainImageMessageAtDebug(t *testing.T) {
	t.Parallel()

	var infoBuf bytes.Buffer

	infoLogger := slog.New(slog.NewJSONHandler(&infoBuf, &slog.HandlerOptions{Level: slog.LevelInfo}))
	infoSvc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, nil, Options{CaptureTimeout: time.Second})

	infoSvc.logger = infoLogger

	infoSvc.HandleIncoming(t.Context(), &IncomingMessage{
		Type:   imageMessageType,
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
	})

	if entries := logEntries(t, &infoBuf); len(entries) != 0 {
		t.Fatalf("plain image should not log at info: %#v", entries)
	}

	var debugBuf bytes.Buffer

	debugLogger := slog.New(slog.NewJSONHandler(&debugBuf, &slog.HandlerOptions{Level: slog.LevelDebug}))
	debugSvc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, nil, Options{CaptureTimeout: time.Second})

	debugSvc.logger = debugLogger

	debugSvc.HandleIncoming(t.Context(), &IncomingMessage{
		Type:   imageMessageType,
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
	})

	entries := logEntries(t, &debugBuf)
	if len(entries) == 0 {
		t.Fatal("expected debug log entry")
	}

	if entries[0]["msg"] != "bot_message_received" {
		t.Fatalf("msg = %#v", entries[0]["msg"])
	}

	if entries[0]["level"] != "DEBUG" {
		t.Fatalf("level = %#v, want DEBUG", entries[0]["level"])
	}
}

func TestServiceLogsAttachedDrawImageCommand(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	server := newStaticImageServer(t, "image/jpeg", "inline-upload")
	defer server.Close()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("inline-edited"), MIMEType: testMIMEImagePNG}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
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

	svc.logger = slog.New(slog.NewJSONHandler(&buf, nil))

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:        "!그림 더 선명하게",
		RoomID:      captureTestRoomID,
		UserID:      captureTestUserID,
		ThreadID:    captureTestThreadID,
		ThreadScope: 2,
		Type:        imageMessageType,
		Attachment:  `{"url":"` + server.URL + `/image.jpg"}`,
	})

	waitForImageReply(t, imgReplier)
	assertDrawCommandLog(t, &buf)
}

func TestServiceLogsReferencedDrawImageCommand(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	server := newStaticImageServer(t, "image/jpeg", "referenced-problem")
	defer server.Close()

	imgCreator := &stubImageCreator{result: &DrawImageResult{ImageData: []byte("comic-image"), MIMEType: testMIMEImagePNG}}
	replier := &stubReplier{}
	imgReplier := &stubImageReplier{sent: make(chan struct{}, 1)}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, nil, Options{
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

	svc.logger = slog.New(slog.NewJSONHandler(&buf, nil))

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		Text:        "!그림 이 공지를 한국어로 번역해줘",
		RoomID:      captureTestRoomID,
		UserID:      captureTestUserID,
		ThreadID:    captureTestThreadID,
		ThreadScope: 2,
		Type:        "26",
		Attachment:  referencedImageAttachment(server.URL + "/problem.jpg"),
	})

	waitForImageReply(t, imgReplier)
	assertDrawCommandLog(t, &buf)
}

func assertDrawCommandLog(t *testing.T, buf *bytes.Buffer) {
	t.Helper()

	entries := logEntries(t, buf)
	if len(entries) == 0 {
		t.Fatal("expected image command log entry")
	}

	entry := entries[0]
	if entry["msg"] != "bot_message_received" {
		t.Fatalf("msg = %#v", entry["msg"])
	}

	if entry["command_accepted"] != true {
		t.Fatalf("command_accepted = %#v, want true", entry["command_accepted"])
	}

	if entry["command_kind"] != "draw_image" {
		t.Fatalf("command_kind = %#v, want draw_image", entry["command_kind"])
	}

	if entry["question_received"] != false {
		t.Fatalf("question_received = %#v, want false", entry["question_received"])
	}

	if _, exists := entry["question_hash"]; exists {
		t.Fatalf("question_hash should be absent: %#v", entry["question_hash"])
	}
}
