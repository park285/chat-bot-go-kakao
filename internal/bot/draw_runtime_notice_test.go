package bot

import (
	"context"
	"errors"
	"log/slog"
	"slices"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

func newDrawNoticeTestService(t *testing.T, replier *stubReplier) *Service {
	t.Helper()

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier, allowGuard{}, nil, newDrawSettlementTestOptions())
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Error(err)
		}
	})

	return svc
}

// 유료 작업 admission이 거절되면 다른 자식 작업처럼 already_processing 한 번만 안내한다.
func TestDrawPaidWorkContentionSendsOnlyAlreadyProcessing(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newDrawNoticeTestService(t, replier)
	queue := &capturingCommandQueue{}
	meta := drawSettlementTestMeta("draw-paid-contention")
	pool := svc.drawPool

	svc.drawPool = queue
	svc.paidWork = newPaidWorkLimiter(0, 0)

	t.Cleanup(func() { closeManagedTaskQueue(pool, "draw", svc.logger) })

	newDrawSettlementTestController(svc).HandleDrawImageCommand(t.Context(), meta, parse.ParsedCommand{Accepted: true, Kind: parse.CommandDrawImage, Prompt: "contention"})

	job := submittedChildJob(t, queue)

	releaseHeld, err := svc.paidWork.acquire(t.Context(), mustPaidWorkPartition(t, meta, types.ExecutionLaneDraw))
	if err != nil {
		t.Fatalf("hold draw paid work: %v", err)
	}
	defer releaseHeld()

	job.Run(context.WithoutCancel(job.Context))
	job.Finalize(t.Context(), workerpool.JobOutcomeSuccess)

	if !slices.Equal(replier.messages, []string{"already_processing"}) {
		t.Fatalf("replies = %#v, want only [already_processing]", replier.messages)
	}
}

type unsettledDrawOperations struct {
	routingDrawOperations
}

func (*unsettledDrawOperations) FinishDraw(context.Context, quota.DrawOperation, quota.DrawState) error {
	return errors.New("finish draw lost")
}

type drawCommandDispatcher struct {
	controller draw.Controller
	meta       *types.MessageContext
}

func (d drawCommandDispatcher) HandleMessage(ctx context.Context, _ *webhook.Message) {
	d.controller.HandleDrawImageCommand(ctx, d.meta, parse.ParsedCommand{Accepted: true, Kind: parse.CommandDrawImage, Prompt: "unknown"})
}

// 그림 정산 결과를 확정하지 못하면 실제 pool의 cleanup context를 거쳐 inbox 행이 결과 불명으로 끝난다.
func TestDrawUnsettledOperationMarksInboxOutcomeUnknown(t *testing.T) {
	t.Parallel()

	svc := newDrawNoticeTestService(t, &stubReplier{})
	controller := newDrawSettlementTestController(svc)

	controller.Deps.Operations = &unsettledDrawOperations{routingDrawOperations{states: make(map[string]quota.DrawState)}}

	store := newWebhookInboxStoreStub(webhookinbox.Item{
		ID: 1, MessageID: "message:draw-unknown", Attempts: 1, CreatedAt: time.Now(),
		Message: webhook.Message{Msg: "!그림 unknown", Room: testRoomID},
	})

	runtime, err := webhookinbox.NewRuntime(t.Context(), store, drawCommandDispatcher{controller: controller, meta: drawSettlementTestMeta("draw-unknown")}, webhookinbox.RuntimeConfig{
		Workers: 1, QueueSize: 2, JobTimeout: 2 * time.Second, MaxQueueAge: 5 * time.Second, CleanupTimeout: time.Second,
		FinalizeConcurrency: 1, FinalizeCapacity: 3, PollInterval: time.Millisecond, ClaimBatchSize: 2,
		RetryBaseDelay: time.Millisecond, MaxAttempts: 6,
		PruneInterval: time.Minute, PruneBatchSize: 1, PruneMaxBatches: 1, Logger: slog.New(slog.DiscardHandler),
	})
	if err != nil {
		t.Fatalf("NewRuntime() error = %v", err)
	}

	t.Cleanup(func() { closeWebhookInboxRuntimeForTest(t, runtime) })

	if got, want := store.awaitOutcome(t), "retry:"+string(webhookinbox.JobOutcomeUnknown); got != want {
		t.Fatalf("inbox outcome = %q, want %q", got, want)
	}
}

type drawDownloadFailureRuntime struct {
	serviceRuntime

	failures []error
}

func (r *drawDownloadFailureRuntime) LogImageDownloadFailure(_ string, err error, _ string) {
	r.failures = append(r.failures, err)
}

// 그림 편집 원본 다운로드는 이미지 질문과 같은 core 다운로드의 오류 문맥을 쓴다.
func TestDrawEditDownloadFailureUsesSharedDownloadContext(t *testing.T) {
	t.Parallel()

	svc := newDrawNoticeTestService(t, &stubReplier{})

	svc.downloadImageFn = func(context.Context, string) (*types.ImageDownloadResult, error) {
		return nil, errors.New("boom")
	}

	controller := newDrawSettlementTestController(svc)
	runtime := &drawDownloadFailureRuntime{serviceRuntime: serviceRuntime{svc}}

	controller.Deps.Runtime = runtime

	controller.HandleIncomingDrawImageEdit(t.Context(), drawSettlementTestMeta("draw-download-failure"), "https://example.invalid/base.png", "edit")

	if len(runtime.failures) != 1 {
		t.Fatalf("download failures = %d, want 1", len(runtime.failures))
	}

	if got, want := runtime.failures[0].Error(), "download draw edit base image: download image: boom"; got != want {
		t.Fatalf("download failure = %q, want %q", got, want)
	}
}
