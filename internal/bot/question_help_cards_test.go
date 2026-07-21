package bot

import (
	"bytes"
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"path/filepath"
	"strings"
	"testing"

	botimage "github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

type statusImageReplier struct {
	commands   []ImageReplyCommand
	batchCalls int
	failAt     int
	err        error
}

type singleStatusImageReplier struct {
	commands []ImageReplyCommand
}

func (r *singleStatusImageReplier) SendImageReply(_ context.Context, command ImageReplyCommand) error {
	r.commands = append(r.commands, command)

	return nil
}

func (r *statusImageReplier) SendImageReply(_ context.Context, command ImageReplyCommand) error {
	r.commands = append(r.commands, command)

	if r.failAt > 0 && len(r.commands) == r.failAt {
		return r.err
	}

	return nil
}

func (r *statusImageReplier) SendImageReplies(ctx context.Context, commands []ImageReplyCommand) error {
	r.batchCalls++

	for _, command := range commands {
		if err := r.SendImageReply(ctx, command); err != nil {
			return fmt.Errorf("send status image reply: %w", err)
		}
	}

	return nil
}

func TestQuestionHelpCardsMatchApprovedStaticAssetContract(t *testing.T) {
	expected := []struct {
		id     string
		asset  string
		sha256 string
	}{
		{id: "basic", asset: "commands-basic.png", sha256: "8c1e74f7897865b2abcc3520415265d4e2f4cd80520f3fca0ae20fdb6e35f771"},
		{id: "session-user", asset: "commands-session-user.png", sha256: "97060d10081526e44625f45f056f4f42c72399784a572a959c0de11c96ae0ae9"},
		{id: "image-tools", asset: "commands-image-tools.png", sha256: "dd15d866eb3f05ead9ce76f17b0a3c0ee6de38a75d033e117cfac23804e95ea9"},
	}
	if len(questionHelpCards) != len(expected) {
		t.Fatalf("help card count = %d, want %d", len(questionHelpCards), len(expected))
	}

	pngSignature := []byte("\x89PNG\r\n\x1a\n")

	for i, want := range expected {
		card := questionHelpCards[i]
		if card.id != want.id {
			t.Fatalf("help card %d ID = %q, want %q", i, card.id, want.id)
		}

		if card.asset != want.asset || card.sha256 != want.sha256 {
			t.Fatalf("help card %q metadata = (%q,%q), want (%q,%q)", card.id, card.asset, card.sha256, want.asset, want.sha256)
		}

		if !bytes.HasPrefix(card.data, pngSignature) {
			t.Fatalf("help card %q does not have a PNG signature", card.id)
		}

		sum := sha256.Sum256(card.data)
		if got := hex.EncodeToString(sum[:]); got != want.sha256 {
			t.Fatalf("help card %q SHA-256 = %q, want approved %q", card.id, got, want.sha256)
		}
	}
}

func TestQuestionHelpCatalogOwnsCompletePlaintextSemantics(t *testing.T) {
	help := questionHelpPlaintext()

	if !strings.Contains(help, questionHelpCatalog.TextCommand) {
		t.Fatalf("plaintext help = %q, want accessible command %q", help, questionHelpCatalog.TextCommand)
	}

	for _, card := range questionHelpCatalog.Cards {
		if !strings.Contains(help, card.Title) {
			t.Fatalf("plaintext help missing card title %q", card.Title)
		}

		for _, entry := range card.Entries {
			if !strings.Contains(help, entry.Syntax) || !strings.Contains(help, entry.Description) {
				t.Fatalf("plaintext help missing catalog entry %#v", entry)
			}
		}
	}

	for _, note := range questionHelpCatalog.Notes {
		if !strings.Contains(help, note) {
			t.Fatalf("plaintext help missing catalog note %q", note)
		}
	}

	for _, example := range questionHelpCatalog.Examples {
		if !strings.Contains(help, example) {
			t.Fatalf("plaintext help missing catalog example %q", example)
		}
	}

	if strings.Contains(help, "!이미지") {
		t.Fatalf("plaintext help exposes legacy image alias: %q", help)
	}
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
			svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, textReplies, allowGuard{}, nil, Options{
				ImageOptions:  ImageOptions{ImageReplier: imageReplies},
				QuotaEnforcer: quota.NewEnforcer(quotaRepo, 3, nil),
			})

			svc.messages = messages

			incoming := &IncomingMessage{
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

			if !strings.Contains(textReplies.commands[0].Message, questionHelpCatalog.TextCommand) {
				t.Fatalf("compact status = %q, want discoverable text command %q", textReplies.commands[0].Message, questionHelpCatalog.TextCommand)
			}

			assertQuestionHelpCardReplies(t, imageReplies, messageContextFromIncoming(incoming))
		})
	}
}

func assertQuestionHelpCardReplies(t *testing.T, imageReplies *statusImageReplier, meta *messageContext) {
	t.Helper()

	if len(imageReplies.commands) != len(questionHelpCards) {
		t.Fatalf("image replies = %d, want %d", len(imageReplies.commands), len(questionHelpCards))
	}

	if imageReplies.batchCalls != 1 {
		t.Fatalf("ordered image batch calls = %d, want 1", imageReplies.batchCalls)
	}

	for i, card := range questionHelpCards {
		command := imageReplies.commands[i]

		if !bytes.Equal(command.ImageData, card.data) || command.MIMEType != testMIMEImagePNG {
			t.Fatalf("image reply %d does not match embedded card %q", i, card.id)
		}

		if command.ClientRequestID != questionHelpClientRequestID(meta, card.id) {
			t.Fatalf("image reply %d client request ID = %q, want deterministic card ID", i, command.ClientRequestID)
		}
	}
}

func TestQuestionHelpCardsFallBackToSequentialImageReplies(t *testing.T) {
	imageReplies := &singleStatusImageReplier{}
	svc := &Service{serviceFeatureDeps: &serviceFeatureDeps{imageReplier: imageReplies}}
	meta := &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID, CanonicalMessageID: "help-fallback-1"}

	if err := sendQuestionHelpCards(t.Context(), svc, meta); err != nil {
		t.Fatalf("sendQuestionHelpCards() error = %v", err)
	}

	if len(imageReplies.commands) != len(questionHelpCards) {
		t.Fatalf("sequential image replies = %d, want %d", len(imageReplies.commands), len(questionHelpCards))
	}

	for i, card := range questionHelpCards {
		if got := imageReplies.commands[i].ClientRequestID; got != questionHelpClientRequestID(meta, card.id) {
			t.Fatalf("sequential image reply %d client request ID = %q, want card %q ID", i, got, card.id)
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
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, textReplies, allowGuard{}, nil, Options{
		ImageOptions: ImageOptions{ImageReplier: imageReplies},
	})

	svc.messages = messages

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: questionHelpCatalog.TextCommand, RoomID: captureTestRoomID, UserID: captureTestUserID})

	if generator.calls != 0 || len(imageReplies.commands) != 0 || len(textReplies.commands) != 1 {
		t.Fatalf("generation calls = %d, image replies = %d, text replies = %d; want 0, 0, 1", generator.calls, len(imageReplies.commands), len(textReplies.commands))
	}

	help := textReplies.commands[0].Message

	for _, card := range questionHelpCatalog.Cards {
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
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, textReplies, allowGuard{}, nil, Options{})

	svc.messages = messages

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!도움", RoomID: captureTestRoomID, UserID: captureTestUserID})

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
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{}, textReplies, allowGuard{}, nil, Options{
		ImageOptions: ImageOptions{ImageReplier: imageReplies},
	})

	svc.messages = messages

	svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!도움", RoomID: captureTestRoomID, UserID: captureTestUserID})

	if len(textReplies.commands) != 1 || !strings.Contains(textReplies.commands[0].Message, "사용 가능한 명령:") {
		t.Fatalf("typed-nil fallback replies = %#v, want full plaintext help", textReplies.commands)
	}
}

func TestQuestionHelpComponentIDsUseCanonicalMessageIdentity(t *testing.T) {
	first := &messageContext{RoomID: "room-1", UserID: captureTestUserID, ChatLogID: "shared-help-log", CanonicalMessageID: "canonical-help-1"}
	retry := &messageContext{RoomID: "room-2", UserID: captureTestUserID, ChatLogID: "different-help-log", CanonicalMessageID: "canonical-help-1"}
	second := &messageContext{RoomID: "room-2", UserID: captureTestUserID, ChatLogID: "shared-help-log", CanonicalMessageID: "canonical-help-2"}

	firstID := questionHelpClientRequestID(first, "basic")
	if retryID := questionHelpClientRequestID(retry, "basic"); retryID != firstID {
		t.Fatalf("retry component ID = %q, want stable %q", retryID, firstID)
	}

	if secondID := questionHelpClientRequestID(second, "basic"); secondID == firstID {
		t.Fatalf("distinct canonical messages share component ID %q", firstID)
	}

	if noRoomID := questionHelpClientRequestID(&messageContext{ChatLogID: "shared-help-log"}, "basic"); noRoomID != "" {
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
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{}, textReplies, allowGuard{}, metrics, Options{
		ImageOptions: ImageOptions{ImageReplier: imageReplies},
	})

	svc.messages = messages

	reports := 0

	svc.questionStatus.reportFailure = func(context.Context) { reports++ }

	incoming := &IncomingMessage{Text: bareQuestionHelpCommand(), RoomID: captureTestRoomID, UserID: captureTestUserID, ChatLogID: "help-retry-log"}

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

	if fallback := textReplies.commands[1].Message; !strings.Contains(fallback, questionHelpCatalog.Heading) || strings.Contains(fallback, "아래 명령어 카드") {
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
			memory := &stubMemoryContextClient{threadReplies: test.enabled, threadRepliesSet: true}
			svc := newTestService(t, &stubSessionStore{}, memory, &stubPublisher{}, &stubGenerator{}, textReplies, allowGuard{}, nil, Options{
				ImageOptions: ImageOptions{ImageReplier: imageReplies},
			})

			svc.HandleIncoming(t.Context(), &IncomingMessage{Text: "!도움 질문", RoomID: captureTestRoomID, UserID: captureTestUserID, ThreadID: captureTestThreadID, ThreadScope: 2})

			if len(textReplies.commands) != 1 || len(imageReplies.commands) != 3 {
				t.Fatalf("reply counts = text %d image %d, want 1 and 3", len(textReplies.commands), len(imageReplies.commands))
			}

			commands := append([]ImageReplyCommand(nil), imageReplies.commands...)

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
