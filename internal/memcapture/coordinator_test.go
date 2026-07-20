package memcapture

import (
	"context"
	"errors"
	"sync"
	"testing"
	"time"

	"github.com/park285/shared-go/pkg/workerpool"
	"golang.org/x/time/rate"
)

type fakePublisher struct {
	mu    sync.Mutex
	calls []CaptureRequest
	err   error
}

func (f *fakePublisher) Publish(_ context.Context, input *CaptureRequest) error {
	f.mu.Lock()
	defer f.mu.Unlock()

	if input != nil {
		f.calls = append(f.calls, *input)
	}

	return f.err
}

func (f *fakePublisher) snapshot() []CaptureRequest {
	f.mu.Lock()
	defer f.mu.Unlock()

	out := make([]CaptureRequest, len(f.calls))
	copy(out, f.calls)

	return out
}

type fakeMetrics struct {
	mu             sync.Mutex
	enqueueFailure int
	staleDrops     int
}

func (m *fakeMetrics) ObserveBotMemoryCaptureStaleDrop() {
	m.mu.Lock()
	defer m.mu.Unlock()

	m.staleDrops++
}

func (m *fakeMetrics) ObserveBotMemoryCaptureEnqueueFailure() {
	m.mu.Lock()
	defer m.mu.Unlock()

	m.enqueueFailure++
}

func (m *fakeMetrics) failureCount() int {
	m.mu.Lock()
	defer m.mu.Unlock()

	return m.enqueueFailure
}

func (m *fakeMetrics) staleDropCount() int {
	m.mu.Lock()
	defer m.mu.Unlock()

	return m.staleDrops
}

// inlineQueue는 TrySubmit을 즉시 동기 실행하여 goroutine 비결정성을 제거한다.
type inlineQueue struct {
	submitted int
	last      workerpool.JobSpec
}

func (q *inlineQueue) TrySubmit(task workerpool.JobSpec) bool {
	q.submitted++

	q.last = task

	task.Run(context.WithoutCancel(task.Context))

	if task.Finalize != nil {
		task.Finalize(context.Background(), workerpool.JobOutcomeSuccess)
	}

	return true
}

// rejectingQueue는 큐 포화를 흉내내 TrySubmit이 항상 false를 반환한다.
type rejectingQueue struct {
	submitted int
}

type staleQueue struct{}

func (staleQueue) TrySubmit(task workerpool.JobSpec) bool {
	if task.Finalize != nil {
		task.Finalize(context.Background(), workerpool.JobOutcomeStale)
	}

	return true
}

func (q *rejectingQueue) TrySubmit(task workerpool.JobSpec) bool {
	q.submitted++

	if task.Finalize != nil {
		task.Finalize(context.Background(), workerpool.JobOutcomeRejected)
	}

	return false
}

func TestEnqueueNilPoolPublishesInline(t *testing.T) {
	pub := &fakePublisher{}
	metrics := &fakeMetrics{}
	c := NewCoordinator(pub, time.Second, nil, nil, nil, metrics)

	c.Enqueue(t.Context(), "room1", "user1", "thread1", "prompt", "answer", "model-x")

	calls := pub.snapshot()
	if len(calls) != 1 {
		t.Fatalf("expected 1 publish, got %d", len(calls))
	}

	got := calls[0]
	if got.RoomID != "room1" || got.UserID != "user1" || got.ThreadID != "thread1" {
		t.Fatalf("routing fields not forwarded: %+v", got)
	}

	if got.Prompt != "prompt" || got.Answer != "answer" || got.Model != "model-x" {
		t.Fatalf("content fields not forwarded: %+v", got)
	}

	if got.CaptureID == "" {
		t.Fatal("expected generated CaptureID, got empty")
	}

	if got.When.IsZero() {
		t.Fatal("expected non-zero When timestamp")
	}

	if got.When.Location() != time.UTC {
		t.Fatalf("expected When in UTC, got %s", got.When.Location())
	}

	if metrics.failureCount() != 0 {
		t.Fatalf("expected no enqueue failures, got %d", metrics.failureCount())
	}
}

func TestEnqueueWithPoolSubmitsTaskThenPublishes(t *testing.T) {
	pub := &fakePublisher{}
	metrics := &fakeMetrics{}
	queue := &inlineQueue{}
	c := NewCoordinator(pub, time.Second, queue, nil, nil, metrics)

	c.Enqueue(t.Context(), "room2", "user2", "thread2", "p", "a", "model")

	if queue.submitted != 1 {
		t.Fatalf("expected 1 TrySubmit, got %d", queue.submitted)
	}

	if got := len(pub.snapshot()); got != 1 {
		t.Fatalf("expected 1 publish via submitted task, got %d", got)
	}

	if metrics.failureCount() != 0 {
		t.Fatalf("expected no enqueue failures, got %d", metrics.failureCount())
	}
}

func TestManagedCaptureWiresQueueAgeTimeoutAndCommitReserve(t *testing.T) {
	pub := &fakePublisher{}
	queue := &inlineQueue{}
	c := NewManagedCoordinator(pub, Config{
		JobTimeout:      20 * time.Second,
		MaxQueueAge:     30 * time.Second,
		DBCommitReserve: 3 * time.Second,
	}, queue, nil, nil, &fakeMetrics{})

	c.Enqueue(t.Context(), "room", "user", "thread", "p", "a", "model")

	if queue.last.Timeout != 20*time.Second || queue.last.MaxQueueAge != 30*time.Second {
		t.Fatalf("job policy = timeout:%v maxQueueAge:%v", queue.last.Timeout, queue.last.MaxQueueAge)
	}

	calls := pub.snapshot()
	if len(calls) != 1 || calls[0].CommitReserve != 3*time.Second {
		t.Fatalf("capture requests = %#v, want commit reserve 3s", calls)
	}
}

func TestEnqueueQueueFullDropsAndCountsFailure(t *testing.T) {
	pub := &fakePublisher{}
	metrics := &fakeMetrics{}
	queue := &rejectingQueue{}
	c := NewCoordinator(pub, time.Second, queue, nil, nil, metrics)

	c.Enqueue(t.Context(), "room3", "user3", "thread3", "p", "a", "model")

	if queue.submitted != 1 {
		t.Fatalf("expected 1 rejected TrySubmit, got %d", queue.submitted)
	}

	if got := len(pub.snapshot()); got != 0 {
		t.Fatalf("expected publish dropped on queue full, got %d", got)
	}

	if metrics.failureCount() != 1 {
		t.Fatalf("expected 1 enqueue failure on queue full, got %d", metrics.failureCount())
	}
}

func TestEnqueueStaleDropHasDedicatedMetric(t *testing.T) {
	metrics := &fakeMetrics{}
	c := NewManagedCoordinator(&fakePublisher{}, Config{
		JobTimeout:  time.Second,
		MaxQueueAge: 20 * time.Millisecond,
	}, staleQueue{}, nil, nil, metrics)

	c.Enqueue(t.Context(), "room-stale", "user", "thread", "p", "a", "model")

	if metrics.staleDropCount() != 1 {
		t.Fatalf("stale drops = %d, want 1", metrics.staleDropCount())
	}
}

func TestPublishFailureCountsFailureAndDoesNotPanic(t *testing.T) {
	pub := &fakePublisher{err: errors.New("publish boom")}
	metrics := &fakeMetrics{}
	c := NewCoordinator(pub, time.Second, nil, nil, nil, metrics)

	c.Enqueue(t.Context(), "room4", "user4", "thread4", "p", "a", "model")

	if got := len(pub.snapshot()); got != 1 {
		t.Fatalf("expected publish attempted once, got %d", got)
	}

	if metrics.failureCount() != 1 {
		t.Fatalf("expected 1 failure on publish error, got %d", metrics.failureCount())
	}
}

func TestCaptureWaitsForManagedPublishAndPreservesCaptureID(t *testing.T) {
	pub := &fakePublisher{}
	queue := &inlineQueue{}
	c := NewCoordinator(pub, time.Second, queue, nil, nil, &fakeMetrics{})

	for range 2 {
		if err := c.Capture(t.Context(), "cap-stable", "room", "user", "thread", "prompt", "answer", "model"); err != nil {
			t.Fatalf("Capture() error = %v", err)
		}
	}

	calls := pub.snapshot()
	if len(calls) != 2 || calls[0].CaptureID != "cap-stable" || calls[1].CaptureID != "cap-stable" {
		t.Fatalf("capture requests = %#v, want two publishes with stable ID", calls)
	}
}

func TestCaptureQueueFullReturnsFailureBeforePublish(t *testing.T) {
	pub := &fakePublisher{}
	metrics := &fakeMetrics{}
	c := NewCoordinator(pub, time.Second, &rejectingQueue{}, nil, nil, metrics)

	err := c.Capture(t.Context(), "cap-queue-full", "room", "user", "thread", "prompt", "answer", "model")
	if err == nil {
		t.Fatal("Capture() error = nil, want queue-full failure")
	}

	if len(pub.snapshot()) != 0 {
		t.Fatal("publisher called after queue rejection")
	}

	if metrics.failureCount() != 1 {
		t.Fatalf("failure metric = %d, want 1", metrics.failureCount())
	}
}

func TestCapturePublishFailureReturnsFailure(t *testing.T) {
	pub := &fakePublisher{err: errors.New("publish boom")}
	c := NewCoordinator(pub, time.Second, &inlineQueue{}, nil, nil, &fakeMetrics{})

	if err := c.Capture(t.Context(), "cap-publish-fail", "room", "user", "thread", "prompt", "answer", "model"); err == nil {
		t.Fatal("Capture() error = nil, want publish failure")
	}

	if len(pub.snapshot()) != 1 {
		t.Fatal("publisher attempt not observed")
	}
}

func TestRateLimiterDenialSkipsPublishAndCountsFailure(t *testing.T) {
	pub := &fakePublisher{}
	metrics := &fakeMetrics{}
	// burst=0이면 Wait이 즉시 에러를 반환해 publish 이전에 차단된다.
	limiter := rate.NewLimiter(rate.Limit(1), 0)
	c := NewCoordinator(pub, time.Second, nil, limiter, nil, metrics)

	c.Enqueue(t.Context(), "room5", "user5", "thread5", "p", "a", "model")

	if got := len(pub.snapshot()); got != 0 {
		t.Fatalf("expected publish skipped under rate limit denial, got %d", got)
	}

	if metrics.failureCount() != 1 {
		t.Fatalf("expected 1 failure on rate limit denial, got %d", metrics.failureCount())
	}
}

func TestRateLimiterAllowedProceedsToPublish(t *testing.T) {
	pub := &fakePublisher{}
	metrics := &fakeMetrics{}
	limiter := rate.NewLimiter(rate.Inf, 1)
	c := NewCoordinator(pub, time.Second, nil, limiter, nil, metrics)

	c.Enqueue(t.Context(), "room6", "user6", "thread6", "p", "a", "model")

	if got := len(pub.snapshot()); got != 1 {
		t.Fatalf("expected publish under allowing limiter, got %d", got)
	}

	if metrics.failureCount() != 0 {
		t.Fatalf("expected no failures under allowing limiter, got %d", metrics.failureCount())
	}
}

func TestNilCoordinatorEnqueueIsNoOp(t *testing.T) {
	var c *Coordinator

	// nil receiver에서 panic 없이 즉시 반환되어야 한다.
	c.Enqueue(t.Context(), "room", "user", "thread", "p", "a", "model")
}

func TestNilPublisherPublishIsNoOp(t *testing.T) {
	metrics := &fakeMetrics{}
	c := NewCoordinator(nil, time.Second, nil, nil, nil, metrics)

	c.Enqueue(t.Context(), "room", "user", "thread", "p", "a", "model")

	if metrics.failureCount() != 0 {
		t.Fatalf("expected no failure metric for nil publisher no-op, got %d", metrics.failureCount())
	}
}

func TestNewMetricsNilUsesNoopWithoutPanic(t *testing.T) {
	pub := &fakePublisher{err: errors.New("boom")}
	c := NewCoordinator(pub, time.Second, &rejectingQueue{}, nil, nil, nil)

	// metrics가 nil이면 noopMetrics로 대체되어 큐 포화 경로에서도 panic하지 않아야 한다.
	c.Enqueue(t.Context(), "room", "user", "thread", "p", "a", "model")
}

func TestManagedCaptureJobUsesDequeueContextAfterCallerCancel(t *testing.T) {
	pub := &fakePublisher{}
	metrics := &fakeMetrics{}
	c := NewCoordinator(pub, time.Second, &inlineQueue{}, nil, nil, metrics)

	ctx, cancel := context.WithCancel(t.Context())
	cancel() // 호출자 컨텍스트를 미리 취소

	c.Enqueue(ctx, "room7", "user7", "thread7", "p", "a", "model")

	// 실제 ManagedPool과 같은 dequeue context를 쓰므로 webhook 취소가 capture budget으로 전파되지 않는다.
	if got := len(pub.snapshot()); got != 1 {
		t.Fatalf("expected publish to proceed despite caller cancel, got %d", got)
	}
}
