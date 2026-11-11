package image

import (
	"context"
	"errors"
	"fmt"
	"net/http"
	"net/url"
	"strings"
	"testing"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/park285/iris-client-go/v5/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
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
}

func TestHandleAskImageCommand_CoordinationKeyUnavailableShowsUsageOnly(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	h.controller().HandleAskImageCommand(t.Context(), &types.MessageContext{UserID: captureTestUserID}, parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAskImage,
		Prompt:   testPromptWhatImage,
	})

	assertSingleImageReply(t, h.replies, "image_usage")

	if entries := logEntries(t, &h.logs); len(entries) != 0 {
		t.Fatalf("log entries = %#v, want empty", entries)
	}
}

func TestHandleIncomingImageSourcesCommand_WithoutAcceptedCommandReturnsFalse(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)
	meta := testImageMeta()

	handled := h.controller().HandleIncomingImageSourcesCommand(t.Context(), meta, URLSources([]string{testImageURL}), parse.ParsedCommand{})
	if handled {
		t.Fatal("HandleIncomingImageSourcesCommand() handled unaccepted command, want false")
	}

	assertNoImageReplies(t, h.replies)

	if calls := h.answer.snapshotCalls(); len(calls) != 0 {
		t.Fatalf("answer calls = %#v, want empty", calls)
	}
}

func TestHandleIncomingImageSourcesCommand_WithoutPromptReturnsFalse(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	handled := h.controller().HandleIncomingImageSourcesCommand(t.Context(), testImageMeta(), URLSources([]string{testImageURL}), parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAskImage,
	})
	if handled {
		t.Fatal("HandleIncomingImageSourcesCommand() handled empty prompt, want false")
	}

	assertNoImageReplies(t, h.replies)

	if h.metrics.askAccepted != 0 {
		t.Fatalf("askAccepted = %d, want 0", h.metrics.askAccepted)
	}
}

func TestHandleIncomingImageSourcesCommand_DrawCommandUsesUploadedImage(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)
	meta := testImageMeta()

	handled := h.controller().HandleIncomingImageSourcesCommand(t.Context(), meta, URLSources([]string{testImageURL}), parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandDrawImage,
		Prompt:   "귀여운 고양이",
	})
	if !handled {
		t.Fatal("HandleIncomingImageSourcesCommand() = false, want true")
	}

	if len(h.draw.editCalls) != 1 {
		t.Fatalf("draw edit calls = %#v, want exactly one", h.draw.editCalls)
	}

	call := h.draw.editCalls[0]
	if call.imageURL != testImageURL || call.prompt != "귀여운 고양이" || !call.observeAccepted {
		t.Fatalf("draw edit call = %#v, want uploaded image command", call)
	}

	if h.metrics.askAccepted != 0 {
		t.Fatalf("askAccepted=%d, want no vision path", h.metrics.askAccepted)
	}
}

func TestHandleIncomingReferencedImagesCommand_DrawCommandUsesReferencedImage(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	handled := h.controller().HandleIncomingReferencedImagesCommand(t.Context(), testImageMeta(), []string{"https://example.test/problem.jpg"}, parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandDrawImage,
		Prompt:   "이 공지를 한국어로 번역해줘",
	}, false)
	if !handled {
		t.Fatal("HandleIncomingReferencedImagesCommand() = false, want true")
	}

	if len(h.draw.editCalls) != 1 {
		t.Fatalf("draw edit calls = %#v, want exactly one", h.draw.editCalls)
	}

	call := h.draw.editCalls[0]
	if call.imageURL != "https://example.test/problem.jpg" || call.prompt != "이 공지를 한국어로 번역해줘" || !call.observeAccepted {
		t.Fatalf("draw edit call = %#v, want referenced image command", call)
	}
}

func TestHandleUnavailableReferencedImageCommand(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)
	meta := testImageMeta()

	meta.ThreadScope = 3

	handled := h.controller().HandleUnavailableReferencedImageCommand(
		t.Context(),
		meta,
		webhook.MessageTypeReply,
		false,
		parse.ParsedCommand{Accepted: true, Kind: parse.CommandDrawImage, Prompt: "upscale"},
	)
	if !handled {
		t.Fatal("HandleUnavailableReferencedImageCommand() = false, want true")
	}

	assertSingleImageReply(t, h.replies, "reference_unavailable")

	if len(h.draw.editCalls) != 0 || len(h.draw.drawCommandCalls) != 0 {
		t.Fatalf("draw calls = (edit=%d, command=%d), want zero", len(h.draw.editCalls), len(h.draw.drawCommandCalls))
	}

	entries := logEntries(t, &h.logs)
	if len(entries) != 1 {
		t.Fatalf("log count = %d, want 1", len(entries))
	}

	entry := entries[0]
	if entry["msg"] != "referenced_image_unavailable" ||
		entry["room"] != meta.RoomID ||
		entry["user_id"] != privacylog.Ref(meta.UserID) ||
		entry["type"] != webhook.MessageTypeReply ||
		entry["thread_scope"] != float64(3) ||
		entry["attachment_present"] != false {
		t.Fatal("referenced_image_unavailable log did not contain the expected redacted metadata")
	}

	for _, forbidden := range []string{"attachment", "image_url", "message", "url"} {
		if _, exists := entry[forbidden]; exists {
			t.Fatalf("referenced_image_unavailable log contains forbidden field %q", forbidden)
		}
	}
}

func TestHandleUnavailableReferencedImageCommandPreservesUserGates(t *testing.T) {
	t.Parallel()

	t.Run("banned user", func(t *testing.T) {
		t.Parallel()

		h := newImageControllerHarness(t)
		meta := testImageMeta()

		meta.UserID = testBannedUser

		if !h.controller().HandleUnavailableReferencedImageCommand(
			t.Context(), meta, webhook.MessageTypeReply, false,
			parse.ParsedCommand{Accepted: true, Kind: parse.CommandDrawImage, Prompt: "upscale"},
		) {
			t.Fatal("banned unavailable reference command was not consumed")
		}

		if h.rejectedCommands != 1 || len(h.replies) != 0 {
			t.Fatalf("banned gate = (rejected=%d, replies=%d), want (1,0)", h.rejectedCommands, len(h.replies))
		}
	})

	t.Run("missing user", func(t *testing.T) {
		t.Parallel()

		h := newImageControllerHarness(t)
		meta := testImageMeta()

		meta.UserID = ""

		if !h.controller().HandleUnavailableReferencedImageCommand(
			t.Context(), meta, webhook.MessageTypeReply, true,
			parse.ParsedCommand{Accepted: true, Kind: parse.CommandDrawImage, Prompt: "upscale"},
		) {
			t.Fatal("missing-user unavailable reference command was not consumed")
		}

		if h.ignoredCommands != 1 || len(h.replies) != 0 {
			t.Fatalf("missing-user gate = (ignored=%d, replies=%d), want (1,0)", h.ignoredCommands, len(h.replies))
		}
	})
}

func TestLogImageDownloadFailureRedactsURLAndErrorDetails(t *testing.T) {
	t.Parallel()

	const sensitiveMarker = "signed-query-token-fragment"

	h := newImageControllerHarness(t)

	h.controller().LogImageDownloadFailure(
		captureTestUserID,
		errors.New("download failed: https://cdn.invalid/image?token="+sensitiveMarker),
		"https://cdn.invalid/image?token="+sensitiveMarker,
	)

	if strings.Contains(h.logs.String(), sensitiveMarker) {
		t.Fatal("image download failure log leaked URL or error details")
	}

	entries := logEntries(t, &h.logs)
	if len(entries) != 1 || entries[0]["msg"] != "image_download_failed" || entries[0]["user_id"] != privacylog.Ref(captureTestUserID) ||
		entries[0]["source_kind"] != imageDownloadSourceURL || entries[0]["reason"] != imageDownloadFailureUnknown {
		t.Fatal("image download failure log did not retain its redacted event metadata")
	}
}

func TestLogImageDownloadFailureClassifiesBoundedReasons(t *testing.T) {
	t.Parallel()

	testImageDownloadFailureLog(
		t, "invalid URL source", "https://cdn.invalid/image?token=secret",
		&url.Error{Op: "Get", URL: "https://cdn.invalid/image?token=secret", Err: ErrImageDownloadRedirect},
		imageDownloadSourceURL, imageDownloadFailureInvalid,
	)
	testImageDownloadFailureLog(t, "Iris client error", "",
		&iris.HTTPError{StatusCode: http.StatusNotFound, URL: "/media?token=secret", Body: "secret"},
		imageDownloadSourceIrisMedia, imageDownloadFailureIris4xx)
	testImageDownloadFailureLog(t, "Iris server error", "",
		&iris.HTTPError{StatusCode: http.StatusBadGateway, URL: "/media?token=secret", Body: "secret"},
		imageDownloadSourceIrisMedia, imageDownloadFailureIris5xx)
	testImageDownloadFailureLog(t, "transport", "", iris.ErrTransport,
		imageDownloadSourceIrisMedia, imageDownloadFailureTransport)
	testImageDownloadFailureLog(t, "timeout", "", context.DeadlineExceeded,
		imageDownloadSourceIrisMedia, imageDownloadFailureTimeout)
	testImageDownloadFailureLog(t, "format", "", media.ErrMediaFormat,
		imageDownloadSourceIrisMedia, imageDownloadFailureFormat)
	testImageDownloadFailureLog(t, "integrity", "", media.ErrMediaIntegrity,
		imageDownloadSourceIrisMedia, imageDownloadFailureIntegrity)
	testImageDownloadFailureLog(t, "size", "", media.ErrMediaTooLarge,
		imageDownloadSourceIrisMedia, imageDownloadFailureSize)
	testImageDownloadFailureLog(t, "incomplete", "", media.ErrMediaIncomplete,
		imageDownloadSourceIrisMedia, imageDownloadFailureIncomplete)
	testImageDownloadFailureLog(t, "unknown", "", errors.New("unclassified secret detail"),
		imageDownloadSourceIrisMedia, imageDownloadFailureUnknown)
}

func testImageDownloadFailureLog(
	t *testing.T,
	name string,
	imageURL string,
	err error,
	wantSource string,
	wantReason string,
) {
	t.Helper()
	t.Run(name, func(t *testing.T) {
		t.Parallel()

		h := newImageControllerHarness(t)
		h.controller().LogImageDownloadFailure(
			captureTestUserID,
			fmt.Errorf("wrapped failure: %w", err),
			imageURL,
		)

		entries := logEntries(t, &h.logs)
		if len(entries) != 1 || entries[0]["source_kind"] != wantSource || entries[0]["reason"] != wantReason {
			t.Fatalf("failure metadata = %#v, want source=%q reason=%q", entries, wantSource, wantReason)
		}

		logs := h.logs.String()
		if strings.Contains(logs, "secret") || strings.Contains(logs, err.Error()) {
			t.Fatal("image download failure log leaked URL or error details")
		}
	})
}

func TestHandleIncomingImageSourcesCommand_BannedUserIgnored(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)
	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: testBannedUser}

	handled := h.controller().HandleIncomingImageSourcesCommand(t.Context(), meta, URLSources([]string{testImageURL}), parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAsk,
		Prompt:   testPromptDescribeImage,
	})
	if !handled {
		t.Fatal("HandleIncomingImageSourcesCommand() = false, want true for consumed banned command")
	}

	if h.rejectedCommands != 1 {
		t.Fatalf("rejectedCommands = %d, want 1", h.rejectedCommands)
	}

	if h.metrics.askAccepted != 0 || len(h.answer.snapshotCalls()) != 0 || len(h.replies) != 0 {
		t.Fatalf("askAccepted=%d answer=%#v replies=%#v, want ignored", h.metrics.askAccepted, h.answer.snapshotCalls(), h.replies)
	}
}

func TestHandleIncomingImageSourcesCommand_UserIDRequired(t *testing.T) {
	t.Parallel()

	h := newImageControllerHarness(t)

	handled := h.controller().HandleIncomingImageSourcesCommand(t.Context(), &types.MessageContext{RoomID: captureTestRoomID}, URLSources([]string{testImageURL}), parse.ParsedCommand{
		Accepted: true,
		Kind:     parse.CommandAsk,
		Prompt:   testPromptDescribeImage,
	})
	if !handled {
		t.Fatal("HandleIncomingImageSourcesCommand() = false, want true for consumed invalid command")
	}

	if h.ignoredCommands != 1 {
		t.Fatalf("ignoredCommands = %d, want 1", h.ignoredCommands)
	}

	assertNoImageReplies(t, h.replies)
}
