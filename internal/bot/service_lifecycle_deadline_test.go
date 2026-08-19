package bot

import (
	"context"
	"errors"
	"fmt"
	"sync"
	"testing"
	"time"

	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type blockingClosePool struct {
	started chan struct{}
	release chan struct{}
	once    sync.Once
}

type panickingClosePool struct{}

func newManagedPoolForTest(t *testing.T, workers, queueSize int) *workerpool.ManagedPool {
	t.Helper()

	pool, err := workerpool.NewManagedPool(workerpool.ManagedConfig{
		Workers:             workers,
		QueueSize:           queueSize,
		FinalizeTimeout:     5 * time.Second,
		FinalizeConcurrency: workers,
		FinalizeQueueSize:   workers + queueSize,
	})
	if err != nil {
		t.Fatalf("NewManagedPool() error = %v", err)
	}

	return pool
}

func (panickingClosePool) TrySubmitResult(workerpool.JobSpec) workerpool.ManagedSubmitResult {
	return workerpool.ManagedSubmitResult{}
}

func (panickingClosePool) CloseContext(context.Context) error {
	panic("close panic")
}

func (p *blockingClosePool) TrySubmitResult(workerpool.JobSpec) workerpool.ManagedSubmitResult {
	return workerpool.ManagedSubmitResult{}
}

func (p *blockingClosePool) CloseContext(ctx context.Context) error {
	p.once.Do(func() { close(p.started) })

	select {
	case <-p.release:
		return nil
	case <-ctx.Done():
		return fmt.Errorf("wait for blocking pool release: %w", ctx.Err())
	}
}

func TestServiceCloseContextHonorsDeadline(t *testing.T) {
	t.Parallel()

	pool := newManagedPoolForTest(t, 1, 1)

	t.Cleanup(func() { closeManagedPoolForTest(t, pool) })

	blockRelease := make(chan struct{})
	started := make(chan struct{})

	if result := pool.TrySubmitResult(workerpool.JobSpec{Run: func(context.Context) {
		close(started)
		<-blockRelease
	}}); !result.Accepted {
		t.Fatal("TrySubmitResult().Accepted = false, want true")
	}

	<-started

	svc := &Service{serviceAsyncDeps: &serviceAsyncDeps{commandPool: pool}}

	ctx, cancel := context.WithTimeout(t.Context(), 50*time.Millisecond)
	defer cancel()

	done := make(chan error, 1)

	start := time.Now()

	go func() {
		done <- svc.CloseContext(ctx)
	}()

	select {
	case err := <-done:
		elapsed := time.Since(start)

		close(blockRelease)

		if err == nil {
			t.Fatal("CloseContext() error = nil, want context deadline error")
		}

		if elapsed > 500*time.Millisecond {
			t.Fatalf("CloseContext() returned after %v, want bounded by ctx deadline (~50ms)", elapsed)
		}
	case <-time.After(2 * time.Second):
		close(blockRelease)
		t.Fatal("CloseContext() did not return within 2s; close drain is unbounded by ctx")
	}
}

func TestServiceCloseContextReportsPoolPanic(t *testing.T) {
	t.Parallel()

	service := &Service{serviceAsyncDeps: &serviceAsyncDeps{commandPool: panickingClosePool{}}}
	ctx, cancel := context.WithTimeout(t.Context(), time.Second)

	defer cancel()

	err := service.CloseContext(ctx)
	if !errors.Is(err, errWorkerPoolClosePanic) {
		t.Fatalf("CloseContext() error = %v, want errWorkerPoolClosePanic", err)
	}
}

func TestServiceCloseContextStopsAllPoolsConcurrently(t *testing.T) {
	t.Parallel()

	first := &blockingClosePool{started: make(chan struct{}), release: make(chan struct{})}
	second := &blockingClosePool{started: make(chan struct{}), release: make(chan struct{})}
	svc := &Service{serviceAsyncDeps: &serviceAsyncDeps{commandPool: first, drawPool: second}}
	done := make(chan error, 1)

	go func() { done <- svc.CloseContext(t.Context()) }()

	for name, started := range map[string]<-chan struct{}{"command": first.started, "draw": second.started} {
		select {
		case <-started:
		case <-time.After(100 * time.Millisecond):
			close(first.release)
			close(second.release)
			t.Fatalf("%s pool shutdown did not start concurrently", name)
		}
	}

	close(first.release)
	close(second.release)

	select {
	case err := <-done:
		if err != nil {
			t.Fatalf("CloseContext() error = %v", err)
		}
	case <-time.After(time.Second):
		t.Fatal("CloseContext() did not finish")
	}
}

func TestCommandJobTimeoutUsesPerKindBudget(t *testing.T) {
	t.Parallel()

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubStreamGenerator{answer: testActionAnswer}, &stubReplier{}, allowGuard{}, &stubMetrics{}, Options{
		GenerationTimeout:  45 * time.Second,
		ImageVisionTimeout: 90 * time.Second,
		AsyncOptions:       AsyncOptions{CommandAskJobTimeout: 10*time.Minute + 15*time.Second},
		LawOptions: LawOptions{
			LawKeywordExtractionTimeout: 12 * time.Second,
		},
		StreamOptions: StreamOptions{StreamGenerationTimeout: 10 * time.Minute},
	})

	tests := []struct {
		kind string
		want time.Duration
	}{
		{kind: "ask", want: 10*time.Minute + 15*time.Second},
		{kind: string(userLockScopeImage), want: 135 * time.Second},
		{kind: "law", want: 90 * time.Second},
		{kind: "sim", want: 90 * time.Second},
		{kind: "other", want: 45 * time.Second},
	}
	for _, test := range tests {
		if got := commandJobTimeout(svc, test.kind); got != test.want {
			t.Errorf("commandJobTimeout(%q) = %v, want %v", test.kind, got, test.want)
		}
	}
}

func TestNewCommandPoolUsesManagedRuntime(t *testing.T) {
	t.Parallel()

	opts := withDefaultOptions(&Options{})
	applyTestWorkerOptions(opts)

	pool, err := newCommandPool(opts)
	if err != nil {
		t.Fatal(err)
	}

	managed, ok := any(pool).(*workerpool.ManagedPool)

	if !ok {
		t.Fatalf("newCommandPool() = %T, want *workerpool.ManagedPool", pool)
	}

	ctx, cancel := context.WithTimeout(t.Context(), time.Second)

	defer cancel()

	if err := managed.CloseContext(ctx); err != nil {
		t.Fatalf("CloseContext() error = %v", err)
	}
}

func TestEnqueueCommandJobUsesPerKindBudgetAtDequeue(t *testing.T) {
	t.Parallel()

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubStreamGenerator{answer: testActionAnswer}, &stubReplier{}, allowGuard{}, &stubMetrics{}, Options{
		GenerationTimeout:  45 * time.Second,
		ImageVisionTimeout: 90 * time.Second,
		AsyncOptions:       AsyncOptions{CommandAskJobTimeout: 10*time.Minute + 15*time.Second},
		LawOptions: LawOptions{
			LawKeywordExtractionTimeout: 12 * time.Second,
		},
		StreamOptions: StreamOptions{StreamGenerationTimeout: 10 * time.Minute},
	})

	svc.inlineCommandJobs = false

	pool := newManagedPoolForTest(t, 1, 1)

	t.Cleanup(func() { closeManagedPoolForTest(t, pool) })

	svc.commandPool = pool

	remaining := make(chan time.Duration, 1)

	if ok := enqueueCommandJob(t.Context(), svc, "law", &types.MessageContext{UserID: "user-1"}, func() {}, func(jobCtx context.Context, _ *types.MessageContext) {
		deadline, hasDeadline := jobCtx.Deadline()
		if !hasDeadline {
			remaining <- 0
			return
		}

		remaining <- time.Until(deadline)
	}); !ok {
		t.Fatal("enqueueCommandJob() = false")
	}

	got := <-remaining
	want := 90 * time.Second

	if got < want-time.Second || got > want+time.Second {
		t.Fatalf("law job remaining = %v, want ~%v; stream budget must not leak", got, want)
	}
}

func TestEnqueueCommandJobContextCarriesCeilingDeadline(t *testing.T) {
	t.Parallel()

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, &stubMetrics{}, Options{
		GenerationTimeout: 45 * time.Second,
		StreamOptions:     StreamOptions{StreamGenerationTimeout: 3 * time.Minute},
	})

	svc.inlineCommandJobs = false

	pool := newManagedPoolForTest(t, 1, 1)

	t.Cleanup(func() { closeManagedPoolForTest(t, pool) })

	svc.commandPool = pool

	wantCeiling := commandJobTimeout(svc, "ask")

	type observed struct {
		deadline time.Time
		ok       bool
	}

	result := make(chan observed, 1)

	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}

	enqueuedAt := time.Now()

	ok := enqueueCommandJob(t.Context(), svc, "ask", meta, func() {}, func(jobCtx context.Context, _ *types.MessageContext) {
		dl, has := jobCtx.Deadline()
		result <- observed{deadline: dl, ok: has}
	})
	if !ok {
		t.Fatal("enqueueCommandJob() = false, want true")
	}

	select {
	case got := <-result:
		if !got.ok {
			t.Fatal("job ctx has no Deadline; detached job context carries no real deadline")
		}

		gotCeiling := got.deadline.Sub(enqueuedAt)

		if gotCeiling < wantCeiling-time.Second || gotCeiling > wantCeiling+5*time.Second {
			t.Fatalf("job ceiling = %v, want ~%v", gotCeiling, wantCeiling)
		}
	case <-time.After(2 * time.Second):
		t.Fatal("command job did not run within 2s")
	}
}

func TestEnqueueCommandJobCeilingSurvivesExpiredInboundDeadline(t *testing.T) {
	t.Parallel()

	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, &stubMetrics{}, Options{
		GenerationTimeout: 45 * time.Second,
	})

	svc.inlineCommandJobs = false

	pool := newManagedPoolForTest(t, 1, 1)

	t.Cleanup(func() { closeManagedPoolForTest(t, pool) })

	svc.commandPool = pool

	expired, cancelExpired := context.WithDeadline(t.Context(), time.Now().Add(-time.Second))
	defer cancelExpired()

	type observed struct {
		err       error
		remaining time.Duration
		ok        bool
	}

	result := make(chan observed, 1)

	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}

	if ok := enqueueCommandJob(expired, svc, "ask", meta, func() {}, func(jobCtx context.Context, _ *types.MessageContext) {
		dl, has := jobCtx.Deadline()
		result <- observed{err: jobCtx.Err(), remaining: time.Until(dl), ok: has}
	}); !ok {
		t.Fatal("enqueueCommandJob() = false, want true")
	}

	want := commandJobTimeout(svc, "ask")

	select {
	case got := <-result:
		if got.err != nil {
			t.Fatalf("job ctx already expired at start (%v); queue wait must not consume the job ceiling", got.err)
		}

		if !got.ok || got.remaining < want-time.Second || got.remaining > want+5*time.Second {
			t.Fatalf("job ceiling remaining = %v, want ~%v measured from job start", got.remaining, want)
		}
	case <-time.After(2 * time.Second):
		t.Fatal("command job did not run within 2s")
	}
}

func closeManagedPoolForTest(t *testing.T, pool *workerpool.ManagedPool) {
	t.Helper()

	//nolint:usetesting // Cleanup은 t.Context가 취소된 뒤 실행되므로 독립된 bounded context가 필요하다.
	ctx, cancel := context.WithTimeout(context.Background(), time.Second)

	defer cancel()

	if err := pool.CloseContext(ctx); err != nil {
		t.Errorf("CloseContext() error = %v", err)
	}
}
