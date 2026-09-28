package chatstats

import (
	"context"
	"sync"
	"testing"

	iris "github.com/park285/iris-client-go/v3/iris"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type synchronousSummaryPool struct{}

func (synchronousSummaryPool) TrySubmitResult(job workerpool.JobSpec) workerpool.ManagedSubmitResult {
	job.Run(context.Background())

	if job.Finalize != nil {
		job.Finalize(context.Background(), workerpool.JobOutcomeSuccess)
	}

	return workerpool.ManagedSubmitResult{Accepted: true, FinalizerClaimed: job.Finalize != nil}
}

type orderingSummaryAnalytics struct {
	mu     sync.Mutex
	events []string
}

func (a *orderingSummaryAnalytics) QueryRecentMessages(context.Context, iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error) {
	a.record("work")

	return &iris.RecentMessagesResponse{}, nil
}

func (*orderingSummaryAnalytics) QueryMemberStats(context.Context, iris.QueryMemberStatsRequest) (*iris.StatsResponse, error) {
	return &iris.StatsResponse{}, nil
}

func (*orderingSummaryAnalytics) GetMembers(context.Context, int64) (*iris.MemberListResponse, error) {
	return &iris.MemberListResponse{}, nil
}

func (*orderingSummaryAnalytics) GetRoomUserEventsBefore(context.Context, int64, int64, int, int64) ([]iris.RoomEventRecord, error) {
	return nil, nil
}

func (a *orderingSummaryAnalytics) record(event string) {
	a.mu.Lock()

	a.events = append(a.events, event)

	a.mu.Unlock()
}

func (a *orderingSummaryAnalytics) snapshot() []string {
	a.mu.Lock()
	defer a.mu.Unlock()

	return append([]string(nil), a.events...)
}

func TestSummaryProgressReplyPrecedesManagedWork(t *testing.T) {
	analytics := &orderingSummaryAnalytics{}
	controller := newSummaryProgressController(t, analytics, true)

	controller.HandleChatSummaryCommand(t.Context(), &types.MessageContext{RoomID: "1"}, parse.ParsedCommand{}, func() {})

	events := analytics.snapshot()
	if len(events) < 2 || events[0] != "progress" || events[1] != "work" {
		t.Fatalf("events = %v, want progress before work", events)
	}
}

func TestSummaryProgressFailureSkipsManagedWork(t *testing.T) {
	analytics := &orderingSummaryAnalytics{}
	controller := newSummaryProgressController(t, analytics, false)

	controller.HandleChatSummaryCommand(t.Context(), &types.MessageContext{RoomID: "1"}, parse.ParsedCommand{}, func() {})

	if events := analytics.snapshot(); len(events) != 1 || events[0] != "progress" {
		t.Fatalf("events = %v, want failed progress without work", events)
	}
}

func newSummaryProgressController(t *testing.T, analytics *orderingSummaryAnalytics, progressOK bool) Controller {
	t.Helper()

	return Controller{Deps: Deps{
		Analytics:   analytics,
		SummaryPool: synchronousSummaryPool{},
		Messages:    testSummaryMessages(t),
		RejectIfBanned: func(*types.MessageContext) bool {
			return false
		},
		SendReplyWithPolicy: func(_ context.Context, _ *types.MessageContext, message string, _ types.ReplyPolicy) bool {
			if message == "summary_progress" {
				analytics.record("progress")

				return progressOK
			}

			analytics.record("reply")

			return true
		},
		SendChatAnalyticsError: func(context.Context, *types.MessageContext, string) {},
	}}
}
