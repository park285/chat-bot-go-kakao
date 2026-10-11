package webhookinbox

import (
	"context"
	"sync"

	"github.com/park285/shared-go/v2/pkg/workerpool"
)

const (
	JobOutcomeFailed           workerpool.JobOutcome = "failed"
	JobOutcomePermanentFailure workerpool.JobOutcome = "permanent"
	JobOutcomeUnknown          workerpool.JobOutcome = "outcome_unknown"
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
	tracker, ok := ctx.Value(processingTrackerContextKey{}).(*processingTracker)
	if !ok || tracker == nil {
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

// ReportProcessingFailure는 부모 처리를 끝내지 않고 동기 하위 처리 실패를 기록한다.
// 영속 inbox 종료 처리기가 해당 행의 재시도를 맡는다.
func ReportProcessingFailure(ctx context.Context) {
	reportProcessingOutcome(ctx, JobOutcomeFailed)
}

// ReportProcessingPermanentFailure는 같은 durable inbox 행을 재시도하면 안 되는 검증 실패를 기록한다.
func ReportProcessingPermanentFailure(ctx context.Context) {
	reportProcessingOutcome(ctx, JobOutcomePermanentFailure)
}

// ReportProcessingUnknown은 재시도로 부작용을 반복할 수 있는 처리를 수동 검토로 남긴다.
func ReportProcessingUnknown(ctx context.Context) {
	reportProcessingOutcome(ctx, JobOutcomeUnknown)
}

func reportProcessingOutcome(ctx context.Context, outcome workerpool.JobOutcome) {
	tracker, ok := ctx.Value(processingTrackerContextKey{}).(*processingTracker)
	if !ok || tracker == nil {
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
	if current == JobOutcomeUnknown || next == JobOutcomeUnknown {
		return JobOutcomeUnknown
	}

	if next == "" || next == workerpool.JobOutcomeSuccess {
		return current
	}

	if current == "" || current == workerpool.JobOutcomeSuccess {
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

	if current == workerpool.JobOutcomeRejected {
		return next
	}

	return current
}
