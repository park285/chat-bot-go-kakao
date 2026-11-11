package image

import (
	"context"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestHandleIncomingImageSourcesCommandReturnsWhileVisionJobRuns(t *testing.T) {
	t.Parallel()

	started := make(chan struct{}, 1)
	unblock := make(chan struct{})
	h := newImageControllerHarness(t)

	h.inlineJobs = false
	h.downloadFn = func(_ context.Context, _ string) (*types.ImageDownloadResult, error) {
		started <- struct{}{}

		<-unblock

		return &types.ImageDownloadResult{Data: []byte("image"), MIMEType: testMIMEImagePNG}, nil
	}

	t.Cleanup(func() {
		close(unblock)
		h.waitForJobs(t)
	})

	done := make(chan struct{})

	go func() {
		defer close(done)

		h.controller().HandleIncomingImageSourcesCommand(t.Context(), testImageMeta(), URLSources([]string{"https://example.test/image.png"}), parse.ParsedCommand{
			Accepted: true,
			Kind:     parse.CommandAsk,
			Prompt:   "what is this",
		})
	}()

	select {
	case <-done:
	case <-time.After(200 * time.Millisecond):
		t.Fatal("HandleIncomingImageSourcesCommand did not return while vision job was still running")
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
	h := newImageControllerHarness(t)

	h.inlineJobs = false
	h.downloadFn = func(_ context.Context, _ string) (*types.ImageDownloadResult, error) {
		started <- struct{}{}

		<-unblock

		return &types.ImageDownloadResult{Data: []byte("image"), MIMEType: testMIMEImagePNG}, nil
	}

	t.Cleanup(func() {
		close(unblock)
		h.waitForJobs(t)
	})

	ok := h.controller().HandleIncomingImageSourcesCommand(t.Context(), testImageMeta(), URLSources([]string{"https://example.test/image.png"}), parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAsk,
		Prompt:   "what is this",
	})
	if !ok {
		t.Fatal("HandleIncomingImageSourcesCommand() = false, want true")
	}

	select {
	case <-started:
	case <-time.After(time.Second):
		t.Fatal("vision job did not start")
	}

	second := h.controller().EnqueueImageSources(t.Context(), testImageMeta(), URLSources([]string{"https://example.test/second.png"}), "second")
	if second {
		t.Fatal("second EnqueueImageSources() = true, want false while first image job holds locks")
	}

	assertSingleImageReply(t, h.replies, "already_processing")

	if calls := h.answer.snapshotCalls(); len(calls) != 0 {
		t.Fatalf("answer calls = %#v, want none before image job is unblocked", calls)
	}
}
