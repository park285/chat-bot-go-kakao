package bot

import (
	"bytes"
	"context"
	"errors"
	"fmt"
	"path/filepath"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	botimage "github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/questionhelp"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type statusImageReplier struct {
	commands   []draw.ImageReplyCommand
	batchCalls int
	failAt     int
	err        error
}

type singleStatusImageReplier struct {
	commands []draw.ImageReplyCommand
}

func (r *singleStatusImageReplier) SendImageReply(_ context.Context, command draw.ImageReplyCommand) error {
	r.commands = append(r.commands, command)

	return nil
}

func (r *statusImageReplier) SendImageReply(_ context.Context, command draw.ImageReplyCommand) error {
	r.commands = append(r.commands, command)

	if r.failAt > 0 && len(r.commands) == r.failAt {
		return r.err
	}

	return nil
}

func (r *statusImageReplier) SendImageReplies(ctx context.Context, commands []draw.ImageReplyCommand) error {
	r.batchCalls++

	for _, command := range commands {
		if err := r.SendImageReply(ctx, command); err != nil {
			return fmt.Errorf("send status image reply: %w", err)
		}
	}

	return nil
}

func TestQuestionHelpCommandsSendCompactStatusAndEmbeddedCards(t *testing.T) {
	inputs := []string{bareQuestionHelpCommand(), "!도움", "!도움 질문"}

	for _, input := range inputs {
		t.Run(input, func(t *testing.T) {
			messages, err := messageprovider.NewFromPath(filepath.Join("..", "..", "configs", "messages.ko.yml"))
			if err != nil {
				t.Fatalf("NewFromPath() error = %v", err)
			}

			quotaRepo := &statusQuotaRepo{used: 1}
			imageReplies := &statusImageReplier{}
			textReplies := &stubReplier{}
			generator := &stubGenerator{reply: "must not run"}
			svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, textReplies, allowGuard{}, nil, Options{
				ImageOptions:  ImageOptions{ImageReplier: imageReplies},
				QuotaEnforcer: quota.NewEnforcer(quotaRepo, 3, nil),
			})

			svc.messages = messages

			incoming := &types.IncomingMessage{
				Text:        input,
				RoomID:      captureTestRoomID,
				UserID:      captureTestUserID,
				ThreadID:    captureTestThreadID,
				ThreadScope: 2,
				ChatLogID:   "help-log-1",
			}
			svc.HandleIncoming(t.Context(), incoming)

			if generator.calls != 0 || quotaRepo.reserves != 0 {
				t.Fatalf("generation calls = %d, quota reservations = %d, want zero", generator.calls, quotaRepo.reserves)
			}

			if len(textReplies.commands) != 1 || strings.Contains(textReplies.commands[0].Message, "사용 가능한 명령:") {
				t.Fatalf("text replies = %#v, want one compact status", textReplies.commands)
			}

			if !strings.Contains(textReplies.commands[0].Message, questionhelp.CurrentCatalog().TextCommand) {
				t.Fatalf("compact status = %q, want discoverable text command %q", textReplies.commands[0].Message, questionhelp.CurrentCatalog().TextCommand)
			}

			assertQuestionHelpCardReplies(t, imageReplies, messageContextFromIncoming(incoming))
		})
	}
}

func assertQuestionHelpCardReplies(t *testing.T, imageReplies *statusImageReplier, meta *types.MessageContext) {
	t.Helper()

	if len(imageReplies.commands) != len(questionhelp.Cards()) {
		t.Fatalf("image replies = %d, want %d", len(imageReplies.commands), len(questionhelp.Cards()))
	}

	if imageReplies.batchCalls != 1 {
		t.Fatalf("ordered image batch calls = %d, want 1", imageReplies.batchCalls)
	}

	for i, card := range questionhelp.Cards() {
		command := imageReplies.commands[i]

		if !bytes.Equal(command.ImageData, card.Data) || command.MIMEType != testMIMEImagePNG {
			t.Fatalf("image reply %d does not match embedded card %q", i, card.ID)
		}

		if command.ClientRequestID != questionHelpClientRequestID(meta, card.ID) {
			t.Fatalf("image reply %d client request ID = %q, want deterministic card ID", i, command.ClientRequestID)
		}
	}
}

func TestQuestionHelpCardsFallBackToSequentialImageReplies(t *testing.T) {
	imageReplies := &singleStatusImageReplier{}
	svc := &Service{serviceImageDeps: serviceImageDeps{imageReplier: imageReplies}}
	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, CanonicalMessageID: "help-fallback-1"}

	if err := sendQuestionHelpCards(t.Context(), svc, meta); err != nil {
		t.Fatalf("sendQuestionHelpCards() error = %v", err)
	}

	if len(imageReplies.commands) != len(questionhelp.Cards()) {
		t.Fatalf("sequential image replies = %d, want %d", len(imageReplies.commands), len(questionhelp.Cards()))
	}

	for i, card := range questionhelp.Cards() {
		if got := imageReplies.commands[i].ClientRequestID; got != questionHelpClientRequestID(meta, card.ID) {
			t.Fatalf("sequential image reply %d client request ID = %q, want card %q ID", i, got, card.ID)
		}
	}
}

func TestQuestionHelpExplicitTextCommandSkipsCards(t *testing.T) {
	messages, err := messageprovider.NewFromPath(filepath.Join("..", "..", "configs", "messages.ko.yml"))
	if err != nil {
		t.Fatalf("NewFromPath() error = %v", err)
	}

	imageReplies := &statusImageReplier{}
	textReplies := &stubReplier{}
	generator := &stubGenerator{reply: "must not run"}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, textReplies, allowGuard{}, nil, Options{
		ImageOptions: ImageOptions{ImageReplier: imageReplies},
	})

	svc.messages = messages

	svc.HandleIncoming(t.Context(), &types.IncomingMessage{Text: questionhelp.CurrentCatalog().TextCommand, RoomID: captureTestRoomID, UserID: captureTestUserID})

	if generator.calls != 0 || len(imageReplies.commands) != 0 || len(textReplies.commands) != 1 {
		t.Fatalf("generation calls = %d, image replies = %d, text replies = %d; want 0, 0, 1", generator.calls, len(imageReplies.commands), len(textReplies.commands))
	}

	help := textReplies.commands[0].Message

	for _, card := range questionhelp.CurrentCatalog().Cards {
		if !strings.Contains(help, card.Title) {
			t.Fatalf("explicit text help missing card title %q: %q", card.Title, help)
		}
	}
}

func TestQuestionHelpFallsBackToFullPlaintextWithoutImageReplier(t *testing.T) {
	messages, err := messageprovider.NewFromPath(filepath.Join("..", "..", "configs", "messages.ko.yml"))
	if err != nil {
		t.Fatalf("NewFromPath() error = %v", err)
	}

	textReplies := &stubReplier{}
	generator := &stubGenerator{reply: "must not run"}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, generator, textReplies, allowGuard{}, nil, Options{})

	svc.messages = messages

	svc.HandleIncoming(t.Context(), &types.IncomingMessage{Text: "!도움", RoomID: captureTestRoomID, UserID: captureTestUserID})

	if generator.calls != 0 || len(textReplies.commands) != 1 {
		t.Fatalf("generation calls = %d, text replies = %d, want zero and one", generator.calls, len(textReplies.commands))
	}

	if !strings.Contains(textReplies.commands[0].Message, "사용 가능한 명령:") || strings.Contains(textReplies.commands[0].Message, "!이미지") {
		t.Fatalf("plaintext fallback = %q, want full help without !이미지", textReplies.commands[0].Message)
	}
}

func TestQuestionHelpFallsBackToFullPlaintextWithTypedNilImageReplier(t *testing.T) {
	var imageReplies *botimage.ConfirmedIrisImageReplySender

	messages, err := messageprovider.NewFromPath(filepath.Join("..", "..", "configs", "messages.ko.yml"))
	if err != nil {
		t.Fatalf("NewFromPath() error = %v", err)
	}

	textReplies := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, textReplies, allowGuard{}, nil, Options{
		ImageOptions: ImageOptions{ImageReplier: imageReplies},
	})

	svc.messages = messages

	svc.HandleIncoming(t.Context(), &types.IncomingMessage{Text: "!도움", RoomID: captureTestRoomID, UserID: captureTestUserID})

	if len(textReplies.commands) != 1 || !strings.Contains(textReplies.commands[0].Message, "사용 가능한 명령:") {
		t.Fatalf("typed-nil fallback replies = %#v, want full plaintext help", textReplies.commands)
	}
}

func TestQuestionHelpComponentIDsUseCanonicalMessageIdentity(t *testing.T) {
	first := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, ChatLogID: "shared-help-log", CanonicalMessageID: "canonical-help-1"}
	retry := &types.MessageContext{RoomID: "room-2", UserID: captureTestUserID, ChatLogID: "different-help-log", CanonicalMessageID: "canonical-help-1"}
	second := &types.MessageContext{RoomID: "room-2", UserID: captureTestUserID, ChatLogID: "shared-help-log", CanonicalMessageID: "canonical-help-2"}

	firstID := questionHelpClientRequestID(first, "basic")
	if retryID := questionHelpClientRequestID(retry, "basic"); retryID != firstID {
		t.Fatalf("retry component ID = %q, want stable %q", retryID, firstID)
	}

	if secondID := questionHelpClientRequestID(second, "basic"); secondID == firstID {
		t.Fatalf("distinct canonical messages share component ID %q", firstID)
	}

	if noRoomID := questionHelpClientRequestID(&types.MessageContext{ChatLogID: "shared-help-log"}, "basic"); noRoomID != "" {
		t.Fatalf("roomless legacy ChatLogID produced component ID %q, want no dedup", noRoomID)
	}
}

func TestQuestionHelpImageFailureRetryFallsBackToPlaintextWithinWindow(t *testing.T) {
	messages, err := messageprovider.NewFromPath(filepath.Join("..", "..", "configs", "messages.ko.yml"))
	if err != nil {
		t.Fatalf("NewFromPath() error = %v", err)
	}

	imageReplies := &statusImageReplier{failAt: 2, err: errors.New("image send failed")}
	textReplies := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, textReplies, allowGuard{}, metrics, Options{
		ImageOptions: ImageOptions{ImageReplier: imageReplies},
	})

	svc.messages = messages

	reports := 0

	svc.questionStatus.reportFailure = func(context.Context) { reports++ }

	incoming := &types.IncomingMessage{Text: bareQuestionHelpCommand(), RoomID: captureTestRoomID, UserID: captureTestUserID, ChatLogID: "help-retry-log"}

	svc.HandleIncoming(t.Context(), incoming)

	if reports != 1 || metrics.usageReplies != 0 || len(imageReplies.commands) != 2 || imageReplies.batchCalls != 1 {
		t.Fatalf("first attempt reports = %d, usage replies = %d, image attempts = %d", reports, metrics.usageReplies, len(imageReplies.commands))
	}

	imageReplies.failAt = 0

	svc.HandleIncoming(t.Context(), incoming)

	if reports != 1 || metrics.usageReplies != 1 || metrics.questionHelpCardThrottled != 1 ||
		len(textReplies.commands) != 2 || len(imageReplies.commands) != 2 || imageReplies.batchCalls != 1 {
		t.Fatalf("retry reports = %d, usage replies = %d, text attempts = %d, image attempts = %d", reports, metrics.usageReplies, len(textReplies.commands), len(imageReplies.commands))
	}

	if textReplies.commands[0].ClientRequestID == textReplies.commands[1].ClientRequestID {
		t.Fatal("plaintext fallback reused the compact status component ID")
	}

	if fallback := textReplies.commands[1].Message; !strings.Contains(fallback, questionhelp.CurrentCatalog().Heading) || strings.Contains(fallback, "아래 명령어 카드") {
		t.Fatalf("retry fallback = %q, want full plaintext without compact card prompt", fallback)
	}
}

func TestQuestionHelpCardsPreserveStoredThreadRoute(t *testing.T) {
	for _, test := range []struct {
		name       string
		enabled    bool
		wantThread string
		wantScope  int
	}{
		{name: "thread on", enabled: true, wantThread: captureTestThreadID, wantScope: 2},
		{name: "thread off", enabled: false},
	} {
		t.Run(test.name, func(t *testing.T) {
			imageReplies := &statusImageReplier{}
			textReplies := &stubReplier{}
			preferences := &stubUserPreferences{threadReplies: test.enabled, threadRepliesSet: true}
			svc := newTestService(t, &stubSessionStore{}, preferences, &stubGenerator{}, textReplies, allowGuard{}, nil, Options{
				ImageOptions: ImageOptions{ImageReplier: imageReplies},
			})

			svc.HandleIncoming(t.Context(), &types.IncomingMessage{Text: "!도움 질문", RoomID: captureTestRoomID, UserID: captureTestUserID, ThreadID: captureTestThreadID, ThreadScope: 2})

			if len(textReplies.commands) != 1 || len(imageReplies.commands) != 3 {
				t.Fatalf("reply counts = text %d image %d, want 1 and 3", len(textReplies.commands), len(imageReplies.commands))
			}

			commands := append([]draw.ImageReplyCommand(nil), imageReplies.commands...)

			for i, command := range commands {
				if command.ThreadID != test.wantThread || command.ThreadScope != test.wantScope {
					t.Fatalf("image %d route = (%q,%d), want (%q,%d)", i, command.ThreadID, command.ThreadScope, test.wantThread, test.wantScope)
				}
			}

			if textReplies.commands[0].ThreadID != test.wantThread || textReplies.commands[0].ThreadScope != test.wantScope {
				t.Fatalf("text route = (%q,%d), want (%q,%d)", textReplies.commands[0].ThreadID, textReplies.commands[0].ThreadScope, test.wantThread, test.wantScope)
			}
		})
	}
}
