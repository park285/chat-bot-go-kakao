package bot

import (
	"context"
	"testing"

	iris "github.com/park285/iris-client-go/v2/iris"
	"github.com/park285/shared-go/v2/pkg/workerpool"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const testSummaryCommand = "!요약"

type summaryThrottleAnalyticsStub struct{}

type summaryRecordingQueue struct {
	submitCalls int
	tasks       []workerpool.JobSpec
}

func (q *summaryRecordingQueue) TrySubmitResult(task workerpool.JobSpec) workerpool.ManagedSubmitResult {
	q.submitCalls++

	q.tasks = append(q.tasks, task)

	return workerpool.ManagedSubmitResult{Accepted: true, FinalizerClaimed: task.Finalize != nil}
}

func (q *summaryRecordingQueue) CloseContext(context.Context) error {
	for _, task := range q.tasks {
		if task.Finalize != nil {
			task.Finalize(context.Background(), workerpool.JobOutcomeShutdown)
		}
	}

	return nil
}

func (summaryThrottleAnalyticsStub) QueryRecentMessages(context.Context, iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error) {
	return &iris.RecentMessagesResponse{}, nil
}

func (summaryThrottleAnalyticsStub) QueryMemberStats(context.Context, iris.QueryMemberStatsRequest) (*iris.StatsResponse, error) {
	return &iris.StatsResponse{}, nil
}

func (summaryThrottleAnalyticsStub) GetMembers(context.Context, int64) (*iris.MemberListResponse, error) {
	return &iris.MemberListResponse{}, nil
}

func (summaryThrottleAnalyticsStub) GetRoomUserEventsBefore(context.Context, int64, int64, int, int64) ([]iris.RoomEventRecord, error) {
	return nil, nil
}

func TestCB99AsyncChatSummaryThrottledPerUser_57aa77f8(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	generator := &stubGenerator{reply: testActionAnswer}
	summaryQueue := &summaryRecordingQueue{}

	svc := newAskCommandTestService(t, replier, metrics, generator, Options{
		ChatAnalytics: summaryThrottleAnalyticsStub{},
	})

	svc.inlineCommandJobs = false
	svc.chatSummaryPool = summaryQueue

	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}
	release, ok := svc.acquireUserLock(t.Context(), meta, userLockScopeSummary, 0)
	require.True(t, ok)

	defer release()

	svc.HandleIncoming(t.Context(), askCommandMessage(testSummaryCommand, captureTestUserID))

	require.Equal(t, []string{testActionAlreadyProcessing}, replier.messages)
	require.Equal(t, 1, metrics.alreadyProcessing)
	require.Zero(t, summaryQueue.submitCalls,
		"summary submitted while user already holds the summary lock; per-user throttle bypassed")
}

func TestCB99AsyncChatSummarySubmitsWhenLockFree_57aa77f8(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	generator := &stubGenerator{reply: testActionAnswer}
	summaryQueue := &summaryRecordingQueue{}

	svc := newAskCommandTestService(t, replier, metrics, generator, Options{
		ChatAnalytics: summaryThrottleAnalyticsStub{},
	})

	svc.inlineCommandJobs = false
	svc.chatSummaryPool = summaryQueue

	svc.HandleIncoming(t.Context(), askCommandMessage(testSummaryCommand, captureTestUserID))

	require.Equal(t, 1, summaryQueue.submitCalls,
		"summary not submitted when lock is free; throttle must not block the first request")
	require.Zero(t, metrics.alreadyProcessing)
}
