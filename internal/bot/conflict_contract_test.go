package bot

import (
	"context"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/v2/pkg/workerpool"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/delivery"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type auditConflictOutbox struct {
	blockFailOutbox

	blocks int
}

type auditPendingOutbox struct {
	blockFailOutbox

	staged usage.StagedReply
	loads  int
}

func (o *auditPendingOutbox) LoadReply(context.Context, string) (usage.StagedReply, bool, error) {
	o.loads++
	return o.staged, true, nil
}

func TestAuditTimeoutMustPreservePendingStagedRecovery(t *testing.T) {
	replier := &confirmedMarkdownReplyStub{outcome: irisreply.DeliveryUnknown}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, nil, Options{MarkdownReplier: replier})
	meta := &types.MessageContext{RoomID: "audit-room", UserID: "audit-user", CanonicalMessageID: "audit-timeout"}
	outbox := &auditPendingOutbox{staged: usage.StagedReply{CanonicalMessageID: meta.CanonicalMessageID, RoomID: meta.RoomID, UserID: meta.UserID, ClientRequestID: "audit-staged", ReplyText: "staged answer", Persisted: true}}
	retries := 0

	svc.questionStatus = question.State{Usage: outbox, WriteTimeout: time.Second, ReportFailure: func(context.Context) { retries++ }}

	jobCtx, cancel := context.WithDeadlineCause(t.Context(), time.Now().Add(-time.Second), workerpool.ErrJobTimeout)

	defer cancel()

	(delivery.Coordinator{Deps: answerDepsVal(svc)}).Deliver(jobCtx, meta, "prompt", parse.CommandAsk, stagedReplyToAnswer(outbox.staged))

	if retries != 1 {
		t.Fatalf("unknown delivery retry reports=%d, want 1", retries)
	}

	outcome := commandInboxOutcome(t.Context(), svc, "ask", meta, workerpool.JobOutcomeTimeout)
	if outcome != workerpool.JobOutcomeTimeout {
		t.Fatalf("pending staged reply + unknown delivery: final outcome=%q, outbox_reads=%d retry_reports=%d; want recoverable timeout", outcome, outbox.loads, retries)
	}
}

func (o *auditConflictOutbox) BlockReply(context.Context, string) error {
	o.blocks++
	return nil
}

func TestAuditRealAdapterConflictMustBlockOutbox(t *testing.T) {
	replier := &confirmedMarkdownReplyStub{outcome: irisreply.DeliveryConflict}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, nil, Options{MarkdownReplier: replier})
	outbox := &auditConflictOutbox{}
	retries := 0

	svc.questionStatus = question.State{Usage: outbox, WriteTimeout: time.Second, ReportFailure: func(context.Context) { retries++ }}

	meta := &types.MessageContext{RoomID: "audit-room", UserID: "audit-user", CanonicalMessageID: "audit-conflict"}
	staged := contracts.StagedReply{CanonicalMessageID: meta.CanonicalMessageID, RoomID: meta.RoomID, UserID: meta.UserID, ClientRequestID: "audit-request", ReplyText: "answer", Persisted: true}
	outcome, sent := sendStagedAnswerConfirmed(t.Context(), svc, meta, staged, false)
	t.Logf("real adapter outcome=%v sent=%v", outcome, sent)
	(delivery.Coordinator{Deps: answerDepsVal(svc)}).Deliver(t.Context(), meta, "prompt", parse.CommandAsk, staged)

	if outbox.blocks != 1 || retries != 0 {
		t.Fatalf("confirmed conflict: blocked=%d retry_reports=%d, want 1/0", outbox.blocks, retries)
	}
}

type delayedCommitOutbox struct {
	blockFailOutbox

	staged     usage.StagedReply
	visible    bool
	stageCalls int
}

func (o *delayedCommitOutbox) StageReply(_ context.Context, staged usage.StagedReply) (usage.StagedReply, error) {
	o.stageCalls++

	staged.Persisted = true
	o.staged = staged

	return usage.StagedReply{}, context.DeadlineExceeded
}

func (o *delayedCommitOutbox) LoadReply(context.Context, string) (usage.StagedReply, bool, error) {
	return o.staged, o.visible, nil
}

type timeoutContractQueue struct{ jobs chan workerpool.JobSpec }

type stageRecoverySessions struct {
	stubSessionStore

	removed int
}

func (s *stageRecoverySessions) RemoveAppliedExchange(context.Context, string, string, string, string) error {
	s.removed++
	return nil
}

func (s *stageRecoverySessions) RemoveManagedAppliedExchange(context.Context, string, string) error {
	s.removed++
	return nil
}

func (q *timeoutContractQueue) TrySubmitResult(job workerpool.JobSpec) workerpool.ManagedSubmitResult {
	q.jobs <- job
	return workerpool.ManagedSubmitResult{Accepted: true, FinalizerClaimed: true}
}
func (*timeoutContractQueue) CloseContext(context.Context) error { return nil }

func (q *timeoutContractQueue) nextJob(t *testing.T) workerpool.JobSpec {
	t.Helper()

	select {
	case job := <-q.jobs:
		return job
	case <-time.After(2 * time.Second):
		t.Fatal("command job was not queued")

		return workerpool.JobSpec{}
	}
}

func TestStageCommitUncertaintyKeepsInboxRecoveryUntilExactReplyIsVisible(t *testing.T) {
	generator := &stubGenerator{reply: structuredAnswerPayload(t, "exact staged answer")}
	replier := &stubReplier{}
	sessions := &stageRecoverySessions{}
	service := newTestService(t, sessions, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{})
	t.Cleanup(func() {
		if err := service.Close(); err != nil {
			t.Errorf("close service: %v", err)
		}
	})

	service.inlineCommandJobs = false

	queue := &timeoutContractQueue{jobs: make(chan workerpool.JobSpec, 2)}

	service.commandPool = queue

	outbox := &delayedCommitOutbox{}

	service.questionStatus.Usage = outbox

	item := webhookinbox.Item{ID: 1, MessageID: "message:commit-uncertain", Message: webhook.Message{Msg: testAskHello, Room: "1", JSON: &webhook.MessageJSON{UserID: "123"}}, Attempts: 1, CreatedAt: time.Now()}
	store := newWebhookInboxStoreStub(item)
	runtime := newIrisIdentityTestRuntime(t, service, store)
	t.Cleanup(func() { closeWebhookInboxRuntimeForTest(t, runtime) })

	first := queue.nextJob(t)
	first.Run(context.WithoutCancel(first.Context))

	require.Equal(t, 1, outbox.stageCalls, "stage boundary was not reached")

	_, found, err := outbox.LoadReply(t.Context(), item.MessageID)
	require.NoError(t, err)
	require.False(t, found, "commit must still be invisible")

	first.Finalize(t.Context(), workerpool.JobOutcomeTimeout)

	outcome := store.awaitOutcome(t)
	require.NotEqual(t, "succeeded", outcome, "uncertain stage became terminal")
	require.NotEqual(t, "retry:permanent", outcome, "uncertain stage became terminal")

	require.Equal(t, 1, outbox.stageCalls)
	require.Empty(t, replier.commands)

	outbox.visible = true

	store.mu.Lock()

	store.claims = append(store.claims, item)
	store.mu.Unlock()

	second := queue.nextJob(t)
	second.Run(context.WithoutCancel(second.Context))
	second.Finalize(t.Context(), workerpool.JobOutcomeSuccess)

	require.Equal(t, "succeeded", store.awaitOutcome(t), "visible exact reply did not recover")
	require.Equal(t, 1, generator.calls)
	require.Equal(t, 1, outbox.stageCalls)
	require.Len(t, replier.commands, 1)
	require.Equal(t, 1, sessions.appendCalls)
	require.Equal(t, outbox.staged.ReplyText, replier.commands[0].Message, "recovery changed exact staged answer")
	require.Equal(t, 1, sessions.removed)
}
