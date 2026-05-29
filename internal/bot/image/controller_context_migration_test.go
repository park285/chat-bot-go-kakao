package image

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func TestHandleIncomingImage_CoordinationKeyUnavailableLogsFailure(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	h.controller().HandleIncomingImage(t.Context(), &MessageMeta{UserID: captureTestUserID}, "https://example.test/image.jpg", false)

	assertSingleImageReply(t, h.replies, "generation_failed")

	entries := logEntries(t, &h.logs)
	if len(entries) != 1 {
		t.Fatalf("len(entries) = %d, want 1", len(entries))
	}

	entry := entries[0]
	if entry["msg"] != "pending_image_take_key_unavailable" {
		t.Fatalf("msg = %#v", entry["msg"])
	}

	if entry["user_id"] != captureTestUserID || entry["room"] != "" || entry["thread_id"] != "" {
		t.Fatalf("entry = %#v", entry)
	}
}

func TestHandleIncomingImage_WithoutPendingSkipsContextFallbackWithoutThread(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	h.controller().HandleIncomingImage(t.Context(), testImageMeta(), "https://example.test/image.jpg", false)

	assertNoImageReplies(t, h.replies)

	if calls := h.answer.snapshotCalls(); len(calls) != 0 {
		t.Fatalf("answer calls = %#v, want empty", calls)
	}

	if h.sessions.loadCalls != 0 {
		t.Fatalf("session load calls = %d, want 0", h.sessions.loadCalls)
	}
}

func TestHandleIncomingImage_WithoutPendingSkipsContextFallbackWithNonImageCommandText(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)
	meta := testImageMeta()

	meta.ThreadID = testImageChatLogID
	meta.ObservedThreadID = testImageChatLogID

	h.controller().HandleIncomingImage(t.Context(), meta, "https://example.test/image.jpg", true)

	assertNoImageReplies(t, h.replies)

	if h.sessions.loadCalls != 0 {
		t.Fatalf("session load calls = %d, want 0", h.sessions.loadCalls)
	}

	if !strings.Contains(h.logs.String(), "non_image_command_text") {
		t.Fatalf("logs = %s, want non_image_command_text skip reason", h.logs.String())
	}
}

func TestHandleIncomingImage_WithoutPendingSkipsContextFallbackWithoutPriorUserQuestion(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	h.sessions.session = session.Session{Turns: []session.Turn{{Role: "assistant", Content: "이미지를 보내주세요."}}}

	meta := testImageMeta()

	meta.ThreadID = testImageChatLogID
	meta.ObservedThreadID = testImageChatLogID

	h.controller().HandleIncomingImage(t.Context(), meta, "https://example.test/image.jpg", false)

	assertNoImageReplies(t, h.replies)

	if calls := h.answer.snapshotCalls(); len(calls) != 0 {
		t.Fatalf("answer calls = %#v, want empty", calls)
	}

	if h.sessions.loadCalls != 1 {
		t.Fatalf("session load calls = %d, want 1", h.sessions.loadCalls)
	}
}

func TestHandleIncomingImage_WithPriorUserQuestionUsesContextualPrompt(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	h.sessions.session = testPromptSession()

	meta := testImageMeta()

	meta.ThreadID = testImageChatLogID
	meta.ObservedThreadID = testImageChatLogID

	h.controller().HandleIncomingImage(t.Context(), meta, "https://example.test/image.jpg", false)

	assertSingleAnswerCall(t, h, contextualImagePrompt, "image-bytes", "image/jpeg")

	if h.metrics.askAccepted != 1 {
		t.Fatalf("askAccepted = %d, want 1", h.metrics.askAccepted)
	}

	if h.sessions.loadThread != testImageChatLogID || h.sessions.loadUser != captureTestUserID {
		t.Fatalf("session load = room:%q thread:%q user:%q", h.sessions.loadRoom, h.sessions.loadThread, h.sessions.loadUser)
	}
}

func TestHandleIncomingImage_ConsumesPendingQuestion(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)
	meta := testImageMeta()
	mustStorePendingImage(t, h, testPromptWhatImage, meta)

	h.controller().HandleIncomingImage(t.Context(), meta, "https://example.test/image.jpg", false)

	assertSingleAnswerCall(t, h, testPromptWhatImage, "image-bytes", "image/jpeg")

	if pending, ok, err := h.pending.Take(t.Context(), meta); err != nil {
		t.Fatalf("pending.Take() error = %v", err)
	} else if ok || pending != nil {
		t.Fatalf("pending = %#v ok = %v, want consumed pending", pending, ok)
	}
}

func TestHandleIncomingImage_ConsumesPendingDrawEditWithOriginalMeta(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)
	commandMeta := testOpenChatMeta(testAnchorID)

	if err := h.pending.StoreWithKind(t.Context(), "더 선명하게", parse.CommandDrawImageEdit, commandMeta); err != nil {
		t.Fatalf("StoreWithKind() error = %v", err)
	}

	imageMeta := testOpenChatThreadMeta("image-log-1", testAnchorID)

	h.controller().HandleIncomingImage(t.Context(), imageMeta, "https://example.test/image.jpg", false)

	if len(h.draw.editCalls) != 1 {
		t.Fatalf("draw edit calls = %#v, want exactly one", h.draw.editCalls)
	}

	call := h.draw.editCalls[0]
	if call.prompt != "더 선명하게" || call.imageURL != "https://example.test/image.jpg" || call.observeAccepted {
		t.Fatalf("draw edit call = %#v, want pending draw edit consumption", call)
	}

	if call.meta.ChatLogID != testAnchorID || call.meta.ThreadID != "" {
		t.Fatalf("draw meta = %#v, want original pending command meta", call.meta)
	}
}

func TestHandleIncomingImageCommand_DoesNotTakeOpenChatRootAnchorPendingWithoutCommand(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)
	commandMeta := &MessageMeta{
		RoomID:      captureTestRoomID,
		UserID:      captureTestUserID,
		ChatLogID:   testAnchorID,
		ThreadID:    testAnchorID,
		ThreadScope: 2,
		RoomType:    "OD",
		RoomLinkID:  testOpenChatID,
	}
	mustStorePendingImage(t, h, testPromptWhatImage, commandMeta)

	imageMeta := testOpenChatThreadMeta("image-log-1", testAnchorID)
	handled := h.controller().HandleIncomingImageCommand(t.Context(), imageMeta, "https://example.test/image.jpg", parse.ParsedCommand{})

	if handled {
		t.Fatal("HandleIncomingImageCommand() = true, want false")
	}

	pending, ok, err := h.pending.Take(t.Context(), commandMeta)
	if err != nil {
		t.Fatalf("pending.Take() error = %v", err)
	}

	if !ok || pending == nil || pending.Prompt != testPromptWhatImage {
		t.Fatalf("pending = %#v ok = %v, want original anchor pending", pending, ok)
	}
}
