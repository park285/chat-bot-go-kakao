package bot

import (
	"context"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestHandleIncomingImageCommandReturnsWhileVisionJobRuns(t *testing.T) {
	t.Parallel()

	started := make(chan struct{}, 1)
	unblock := make(chan struct{})
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testImageAnswer}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	svc.inlineCommandJobs = false
	svc.downloadImageFn = func(context.Context, string) (*ImageDownloadResult, error) {
		started <- struct{}{}

		<-unblock

		return &ImageDownloadResult{Data: []byte("image"), MIMEType: testMIMEImagePNG}, nil
	}

	defer func() {
		close(unblock)

		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	}()

	done := make(chan struct{})

	go func() {
		defer close(done)

		(imageController{svc}).handleIncomingImageCommand(t.Context(), &IncomingMessage{
			RoomID: captureTestRoomID,
			UserID: captureTestUserID,
		}, "https://example.test/image.png", parse.ParsedCommand{Accepted: true, Kind: parse.CommandAsk, Prompt: "what is this"})
	}()

	select {
	case <-done:
	case <-time.After(200 * time.Millisecond):
		t.Fatal("handleIncomingImageCommand did not return while vision job was still running")
	}

	select {
	case <-started:
	case <-time.After(time.Second):
		t.Fatal("vision job did not start")
	}
}

func TestImageQuestionBlocksSameSessionAskWhileVisionJobRuns(t *testing.T) {
	t.Parallel()

	started := make(chan struct{}, 1)
	unblock := make(chan struct{})
	replier := &stubReplier{}
	gen := &stubGenerator{reply: testImageAnswer}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, gen, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	svc.inlineCommandJobs = false
	svc.downloadImageFn = func(context.Context, string) (*ImageDownloadResult, error) {
		started <- struct{}{}

		<-unblock

		return &ImageDownloadResult{Data: []byte("image"), MIMEType: testMIMEImagePNG}, nil
	}

	defer func() {
		close(unblock)

		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	}()

	(imageController{svc}).handleIncomingImageCommand(t.Context(), &IncomingMessage{
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
	}, "https://example.test/image.png", parse.ParsedCommand{Accepted: true, Kind: parse.CommandAsk, Prompt: "what is this"})

	select {
	case <-started:
	case <-time.After(time.Second):
		t.Fatal("vision job did not start")
	}

	(askCommandController{svc}).handleAskCommand(t.Context(), &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}, parse.ParsedCommand{Prompt: "second"})

	if len(replier.messages) != 1 || replier.messages[0] != testActionAlreadyProcessing {
		t.Fatalf("messages = %#v, want [already_processing]", replier.messages)
	}

	if gen.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0 before image job is unblocked", gen.calls)
	}
}
