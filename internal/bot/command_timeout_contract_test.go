package bot

import (
	"context"
	"fmt"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type capturingCommandQueue struct {
	job workerpool.JobSpec
}

func (q *capturingCommandQueue) TrySubmitResult(job workerpool.JobSpec) workerpool.ManagedSubmitResult {
	q.job = job
	return workerpool.ManagedSubmitResult{Accepted: true, FinalizerClaimed: job.Finalize != nil}
}

func (q *capturingCommandQueue) CloseContext(context.Context) error {
	return nil
}

type cleanupContextReplier struct {
	messages    []string
	ctxErr      error
	deadline    time.Time
	hasDeadline bool
}

func (r *cleanupContextReplier) SendReply(ctx context.Context, command types.ReplyCommand) error {
	r.messages = append(r.messages, command.Message)
	r.ctxErr = ctx.Err()
	r.deadline, r.hasDeadline = ctx.Deadline()

	return nil
}

func TestCommandRuntimeUsesValidatedAskTimeoutUnchanged(t *testing.T) {
	t.Parallel()

	const askTimeout = 615 * time.Second

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		&stubStreamGenerator{answer: testActionAnswer},
		&stubReplier{},
		allowGuard{},
		&stubMetrics{},
		Options{
			GenerationTimeout:       45 * time.Second,
			StreamGenerationTimeout: 10 * time.Minute,
			CommandAskJobTimeout:    askTimeout,
			CommandCleanupTimeout:   15 * time.Second,
		},
	)

	if got := commandJobTimeout(svc, "ask"); got != askTimeout {
		t.Fatalf("commandJobTimeout(ask) = %v, want validated profile value %v", got, askTimeout)
	}

	queue := &capturingCommandQueue{}

	svc.commandPool = queue
	svc.inlineCommandJobs = false

	if accepted := enqueueCommandJob(t.Context(), svc, "ask", &types.MessageContext{RoomID: testRoomID, UserID: "user"}, func() {}, func(context.Context, *types.MessageContext) {}); !accepted {
		t.Fatal("enqueueCommandJob() = false, want true")
	}

	if queue.job.Timeout != askTimeout {
		t.Fatalf("runtime JobSpec.Timeout = %v, want validated profile value %v", queue.job.Timeout, askTimeout)
	}
}

func TestStockCommandTimeoutDoesNotFollowGenerationTimeout(t *testing.T) {
	t.Parallel()

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		&stubGenerator{},
		&stubReplier{},
		allowGuard{},
		&stubMetrics{},
		Options{GenerationTimeout: 10 * time.Minute, CommandStockJobTimeout: 4 * time.Minute},
	)

	if got := commandJobTimeout(svc, string(parse.CommandStock)); got != 4*time.Minute {
		t.Fatalf("commandJobTimeout(stock) = %v, want 4m", got)
	}
}

func TestCommandTimeoutFinalizerDetachesAndBoundsCleanupExactlyOnce(t *testing.T) {
	t.Parallel()

	replier := &cleanupContextReplier{}
	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		&stubGenerator{reply: testActionAnswer},
		replier,
		allowGuard{},
		&stubMetrics{},
		Options{
			GenerationTimeout:     time.Second,
			CommandCleanupTimeout: 250 * time.Millisecond,
		},
	)

	queue := &capturingCommandQueue{}

	svc.commandPool = queue
	svc.inlineCommandJobs = false

	generationCtx, cancelGeneration := context.WithCancel(t.Context())
	cancelGeneration()

	releaseCount := 0

	if accepted := enqueueCommandJob(
		generationCtx,
		svc,
		"ask",
		&types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		func() { releaseCount++ },
		func(context.Context, *types.MessageContext) {},
	); !accepted {
		t.Fatal("enqueueCommandJob() = false, want true")
	}

	started := time.Now()

	queue.job.Finalize(generationCtx, workerpool.JobOutcomeTimeout)
	queue.job.Finalize(generationCtx, workerpool.JobOutcomeSuccess)

	if releaseCount != 1 {
		t.Fatalf("command lock release count = %d, want 1", releaseCount)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "generation_failed" {
		t.Fatalf("timeout replies = %#v, want exactly one generation_failed message", replier.messages)
	}

	if replier.ctxErr != nil {
		t.Fatalf("timeout reply inherited canceled generation context: %v", replier.ctxErr)
	}

	if !replier.hasDeadline {
		t.Fatal("timeout reply cleanup context has no deadline")
	}

	remaining := replier.deadline.Sub(started)
	if remaining <= 0 || remaining > 250*time.Millisecond+50*time.Millisecond {
		t.Fatalf("cleanup deadline remaining = %v, want bounded near 250ms", remaining)
	}
}

func (r *cleanupContextReplier) SendReplyConfirmed(ctx context.Context, command types.ReplyCommand) (irisreply.DeliveryOutcome, error) {
	if err := r.SendReply(ctx, command); err != nil {
		return irisreply.DeliveryUnknown, fmt.Errorf("stub confirmed send: %w", err)
	}

	return irisreply.DeliveryFresh, nil
}
