package image

import (
	"context"
	"errors"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestHandleIncomingImageSourcesCommand_WithQuestionCommandRunsAnswerBridge(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)
	meta := testImageMeta()

	meta.CanonicalMessageID = "message:attached"

	handled := h.controller().HandleIncomingImageSourcesCommand(t.Context(), meta, URLSources([]string{testImageURL}), parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAsk,
		Prompt:   testPromptDescribeImage,
	})
	if !handled {
		t.Fatal("HandleIncomingImageSourcesCommand() = false, want true")
	}

	call := assertSingleAnswerCall(t, h, testPromptDescribeImage, "image-bytes", "image/jpeg")
	if call.meta.RoomID != captureTestRoomID || call.meta.UserID != captureTestUserID {
		t.Fatalf("answer meta = %#v, want original message meta", call.meta)
	}

	if call.meta.CanonicalMessageID != "message:attached" {
		t.Fatalf("answer canonical identity = %q, want attached message identity", call.meta.CanonicalMessageID)
	}

	if h.metrics.askAccepted != 1 {
		t.Fatalf("askAccepted = %d, want 1", h.metrics.askAccepted)
	}
}

func TestHandleIncomingImageSourcesCommand_WithAskImageCommandRunsAnswerBridge(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	handled := h.controller().HandleIncomingImageSourcesCommand(t.Context(), testImageMeta(), URLSources([]string{testImageURL}), parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAskImage,
		Prompt:   testPromptDescribeImage,
	})
	if !handled {
		t.Fatal("HandleIncomingImageSourcesCommand() = false, want true")
	}

	assertSingleAnswerCall(t, h, testPromptDescribeImage, "image-bytes", "image/jpeg")
}

func TestHandleIncomingReferencedImagesCommand_WithImageCommandRunsAnswerBridge(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)
	meta := testImageMeta()

	meta.CanonicalMessageID = "message:referenced"

	h.downloadResult = &types.ImageDownloadResult{Data: []byte("referenced-image"), MIMEType: "image/jpeg"}

	handled := h.controller().HandleIncomingReferencedImagesCommand(t.Context(), meta, []string{"https://example.test/problem.jpg"}, parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAskImage,
		Prompt:   "이 문제 풀이를 설명해줘",
	}, false)
	if !handled {
		t.Fatal("HandleIncomingReferencedImagesCommand() = false, want true")
	}

	call := assertSingleAnswerCall(t, h, "이 문제 풀이를 설명해줘", "referenced-image", "image/jpeg")
	if call.meta.CanonicalMessageID != "message:referenced" {
		t.Fatalf("answer canonical identity = %q, want referenced message identity", call.meta.CanonicalMessageID)
	}
}

func TestHandleIncomingObservedImageCommand_UsesObservedRootImage(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	h.downloadResult = &types.ImageDownloadResult{Data: []byte("thread-root-image"), MIMEType: testMIMEImagePNG}

	ctrl := h.controller()

	rootMeta := testOpenChatMeta(testImageChatLogID)

	rootSource, err := media.NewURLSource("https://example.test/thread-root.png")
	if err != nil {
		t.Fatalf("NewURLSource() error = %v", err)
	}

	if err := ctrl.RememberObservedSources(t.Context(), rootMeta, []media.ImageSource{rootSource}); err != nil {
		t.Fatalf("RememberObservedSources() error = %v", err)
	}

	askMeta := &types.MessageContext{
		RoomID:             captureTestRoomID,
		UserID:             captureTestUserID,
		ChatLogID:          "ask-chat-log-1",
		ThreadID:           testImageChatLogID,
		ObservedThreadID:   testImageChatLogID,
		ThreadScope:        3,
		CanonicalMessageID: "message:observed",
	}

	handled := ctrl.HandleIncomingObservedImageCommand(t.Context(), askMeta, parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAsk,
		Prompt:   "해당이미지를 분석해줘",
	})
	if !handled {
		t.Fatal("HandleIncomingObservedImageCommand() = false, want true")
	}

	call := assertSingleAnswerCall(t, h, "해당이미지를 분석해줘", "thread-root-image", testMIMEImagePNG)
	if call.meta.CanonicalMessageID != "message:observed" {
		t.Fatalf("answer canonical identity = %q, want observed question identity", call.meta.CanonicalMessageID)
	}

	if h.metrics.askAccepted != 1 {
		t.Fatalf("askAccepted = %d, want 1", h.metrics.askAccepted)
	}
}

func TestHandleIncomingImageSourcesCommand_UsesResolvedActiveSessionMeta(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	h.resolveFn = func(_ context.Context, meta *types.MessageContext) bool {
		meta.ActiveSessionID = "SID-IMAGE"
		meta.SessionOriginThreadID = "thread-active"

		return true
	}

	handled := h.controller().HandleIncomingImageSourcesCommand(t.Context(), testImageMeta(), URLSources([]string{testImageURL}), parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAsk,
		Prompt:   testPromptDescribeImage,
	})
	if !handled {
		t.Fatal("HandleIncomingImageSourcesCommand() = false, want true")
	}

	call := assertSingleAnswerCall(t, h, testPromptDescribeImage, "image-bytes", "image/jpeg")
	if call.meta.ActiveSessionID != "SID-IMAGE" || call.meta.SessionOriginThreadID != "thread-active" {
		t.Fatalf("answer meta = %#v, want resolved active session", call.meta)
	}
}

func TestHandleIncomingImageSourcesCommand_PreservesSenderMetaForAnswerBridge(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)
	meta := testImageMeta()

	meta.SenderName = "홍길동"

	handled := h.controller().HandleIncomingImageSourcesCommand(t.Context(), meta, URLSources([]string{testImageURL}), parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAsk,
		Prompt:   testPromptDescribeImage,
	})
	if !handled {
		t.Fatal("HandleIncomingImageSourcesCommand() = false, want true")
	}

	call := assertSingleAnswerCall(t, h, testPromptDescribeImage, "image-bytes", "image/jpeg")
	if call.meta.SenderName != "홍길동" {
		t.Fatalf("sender name = %q, want %q", call.meta.SenderName, "홍길동")
	}
}

func TestProcessImageQuestion_UnsafePromptSkipsDownload(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	h.guardErr = errGuardBlocked

	h.controller().ProcessImageSources(t.Context(), testImageMeta(), URLSources([]string{testImageURL}), "unsafe prompt")

	assertSingleImageReply(t, h.replies, "safety_blocked")

	if len(h.downloadURLs) != 0 {
		t.Fatalf("downloadURLs = %#v, want empty", h.downloadURLs)
	}

	if calls := h.answer.snapshotCalls(); len(calls) != 0 {
		t.Fatalf("answer calls = %#v, want empty", calls)
	}
}

func TestProcessImageQuestion_DownloadFailureSendsFailureReply(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	h.downloadErr = errors.New("boom")

	h.controller().ProcessImageSources(t.Context(), testImageMeta(), URLSources([]string{testImageURL}), testPromptWhatImage)

	assertSingleImageReply(t, h.replies, "image_download_failed")

	if len(h.downloadFailures) != 1 {
		t.Fatalf("downloadFailures = %#v, want one", h.downloadFailures)
	}

	if calls := h.answer.snapshotCalls(); len(calls) != 0 {
		t.Fatalf("answer calls = %#v, want empty", calls)
	}
}

func TestEnqueueImageQuestion_QueueFullSendsQueueFullMessage(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	h.queueReject = true

	ok := h.controller().EnqueueImageSources(t.Context(), testImageMeta(), URLSources([]string{testImageURL}), testPromptWhatImage)
	if ok {
		t.Fatal("EnqueueImageSources() = true, want false")
	}

	assertSingleImageReply(t, h.replies, "queue_full")

	if h.metrics.askAccepted != 0 {
		t.Fatalf("askAccepted = %d, want 0", h.metrics.askAccepted)
	}
}

func TestEnqueueImageQuestion_UserLockContentionSkipsAnswer(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	h.locks.fail[types.LockScopeAsk] = true

	ok := h.controller().EnqueueImageSources(t.Context(), testImageMeta(), URLSources([]string{testImageURL}), testPromptWhatImage)
	if ok {
		t.Fatal("EnqueueImageSources() = true, want false")
	}

	assertSingleImageReply(t, h.replies, "already_processing")

	if calls := h.answer.snapshotCalls(); len(calls) != 0 {
		t.Fatalf("answer calls = %#v, want empty", calls)
	}
}
