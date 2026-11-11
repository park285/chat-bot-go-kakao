package image

import (
	"bytes"
	"context"
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	firstReferencedImage  = "first"
	secondReferencedImage = "second"
)

func TestProcessImageQuestionsPassesAllImagesInOrder(t *testing.T) {
	h := newImageControllerHarness(t)

	h.downloadFn = func(_ context.Context, imageURL string) (*types.ImageDownloadResult, error) {
		return &types.ImageDownloadResult{Data: []byte(imageURL), MIMEType: testMIMEImagePNG}, nil
	}

	h.controller().ProcessImageSources(t.Context(), testImageMeta(), URLSources([]string{firstReferencedImage, secondReferencedImage}), testPromptWhatImage)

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

	h.downloadFn = func(_ context.Context, imageURL string) (*types.ImageDownloadResult, error) {
		if imageURL == secondReferencedImage {
			return nil, errors.New("download failed")
		}

		return &types.ImageDownloadResult{Data: []byte(firstReferencedImage), MIMEType: testMIMEImagePNG}, nil
	}

	h.controller().ProcessImageSources(t.Context(), testImageMeta(), URLSources([]string{firstReferencedImage, secondReferencedImage}), testPromptWhatImage)

	if len(h.answer.snapshotCalls()) != 0 {
		t.Fatal("answer pipeline ran with a partial image set")
	}

	assertSingleImageReply(t, h.replies, "image_download_failed")
}

func TestProcessImageQuestionsEnforcesCumulativeByteLimit(t *testing.T) {
	h := newImageControllerHarness(t)
	large := bytes.Repeat([]byte("x"), 11<<20)

	h.downloadFn = func(context.Context, string) (*types.ImageDownloadResult, error) {
		return &types.ImageDownloadResult{Data: large, MIMEType: testMIMEImagePNG}, nil
	}

	h.controller().ProcessImageSources(t.Context(), testImageMeta(), URLSources([]string{firstReferencedImage, secondReferencedImage}), testPromptWhatImage)

	if len(h.answer.snapshotCalls()) != 0 {
		t.Fatal("answer pipeline ran above the cumulative byte limit")
	}

	assertSingleImageReply(t, h.replies, "image_download_failed")
}

func TestProcessImageQuestionsSharesPhaseDeadlineAndShrinksReadLimit(t *testing.T) {
	h := newImageControllerHarness(t)

	var (
		deadlines        []time.Time
		remainingBudgets []time.Duration
		byteLimits       []int
	)

	h.downloadFn = func(ctx context.Context, imageURL string) (*types.ImageDownloadResult, error) {
		deadline, ok := ctx.Deadline()
		if !ok {
			t.Fatal("image download context has no cumulative deadline")
		}

		deadlines = append(deadlines, deadline)
		remainingBudgets = append(remainingBudgets, time.Until(deadline))
		byteLimits = append(byteLimits, imageDownloadByteLimit(ctx))

		return &types.ImageDownloadResult{Data: []byte(imageURL), MIMEType: testMIMEImagePNG}, nil
	}

	h.controller().ProcessImageSources(t.Context(), testImageMeta(), URLSources([]string{firstReferencedImage, secondReferencedImage}), testPromptWhatImage)

	if len(deadlines) != 2 || !deadlines[0].Equal(deadlines[1]) {
		t.Fatalf("download deadlines = %#v, want one shared phase deadline", deadlines)
	}

	for _, remaining := range remainingBudgets {
		if remaining <= 0 || remaining > 30*time.Second {
			t.Fatalf("download phase budget = %v, want (0, 30s]", remaining)
		}
	}

	wantLimits := []int{media.MaxImageBytes, media.MaxImageBytes - len(firstReferencedImage)}
	if len(byteLimits) != len(wantLimits) || byteLimits[0] != wantLimits[0] || byteLimits[1] != wantLimits[1] {
		t.Fatalf("download byte limits = %#v, want %#v", byteLimits, wantLimits)
	}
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

func TestMultipleReferencedImagesPreserveUserGates(t *testing.T) {
	t.Parallel()

	for _, tt := range []struct {
		name        string
		userID      string
		wantBanned  int
		wantIgnored int
	}{
		{name: "banned user", userID: testBannedUser, wantBanned: 1},
		{name: "missing user", wantIgnored: 1},
	} {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			h := newImageControllerHarness(t)
			meta := testImageMeta()

			meta.UserID = tt.userID

			handled := h.controller().HandleIncomingReferencedImagesCommand(
				t.Context(),
				meta,
				[]string{firstReferencedImage, secondReferencedImage},
				parse.ParseCommand("!그림 배경 변경"),
				false,
			)
			if !handled {
				t.Fatal("multi-image draw was not consumed")
			}

			if h.rejectedCommands != tt.wantBanned || h.ignoredCommands != tt.wantIgnored || len(h.replies) != 0 {
				t.Fatalf(
					"gates = (banned=%d ignored=%d replies=%d), want (%d %d 0)",
					h.rejectedCommands,
					h.ignoredCommands,
					len(h.replies),
					tt.wantBanned,
					tt.wantIgnored,
				)
			}
		})
	}
}
