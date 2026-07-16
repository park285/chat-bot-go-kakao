package webhookinbox

import (
	"context"
	"sync"

	"github.com/park285/shared-go/pkg/workerpool"
)

const (
	JobOutcomeFailed           workerpool.JobOutcome = "failed"
	JobOutcomePermanentFailure workerpool.JobOutcome = "permanent"
)

type processingTrackerContextKey struct{}

type processingTracker struct {
	mu         sync.Mutex
	active     int
	sealed     bool
	parentDone bool
	completed  bool
	outcome    workerpool.JobOutcome
	complete   func(workerpool.JobOutcome)
}

func withProcessingTracker(ctx context.Context, complete func(workerpool.JobOutcome)) (context.Context, *processingTracker) {
	// Parent managed job도 participant로 남겨 pool이 실제 outcome을 판정하기 전에
	// child가 없는 요청이 success로 확정되지 않게 한다.
	tracker := &processingTracker{active: 1, outcome: workerpool.JobOutcomeSuccess, complete: complete}

	return context.WithValue(ctx, processingTrackerContextKey{}, tracker), tracker
}

// BeginManagedChild는 현재 durable inbox 처리에 속한 managed job 하나를 등록한다.
// 반환 함수는 해당 job finalizer에서 정확히 한 번 호출해야 한다.
func BeginManagedChild(ctx context.Context) func(workerpool.JobOutcome) {
	tracker, _ := ctx.Value(processingTrackerContextKey{}).(*processingTracker)
	if tracker == nil {
		return func(workerpool.JobOutcome) {}
	}

	tracker.mu.Lock()

	if tracker.sealed || tracker.completed {
		tracker.mu.Unlock()

		return func(workerpool.JobOutcome) {}
	}

	tracker.active++
	tracker.mu.Unlock()

	var once sync.Once

	return func(outcome workerpool.JobOutcome) {
		once.Do(func() { tracker.finishChild(outcome) })
	}
}

// ReportProcessingFailure marks a synchronous downstream failure without prematurely
// completing the parent participant. The durable inbox finalizer will retry the row.
func ReportProcessingFailure(ctx context.Context) {
	reportProcessingOutcome(ctx, JobOutcomeFailed)
}

// ReportProcessingPermanentFailure marks a synchronous validation failure that must
// not be retried for the same durable inbox row.
func ReportProcessingPermanentFailure(ctx context.Context) {
	reportProcessingOutcome(ctx, JobOutcomePermanentFailure)
}

func reportProcessingOutcome(ctx context.Context, outcome workerpool.JobOutcome) {
	tracker, _ := ctx.Value(processingTrackerContextKey{}).(*processingTracker)
	if tracker == nil {
		return
	}

	tracker.recordOutcome(outcome)
}

func (t *processingTracker) recordOutcome(outcome workerpool.JobOutcome) {
	t.mu.Lock()

	if !t.completed {
		t.outcome = combineProcessingOutcome(t.outcome, outcome)
	}

	complete, finalOutcome := t.completionLocked()
	t.mu.Unlock()

	if complete != nil {
		complete(finalOutcome)
	}
}

func (t *processingTracker) seal() {
	t.mu.Lock()

	t.sealed = true

	complete, outcome := t.completionLocked()
	t.mu.Unlock()

	if complete != nil {
		complete(outcome)
	}
}

func (t *processingTracker) finishParent(outcome workerpool.JobOutcome) {
	t.mu.Lock()

	t.sealed = true

	if !t.parentDone {
		t.parentDone = true
		if t.active > 0 {
			t.active--
		}
	}

	t.outcome = combineProcessingOutcome(t.outcome, outcome)

	complete, finalOutcome := t.completionLocked()
	t.mu.Unlock()

	if complete != nil {
		complete(finalOutcome)
	}
}

func (t *processingTracker) finishChild(outcome workerpool.JobOutcome) {
	t.mu.Lock()

	if t.active > 0 {
		t.active--
	}

	t.outcome = combineProcessingOutcome(t.outcome, outcome)

	complete, finalOutcome := t.completionLocked()
	t.mu.Unlock()

	if complete != nil {
		complete(finalOutcome)
	}
}

func (t *processingTracker) completionLocked() (func(workerpool.JobOutcome), workerpool.JobOutcome) {
	if !t.sealed || t.active != 0 || t.completed {
		return nil, ""
	}

	t.completed = true

	return t.complete, t.outcome
}

func combineProcessingOutcome(current, next workerpool.JobOutcome) workerpool.JobOutcome {
	if next == "" || next == workerpool.JobOutcomeSuccess || next == workerpool.JobOutcomeRejected {
		return current
	}

	if current == "" || current == workerpool.JobOutcomeSuccess || current == workerpool.JobOutcomeRejected {
		return next
	}

	if current == workerpool.JobOutcomeStale {
		return current
	}

	if next == workerpool.JobOutcomeStale {
		return next
	}

	if current == JobOutcomePermanentFailure {
		return current
	}

	if next == JobOutcomePermanentFailure {
		return next
	}

	return current
}
