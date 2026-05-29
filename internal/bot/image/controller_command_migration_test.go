package image

import (
	"testing"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestHandleAskImageCommand_WithoutAttachedImageShowsUsage(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)
	meta := testImageMeta()

	h.controller().HandleAskImageCommand(t.Context(), meta, parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAskImage,
		Prompt:   testPromptWhatImage,
	})

	assertSingleImageReply(t, h.replies, "image_usage")

	if h.metrics.askAccepted != 0 {
		t.Fatalf("askAccepted = %d, want 0", h.metrics.askAccepted)
	}

	if pending, ok, err := h.pending.Take(t.Context(), meta); err != nil {
		t.Fatalf("pending.Take() error = %v", err)
	} else if ok || pending != nil {
		t.Fatalf("pending = %#v ok = %v, want no pending image question", pending, ok)
	}
}

func TestHandleAskImageCommand_CoordinationKeyUnavailableShowsUsageOnly(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	h.controller().HandleAskImageCommand(t.Context(), &MessageMeta{UserID: captureTestUserID}, parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAskImage,
		Prompt:   testPromptWhatImage,
	})

	assertSingleImageReply(t, h.replies, "image_usage")

	if entries := logEntries(t, &h.logs); len(entries) != 0 {
		t.Fatalf("log entries = %#v, want empty", entries)
	}
}

func TestHandleAskImageCommand_CrossServicePendingDisabled(t *testing.T) {
	t.Parallel()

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

	h := newImageControllerHarness(t)

	h.pending = NewValkeyPendingStore(client, PendingTTL, nil)

	meta := testImageMeta()

	h.controller().HandleAskImageCommand(t.Context(), meta, parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAskImage,
		Prompt:   testPromptWhatImage,
	})

	assertSingleImageReply(t, h.replies, "image_usage")

	if pending, ok, err := h.pending.Take(t.Context(), meta); err != nil {
		t.Fatalf("pending.Take() error = %v", err)
	} else if ok || pending != nil {
		t.Fatalf("pending = %#v ok = %v, want no cross-service pending record", pending, ok)
	}
}

func TestHandleIncomingImageCommand_WithoutAcceptedCommandPreservesPending(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)
	meta := testImageMeta()

	mustStorePendingImage(t, h, testPromptWhatImage, meta)

	handled := h.controller().HandleIncomingImageCommand(t.Context(), meta, "https://example.test/image.jpg", parse.ParsedCommand{})
	if handled {
		t.Fatal("HandleIncomingImageCommand() handled unaccepted command, want false")
	}

	assertNoImageReplies(t, h.replies)

	if calls := h.answer.snapshotCalls(); len(calls) != 0 {
		t.Fatalf("answer calls = %#v, want empty", calls)
	}

	pending, ok, err := h.pending.Take(t.Context(), meta)
	if err != nil {
		t.Fatalf("pending.Take() error = %v", err)
	}

	if !ok || pending == nil || pending.Prompt != testPromptWhatImage {
		t.Fatalf("pending = %#v ok = %v, want original pending image question", pending, ok)
	}
}

func TestHandleIncomingImageCommand_WithoutPromptReturnsFalse(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	handled := h.controller().HandleIncomingImageCommand(t.Context(), testImageMeta(), "https://example.test/image.jpg", parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAskImage,
	})
	if handled {
		t.Fatal("HandleIncomingImageCommand() handled empty prompt, want false")
	}

	assertNoImageReplies(t, h.replies)

	if h.metrics.askAccepted != 0 {
		t.Fatalf("askAccepted = %d, want 0", h.metrics.askAccepted)
	}
}

func TestHandleIncomingImageCommand_DrawCommandUsesUploadedImage(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)
	meta := testImageMeta()

	handled := h.controller().HandleIncomingImageCommand(t.Context(), meta, "https://example.test/image.jpg", parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandDrawImage,
		Prompt:   "귀여운 고양이",
	})
	if !handled {
		t.Fatal("HandleIncomingImageCommand() = false, want true")
	}

	if len(h.draw.editCalls) != 1 {
		t.Fatalf("draw edit calls = %#v, want exactly one", h.draw.editCalls)
	}

	call := h.draw.editCalls[0]
	if call.imageURL != "https://example.test/image.jpg" || call.prompt != "귀여운 고양이" || !call.observeAccepted {
		t.Fatalf("draw edit call = %#v, want uploaded image command", call)
	}

	if h.sessions.loadCalls != 0 || h.metrics.askAccepted != 0 {
		t.Fatalf("session loads=%d askAccepted=%d, want no vision path", h.sessions.loadCalls, h.metrics.askAccepted)
	}
}

func TestHandleIncomingReferencedImageCommand_DrawCommandUsesReferencedImage(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	handled := h.controller().HandleIncomingReferencedImageCommand(t.Context(), testImageMeta(), "https://example.test/problem.jpg", parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandDrawImage,
		Prompt:   "이 공지를 한국어로 번역해줘",
	})
	if !handled {
		t.Fatal("HandleIncomingReferencedImageCommand() = false, want true")
	}

	if len(h.draw.editCalls) != 1 {
		t.Fatalf("draw edit calls = %#v, want exactly one", h.draw.editCalls)
	}

	call := h.draw.editCalls[0]
	if call.imageURL != "https://example.test/problem.jpg" || call.prompt != "이 공지를 한국어로 번역해줘" || !call.observeAccepted {
		t.Fatalf("draw edit call = %#v, want referenced image command", call)
	}
}

func TestHandleIncomingImageCommand_BannedUserIgnored(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)
	meta := &MessageMeta{RoomID: captureTestRoomID, UserID: testBannedUser}

	handled := h.controller().HandleIncomingImageCommand(t.Context(), meta, "https://example.test/image.jpg", parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAsk,
		Prompt:   testPromptDescribeImage,
	})
	if !handled {
		t.Fatal("HandleIncomingImageCommand() = false, want true for consumed banned command")
	}

	if h.rejectedCommands != 1 {
		t.Fatalf("rejectedCommands = %d, want 1", h.rejectedCommands)
	}

	if h.metrics.askAccepted != 0 || len(h.answer.snapshotCalls()) != 0 || len(h.replies) != 0 {
		t.Fatalf("askAccepted=%d answer=%#v replies=%#v, want ignored", h.metrics.askAccepted, h.answer.snapshotCalls(), h.replies)
	}
}

func TestHandleIncomingImageCommand_UserIDRequired(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	handled := h.controller().HandleIncomingImageCommand(t.Context(), &MessageMeta{RoomID: captureTestRoomID}, "https://example.test/image.jpg", parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAsk,
		Prompt:   testPromptDescribeImage,
	})
	if !handled {
		t.Fatal("HandleIncomingImageCommand() = false, want true for consumed invalid command")
	}

	if h.ignoredCommands != 1 {
		t.Fatalf("ignoredCommands = %d, want 1", h.ignoredCommands)
	}

	assertNoImageReplies(t, h.replies)
}
