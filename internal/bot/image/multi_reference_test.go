package image

import (
	"bytes"
	"context"
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

const (
	firstReferencedImage  = "first"
	secondReferencedImage = "second"
)

func TestProcessImageQuestionsPassesAllImagesInOrder(t *testing.T) {
	h := newImageControllerHarness(t)

	h.downloadFn = func(_ context.Context, imageURL string) (*ImageDownloadResult, error) {
		return &ImageDownloadResult{Data: []byte(imageURL), MIMEType: testMIMEImagePNG}, nil
	}

	h.controller().ProcessImageQuestions(t.Context(), testImageMeta(), []string{firstReferencedImage, secondReferencedImage}, testPromptWhatImage)

	calls := h.answer.snapshotCalls()
	if len(calls) != 1 || len(calls[0].images) != 2 {
		t.Fatalf("answer calls = %#v", calls)
	}

	if string(calls[0].images[0].Data) != firstReferencedImage || string(calls[0].images[1].Data) != secondReferencedImage {
		t.Fatalf("ordered images = %#v", calls[0].images)
	}
}

func TestProcessImageQuestionsFailsClosedOnPartialDownload(t *testing.T) {
	h := newImageControllerHarness(t)

	h.downloadFn = func(_ context.Context, imageURL string) (*ImageDownloadResult, error) {
		if imageURL == secondReferencedImage {
			return nil, errors.New("download failed")
		}

		return &ImageDownloadResult{Data: []byte(firstReferencedImage), MIMEType: testMIMEImagePNG}, nil
	}

	h.controller().ProcessImageQuestions(t.Context(), testImageMeta(), []string{firstReferencedImage, secondReferencedImage}, testPromptWhatImage)

	if len(h.answer.snapshotCalls()) != 0 {
		t.Fatal("answer pipeline ran with a partial image set")
	}

	assertSingleImageReply(t, h.replies, "image_download_failed")
}

func TestProcessImageQuestionsEnforcesCumulativeByteLimit(t *testing.T) {
	h := newImageControllerHarness(t)
	large := bytes.Repeat([]byte("x"), 11<<20)

	h.downloadFn = func(context.Context, string) (*ImageDownloadResult, error) {
		return &ImageDownloadResult{Data: large, MIMEType: testMIMEImagePNG}, nil
	}

	h.controller().ProcessImageQuestions(t.Context(), testImageMeta(), []string{firstReferencedImage, secondReferencedImage}, testPromptWhatImage)

	if len(h.answer.snapshotCalls()) != 0 {
		t.Fatal("answer pipeline ran above the cumulative byte limit")
	}

	assertSingleImageReply(t, h.replies, "image_download_failed")
}

func TestMultipleReferencedImagesRejectDrawWithoutChoosingFirst(t *testing.T) {
	h := newImageControllerHarness(t)
	parsed := parse.ParseCommand("!그림 배경 변경")

	if !h.controller().HandleIncomingReferencedImagesCommand(t.Context(), testImageMeta(), []string{firstReferencedImage, secondReferencedImage}, parsed, false) {
		t.Fatal("multi-image draw was not handled")
	}

	assertSingleImageReply(t, h.replies, "multiple_references_unsupported")

	if len(h.draw.editCalls) != 0 || len(h.draw.threadReferenceCalls) != 0 {
		t.Fatalf("draw calls = %#v / %#v", h.draw.editCalls, h.draw.threadReferenceCalls)
	}
}
