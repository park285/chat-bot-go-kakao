package chatstats

import (
	"context"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v3/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type regressedSummaryAnalytics struct {
	t        *testing.T
	requests []iris.QueryRecentMessagesRequest
}

func (a *regressedSummaryAnalytics) QueryRecentMessages(_ context.Context, req iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error) {
	a.requests = append(a.requests, req)

	switch len(a.requests) {
	case 1:
		return &iris.RecentMessagesResponse{}, nil
	case 2, 3:
		return &iris.RecentMessagesResponse{Messages: []iris.RecentMessage{{
			SequenceID: 90,
			UserID:     7,
			Message:    "새 소스 세대의 대화",
			CreatedAt:  time.Now().Unix(),
		}}}, nil
	default:
		a.t.Fatalf("unexpected recent messages request %d", len(a.requests))

		return &iris.RecentMessagesResponse{}, nil
	}
}

func (*regressedSummaryAnalytics) QueryMemberStats(context.Context, iris.QueryMemberStatsRequest) (*iris.StatsResponse, error) {
	return &iris.StatsResponse{}, nil
}

func (*regressedSummaryAnalytics) GetMembers(context.Context, int64) (*iris.MemberListResponse, error) {
	return &iris.MemberListResponse{}, nil
}

func (*regressedSummaryAnalytics) GetRoomUserEventsBefore(context.Context, int64, int64, int, int64) ([]iris.RoomEventRecord, error) {
	return nil, nil
}

func TestRunChatSummaryRebasesRegressedSourceCursorAfterFinalReply(t *testing.T) {
	t.Parallel()

	ctx := t.Context()
	scope := Scope{RoomID: "1", UserID: "user"}
	cursors := NewInMemoryCursorStore()

	if err := cursors.Store(ctx, scope, 100); err != nil {
		t.Fatalf("store initial cursor: %v", err)
	}

	analytics := &regressedSummaryAnalytics{t: t}
	controller := Controller{Deps: Deps{
		Analytics:               analytics,
		Cursors:                 cursors,
		Generator:               &summaryRequestRecorder{},
		Guard:                   &summaryTestGuard{},
		Messages:                testSummaryMessages(t),
		Prompts:                 testSummaryPrompts(t),
		Metrics:                 noopSummaryMetrics{},
		GenerationTimeout:       time.Second,
		NewGenerationContext:    context.WithTimeout,
		SendReplyWithPolicy:     func(context.Context, *types.MessageContext, string, types.ReplyPolicy) bool { return true },
		ValidateGeneratedAnswer: func(string) error { return nil },
	}}

	if err := controller.runChatSummary(ctx, &types.MessageContext{RoomID: "1", UserID: "user"}); err != nil {
		t.Fatalf("runChatSummary() error = %v", err)
	}

	got, ok, err := cursors.Load(ctx, scope)
	if err != nil || !ok || got != 90 {
		t.Fatalf("load rebased cursor got=%d ok=%v err=%v, want 90/true/nil", got, ok, err)
	}

	if len(analytics.requests) != 3 {
		t.Fatalf("recent messages requests = %d, want 3", len(analytics.requests))
	}

	if afterID := analytics.requests[0].AfterID; afterID == nil || *afterID != 100 {
		t.Fatalf("first request AfterID = %v, want 100", afterID)
	}

	if analytics.requests[2].AfterID != nil {
		t.Fatalf("latest fallback AfterID = %v, want nil", analytics.requests[2].AfterID)
	}
}
