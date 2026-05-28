package bot

import (
	"bytes"
	"context"
	"fmt"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const (
	testImageAnswer           = "vision answer"
	testImageQuestionCommand  = "!질문 이 사진 뭐야?"
	testPromptQuestionCommand = "!질문 prompt"
)

type stubImageGenerator struct {
	calls    int
	reply    string
	err      error
	messages []cliproxy.Message
	data     []byte
	mimeType string
}

func (s *stubImageGenerator) CompleteWithImage(_ context.Context, req cliproxy.ImageCompletionRequest) (string, error) {
	s.calls++

	s.messages = append([]cliproxy.Message(nil), req.Messages...)
	s.data = append([]byte(nil), req.ImageData...)
	s.mimeType = req.MIMEType

	return s.reply, s.err
}

type blockingImageAnswerGenerator struct {
	calls   int
	ctxErr  error
	done    chan struct{}
	started chan struct{}
}

func (g *blockingImageAnswerGenerator) Complete(ctx context.Context, _ *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	g.calls++

	if g.started != nil {
		select {
		case g.started <- struct{}{}:
		default:
		}
	}

	<-ctx.Done()

	g.ctxErr = ctx.Err()

	if g.done != nil {
		close(g.done)
	}

	return cliproxy.CompletionResult{}, fmt.Errorf("wait for image generation context: %w", ctx.Err())
}

func newTestImageMessage(serverURL, userID string) *IncomingMessage {
	return &IncomingMessage{
		RoomID:     captureTestRoomID,
		UserID:     userID,
		Type:       imageMessageType,
		Attachment: `{"url":"` + serverURL + `/image.jpg"}`,
	}
}

func newTestImageMessageWithText(serverURL, userID, text string) *IncomingMessage {
	msg := newTestImageMessage(serverURL, userID)

	msg.Text = text

	return msg
}

func newTestOpenChatImageMessage(serverURL, userID, chatLogID string) *IncomingMessage {
	return &IncomingMessage{
		RoomID:     captureTestRoomID,
		UserID:     userID,
		ChatLogID:  chatLogID,
		RoomType:   "OD",
		RoomLinkID: testOpenChatID,
		Type:       imageMessageType,
		Attachment: `{"url":"` + serverURL + `/image.jpg"}`,
	}
}

func newTestOpenChatThreadImageMessage(serverURL, userID, chatLogID, threadID string) *IncomingMessage {
	return &IncomingMessage{
		RoomID:     captureTestRoomID,
		UserID:     userID,
		ChatLogID:  chatLogID,
		RoomType:   "OD",
		RoomLinkID: testOpenChatID,
		ThreadID:   threadID,
		Type:       imageMessageType,
		Attachment: `{"url":"` + serverURL + `/image.jpg"}`,
	}
}

func referencedImageAttachment(imageURL string) string {
	return `{"src_type":2,"src_attachment":"{\"url\":\"` + imageURL + `\"}"}`
}

func newTestImageService(t *testing.T, sessions *stubSessionStore, memoryClient *stubMemoryContextClient, publisher *stubPublisher, replier *stubReplier, imageGen ImageGenerator, metrics botMetrics) *Service {
	t.Helper()

	return newTestImageServiceWithGenerator(t, sessions, memoryClient, publisher, replier, &stubGenerator{reply: chatSummaryUnusedReply}, imageGen, metrics)
}

func newTestImageServiceWithGenerator(t *testing.T, sessions *stubSessionStore, memoryClient *stubMemoryContextClient, publisher *stubPublisher, replySender replier, gen generator, imageGen ImageGenerator, metrics botMetrics) *Service {
	t.Helper()

	svc := newTestService(t, sessions, memoryClient, publisher, gen, replySender, allowGuard{}, metrics, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}})

	svc.imageGen = imageGen

	return svc
}

type concurrentImageNotifyReplier struct {
	mu       sync.Mutex
	messages []string
}

func (r *concurrentImageNotifyReplier) SendReply(_ context.Context, command ReplyCommand) error {
	r.mu.Lock()
	defer r.mu.Unlock()

	r.messages = append(r.messages, command.Message)

	return nil
}

func (r *concurrentImageNotifyReplier) snapshotMessages() []string {
	r.mu.Lock()
	defer r.mu.Unlock()

	return append([]string(nil), r.messages...)
}

func assertImageCompletionInput(t *testing.T, gen *stubGenerator, wantData, wantMIMEType string) {
	t.Helper()

	if gen.calls != 1 {
		t.Fatalf("generator.calls = %d, want 1", gen.calls)
	}

	if len(gen.input.InputImages) != 1 {
		t.Fatalf("len(generator.input.InputImages) = %d, want 1", len(gen.input.InputImages))
	}

	image := gen.input.InputImages[0]
	if string(image.Data) != wantData {
		t.Fatalf("generator.input.InputImages[0].Data = %q, want %q", string(image.Data), wantData)
	}

	if image.MIMEType != wantMIMEType {
		t.Fatalf("generator.input.InputImages[0].MIMEType = %q, want %q", image.MIMEType, wantMIMEType)
	}
}

func mustStorePendingImage(t *testing.T, svc *Service, prompt string, meta *messageContext) {
	t.Helper()

	if err := svc.pendingImages.Store(t.Context(), prompt, imageMetaFromMessageContext(meta)); err != nil {
		t.Fatalf("pendingImages.Store() error = %v", err)
	}
}

func TestHandleAskImageCommand_WithoutAttachedImageShowsUsage(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	imageGen := &stubImageGenerator{reply: testActionAnswer}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, metrics)

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
		Text:   "!이미지 이 사진 뭐야?",
	})

	assertSingleReply(t, replier.messages, "image_usage")

	if metrics.askAccepted != 0 {
		t.Fatalf("askAccepted = %d, want 0", metrics.askAccepted)
	}
}

func TestHandleQuestionImageCommand_WithoutAttachedImageShowsUsage(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	imageGen := &stubImageGenerator{reply: testActionAnswer}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, metrics)

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
		Text:   "!질문 이미지 이 사진 뭐야?",
	})

	assertSingleReply(t, replier.messages, "image_usage")

	pending, ok, err := svc.pendingImages.Take(t.Context(), imageMetaFromMessageContext(&messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}))
	if err != nil {
		t.Fatalf("pendingImages.Take() error = %v", err)
	}

	if ok || pending != nil {
		t.Fatalf("pending = %#v ok = %v, want no pending image question", pending, ok)
	}

	if metrics.askAccepted != 0 {
		t.Fatalf("askAccepted = %d, want 0", metrics.askAccepted)
	}
}

func TestHandleQuestionPhotoReference_RemainsTextQuestion(t *testing.T) {
	t.Parallel()

	const promptText = "이 사진의 핵심만 알려줘"

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	imageGen := &stubImageGenerator{reply: testActionAnswer}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, metrics)

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
		Text:   "!질문 " + promptText,
	})

	assertSingleReply(t, replier.messages, chatSummaryUnusedReply)

	pending, ok, err := svc.pendingImages.Take(t.Context(), imageMetaFromMessageContext(&messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}))
	if err != nil {
		t.Fatalf("pendingImages.Take() error = %v", err)
	}

	if ok || pending != nil {
		t.Fatalf("pending = %#v ok = %v, want no pending record", pending, ok)
	}

	if metrics.askAccepted != 1 {
		t.Fatalf("askAccepted = %d, want 1", metrics.askAccepted)
	}
}

func TestHandleAskImageCommand_CoordinationKeyUnavailableShowsUsage(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	replier := &stubReplier{}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, &stubImageGenerator{reply: testActionAnswer}, nil)

	svc.logger = slog.New(slog.NewJSONHandler(&buf, nil))

	(imageController{svc}).handleAskImageCommand(t.Context(), &messageContext{UserID: captureTestUserID}, parse.ParsedCommand{Prompt: "이 사진 뭐야?"})

	assertSingleReply(t, replier.messages, "image_usage")

	entries := logEntries(t, &buf)
	if len(entries) != 0 {
		t.Fatalf("len(entries) = %d, want 0", len(entries))
	}
}

func TestHandleAskImageCommand_WithoutAttachedImageRespondsImmediately(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, nil, metrics)

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
		Text:   "!이미지 이 사진 뭐야?",
	})

	assertSingleReply(t, replier.messages, "image_usage")

	if metrics.askAccepted != 0 {
		t.Fatalf("askAccepted = %d, want 0", metrics.askAccepted)
	}
}

func TestHandleAskImageCommand_WithoutAttachedImageDoesNotStorePending(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, nil, nil)
	meta := &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
		Text:   "!이미지 이 사진 뭐야?",
	})

	if pending, ok, err := svc.pendingImages.Take(t.Context(), imageMetaFromMessageContext(meta)); err != nil {
		t.Fatalf("pendingImages.Take() error = %v", err)
	} else if ok || pending != nil {
		t.Fatalf("pending = %#v ok = %v, want no pending record", pending, ok)
	}
}

func TestHandleIncomingImage_WithoutCommandIgnoresPendingImageQuestion(t *testing.T) {
	t.Parallel()

	const promptText = "이 사진 뭐야?"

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

	mustStorePendingImage(t, svc, promptText, &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID})

	svc.HandleIncoming(t.Context(), newTestImageMessage(server.URL, captureTestUserID))

	assertNoReplies(t, replier.messages)

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}

	if sessions.appendedPrompt != "" || sessions.appendedAnswer != "" {
		t.Fatalf("appended state = %#v", sessions)
	}

	if requests := publisher.snapshotRequests(); len(requests) != 0 {
		t.Fatalf("publisher.requests = %#v, want empty", requests)
	}

	pending, ok, err := svc.pendingImages.Take(t.Context(), imageMetaFromMessageContext(&messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}))
	if err != nil {
		t.Fatalf("pendingImages.Take() error = %v", err)
	}

	if !ok || pending == nil || pending.Prompt != promptText {
		t.Fatalf("pending = %#v ok = %v, want original pending image question", pending, ok)
	}
}
