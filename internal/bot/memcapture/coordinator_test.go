package memcapture

import (
	"context"
	"errors"
	"sync"
	"testing"
	"time"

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

// inlineQueue는 TrySubmit을 즉시 동기 실행하여 goroutine 비결정성을 제거한다.
type inlineQueue struct {
	submitted int
	stopped   bool
}

func (q *inlineQueue) TrySubmit(task func()) bool {
	q.submitted++

	task()

	return true
}

func (q *inlineQueue) StopAndWait() { q.stopped = true }

// rejectingQueue는 큐 포화를 흉내내 TrySubmit이 항상 false를 반환한다.
type rejectingQueue struct {
	submitted int
}

func (q *rejectingQueue) TrySubmit(func()) bool {
	q.submitted++

	return false
}

func (q *rejectingQueue) StopAndWait() {}

func TestEnqueueNilPoolPublishesInline(t *testing.T) {
	pub := &fakePublisher{}
	metrics := &fakeMetrics{}
	c := NewCoordinator(pub, time.Second, nil, nil, nil, metrics)

	c.Enqueue(t.Context(), "room1", "user1", "thread1", "prompt", "answer", "modelAnswer", "model-x")

	calls := pub.snapshot()
	if len(calls) != 1 {
		t.Fatalf("expected 1 publish, got %d", len(calls))
	}

	got := calls[0]
	if got.RoomID != "room1" || got.UserID != "user1" || got.ThreadID != "thread1" {
		t.Fatalf("routing fields not forwarded: %+v", got)
	}

	if got.Prompt != "prompt" || got.Answer != "answer" || got.ModelAnswer != "modelAnswer" || got.Model != "model-x" {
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

	c.Enqueue(t.Context(), "room2", "user2", "thread2", "p", "a", "m", "model")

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

func TestEnqueueQueueFullDropsAndCountsFailure(t *testing.T) {
	pub := &fakePublisher{}
	metrics := &fakeMetrics{}
	queue := &rejectingQueue{}
	c := NewCoordinator(pub, time.Second, queue, nil, nil, metrics)

	c.Enqueue(t.Context(), "room3", "user3", "thread3", "p", "a", "m", "model")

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

func TestPublishFailureCountsFailureAndDoesNotPanic(t *testing.T) {
	pub := &fakePublisher{err: errors.New("publish boom")}
	metrics := &fakeMetrics{}
	c := NewCoordinator(pub, time.Second, nil, nil, nil, metrics)

	c.Enqueue(t.Context(), "room4", "user4", "thread4", "p", "a", "m", "model")

	if got := len(pub.snapshot()); got != 1 {
		t.Fatalf("expected publish attempted once, got %d", got)
	}

	if metrics.failureCount() != 1 {
		t.Fatalf("expected 1 failure on publish error, got %d", metrics.failureCount())
	}
}

func TestRateLimiterDenialSkipsPublishAndCountsFailure(t *testing.T) {
	pub := &fakePublisher{}
	metrics := &fakeMetrics{}
	// burst=0이면 Wait이 즉시 에러를 반환해 publish 이전에 차단된다.
	limiter := rate.NewLimiter(rate.Limit(1), 0)
	c := NewCoordinator(pub, time.Second, nil, limiter, nil, metrics)

	c.Enqueue(t.Context(), "room5", "user5", "thread5", "p", "a", "m", "model")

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

	c.Enqueue(t.Context(), "room6", "user6", "thread6", "p", "a", "m", "model")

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
	c.Enqueue(t.Context(), "room", "user", "thread", "p", "a", "m", "model")
}

func TestNilPublisherPublishIsNoOp(t *testing.T) {
	metrics := &fakeMetrics{}
	c := NewCoordinator(nil, time.Second, nil, nil, nil, metrics)

	c.Enqueue(t.Context(), "room", "user", "thread", "p", "a", "m", "model")

	if metrics.failureCount() != 0 {
		t.Fatalf("expected no failure metric for nil publisher no-op, got %d", metrics.failureCount())
	}
}

func TestNewMetricsNilUsesNoopWithoutPanic(t *testing.T) {
	pub := &fakePublisher{err: errors.New("boom")}
	c := NewCoordinator(pub, time.Second, &rejectingQueue{}, nil, nil, nil)

	// metrics가 nil이면 noopMetrics로 대체되어 큐 포화 경로에서도 panic하지 않아야 한다.
	c.Enqueue(t.Context(), "room", "user", "thread", "p", "a", "m", "model")
}

func TestPublishUsesDetachedTimeoutNotCallerCancel(t *testing.T) {
	pub := &fakePublisher{}
	metrics := &fakeMetrics{}
	c := NewCoordinator(pub, time.Second, nil, nil, nil, metrics)

	ctx, cancel := context.WithCancel(t.Context())
	cancel() // 호출자 컨텍스트를 미리 취소

	c.Enqueue(ctx, "room7", "user7", "thread7", "p", "a", "m", "model")

	// publish는 context.WithoutCancel로 detach하므로 취소된 호출자 ctx에도 진행된다.
	if got := len(pub.snapshot()); got != 1 {
		t.Fatalf("expected publish to proceed despite caller cancel, got %d", got)
	}
}
