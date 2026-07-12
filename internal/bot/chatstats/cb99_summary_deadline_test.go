package chatstats

import (
	"context"
	"sync"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type deadlineRecordingGenerator struct {
	mu          sync.Mutex
	calls       int
	deadline    time.Time
	hasDeadline bool
	done        chan struct{}
}

func (g *deadlineRecordingGenerator) Complete(ctx context.Context, _ *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	g.mu.Lock()

	g.calls++

	g.deadline, g.hasDeadline = ctx.Deadline()

	g.mu.Unlock()

	if g.done != nil {
		close(g.done)
	}

	return cliproxy.CompletionResult{Text: "summary"}, nil
}

func (g *deadlineRecordingGenerator) snapshot() (int, time.Time, bool) {
	g.mu.Lock()
	defer g.mu.Unlock()

	return g.calls, g.deadline, g.hasDeadline
}

type asyncSummaryPool struct{}

func (asyncSummaryPool) TrySubmit(task func()) bool {
	go task()

	return true
}

type noopSummaryMetrics struct{}

func (noopSummaryMetrics) ObserveBotGenerationFailure() {}

type stubSummaryAnalytics struct{}

func (stubSummaryAnalytics) QueryRecentMessages(_ context.Context, _ iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error) {
	return &iris.RecentMessagesResponse{
		Messages: []iris.RecentMessage{{SequenceID: 1, UserID: 7, Message: "안녕하세요 여러분", CreatedAt: time.Now().Unix()}},
	}, nil
}

func (stubSummaryAnalytics) QueryMemberStats(_ context.Context, _ iris.QueryMemberStatsRequest) (*iris.StatsResponse, error) {
	return &iris.StatsResponse{}, nil
}

func (stubSummaryAnalytics) GetMembers(_ context.Context, _ int64) (*iris.MemberListResponse, error) {
	return &iris.MemberListResponse{}, nil
}

func (stubSummaryAnalytics) GetRoomUserEvents(_ context.Context, _, _ int64, _ int, _ int64) ([]iris.RoomEventRecord, error) {
	return nil, nil
}

type stubSummaryCursors struct{}

func (stubSummaryCursors) Load(_ context.Context, _ Scope) (int64, bool, error) { return 0, false, nil }
func (stubSummaryCursors) Store(_ context.Context, _ Scope, _ int64) error      { return nil }

func boundedSummaryGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	if deadline, ok := bottypes.DetachedRequestDeadline(ctx); ok {
		if remaining := time.Until(deadline); remaining > 0 && (timeout <= 0 || remaining < timeout) {
			timeout = remaining
		}
	}

	return context.WithTimeout(context.WithoutCancel(ctx), timeout)
}

func testSummaryPrompts(t *testing.T) *prompt.Store {
	t.Helper()

	store, err := prompt.NewStoreFromYAML(`
chat_summary:
  system: "summarize"
  developer: "format summary"
  user: "room {roomId} thread {threadId} count {messageCount} messages {messages_json}"
`)
	if err != nil {
		t.Fatalf("build summary prompts: %v", err)
	}

	return store
}

func testSummaryMessages(t *testing.T) *messageprovider.Provider {
	t.Helper()

	provider, err := messageprovider.NewFromYAML(`
bot:
  chat_summary:
    progress: "summary_progress"
    empty: "summary_empty"
`)
	if err != nil {
		t.Fatalf("build summary messages: %v", err)
	}

	return provider
}

func newSummaryDeadlineController(t *testing.T, gen *deadlineRecordingGenerator, generationTimeout time.Duration) Controller {
	t.Helper()

	return Controller{Deps: Deps{
		Analytics:               stubSummaryAnalytics{},
		Cursors:                 stubSummaryCursors{},
		SummaryPool:             asyncSummaryPool{},
		Generator:               gen,
		Guard:                   &summaryTestGuard{},
		Messages:                testSummaryMessages(t),
		Prompts:                 testSummaryPrompts(t),
		Metrics:                 noopSummaryMetrics{},
		GenerationTimeout:       generationTimeout,
		NewGenerationContext:    boundedSummaryGenerationContext,
		RejectIfBanned:          func(*MessageMeta) bool { return false },
		SendReplyWithPolicy:     func(context.Context, *MessageMeta, string, ReplyPolicy) bool { return true },
		SendChatAnalyticsError:  func(context.Context, *MessageMeta, string) {},
		ValidateGeneratedAnswer: func(string) error { return nil },
	}}
}

func runSummaryDeadlineCase(t *testing.T, deadlineUntil, generationTimeout time.Duration) (time.Time, bool) {
	t.Helper()

	gen := &deadlineRecordingGenerator{done: make(chan struct{})}
	c := newSummaryDeadlineController(t, gen, generationTimeout)

	inbound, cancel := context.WithDeadline(t.Context(), time.Now().Add(deadlineUntil))
	t.Cleanup(cancel)

	start, ok := c.enqueueChatSummary(inbound, &MessageMeta{RoomID: "1"}, func() {})
	if !ok {
		t.Fatal("enqueueChatSummary returned not ok")
	}

	start <- true

	select {
	case <-gen.done:
	case <-time.After(2 * time.Second):
		t.Fatal("summary generation did not run")
	}

	calls, deadline, hasDeadline := gen.snapshot()
	if calls != 1 {
		t.Fatalf("generator calls = %d, want 1", calls)
	}

	return deadline, hasDeadline
}

func TestCB99SummaryDetachedJobBoundedByRequestDeadline_e26dd55a(t *testing.T) {
	t.Parallel()

	deadline, hasDeadline := runSummaryDeadlineCase(t, 5*time.Second, 10*time.Minute)
	if !hasDeadline {
		t.Fatal("summary generation ctx has no deadline; detached job is unbounded past request deadline")
	}

	if remaining := time.Until(deadline); remaining > 6*time.Second {
		t.Fatalf("summary generation deadline remaining = %v, want clamped to ~5s request deadline (min(deadline, GenerationTimeout))", remaining)
	}
}

func TestCB99SummaryDetachedJobUsesTimeoutWhenRequestDeadlineLonger_e26dd55a(t *testing.T) {
	t.Parallel()

	deadline, hasDeadline := runSummaryDeadlineCase(t, 30*time.Minute, 8*time.Second)
	if !hasDeadline {
		t.Fatal("summary generation ctx has no deadline; expected GenerationTimeout upper bound")
	}

	remaining := time.Until(deadline)
	if remaining <= 6*time.Second || remaining > 8*time.Second {
		t.Fatalf("summary generation deadline remaining = %v, want bounded by GenerationTimeout 8s when request deadline is longer", remaining)
	}
}
