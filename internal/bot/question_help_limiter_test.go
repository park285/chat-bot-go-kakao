package bot

import (
	"path/filepath"
	"strings"
	"sync"
	"sync/atomic"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/questionhelp"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
)

func TestQuestionHelpCardsThrottleRepeatedUserRoomToFullPlaintext(t *testing.T) {
	messages, err := messageprovider.NewFromPath(filepath.Join("..", "..", "configs", "messages.ko.yml"))
	if err != nil {
		t.Fatalf("NewFromPath() error = %v", err)
	}

	imageReplies := &statusImageReplier{}
	textReplies := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, textReplies, allowGuard{}, metrics, Options{
		ImageOptions: ImageOptions{ImageReplier: imageReplies},
	})

	svc.messages = messages
	svc.questionStatus.helpCards.SetClock(func() time.Time {
		return time.Date(2026, time.July, 19, 12, 0, 30, 0, time.UTC)
	})

	svc.HandleIncoming(t.Context(), &types.IncomingMessage{
		Text: "!도움", RoomID: captureTestRoomID, UserID: captureTestUserID, ChatLogID: "help-first",
	})
	svc.HandleIncoming(t.Context(), &types.IncomingMessage{
		Text: "!도움 질문", RoomID: captureTestRoomID, UserID: captureTestUserID, ChatLogID: "help-repeat",
	})

	if imageReplies.batchCalls != 1 || len(imageReplies.commands) != len(questionhelp.Cards()) {
		t.Fatalf("image batches = %d commands = %d, want one batch of %d", imageReplies.batchCalls, len(imageReplies.commands), len(questionhelp.Cards()))
	}

	if len(textReplies.commands) != 2 {
		t.Fatalf("text replies = %d, want compact then plaintext fallback", len(textReplies.commands))
	}

	fallback := textReplies.commands[1].Message
	if !strings.Contains(fallback, questionhelp.CurrentCatalog().Heading) || strings.Contains(fallback, "아래 명령어 카드") {
		t.Fatalf("throttled fallback = %q, want full plaintext without compact card prompt", fallback)
	}

	if metrics.questionHelpCardThrottled != 1 || metrics.usageReplies != 2 {
		t.Fatalf("metrics throttled/usage = %d/%d, want 1/2", metrics.questionHelpCardThrottled, metrics.usageReplies)
	}
}

func TestQuestionHelpCardLimiterResetsAtNextFixedWindow(t *testing.T) {
	now := time.Date(2026, time.July, 19, 12, 0, 30, 0, time.UTC)
	limiter := questionhelp.NewLimiter(time.Minute)

	limiter.SetClock(func() time.Time { return now })

	if !limiter.Allow(testRoomID, "user") {
		t.Fatal("first Allow() = false, want true")
	}

	if limiter.Allow(testRoomID, "user") {
		t.Fatal("repeated Allow() = true in same window")
	}

	now = now.Add(time.Minute)

	if !limiter.Allow(testRoomID, "user") {
		t.Fatal("Allow() = false after next fixed window")
	}
}

func TestQuestionHelpCardLimiterAllowsOnlyOneConcurrentBatchPerUserRoom(t *testing.T) {
	limiter := questionhelp.NewLimiter(time.Minute)

	limiter.SetClock(func() time.Time {
		return time.Date(2026, time.July, 19, 12, 0, 30, 0, time.UTC)
	})

	var (
		allowed atomic.Int64
		wg      sync.WaitGroup
	)

	for range 64 {
		wg.Go(func() {
			if limiter.Allow(testRoomID, "user") {
				allowed.Add(1)
			}
		})
	}

	wg.Wait()

	if got := allowed.Load(); got != 1 {
		t.Fatalf("concurrent allowed batches = %d, want 1", got)
	}

	if !limiter.Allow(testRoomID, "other-user") || !limiter.Allow("other-room", "user") {
		t.Fatal("per-user/room limiter blocked independent scope")
	}
}

func bareQuestionHelpCommand() string {
	return "!" + "질문"
}
