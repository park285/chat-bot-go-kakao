package bot

import (
	"context"
	"testing"

	"github.com/park285/shared-go/pkg/workerpool"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/questionhelp"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type askCommandRecordingQueue struct {
	accept      bool
	submitCalls int
	tasks       []workerpool.JobSpec
}

func (q *askCommandRecordingQueue) TrySubmitResult(task workerpool.JobSpec) workerpool.ManagedSubmitResult {
	q.submitCalls++
	if !q.accept {
		if task.Finalize != nil {
			task.Finalize(context.Background(), workerpool.JobOutcomeRejected)
		}

		return workerpool.ManagedSubmitResult{FinalizerClaimed: task.Finalize != nil}
	}

	q.tasks = append(q.tasks, task)

	return workerpool.ManagedSubmitResult{Accepted: true, FinalizerClaimed: task.Finalize != nil}
}

func (q *askCommandRecordingQueue) CloseContext(ctx context.Context) error {
	for _, task := range q.tasks {
		if task.Finalize != nil {
			task.Finalize(ctx, workerpool.JobOutcomeShutdown)
		}
	}

	q.tasks = nil

	return nil
}

func TestAskCommandUsageRejectsBannedUserEarly(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newAskCommandTestService(t, replier, metrics, &stubGenerator{reply: "ok"}, Options{
		BannedUserIDs: []string{testBannedUser},
	})

	svc.HandleIncoming(t.Context(), askCommandMessage(testAskBare, testBannedUser))

	require.Empty(t, replier.messages)
	require.Equal(t, 1, metrics.ignored)
	require.Zero(t, metrics.askAccepted)
	require.Zero(t, metrics.usageReplies)
}

func TestAskCommandUsageObservesAcceptedAndRepliesWithUsage(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newAskCommandTestService(t, replier, metrics, &stubGenerator{reply: "ok"}, Options{})

	svc.HandleIncoming(t.Context(), askCommandMessage(testAskBare, captureTestUserID))

	require.Equal(t, 1, metrics.askAccepted)
	require.Equal(t, 1, metrics.usageReplies)
	require.Len(t, replier.commands, 1)
	require.Equal(t, captureTestRoomID, replier.commands[0].RoomID)
	require.Equal(t, questionhelp.Plaintext(), replier.commands[0].Message)
}

func TestAskCommandRejectsBannedUserEarly(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	generator := &stubGenerator{reply: testActionAnswer}
	queue := &askCommandRecordingQueue{accept: true}
	svc := newAskCommandTestService(t, replier, metrics, generator, Options{
		BannedUserIDs: []string{testBannedUser},
	})

	svc.inlineCommandJobs = false
	svc.commandPool = queue

	svc.HandleIncoming(t.Context(), askCommandMessage(testAskCommand, testBannedUser))

	require.Empty(t, replier.messages)
	require.Equal(t, 1, metrics.ignored)
	require.Zero(t, metrics.askAccepted)
	require.Zero(t, generator.calls)
	require.Zero(t, queue.submitCalls)
}

func TestAskCommandResolveActiveSessionFalseReturnsEarly(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	generator := &stubGenerator{reply: testActionAnswer}
	queue := &askCommandRecordingQueue{accept: true}
	svc := newAskCommandTestService(t, replier, metrics, generator, Options{
		SessionManagementOptions: SessionManagementOptions{
			Catalog:      &stubCatalogForResolve{},
			MetadataRepo: &stubMetadataRepoForResolve{},
		},
	})

	svc.inlineCommandJobs = false
	svc.commandPool = queue

	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}
	release, ok := svc.acquireUserLock(t.Context(), meta, userLockScopeSession, 0)
	require.True(t, ok)

	defer release()

	svc.HandleIncoming(t.Context(), askCommandMessage(testAskCommand, captureTestUserID))

	require.Equal(t, []string{testActionAlreadyProcessing}, replier.messages)
	require.Equal(t, 1, metrics.alreadyProcessing)
	require.Zero(t, metrics.askAccepted)
	require.Zero(t, generator.calls)
	require.Zero(t, queue.submitCalls)
}

func TestAskCommandUserLockNotAcquiredReturnsEarly(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	generator := &stubGenerator{reply: testActionAnswer}
	queue := &askCommandRecordingQueue{accept: true}
	svc := newAskCommandTestService(t, replier, metrics, generator, Options{})

	svc.inlineCommandJobs = false
	svc.commandPool = queue

	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}
	release, ok := svc.acquireUserLock(t.Context(), meta, userLockScopeAsk, 0)
	require.True(t, ok)

	defer release()

	svc.HandleIncoming(t.Context(), askCommandMessage(testAskCommand, captureTestUserID))

	require.Equal(t, []string{testActionAlreadyProcessing}, replier.messages)
	require.Equal(t, 1, metrics.alreadyProcessing)
	require.Zero(t, metrics.askAccepted)
	require.Zero(t, generator.calls)
	require.Zero(t, queue.submitCalls)
}

func TestAskCommandEnqueuesJob(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	generator := &stubGenerator{reply: testActionAnswer}
	queue := &askCommandRecordingQueue{accept: true}
	svc := newAskCommandTestService(t, replier, metrics, generator, Options{})

	svc.inlineCommandJobs = false
	svc.commandPool = queue

	svc.HandleIncoming(t.Context(), askCommandMessage(testAskCommand, captureTestUserID))

	require.Equal(t, 1, metrics.askAccepted)
	require.Equal(t, 1, queue.submitCalls)
	require.Len(t, queue.tasks, 1)
	require.Zero(t, generator.calls)
	require.Empty(t, replier.messages)
}

func TestAskCommandQueueFullFallbackRepliesQueueFull(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	generator := &stubGenerator{reply: testActionAnswer}
	queue := &askCommandRecordingQueue{accept: false}
	svc := newAskCommandTestService(t, replier, metrics, generator, Options{})

	svc.inlineCommandJobs = false
	svc.commandPool = queue

	svc.HandleIncoming(t.Context(), askCommandMessage(testAskCommand, captureTestUserID))

	require.Equal(t, 0, metrics.askAccepted)
	require.Equal(t, 1, metrics.commandQueueFull)
	require.Equal(t, 1, queue.submitCalls)
	require.Empty(t, queue.tasks)
	require.Zero(t, generator.calls)
	require.Equal(t, []string{"queue_full"}, replier.messages)

	release, ok := svc.acquireUserLock(t.Context(), &types.MessageContext{
		RoomID: captureTestRoomID,
		UserID: captureTestUserID,
	}, userLockScopeAsk, 0)
	require.True(t, ok)
	release()
}

func newAskCommandTestService(
	t *testing.T,
	replier *stubReplier,
	metrics *stubMetrics,
	generator *stubGenerator,
	opts Options,
) *Service {
	t.Helper()

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		generator,
		replier,
		allowGuard{},
		metrics,
		opts,
	)
	t.Cleanup(func() {
		require.NoError(t, svc.Close())
	})

	return svc
}

func askCommandMessage(text, userID string) *types.IncomingMessage {
	return &types.IncomingMessage{
		Text:               text,
		RoomID:             captureTestRoomID,
		UserID:             userID,
		CanonicalMessageID: "message:ask-test",
	}
}
