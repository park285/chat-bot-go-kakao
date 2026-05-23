package bot

import (
	"bytes"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"testing"
)

func TestHandleIncomingImage_WithQuestionCommandUsesMainGeneratorWhenImageGenNil(t *testing.T) {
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
	mainGen := &stubGenerator{reply: testImageAnswer}
	svc := newTestImageServiceWithGenerator(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, mainGen, nil, metrics)

	msg := newTestImageMessage(server.URL, "user-1")

	msg.Text = "!질문 이미지 이 사진 설명해줘"

	svc.HandleIncoming(t.Context(), msg)

	assertSingleReply(t, replier.messages, testImageAnswer)
	assertImageCompletionInput(t, mainGen, "image-bytes", "image/jpeg")

	if metrics.askAccepted != 1 {
		t.Fatalf("askAccepted = %d, want 1", metrics.askAccepted)
	}
}

func TestHandleIncomingImage_CoordinationKeyUnavailableLogsFailure(t *testing.T) {
	t.Parallel()

	var buf bytes.Buffer

	replier := &stubReplier{}
	svc := newTestImageService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, &stubImageGenerator{reply: testImageAnswer}, nil)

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
	imageGen := &stubImageGenerator{reply: testImageAnswer}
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

	if pending, ok, err := svc.pendingImages.Take(t.Context(), imageMetaFromMessageContext(&messageContext{
		roomID:      "room-1",
		userID:      "user-1",
		chatLogID:   "anchor-1",
		threadID:    "anchor-1",
		threadScope: 2,
		roomType:    "OD",
		roomLinkID:  "open-chat-1",
	})); err != nil {
		t.Fatalf("pendingImages.Take() error = %v", err)
	} else if !ok || pending == nil || pending.Prompt != promptText {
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
	imageGen := &stubImageGenerator{reply: testImageAnswer}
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

	if pending, ok, err := svc.pendingImages.Take(t.Context(), imageMetaFromMessageContext(&messageContext{
		roomID:      "room-1",
		userID:      "user-1",
		chatLogID:   "anchor-1",
		threadID:    "anchor-1",
		threadScope: 2,
		roomType:    "OD",
		roomLinkID:  "open-chat-1",
	})); err != nil {
		t.Fatalf("pendingImages.Take() error = %v", err)
	} else if !ok || pending == nil || pending.Prompt != "이 사진 뭐야?" {
		t.Fatalf("pending = %#v ok = %v, want original anchor pending", pending, ok)
	}
}
