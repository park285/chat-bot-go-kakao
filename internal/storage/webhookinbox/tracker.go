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
	tracker := &processingTracker{active: 1, outcome: workerpool.JobOutcomeSuccess, complete: complete}

	return context.WithValue(ctx, processingTrackerContextKey{}, tracker), tracker
}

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

func ReportProcessingFailure(ctx context.Context) {
	reportProcessingOutcome(ctx, JobOutcomeFailed)
}

func ReportProcessingPermanentFailure(ctx context.Context) {
	reportProcessingOutcome(ctx, JobOutcomePermanentFailure)
}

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
