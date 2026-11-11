package bot

import (
	"context"
	"log/slog"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestServiceDisabledDrawHasNoExecutorOrAdmission(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	opts := Options{
		MarkdownReplier: &stubMarkdownReplier{},
		AnswerRenderer:  identityAnswerRenderer,
		ImageCreator:    failingQuotaDrawCreator{},
		ImageReplier:    quotaDrawImageReplier{},
	}
	applyTestWorkerOptions(&opts)
	applyTestStateStores(t, &opts)
	applyStructuredOutputTestOptions(t, &opts)

	opts.DrawEnabled = false
	opts.DrawJobTimeout = 0
	opts.DrawMaxQueueAge = 0
	opts.DrawCleanupTimeout = 0

	svc, err := NewService(&stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier,
		allowGuard{}, testMessages(t), testPrompts(t), nil, &opts, slog.New(slog.DiscardHandler))
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() {
		ctx, cancel := context.WithTimeout(context.WithoutCancel(t.Context()), time.Second)
		defer cancel()

		if err := svc.CloseContext(ctx); err != nil {
			t.Error(err)
		}
	})

	if svc.drawPool != nil || svc.imageCreator != nil {
		t.Fatal("disabled draw constructed executor or image admission")
	}

	if _, present := svc.WorkerPoolSnapshots()["draw"]; present {
		t.Fatal("disabled draw has a running pool snapshot")
	}

	controller := newDrawPackageController(svc)
	meta := &types.MessageContext{RoomID: "room", UserID: "user", CanonicalMessageID: "disabled-draw"}
	controller.HandleDrawImageCommand(t.Context(), meta, parse.ParsedCommand{
		Accepted: true, Kind: parse.CommandDrawImage, Prompt: "cat",
	})
	controller.HandleIncomingDrawImageEditBlob(t.Context(), meta, "edit cat",
		func(context.Context) (types.ImageDownloadResult, error) {
			t.Fatal("disabled draw loaded an input image")

			return types.ImageDownloadResult{}, nil
		})

	if len(replier.messages) != 2 {
		t.Fatalf("unavailable replies=%v, want two", replier.messages)
	}

	for _, message := range replier.messages {
		if message != svc.messages.Get("bot.draw.unavailable") {
			t.Fatalf("disabled draw reply=%q, want unavailable", message)
		}
	}
}
