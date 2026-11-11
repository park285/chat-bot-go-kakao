package bot

import (
	"context"
	"fmt"
	"slices"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
)

// settlementLockProbe는 정산 안내를 보내는 순간 같은 사용자 잠금이 아직 잡혀 있는지 기록하는 replier다.
type settlementLockProbe struct {
	stubReplier

	locker userlock.Locker
	key    string
	notice string
	held   []bool
}

func (p *settlementLockProbe) SendReplyConfirmed(ctx context.Context, command types.ReplyCommand) (irisreply.DeliveryOutcome, error) {
	if p.key != "" && command.Message == p.notice {
		held, err := userLockHeld(ctx, p.locker, p.key)
		if err != nil {
			return irisreply.DeliveryUnknown, err
		}

		p.held = append(p.held, held)
	}

	return p.stubReplier.SendReplyConfirmed(ctx, command)
}

func (p *settlementLockProbe) watch(meta *types.MessageContext, scope types.LockScope, notice string) {
	p.key = userLockKey(meta, scope)
	p.notice = notice
}

func (p *settlementLockProbe) assertHeldDuringNoticeThenReleased(t *testing.T) {
	t.Helper()

	if !slices.Equal(p.held, []bool{true}) {
		t.Fatalf("lock held while settlement notice was sent = %v, want [true]", p.held)
	}

	held, err := userLockHeld(t.Context(), p.locker, p.key)
	if err != nil {
		t.Fatal(err)
	}

	if held {
		t.Fatal("user lock still held after settlement finished")
	}
}

func userLockHeld(ctx context.Context, locker userlock.Locker, key string) (bool, error) {
	handle, acquired, err := locker.Acquire(ctx, key, time.Second)
	if err != nil {
		return false, fmt.Errorf("probe user lock: %w", err)
	}

	if acquired {
		if err := handle.Release(ctx); err != nil {
			return false, fmt.Errorf("release probe user lock: %w", err)
		}
	}

	return !acquired, nil
}

func newSettlementLockProbe(t *testing.T, opts Options) (*settlementLockProbe, *Service) {
	t.Helper()

	locker := userlock.NewInMemoryLocker()
	probe := &settlementLockProbe{locker: locker}

	opts.UserLocker = locker

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, probe, allowGuard{}, nil, opts)
	pools := *svc.serviceAsyncDeps

	t.Cleanup(func() {
		for _, pool := range []managedTaskQueue{pools.commandPool, pools.drawPool, pools.chatSummaryPool} {
			closeManagedTaskQueue(pool, "settlement lock probe", svc.logger)
		}
	})

	return probe, svc
}

func newDrawSettlementTestOptions() Options {
	opts := managedResetOptions(testRoomID, sessionTargetDrawOwner, sessionTargetDrawThread)
	applyBubbleStateStores(&opts)

	return opts
}

func newDrawSettlementTestController(svc *Service) draw.Controller {
	controller := newDrawPackageController(svc)

	controller.Deps.Operations = &routingDrawOperations{states: make(map[string]quota.DrawState)}
	controller.Deps.ImageReplier = &sessionTargetImageReplies{}
	controller.Deps.ImageCreator = settlementDrawCreator{}

	return controller
}

func drawSettlementTestMeta(messageID string) *types.MessageContext {
	return &types.MessageContext{
		RoomID: testRoomID, UserID: sessionTargetDrawOwner, ThreadID: sessionTargetDrawThread, CanonicalMessageID: messageID,
	}
}

func submittedChildJob(t *testing.T, queue *capturingCommandQueue) workerpool.JobSpec {
	t.Helper()

	if queue.job.Finalize == nil {
		t.Fatal("child job was not submitted")
	}

	return queue.job
}

func submitAskLockOrderJob(t *testing.T) (*settlementLockProbe, *capturingCommandQueue) {
	t.Helper()

	probe, svc := newSettlementLockProbe(t, Options{})
	queue := &capturingCommandQueue{}
	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}

	svc.commandPool = queue

	probe.watch(meta, types.LockScopeAsk, "generation_failed")

	release, ok := svc.acquireUserLock(t.Context(), meta, types.LockScopeAsk, askLockTimeout(svc))
	if !ok {
		t.Fatal("acquire ask lock failed")
	}

	enqueueCommandJob(t.Context(), svc, string(parse.CommandAsk), meta, release, func(context.Context, *types.MessageContext) {})

	return probe, queue
}

func submitImageLockOrderJob(t *testing.T) (*settlementLockProbe, *capturingCommandQueue) {
	t.Helper()

	probe, svc := newSettlementLockProbe(t, Options{})
	queue := &capturingCommandQueue{}
	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}

	svc.commandPool = queue

	probe.watch(meta, types.LockScopeImage, "generation_failed")

	release, ok := svc.acquireUserLock(t.Context(), meta, types.LockScopeImage, imageLockTimeout(svc))
	if !ok {
		t.Fatal("acquire image lock failed")
	}

	serviceRuntime{svc}.EnqueueImageJob(t.Context(), meta, release, func(context.Context) {})

	return probe, queue
}

func submitDrawLockOrderJob(t *testing.T) (*settlementLockProbe, *capturingCommandQueue) {
	t.Helper()

	probe, svc := newSettlementLockProbe(t, newDrawSettlementTestOptions())
	queue := &capturingCommandQueue{}
	meta := drawSettlementTestMeta("draw-lock-order")

	svc.drawPool = queue

	probe.watch(meta, types.LockScopeDraw, "draw_failed")
	newDrawSettlementTestController(svc).HandleDrawImageCommand(t.Context(), meta, parse.ParsedCommand{Accepted: true, Kind: parse.CommandDrawImage, Prompt: "lock order"})

	return probe, queue
}

func submitSummaryLockOrderJob(t *testing.T) (*settlementLockProbe, *capturingCommandQueue) {
	t.Helper()

	probe, svc := newSettlementLockProbe(t, Options{
		ChatAnalytics:          settlementSummaryAnalytics{},
		ChatSummaryCursorStore: newFakeCursorStore(),
	})
	queue := &capturingCommandQueue{}
	meta := &types.MessageContext{RoomID: "1", UserID: "7", CanonicalMessageID: "summary-lock-order"}

	svc.chatSummaryPool = queue

	probe.watch(meta, types.LockScopeSummary, "generation_failed")

	release, ok := svc.acquireUserLock(t.Context(), meta, types.LockScopeSummary, summaryLockTimeout(svc))
	if !ok {
		t.Fatal("acquire summary lock failed")
	}

	svc.controllers.chatStats.HandleChatSummaryCommand(t.Context(), meta, parse.ParsedCommand{}, release)

	return probe, queue
}

// 네 자식 작업 경로 모두 정산 안내를 보낸 뒤에야 사용자 잠금을 푼다.
func TestManagedChildSettlementNoticeKeepsUserLock(t *testing.T) {
	t.Parallel()

	paths := map[types.LockScope]func(*testing.T) (*settlementLockProbe, *capturingCommandQueue){
		types.LockScopeAsk:     submitAskLockOrderJob,
		types.LockScopeImage:   submitImageLockOrderJob,
		types.LockScopeDraw:    submitDrawLockOrderJob,
		types.LockScopeSummary: submitSummaryLockOrderJob,
	}

	for scope, submit := range paths {
		t.Run(string(scope), func(t *testing.T) {
			t.Parallel()

			probe, queue := submit(t)
			submittedChildJob(t, queue).Finalize(t.Context(), workerpool.JobOutcomeTimeout)

			probe.assertHeldDuringNoticeThenReleased(t)
		})
	}
}

// Settle이 panic해도 자식 작업의 잠금은 풀린다.
func TestManagedChildReleasesLockWhenSettlementPanics(t *testing.T) {
	t.Parallel()

	queue := &capturingCommandQueue{}
	released := 0

	submitManagedChildJob(t.Context(), queue, &types.MessageContext{}, types.ManagedChildJob{
		Kind:    "draw.generate",
		Release: func() { released++ },
		Run:     func(context.Context, *types.MessageContext) {},
		Settle: func(context.Context, *types.MessageContext, workerpool.JobOutcome) workerpool.JobOutcome {
			panic("settlement panic")
		},
	})

	var recovered any

	func() {
		defer func() { recovered = recover() }()

		submittedChildJob(t, queue).Finalize(t.Context(), workerpool.JobOutcomeSuccess)
	}()

	if recovered == nil || released != 1 {
		t.Fatalf("settlement panic recovered = %v, release calls = %d, want panic and 1 release", recovered, released)
	}
}
