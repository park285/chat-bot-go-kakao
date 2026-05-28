package bot

import (
	"context"
	"errors"
	"net/http"
	"net/http/httptest"
	"testing"
	"time"
)

func TestHandleIncomingImage_UsesMainGeneratorWhenImageGenNil(t *testing.T) {
	t.Parallel()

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
	msg := newTestImageMessageWithText(server.URL, captureTestUserID, testImageQuestionCommand)

	svc.HandleIncoming(t.Context(), msg)

	assertSingleReply(t, replier.messages, testImageAnswer)
	assertImageCompletionInput(t, mainGen, "image-bytes", "image/jpeg")
}

func TestHandleIncomingImage_ImageGenNilStillDownloadsForMainGenerator(t *testing.T) {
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
	mainGen := &stubGenerator{reply: testImageAnswer}
	svc := newTestImageServiceWithGenerator(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, mainGen, nil, nil)
	msg := newTestImageMessageWithText(server.URL, captureTestUserID, testPromptQuestionCommand)

	svc.HandleIncoming(t.Context(), msg)

	assertSingleReply(t, replier.messages, testImageAnswer)
	assertImageCompletionInput(t, mainGen, "image-bytes", "image/jpeg")

	if !downloadAttempted {
		t.Fatal("download should be attempted for main generator image input")
	}
}

func TestHandleIncomingImage_UsesDedicatedImageVisionTimeout(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &stubReplier{}
	mainGen := &blockingImageAnswerGenerator{done: make(chan struct{}), started: make(chan struct{}, 1)}
	svc := newTestImageServiceWithGenerator(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, mainGen, nil, nil)

	svc.generationTimeout = time.Second
	svc.imageVisionTimeout = 40 * time.Millisecond

	msg := newTestImageMessageWithText(server.URL, captureTestUserID, testImageQuestionCommand)

	svc.HandleIncoming(t.Context(), msg)

	select {
	case <-mainGen.done:
	case <-time.After(time.Second):
		t.Fatal("image generator did not observe context cancellation")
	}

	if mainGen.calls != 1 {
		t.Fatalf("generator.calls = %d, want 1", mainGen.calls)
	}

	if !errors.Is(mainGen.ctxErr, context.DeadlineExceeded) {
		t.Fatalf("generator.ctxErr = %v, want %v", mainGen.ctxErr, context.DeadlineExceeded)
	}

	assertSingleReply(t, replier.messages, "generation_failed")
}

func TestHandleIncomingImage_SkipsImageAnswerWhenRequestBudgetInsufficient(t *testing.T) {
	t.Parallel()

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

	svc.imageVisionTimeout = 90 * time.Second
	svc.imageVisionMinBudget = 30 * time.Second

	ctx, cancel := context.WithTimeout(t.Context(), time.Second)
	defer cancel()

	msg := newTestImageMessageWithText(server.URL, captureTestUserID, testImageQuestionCommand)

	svc.HandleIncoming(ctx, msg)

	if mainGen.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0 when request budget is insufficient", mainGen.calls)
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
	imageGen := &stubImageGenerator{reply: testActionAnswer}

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, blockedGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}})

	svc.imageGen = imageGen

	msg := newTestImageMessageWithText(server.URL, captureTestUserID, "!질문 unsafe prompt")

	svc.HandleIncoming(t.Context(), msg)

	assertSingleReply(t, replier.messages, "safety_blocked")

	if downloadAttempted {
		t.Fatal("download should not be attempted for unsafe prompt")
	}

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}
}

func TestHandleIncomingImage_GeneratorError(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "image/jpeg")

		if _, err := w.Write([]byte("image-bytes")); err != nil {
			t.Fatalf("w.Write() error = %v", err)
		}
	}))
	defer server.Close()

	replier := &stubReplier{}
	mainGen := &stubGenerator{err: errors.New("boom")}
	svc := newTestImageServiceWithGenerator(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, replier, mainGen, nil, nil)
	msg := newTestImageMessageWithText(server.URL, captureTestUserID, testImageQuestionCommand)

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
	imageGen := &stubImageGenerator{reply: testImageAnswer}
	locker := newInMemoryUserLocker()
	handle := locker.MustAcquireForTest(t.Context(), userLockKey(&messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}, userLockScopeImage), time.Second)
	t.Cleanup(func() {
		if err := handle.Release(t.Context()); err != nil {
			t.Fatalf("Release() error = %v", err)
		}
	})

	opts := Options{AsyncOptions: AsyncOptions{CaptureTimeout: 50 * time.Millisecond}, UserLocker: locker}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: chatSummaryUnusedReply}, replier, allowGuard{}, metrics, opts)

	svc.imageGen = imageGen

	msg := newTestImageMessageWithText(server.URL, captureTestUserID, testImageQuestionCommand)

	svc.HandleIncoming(t.Context(), msg)

	assertSingleReply(t, replier.messages, testActionAlreadyProcessing)

	if metrics.alreadyProcessing != 1 {
		t.Fatalf("alreadyProcessing = %d, want 1", metrics.alreadyProcessing)
	}

	if imageGen.calls != 0 {
		t.Fatalf("imageGen.calls = %d, want 0", imageGen.calls)
	}
}
