package bot

import (
	"context"
	"testing"
	"time"

	"github.com/park285/shared-go/pkg/workerpool"
)

type capturingCommandQueue struct {
	job workerpool.JobSpec
}

func (q *capturingCommandQueue) TrySubmit(job workerpool.JobSpec) bool {
	q.job = job
	return true
}

func (q *capturingCommandQueue) CloseContext(context.Context) error {
	return nil
}

func TestCommandRuntimeUsesValidatedAskTimeoutUnchanged(t *testing.T) {
	t.Parallel()

	const askTimeout = 615 * time.Second

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubStreamGenerator{answer: testActionAnswer},
		&stubReplier{},
		allowGuard{},
		&stubMetrics{},
		Options{
			GenerationTimeout: 45 * time.Second,
			StreamOptions:     StreamOptions{StreamGenerationTimeout: 10 * time.Minute},
			AsyncOptions: AsyncOptions{
				CommandAskJobTimeout:  askTimeout,
				CommandCleanupTimeout: 15 * time.Second,
			},
		},
	)

	if got := commandJobTimeout(svc, "ask"); got != askTimeout {
		t.Fatalf("commandJobTimeout(ask) = %v, want validated profile value %v", got, askTimeout)
	}

	queue := &capturingCommandQueue{}

	svc.commandPool = queue
	svc.inlineCommandJobs = false

	if accepted := enqueueCommandJob(t.Context(), svc, "ask", &messageContext{RoomID: testRoomID, UserID: "user"}, func() {}, func(context.Context, *messageContext) {}); !accepted {
		t.Fatal("enqueueCommandJob() = false, want true")
	}

	if queue.job.Timeout != askTimeout {
		t.Fatalf("runtime JobSpec.Timeout = %v, want validated profile value %v", queue.job.Timeout, askTimeout)
	}
}

func TestCommandTimeoutFinalizerUsesIndependentCleanupContextExactlyOnce(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: testActionAnswer},
		replier,
		allowGuard{},
		&stubMetrics{},
		Options{GenerationTimeout: time.Second, AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}},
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
		&messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID},
		func() { releaseCount++ },
		func(context.Context, *messageContext) {},
	); !accepted {
		t.Fatal("enqueueCommandJob() = false, want true")
	}

	cleanupCtx, cancelCleanup := context.WithTimeout(context.WithoutCancel(generationCtx), time.Second)
	defer cancelCleanup()

	if cleanupCtx.Err() != nil {
		t.Fatalf("cleanup context inherited canceled generation context: %v", cleanupCtx.Err())
	}

	queue.job.Finalize(cleanupCtx, workerpool.JobOutcomeTimeout)
	queue.job.Finalize(cleanupCtx, workerpool.JobOutcomeSuccess)

	if releaseCount != 1 {
		t.Fatalf("command lock release count = %d, want 1", releaseCount)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "generation_failed" {
		t.Fatalf("timeout replies = %#v, want exactly one generation_failed message", replier.messages)
	}
}
