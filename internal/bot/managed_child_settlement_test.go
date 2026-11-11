package bot

import (
	"context"
	"fmt"
	"log/slog"
	"strings"
	"sync/atomic"
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
)

const childSettlementPanic = "child job panic"

// childSettlementProbe는 한 자식 작업 경로를 실제 managed pool에 제출하고 그 정산 횟수를 센다.
type childSettlementProbe struct {
	submit  func()
	settled <-chan struct{}
	count   func() int32
	pool    managedTaskQueue
}

type childSettlementCounter struct {
	calls   atomic.Int32
	settled chan struct{}
}

func newChildSettlementCounter() *childSettlementCounter {
	return &childSettlementCounter{settled: make(chan struct{}, 4)}
}

func (c *childSettlementCounter) observe() {
	c.calls.Add(1)

	c.settled <- struct{}{}
}

func TestManagedChildJobSettlesOncePerOutcome(t *testing.T) {
	t.Parallel()

	paths := map[string]func(*testing.T, bool) childSettlementProbe{
		"ask":     newAskSettlementProbe,
		"image":   newImageSettlementProbe,
		"draw":    newDrawSettlementProbe,
		"summary": newSummarySettlementProbe,
	}

	for name, newProbe := range paths {
		for _, outcome := range []string{"success", "panic", "rejected"} {
			t.Run(name+"/"+outcome, func(t *testing.T) {
				t.Parallel()

				probe := newProbe(t, outcome == "panic")

				if outcome == "rejected" {
					closeChildSettlementPool(t, probe.pool)
				}

				probe.submit()

				select {
				case <-probe.settled:
				case <-time.After(5 * time.Second):
					t.Fatal("child job was not settled")
				}

				// pool 종료는 이미 시작된 finalizer가 실제로 반환할 때까지 기다린다.
				closeChildSettlementPool(t, probe.pool)

				if got := probe.count(); got != 1 {
					t.Fatalf("settlements = %d, want exactly 1", got)
				}
			})
		}
	}
}

func closeChildSettlementPool(t *testing.T, pool managedTaskQueue) {
	t.Helper()

	ctx, cancel := context.WithTimeout(t.Context(), 5*time.Second)
	defer cancel()

	if err := pool.CloseContext(ctx); err != nil {
		t.Fatalf("CloseContext() error = %v", err)
	}
}

func newCommandSettlementService(t *testing.T) (*Service, *workerpool.ManagedPool) {
	t.Helper()

	pool := newManagedPoolForTest(t)
	t.Cleanup(func() { closeManagedPoolForTest(t, pool) })

	return &Service{
		serviceCoreDeps:  &serviceCoreDeps{logger: slog.New(slog.DiscardHandler), metrics: &stubMetrics{}},
		serviceAsyncDeps: &serviceAsyncDeps{commandPool: pool},
		paidWork:         newPaidWorkLimiter(defaultPaidWorkMaxWaiters, defaultPaidWorkWait),
		serviceRuntimeConfig: &serviceRuntimeConfig{workerPolicy: managedWorkerPolicy{
			commandAskJobTimeout: time.Minute, commandImageJobTimeout: time.Minute,
		}},
	}, pool
}

func newAskSettlementProbe(t *testing.T, panicRun bool) childSettlementProbe {
	t.Helper()

	svc, pool := newCommandSettlementService(t)
	counter := newChildSettlementCounter()
	meta := &types.MessageContext{RoomID: testRoomID, UserID: captureTestUserID}

	return childSettlementProbe{
		submit: func() {
			enqueueCommandJob(t.Context(), svc, string(parse.CommandAsk), meta, counter.observe, func(context.Context, *types.MessageContext) {
				if panicRun {
					panic(childSettlementPanic)
				}
			})
		},
		settled: counter.settled, count: counter.calls.Load, pool: pool,
	}
}

func newImageSettlementProbe(t *testing.T, panicRun bool) childSettlementProbe {
	t.Helper()

	svc, pool := newCommandSettlementService(t)
	counter := newChildSettlementCounter()
	meta := &types.MessageContext{RoomID: testRoomID, UserID: captureTestUserID}

	return childSettlementProbe{
		submit: func() {
			serviceRuntime{svc}.EnqueueImageJob(t.Context(), meta, counter.observe, func(context.Context) {
				if panicRun {
					panic(childSettlementPanic)
				}
			})
		},
		settled: counter.settled, count: counter.calls.Load, pool: pool,
	}
}

// countingDrawLocker는 draw 잠금 해제만 센다. 이 잠금은 quota 정산을 끝낸 draw finalizer 안에서만 풀린다.
type countingDrawLocker struct {
	userlock.Locker

	counter *childSettlementCounter
}

func (l countingDrawLocker) Acquire(ctx context.Context, key string, ttl time.Duration) (userlock.Handle, bool, error) {
	handle, ok, err := l.Locker.Acquire(ctx, key, ttl)
	if err != nil {
		return nil, false, fmt.Errorf("acquire counted lock: %w", err)
	}

	if !ok || !strings.HasPrefix(key, "bot:lock:"+string(types.LockScopeDraw)+":") {
		return handle, ok, nil
	}

	return countingDrawHandle{Handle: handle, counter: l.counter}, true, nil
}

type countingDrawHandle struct {
	userlock.Handle

	counter *childSettlementCounter
}

func (h countingDrawHandle) Release(ctx context.Context) error {
	h.counter.observe()

	if err := h.Handle.Release(ctx); err != nil {
		return fmt.Errorf("release counted draw lock: %w", err)
	}

	return nil
}

type settlementDrawCreator struct{ panicRun bool }

func (c settlementDrawCreator) GenerateImage(context.Context, string, string) (*draw.DrawImageResult, error) {
	if c.panicRun {
		panic(childSettlementPanic)
	}

	return &draw.DrawImageResult{ImageData: []byte("generated"), MIMEType: testMIMEImagePNG}, nil
}

func newDrawSettlementProbe(t *testing.T, panicRun bool) childSettlementProbe {
	t.Helper()

	counter := newChildSettlementCounter()
	opts := managedResetOptions(testRoomID, sessionTargetDrawOwner, sessionTargetDrawThread)

	opts.UserLocker = countingDrawLocker{Locker: userlock.NewInMemoryLocker(), counter: counter}
	applyBubbleStateStores(&opts)

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Error(err)
		}
	})

	controller := newDrawPackageController(svc)

	controller.Deps.Operations = &routingDrawOperations{states: make(map[string]quota.DrawState)}
	controller.Deps.ImageReplier = &sessionTargetImageReplies{}
	controller.Deps.ImageCreator = settlementDrawCreator{panicRun: panicRun}

	meta := &types.MessageContext{
		RoomID: testRoomID, UserID: sessionTargetDrawOwner, ThreadID: sessionTargetDrawThread, CanonicalMessageID: "draw-settlement",
	}

	return childSettlementProbe{
		submit: func() {
			controller.HandleDrawImageCommand(t.Context(), meta, parse.ParsedCommand{Accepted: true, Kind: parse.CommandDrawImage, Prompt: "settlement"})
		},
		settled: counter.settled, count: counter.calls.Load, pool: svc.drawPool,
	}
}

type settlementSummaryAnalytics struct {
	summaryThrottleAnalyticsStub

	panicRun bool
}

func (a settlementSummaryAnalytics) QueryRecentMessages(ctx context.Context, req iris.QueryRecentMessagesRequest) (*iris.RecentMessagesResponse, error) {
	if a.panicRun {
		panic(childSettlementPanic)
	}

	return a.summaryThrottleAnalyticsStub.QueryRecentMessages(ctx, req)
}

func newSummarySettlementProbe(t *testing.T, panicRun bool) childSettlementProbe {
	t.Helper()

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
		ChatAnalytics:          settlementSummaryAnalytics{panicRun: panicRun},
		ChatSummaryCursorStore: newFakeCursorStore(),
	})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Error(err)
		}
	})

	counter := newChildSettlementCounter()
	meta := &types.MessageContext{RoomID: "1", UserID: "7", CanonicalMessageID: "summary-settlement"}

	return childSettlementProbe{
		submit: func() {
			svc.controllers.chatStats.HandleChatSummaryCommand(t.Context(), meta, parse.ParsedCommand{}, counter.observe)
		},
		settled: counter.settled, count: counter.calls.Load, pool: svc.chatSummaryPool,
	}
}
