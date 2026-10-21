package webhookinbox

import (
	"testing"

	"github.com/park285/shared-go/v2/pkg/workerpool"
)

func TestProcessingTrackerReportsSynchronousFailure(t *testing.T) {
	t.Parallel()

	var got workerpool.JobOutcome

	ctx, tracker := withProcessingTracker(t.Context(), func(outcome workerpool.JobOutcome) {
		got = outcome
	})

	ReportProcessingFailure(ctx)
	tracker.seal()
	tracker.finishParent(workerpool.JobOutcomeSuccess)

	if got != JobOutcomeFailed {
		t.Fatalf("processing outcome = %q, want %q", got, JobOutcomeFailed)
	}
}

func TestProcessingTrackerChildRejectionOverridesParentSuccess(t *testing.T) {
	t.Parallel()

	var got workerpool.JobOutcome

	ctx, tracker := withProcessingTracker(t.Context(), func(outcome workerpool.JobOutcome) {
		got = outcome
	})

	finish := BeginManagedChild(ctx)
	finish(workerpool.JobOutcomeRejected)
	tracker.seal()
	tracker.finishParent(workerpool.JobOutcomeSuccess)

	if got != workerpool.JobOutcomeRejected {
		t.Fatalf("processing outcome = %q, want %q", got, workerpool.JobOutcomeRejected)
	}
}

func TestProcessingTrackerFailureWinsOverChildRejection(t *testing.T) {
	t.Parallel()

	var got workerpool.JobOutcome

	ctx, tracker := withProcessingTracker(t.Context(), func(outcome workerpool.JobOutcome) {
		got = outcome
	})

	finish := BeginManagedChild(ctx)
	finish(workerpool.JobOutcomeRejected)
	ReportProcessingFailure(ctx)
	tracker.seal()
	tracker.finishParent(workerpool.JobOutcomeSuccess)

	if got != JobOutcomeFailed {
		t.Fatalf("processing outcome = %q, want %q", got, JobOutcomeFailed)
	}
}

func TestProcessingTrackerPermanentFailureWinsOverRetryableFailure(t *testing.T) {
	t.Parallel()

	var got workerpool.JobOutcome

	ctx, tracker := withProcessingTracker(t.Context(), func(outcome workerpool.JobOutcome) {
		got = outcome
	})

	ReportProcessingFailure(ctx)
	ReportProcessingPermanentFailure(ctx)
	tracker.seal()
	tracker.finishParent(workerpool.JobOutcomeSuccess)

	if got != JobOutcomePermanentFailure {
		t.Fatalf("processing outcome = %q, want %q", got, JobOutcomePermanentFailure)
	}
}

func TestProcessingTrackerChildCompletionRunsExactlyOnce(t *testing.T) {
	t.Parallel()

	completed := 0

	var got workerpool.JobOutcome

	ctx, tracker := withProcessingTracker(t.Context(), func(outcome workerpool.JobOutcome) {
		completed++

		got = outcome
	})
	finishChild := BeginManagedChild(ctx)

	tracker.seal()
	tracker.finishParent(workerpool.JobOutcomeSuccess)
	finishChild(JobOutcomePermanentFailure)
	finishChild(workerpool.JobOutcomeTimeout)

	if completed != 1 {
		t.Fatalf("durable completion count = %d, want 1", completed)
	}

	if got != JobOutcomePermanentFailure {
		t.Fatalf("durable completion outcome = %q, want %q", got, JobOutcomePermanentFailure)
	}
}

func TestProcessingTrackerUnknownWaitsForJoinAndDominatesFailure(t *testing.T) {
	t.Parallel()

	var got workerpool.JobOutcome

	ctx, tracker := withProcessingTracker(t.Context(), func(outcome workerpool.JobOutcome) { got = outcome })
	finish := BeginManagedChild(ctx)
	ReportProcessingUnknown(ctx)
	tracker.finishParent(workerpool.JobOutcomeCanceled)

	if got != "" {
		t.Fatal("unknown outcome finalized before child joined")
	}

	finish(JobOutcomePermanentFailure)

	if got != JobOutcomeUnknown {
		t.Fatalf("outcome=%s, want outcome_unknown", got)
	}
}
