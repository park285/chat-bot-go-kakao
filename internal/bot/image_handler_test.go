package bot

import (
	"context"
	"errors"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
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

func newTestImageMessage(serverURL, userID string) *IncomingMessage {
	return &IncomingMessage{
		RoomID:     "room-1",
		UserID:     userID,
		Type:       imageMessageType,
		Attachment: `{"url":"` + serverURL + `/image.jpg"}`,
	}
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

func newTestImageService(t *testing.T, sessions *stubSessionStore, memoryClient *stubMemoryContextClient, publisher *stubPublisher, replier *stubReplier, imageGen ImageGenerator, metrics botMetrics) *Service {
	t.Helper()

	svc := newTestService(t, sessions, memoryClient, publisher, &stubGenerator{reply: "unused"}, replier, allowGuard{}, metrics, Options{CaptureTimeout: 50 * time.Millisecond})

	svc.imageGen = imageGen

	return svc
}

func TestHandleAskImageCommand_RecordsAskAccepted(t *testing.T) {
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

	if metrics.askAccepted != 1 {
		t.Fatalf("askAccepted = %d, want 1", metrics.askAccepted)
	}
}

func TestHandleIncomingImage_VisionSuccess(t *testing.T) {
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
	imageGen := &stubImageGenerator{reply: "vision answer"}
	svc := newTestImageService(t, sessions, memoryClient, publisher, replier, imageGen, nil)
	withFixedPromptClock(t, fixedTestPromptTime())

	svc.pendingImages.Store(promptText, &messageContext{roomID: "room-1", userID: "user-1"})

	svc.HandleIncoming(t.Context(), newTestImageMessage(server.URL, "user-1"))

	assertSingleReply(t, replier.messages, "vision answer")

	if imageGen.calls != 1 {
		t.Fatalf("imageGen.calls = %d, want 1", imageGen.calls)
	}

	if string(imageGen.data) != "image-bytes" {
		t.Fatalf("imageGen.data = %q, want image-bytes", string(imageGen.data))
	}

	if imageGen.mimeType != "image/jpeg" {
		t.Fatalf("imageGen.mimeType = %q, want image/jpeg", imageGen.mimeType)
	}

	if sessions.appendedPrompt != promptText || sessions.appendedAnswer != "vision answer" {
		t.Fatalf("appended state = %#v", sessions)
	}

	waitForPublisherRequests(t, publisher, 1)

	if publisher.requests[0].Prompt != promptText || publisher.requests[0].Answer != "vision answer" {
		t.Fatalf("publisher.requests = %#v", publisher.requests)
	}
}

// 오픈채팅 루트 명령은 source chatLogID를 anchor로 저장하고,
// 이후 이미지의 observed threadID가 해당 anchor와 같을 때만 매칭되어야 한다.
func TestHandleIncomingImage_OpenChatRootAnchorMatchesObservedThread(t *testing.T) {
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
	imageGen := &stubImageGenerator{reply: "vision answer"}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, nil)

	svc.pendingImages.Store(promptText, &messageContext{
		roomID:      "room-1",
		userID:      "user-1",
		chatLogID:   "anchor-1",
		threadID:    "anchor-1",
		threadScope: 2,
		roomType:    "OD",
		roomLinkID:  "open-chat-1",
	})

	svc.HandleIncoming(t.Context(), newTestOpenChatThreadImageMessage(server.URL, "user-1", "image-log-1", "anchor-1"))

	assertSingleReply(t, replier.messages, "vision answer")

	if imageGen.calls != 1 {
		t.Fatalf("imageGen.calls = %d, want 1", imageGen.calls)
	}
}

func TestHandleIncomingImage_OpenChatRootImageOutsideAnchorDoesNotMatch(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: "vision answer"}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, nil)

	svc.pendingImages.Store("이 사진 뭐야?", &messageContext{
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
	svc.pendingImages.Store("이 사진 뭐야?", &messageContext{roomID: "room-1", userID: "user-1"})

	svc.HandleIncoming(t.Context(), newTestImageMessage(server.URL, "user-1"))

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
	svc.pendingImages.Store("prompt", &messageContext{roomID: "room-1", userID: "user-1"})

	svc.HandleIncoming(t.Context(), newTestImageMessage(server.URL, "user-1"))

	assertSingleReply(t, replier.messages, "vision_unavailable")

	if downloadAttempted {
		t.Fatal("download should not be attempted when imageGen is nil")
	}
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
	svc.pendingImages.Store("unsafe prompt", &messageContext{roomID: "room-1", userID: "user-1"})

	svc.HandleIncoming(t.Context(), newTestImageMessage(server.URL, "user-1"))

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
	svc.pendingImages.Store("이 사진 뭐야?", &messageContext{roomID: "room-1", userID: "user-1"})

	svc.HandleIncoming(t.Context(), newTestImageMessage(server.URL, "user-1"))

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
	imageGen := &stubImageGenerator{reply: "vision answer"}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, imageGen, metrics)
	svc.pendingImages.Store("이 사진 뭐야?", &messageContext{roomID: "room-1", userID: "user-1"})
	svc.activeLocks.Store("user-1", struct{}{})

	svc.HandleIncoming(t.Context(), newTestImageMessage(server.URL, "user-1"))

	assertSingleReply(t, replier.messages, "already_processing")

	if metrics.alreadyProcessing != 1 {
		t.Fatalf("alreadyProcessing = %d, want 1", metrics.alreadyProcessing)
	}

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}
}
