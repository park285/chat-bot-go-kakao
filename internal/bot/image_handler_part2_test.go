package bot

import (
	"bytes"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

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
				{Role: testRoleUser, Content: "이 사진의 표에서 핵심만 알려줘"},
				{Role: testRoleAssistant, Content: "이미지를 보내주시면 확인하겠습니다."},
			},
		},
	}
	publisher := &stubPublisher{}
	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testImageAnswer}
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
				{Role: testRoleUser, Content: "이 사진의 표에서 핵심만 알려줘"},
			},
		},
	}
	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testImageAnswer}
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
	imageGen := &stubImageGenerator{reply: testImageAnswer}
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
				{Role: testRoleUser, Content: "이 사진의 표에서 핵심만 알려줘"},
			},
		},
	}
	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testImageAnswer}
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
				{Role: testRoleUser, Content: "이 사진의 표에서 핵심만 알려줘"},
			},
		},
	}
	replier := &stubReplier{}
	imageGen := &stubImageGenerator{reply: testImageAnswer}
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
	imageGen := &stubImageGenerator{reply: testImageAnswer}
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

	askStore := NewValkeyPendingImageStore(client, image.PendingTTL, nil)
	answerStore := NewValkeyPendingImageStore(client, image.PendingTTL, nil)

	askReplier := &stubReplier{}
	askSvc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: chatSummaryUnusedReply},
		askReplier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{PendingImageStore: askStore}},
	)

	askSvc.imageGen = &stubImageGenerator{reply: chatSummaryUnusedReply}

	sessions := &stubSessionStore{session: testPromptSession()}
	memoryClient := &stubMemoryContextClient{memoryEnabled: true, context: testMemoryContext()}
	publisher := &stubPublisher{}
	answerReplier := &stubReplier{}
	answerImageGen := &stubImageGenerator{reply: testImageAnswer}
	answerSvc := newTestService(
		t,
		sessions,
		memoryClient,
		publisher,
		&stubGenerator{reply: chatSummaryUnusedReply},
		answerReplier,
		allowGuard{},
		nil,
		Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, ImageOptions: ImageOptions{PendingImageStore: answerStore}},
	)

	answerSvc.imageGen = answerImageGen

	withFixedPromptClock(t, fixedTestPromptTime())

	askSvc.HandleIncoming(t.Context(), &IncomingMessage{
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
		Text:   "!이미지 " + promptText,
	})

	assertSingleReply(t, askReplier.messages, "image_usage")

	answerSvc.HandleIncoming(t.Context(), newTestImageMessage(server.URL, captureTestUserID))

	assertNoReplies(t, answerReplier.messages)

	if answerImageGen.calls != 0 {
		t.Fatalf("answerImageGen.calls = %d, want 0", answerImageGen.calls)
	}

	if requests := publisher.snapshotRequests(); len(requests) != 0 {
		t.Fatalf("publisher.requests = %#v, want empty", requests)
	}

	if pending, ok, err := answerStore.Take(t.Context(), imageMetaFromMessageContext(&messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID})); err != nil {
		t.Fatalf("pending store Take() error = %v", err)
	} else if ok || pending != nil {
		t.Fatalf("pending store Take() = (%#v, %v), want (nil, false)", pending, ok)
	}
}
