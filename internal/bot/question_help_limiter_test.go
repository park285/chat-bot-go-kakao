package bot

import (
	"path/filepath"
	"strings"
	"sync"
	"sync/atomic"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/questionhelp"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/ttlwindow"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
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
		ImageReplier: imageReplies,
	})

	svc.messages = messages

	svc.HandleIncoming(t.Context(), &types.IncomingMessage{
		Text: questionHelpCardCommand, RoomID: captureTestRoomID, UserID: captureTestUserID, ChatLogID: "help-first",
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

func TestQuestionHelpCardLimiterWindowSurvivesRestartAndExpires(t *testing.T) {
	t.Parallel()

	client, mini := newQuestionHelpLimiterTestClient(t)
	limiter := questionhelp.NewLimiter(ttlwindow.NewValkeyStore(client), time.Minute)
	// 같은 Valkey를 쓰는 두 번째 limiter는 재시작하거나 인계받은 writer를 뜻한다.
	restarted := questionhelp.NewLimiter(ttlwindow.NewValkeyStore(client), time.Minute)

	if allowed, err := limiter.Allow(t.Context(), testRoomID, "user"); err != nil || !allowed {
		t.Fatalf("first Allow() = %v, %v; want true", allowed, err)
	}

	if allowed, err := restarted.Allow(t.Context(), testRoomID, "user"); err != nil || allowed {
		t.Fatalf("Allow() after restart in same window = %v, %v; want false", allowed, err)
	}

	mini.FastForward(time.Minute)

	if allowed, err := restarted.Allow(t.Context(), testRoomID, "user"); err != nil || !allowed {
		t.Fatalf("Allow() after window = %v, %v; want true", allowed, err)
	}
}

func TestQuestionHelpCardLimiterAllowsOnlyOneConcurrentBatchPerUserRoom(t *testing.T) {
	t.Parallel()

	client, _ := newQuestionHelpLimiterTestClient(t)
	limiter := questionhelp.NewLimiter(ttlwindow.NewValkeyStore(client), time.Minute)

	var (
		allowed atomic.Int64
		wg      sync.WaitGroup
	)

	for range 64 {
		wg.Go(func() {
			if ok, err := limiter.Allow(t.Context(), testRoomID, "user"); err == nil && ok {
				allowed.Add(1)
			}
		})
	}

	wg.Wait()

	if got := allowed.Load(); got != 1 {
		t.Fatalf("concurrent allowed batches = %d, want 1", got)
	}

	otherUser, otherUserErr := limiter.Allow(t.Context(), testRoomID, "other-user")
	otherRoom, otherRoomErr := limiter.Allow(t.Context(), "other-room", "user")

	if otherUserErr != nil || otherRoomErr != nil || !otherUser || !otherRoom {
		t.Fatal("per-user/room limiter blocked independent scope")
	}
}

func TestQuestionHelpCardsValkeyErrorFallsBackToPlaintextWithoutThrottleMetric(t *testing.T) {
	t.Parallel()

	client, mini := newQuestionHelpLimiterTestClient(t)
	imageReplies := &statusImageReplier{}
	textReplies := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, textReplies, allowGuard{}, metrics, Options{
		ImageReplier: imageReplies,
		TTLWindows:   ttlwindow.NewValkeyStore(client),
	})

	mini.SetError("valkey unavailable")

	svc.HandleIncoming(t.Context(), &types.IncomingMessage{
		Text: questionHelpCardCommand, RoomID: captureTestRoomID, UserID: captureTestUserID, ChatLogID: "help-valkey-error",
	})

	if imageReplies.batchCalls != 0 || len(textReplies.commands) != 1 {
		t.Fatalf("image batches = %d text replies = %d, want plaintext only", imageReplies.batchCalls, len(textReplies.commands))
	}

	if metrics.questionHelpCardThrottled != 0 {
		t.Fatalf("throttled metric = %d, want 0 for limiter failure", metrics.questionHelpCardThrottled)
	}
}

func newQuestionHelpLimiterTestClient(t *testing.T) (valkey.Client, *miniredis.Miniredis) {
	t.Helper()

	mini := testutil.RunMiniredis(t)

	client, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{mini.Addr()}, DisableCache: true, DisableRetry: true})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	t.Cleanup(client.Close)

	return client, mini
}

const questionHelpCardCommand = "!도움"

func bareQuestionHelpCommand() string {
	return "!" + "질문"
}
