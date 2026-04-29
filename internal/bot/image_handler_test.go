package bot

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	testVisionAnswer          = "vision answer"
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

type blockingImageGenerator struct {
	calls   int
	ctxErr  error
	done    chan struct{}
	started chan struct{}
}

func (g *blockingImageGenerator) CompleteWithImage(ctx context.Context, _ cliproxy.ImageCompletionRequest) (string, error) {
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

	return "", fmt.Errorf("wait for image generation context: %w", ctx.Err())
}

func newTestImageMessage(serverURL, userID string) *IncomingMessage {
	return &IncomingMessage{
		RoomID:     "room-1",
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
		RoomID:     "room-1",
		UserID:     userID,
		ChatLogID:  chatLogID,
		RoomType:   "OD",
		RoomLinkID: "open-chat-1",
		Type:       imageMessageType,
		Attachment: `{"url":"` + serverURL + `/image.jpg"}`,
	}
}

func newTestOpenChatThreadImageMessage(serverURL, userID, chatLogID, threadID string) *IncomingMessage {
	return &IncomingMessage{
		RoomID:     "room-1",
		UserID:     userID,
		ChatLogID:  chatLogID,
		RoomType:   "OD",
		RoomLinkID: "open-chat-1",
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

	svc := newTestService(t, sessions, memoryClient, publisher, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, Options{CaptureTimeout: 50 * time.Millisecond})

	svc.imageGen = imageGen

	return svc
}

func mustStorePendingImage(t *testing.T, svc *Service, prompt string, meta *messageContext) {
	t.Helper()

	if err := svc.pendingImages.Store(t.Context(), prompt, meta); err != nil {
		t.Fatalf("pendingImages.Store() error = %v", err)
	}
}

func TestHandleAskImageCommand_WithoutAttachedImageShowsUsage(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	imageGen := &stubImageGenerator{reply: "answer"}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, metrics)

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID: "room-1",
		UserID: "user-1",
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
	imageGen := &stubImageGenerator{reply: "answer"}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, metrics)

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID: "room-1",
		UserID: "user-1",
		Text:   "!질문 이미지 이 사진 뭐야?",
	})

	assertSingleReply(t, replier.messages, "image_usage")

	pending, ok, err := svc.pendingImages.Take(t.Context(), &messageContext{roomID: "room-1", userID: "user-1"})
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
	imageGen := &stubImageGenerator{reply: "answer"}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, metrics)

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID: "room-1",
		UserID: "user-1",
		Text:   "!질문 " + promptText,
	})

	assertSingleReply(t, replier.messages, "unused")

	pending, ok, err := svc.pendingImages.Take(t.Context(), &messageContext{roomID: "room-1", userID: "user-1"})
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
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, &stubImageGenerator{reply: "answer"}, nil)

	svc.logger = slog.New(slog.NewJSONHandler(&buf, nil))

	(imageController{svc}).handleAskImageCommand(t.Context(), &messageContext{userID: "user-1"}, ParsedCommand{Prompt: "이 사진 뭐야?"})

	assertSingleReply(t, replier.messages, "image_usage")

	entries := logEntries(t, &buf)
	if len(entries) != 0 {
		t.Fatalf("len(entries) = %d, want 0", len(entries))
	}
}

func TestHandleAskImageCommand_VisionUnavailable_RespondsImmediately(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, nil, metrics)

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID: "room-1",
		UserID: "user-1",
		Text:   "!이미지 이 사진 뭐야?",
	})

	assertSingleReply(t, replier.messages, "image_usage")

	if metrics.askAccepted != 0 {
		t.Fatalf("askAccepted = %d, want 0", metrics.askAccepted)
	}
}

func TestHandleAskImageCommand_VisionUnavailable_DoesNotStorePending(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, nil, nil)
	meta := &messageContext{roomID: "room-1", userID: "user-1"}

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID: "room-1",
		UserID: "user-1",
		Text:   "!이미지 이 사진 뭐야?",
	})

	if pending, ok, err := svc.pendingImages.Take(t.Context(), meta); err != nil {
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
	imageGen := &stubImageGenerator{reply: testVisionAnswer}
	svc := newTestImageService(t, sessions, memoryClient, publisher, replier, imageGen, nil)
	withFixedPromptClock(t, fixedTestPromptTime())

	mustStorePendingImage(t, svc, promptText, &messageContext{roomID: "room-1", userID: "user-1"})

	svc.HandleIncoming(t.Context(), newTestImageMessage(server.URL, "user-1"))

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

	pending, ok, err := svc.pendingImages.Take(t.Context(), &messageContext{roomID: "room-1", userID: "user-1"})
	if err != nil {
		t.Fatalf("pendingImages.Take() error = %v", err)
	}

	if !ok || pending == nil || pending.prompt != promptText {
		t.Fatalf("pending = %#v ok = %v, want original pending image question", pending, ok)
	}
}

func TestHandleIncomingImage_WithoutCommandSkipsConversationContext(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	sessions := &stubSessionStore{
		session: session.Session{
			Turns: []session.Turn{
				{Role: "user", Content: "이 사진의 표에서 핵심만 알려줘"},
				{Role: "assistant", Content: "이미지를 보내주시면 확인하겠습니다."},
			},
		},
	}
	publisher := &stubPublisher{}
	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testVisionAnswer}
	svc := newTestImageService(t, sessions, &stubMemoryContextClient{memoryEnabled: true}, publisher, replier, imageGen, nil)
	withFixedPromptClock(t, fixedTestPromptTime())

	msg := newTestImageMessage(server.URL, captureTestUserID)

	msg.ThreadID = captureTestThreadID

	svc.HandleIncoming(t.Context(), msg)

	assertNoReplies(t, replier.messages)

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}

	if sessions.loadThread != "" || sessions.loadUser != "" || sessions.appendedPrompt != "" || sessions.appendedAnswer != "" {
		t.Fatalf("appended state = %#v", sessions)
	}

	if requests := publisher.snapshotRequests(); len(requests) != 0 {
		t.Fatalf("publisher.requests = %#v, want empty", requests)
	}
}

func TestHandleIncomingImage_WithoutPendingSkipsContextFallbackWithoutThread(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	sessions := &stubSessionStore{
		session: session.Session{
			Turns: []session.Turn{
				{Role: "user", Content: "이 사진의 표에서 핵심만 알려줘"},
			},
		},
	}
	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testVisionAnswer}
	svc := newTestImageService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, nil)

	svc.HandleIncoming(t.Context(), newTestImageMessage(server.URL, captureTestUserID))

	assertNoReplies(t, replier.messages)

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}

	if sessions.loadUser != "" {
		t.Fatalf("session load user = %q, want no session load", sessions.loadUser)
	}
}

func TestHandleIncomingImage_WithoutThreadDoesNotLogInfoSkip(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	var logs bytes.Buffer

	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testVisionAnswer}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, nil)

	svc.logger = slog.New(slog.NewJSONHandler(&logs, &slog.HandlerOptions{Level: slog.LevelInfo}))

	msg := newTestImageMessage(server.URL, captureTestUserID)

	msg.ChatLogID = "3826954115901296640"

	svc.HandleIncoming(t.Context(), msg)

	if strings.Contains(logs.String(), "contextual_image_skipped") {
		t.Fatalf("logs = %s, want no info-level contextual image skip for expected root image", logs.String())
	}
}

func TestHandleIncomingImage_WithoutCommandSkipsConversationContextWithNonCommandText(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	sessions := &stubSessionStore{
		session: session.Session{
			Turns: []session.Turn{
				{Role: "user", Content: "이 사진의 표에서 핵심만 알려줘"},
			},
		},
	}
	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testVisionAnswer}
	svc := newTestImageService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, nil)

	msg := newTestImageMessage(server.URL, captureTestUserID)

	msg.ThreadID = captureTestThreadID
	msg.Text = "사진"

	svc.HandleIncoming(t.Context(), msg)

	assertNoReplies(t, replier.messages)

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}

	if len(imageGen.messages) != 0 {
		t.Fatalf("imageGen.messages = %#v, want empty", imageGen.messages)
	}
}

func TestHandleIncomingImage_WithoutPendingSkipsContextFallbackWithNonImageCommandText(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	sessions := &stubSessionStore{
		session: session.Session{
			Turns: []session.Turn{
				{Role: "user", Content: "이 사진의 표에서 핵심만 알려줘"},
			},
		},
	}
	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testVisionAnswer}
	svc := newTestImageService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, nil)

	msg := newTestImageMessage(server.URL, captureTestUserID)

	msg.ThreadID = captureTestThreadID
	msg.Text = "!질문 그림 귀여운 고양이"

	svc.HandleIncoming(t.Context(), msg)

	assertNoReplies(t, replier.messages)

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}

	if sessions.loadUser != "" {
		t.Fatalf("session load user = %q, want no session load", sessions.loadUser)
	}
}

func TestHandleIncomingImage_WithoutPendingSkipsContextFallbackWithoutPriorUserQuestion(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testVisionAnswer}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, nil)

	msg := newTestImageMessage(server.URL, captureTestUserID)

	msg.ThreadID = captureTestThreadID

	svc.HandleIncoming(t.Context(), msg)

	assertNoReplies(t, replier.messages)

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}
}

//nolint:funlen,maintidx // 분산 pending 시나리오는 저장-응답-소비 전체 흐름을 한 테스트에 유지한다.
func TestHandleIncomingImage_CrossServicePendingDisabled(t *testing.T) {
	t.Parallel()

	const promptText = "이 사진 뭐야?"

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	redis := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{redis.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	t.Cleanup(func() {
		client.Close()
		redis.Close()
	})

	askStore := NewValkeyPendingImageStore(client, pendingImageTTL, nil)
	answerStore := NewValkeyPendingImageStore(client, pendingImageTTL, nil)

	askReplier := &stubReplier{}
	askSvc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "unused"},
		askReplier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:    50 * time.Millisecond,
			PendingImageStore: askStore,
		},
	)

	askSvc.imageGen = &stubImageGenerator{reply: "unused"}

	sessions := &stubSessionStore{session: testPromptSession()}
	memoryClient := &stubMemoryContextClient{memoryEnabled: true, context: testMemoryContext()}
	publisher := &stubPublisher{}
	answerReplier := &stubReplier{}
	answerImageGen := &stubImageGenerator{reply: testVisionAnswer}
	answerSvc := newTestService(
		t,
		sessions,
		memoryClient,
		publisher,
		&stubGenerator{reply: "unused"},
		answerReplier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:    50 * time.Millisecond,
			PendingImageStore: answerStore,
		},
	)

	answerSvc.imageGen = answerImageGen

	withFixedPromptClock(t, fixedTestPromptTime())

	askSvc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID: "room-1",
		UserID: "user-1",
		Text:   "!이미지 " + promptText,
	})

	assertSingleReply(t, askReplier.messages, "image_usage")

	answerSvc.HandleIncoming(t.Context(), newTestImageMessage(server.URL, "user-1"))

	assertNoReplies(t, answerReplier.messages)

	if answerImageGen.calls != 0 {
		t.Fatalf("answerImageGen.calls = %d, want 0", answerImageGen.calls)
	}

	if requests := publisher.snapshotRequests(); len(requests) != 0 {
		t.Fatalf("publisher.requests = %#v, want empty", requests)
	}

	if pending, ok, err := answerStore.Take(t.Context(), &messageContext{roomID: "room-1", userID: "user-1"}); err != nil {
		t.Fatalf("pending store Take() error = %v", err)
	} else if ok || pending != nil {
		t.Fatalf("pending store Take() = (%#v, %v), want (nil, false)", pending, ok)
	}
}

func TestHandleIncomingImage_WithQuestionCommandVisionSuccess(t *testing.T) {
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
	imageGen := &stubImageGenerator{reply: testVisionAnswer}
	svc := newTestImageService(t, sessions, memoryClient, publisher, replier, imageGen, nil)
	withFixedPromptClock(t, fixedTestPromptTime())

	msg := newTestImageMessage(server.URL, "user-1")

	msg.Text = "!질문 " + promptText

	svc.HandleIncoming(t.Context(), msg)

	assertSingleReply(t, replier.messages, testVisionAnswer)

	if imageGen.calls != 1 {
		t.Fatalf("imageGen.calls = %d, want 1", imageGen.calls)
	}

	if string(imageGen.data) != "image-bytes" {
		t.Fatalf("imageGen.data = %q, want image-bytes", string(imageGen.data))
	}

	if imageGen.mimeType != "image/jpeg" {
		t.Fatalf("imageGen.mimeType = %q, want image/jpeg", imageGen.mimeType)
	}

	if sessions.appendedPrompt != promptText || sessions.appendedAnswer != testVisionAnswer {
		t.Fatalf("appended state = %#v", sessions)
	}

	waitForPublisherRequests(t, publisher, 1)

	requests := publisher.snapshotRequests()
	if requests[0].Prompt != promptText || requests[0].Answer != testVisionAnswer {
		t.Fatalf("publisher.requests = %#v", requests)
	}
}

func TestHandleIncomingReferencedImage_WithImageCommandVisionSuccess(t *testing.T) {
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
	imageGen := &stubImageGenerator{reply: testVisionAnswer}
	svc := newTestImageService(t, sessions, memoryClient, publisher, replier, imageGen, nil)
	withFixedPromptClock(t, fixedTestPromptTime())

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID:     "room-1",
		UserID:     "user-1",
		Type:       "26",
		Attachment: referencedImageAttachment(server.URL + "/image.jpg"),
		Text:       "!이미지 " + promptText,
	})

	assertSingleReply(t, replier.messages, testVisionAnswer)

	if imageGen.calls != 1 {
		t.Fatalf("imageGen.calls = %d, want 1", imageGen.calls)
	}

	if string(imageGen.data) != "referenced-image" {
		t.Fatalf("imageGen.data = %q, want referenced-image", string(imageGen.data))
	}

	if imageGen.mimeType != "image/jpeg" {
		t.Fatalf("imageGen.mimeType = %q, want image/jpeg", imageGen.mimeType)
	}

	if sessions.appendedPrompt != promptText || sessions.appendedAnswer != testVisionAnswer {
		t.Fatalf("appended state = %#v", sessions)
	}

	waitForPublisherRequests(t, publisher, 1)

	requests := publisher.snapshotRequests()
	if requests[0].Prompt != promptText || requests[0].Answer != testVisionAnswer {
		t.Fatalf("publisher.requests = %#v", requests)
	}
}

//nolint:funlen // 원글 이미지 저장과 thread 질문 처리 전체 흐름을 한 테스트에서 검증한다.
func TestHandleIncomingThreadAskUsesObservedRootImage(t *testing.T) {
	t.Parallel()

	const promptText = "해당이미지를 분석해줘"

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/png")

		if _, err := w.Write([]byte("thread-root-image")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	sessions := &stubSessionStore{session: testPromptSession()}
	memoryClient := &stubMemoryContextClient{memoryEnabled: true, context: testMemoryContext()}
	publisher := &stubPublisher{}
	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testVisionAnswer}
	svc := newTestImageService(t, sessions, memoryClient, publisher, replier, imageGen, nil)
	withFixedPromptClock(t, fixedTestPromptTime())

	imageMsg := newTestOpenChatImageMessage(server.URL, "user-1", "image-chat-log-1")

	imageMsg.Text = "사진"
	svc.HandleIncoming(t.Context(), imageMsg)

	assertNoReplies(t, replier.messages)

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls after image = %d, want 0", imageGen.calls)
	}

	svc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID:      "room-1",
		UserID:      "user-1",
		ChatLogID:   "ask-chat-log-1",
		RoomType:    "OD",
		RoomLinkID:  "open-chat-1",
		ThreadID:    "image-chat-log-1",
		ThreadScope: 3,
		Type:        "1",
		Text:        "!질문 " + promptText,
	})

	assertSingleReply(t, replier.messages, testVisionAnswer)

	if imageGen.calls != 1 {
		t.Fatalf("imageGen.calls = %d, want 1", imageGen.calls)
	}

	if string(imageGen.data) != "thread-root-image" {
		t.Fatalf("imageGen.data = %q, want thread-root-image", string(imageGen.data))
	}

	if imageGen.mimeType != "image/png" {
		t.Fatalf("imageGen.mimeType = %q, want image/png", imageGen.mimeType)
	}

	if sessions.appendedPrompt != promptText || sessions.appendedAnswer != testVisionAnswer {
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
	imageGen := &stubImageGenerator{reply: testVisionAnswer}
	svc := newTestImageService(t, sessions, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, nil)

	svc.catalog = &stubCatalogForResolve{activeSessionID: "SID-IMAGE"}
	svc.metadataRepo = &stubMetadataRepoForResolve{
		metas: []session.SessionMetadata{{SessionID: "SID-IMAGE", ThreadID: "thread-active"}},
	}

	withFixedPromptClock(t, fixedTestPromptTime())

	msg := newTestImageMessage(server.URL, "user-1")

	msg.Text = "!질문 " + promptText

	svc.HandleIncoming(t.Context(), msg)

	assertSingleReply(t, replier.messages, testVisionAnswer)

	if !sessions.appendManaged || sessions.appendSession != "SID-IMAGE" {
		t.Fatalf("appendManaged=%v appendSession=%q, want managed SID-IMAGE", sessions.appendManaged, sessions.appendSession)
	}

	if sessions.appendedPrompt != promptText || sessions.appendedAnswer != testVisionAnswer {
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
	imageGen := &stubImageGenerator{reply: testVisionAnswer}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, Options{
		CaptureTimeout: time.Second,
		BannedUserIDs:  []string{"banned-user"},
	})

	svc.imageGen = imageGen

	msg := newTestImageMessage(server.URL, "banned-user")

	msg.Text = "!질문 이 사진 설명해줘"

	svc.HandleIncoming(t.Context(), msg)

	if imageGen.calls != 0 || len(replier.messages) != 0 || metrics.ignored != 1 || metrics.askAccepted != 0 {
		t.Fatalf("imageGen.calls=%d messages=%#v ignored=%d askAccepted=%d", imageGen.calls, replier.messages, metrics.ignored, metrics.askAccepted)
	}
}

func TestHandleIncomingImage_WithQuestionCommandVisionUnavailableDoesNotAccept(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, nil, metrics)

	msg := newTestImageMessage("https://example.com", "user-1")

	msg.Text = "!질문 이미지 이 사진 설명해줘"

	svc.HandleIncoming(t.Context(), msg)

	assertSingleReply(t, replier.messages, "vision_unavailable")

	if metrics.askAccepted != 0 {
		t.Fatalf("askAccepted = %d, want 0", metrics.askAccepted)
	}
}

func TestHandleIncomingImage_CoordinationKeyUnavailableLogsFailure(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	replier := &stubReplier{}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, &stubImageGenerator{reply: testVisionAnswer}, nil)

	svc.logger = slog.New(slog.NewJSONHandler(&buf, nil))

	(imageController{svc}).handleIncomingImage(t.Context(), &IncomingMessage{UserID: "user-1"}, "http://example.com/image.jpg")

	assertSingleReply(t, replier.messages, "generation_failed")

	entries := logEntries(t, &buf)
	if len(entries) != 1 {
		t.Fatalf("len(entries) = %d, want 1", len(entries))
	}

	entry := entries[0]
	if entry["msg"] != "pending_image_take_key_unavailable" {
		t.Fatalf("msg = %#v", entry["msg"])
	}

	if entry["user_id"] != "user-1" || entry["room"] != "" || entry["thread_id"] != "" {
		t.Fatalf("entry = %#v", entry)
	}
}

func TestHandleIncomingImage_WithoutCommandDoesNotTakeOpenChatRootAnchorPending(t *testing.T) {
	t.Parallel()

	const promptText = "이 사진 뭐야?"

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testVisionAnswer}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, nil)

	mustStorePendingImage(t, svc, promptText, &messageContext{
		roomID:      "room-1",
		userID:      "user-1",
		chatLogID:   "anchor-1",
		threadID:    "anchor-1",
		threadScope: 2,
		roomType:    "OD",
		roomLinkID:  "open-chat-1",
	})

	svc.HandleIncoming(t.Context(), newTestOpenChatThreadImageMessage(server.URL, "user-1", "image-log-1", "anchor-1"))

	assertNoReplies(t, replier.messages)

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}

	if pending, ok, err := svc.pendingImages.Take(t.Context(), &messageContext{
		roomID:      "room-1",
		userID:      "user-1",
		chatLogID:   "anchor-1",
		threadID:    "anchor-1",
		threadScope: 2,
		roomType:    "OD",
		roomLinkID:  "open-chat-1",
	}); err != nil {
		t.Fatalf("pendingImages.Take() error = %v", err)
	} else if !ok || pending == nil || pending.prompt != promptText {
		t.Fatalf("pending = %#v ok = %v, want original anchor pending", pending, ok)
	}
}

func TestHandleIncomingImage_OpenChatRootImageOutsideAnchorSkipsContextFallback(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testVisionAnswer}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, nil)

	mustStorePendingImage(t, svc, "이 사진 뭐야?", &messageContext{
		roomID:      "room-1",
		userID:      "user-1",
		chatLogID:   "anchor-1",
		threadID:    "anchor-1",
		threadScope: 2,
		roomType:    "OD",
		roomLinkID:  "open-chat-1",
	})

	svc.HandleIncoming(t.Context(), newTestOpenChatImageMessage(server.URL, "user-1", "other-root-image"))

	assertNoReplies(t, replier.messages)

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}

	if pending, ok, err := svc.pendingImages.Take(t.Context(), &messageContext{
		roomID:      "room-1",
		userID:      "user-1",
		chatLogID:   "anchor-1",
		threadID:    "anchor-1",
		threadScope: 2,
		roomType:    "OD",
		roomLinkID:  "open-chat-1",
	}); err != nil {
		t.Fatalf("pendingImages.Take() error = %v", err)
	} else if !ok || pending == nil || pending.prompt != "이 사진 뭐야?" {
		t.Fatalf("pending = %#v ok = %v, want original anchor pending", pending, ok)
	}
}

func TestHandleIncomingImage_VisionNil(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &stubReplier{}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, nil, nil)
	msg := newTestImageMessageWithText(server.URL, "user-1", testImageQuestionCommand)

	svc.HandleIncoming(t.Context(), msg)

	assertSingleReply(t, replier.messages, "vision_unavailable")
}

func TestHandleIncomingImage_VisionNilSkipsDownload(t *testing.T) {
	t.Parallel()

	downloadAttempted := false

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		downloadAttempted = true

		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &stubReplier{}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, nil, nil)
	msg := newTestImageMessageWithText(server.URL, "user-1", testPromptQuestionCommand)

	svc.HandleIncoming(t.Context(), msg)

	assertSingleReply(t, replier.messages, "vision_unavailable")

	if downloadAttempted {
		t.Fatal("download should not be attempted when imageGen is nil")
	}
}

func TestHandleIncomingImage_UsesDedicatedImageGenerationTimeout(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &stubReplier{}
	imageGen := &blockingImageGenerator{done: make(chan struct{}), started: make(chan struct{}, 1)}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, nil)

	svc.generationTimeout = time.Second
	svc.imageGenerationTimeout = 40 * time.Millisecond

	msg := newTestImageMessageWithText(server.URL, "user-1", testImageQuestionCommand)

	svc.HandleIncoming(t.Context(), msg)

	select {
	case <-imageGen.done:
	case <-time.After(time.Second):
		t.Fatal("image generator did not observe context cancellation")
	}

	if imageGen.calls != 1 {
		t.Fatalf("imageGen.calls = %d, want 1", imageGen.calls)
	}

	if !errors.Is(imageGen.ctxErr, context.DeadlineExceeded) {
		t.Fatalf("imageGen.ctxErr = %v, want %v", imageGen.ctxErr, context.DeadlineExceeded)
	}

	assertSingleReply(t, replier.messages, "generation_failed")
}

func TestHandleIncomingImage_UnsafePromptSkipsDownload(t *testing.T) {
	t.Parallel()

	downloadAttempted := false

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		downloadAttempted = true

		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: "answer"}

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, blockedGuard{}, nil, Options{CaptureTimeout: 50 * time.Millisecond})

	svc.imageGen = imageGen

	msg := newTestImageMessageWithText(server.URL, "user-1", "!질문 unsafe prompt")

	svc.HandleIncoming(t.Context(), msg)

	assertSingleReply(t, replier.messages, "safety_blocked")

	if downloadAttempted {
		t.Fatal("download should not be attempted for unsafe prompt")
	}

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}
}

func TestHandleIncomingImage_VisionError(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &stubReplier{}
	imageGen := &stubImageGenerator{err: errors.New("boom")}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, nil)
	msg := newTestImageMessageWithText(server.URL, "user-1", testImageQuestionCommand)

	svc.HandleIncoming(t.Context(), msg)

	assertSingleReply(t, replier.messages, "generation_failed")
}

func TestHandleIncomingImage_UserLockContention(t *testing.T) {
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
	imageGen := &stubImageGenerator{reply: testVisionAnswer}
	locker := newInMemoryUserLocker()
	handle := locker.mustAcquireForTest(t.Context(), userLockKey(&messageContext{roomID: "room-1", userID: "user-1"}, userLockScopeImage), time.Second)
	t.Cleanup(func() {
		if err := handle.Release(t.Context()); err != nil {
			t.Fatalf("Release() error = %v", err)
		}
	})

	opts := Options{
		CaptureTimeout: 50 * time.Millisecond,
		UserLocker:     locker,
	}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, opts)

	svc.imageGen = imageGen

	msg := newTestImageMessageWithText(server.URL, "user-1", testImageQuestionCommand)

	svc.HandleIncoming(t.Context(), msg)

	assertSingleReply(t, replier.messages, "already_processing")

	if metrics.alreadyProcessing != 1 {
		t.Fatalf("alreadyProcessing = %d, want 1", metrics.alreadyProcessing)
	}

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}
}
