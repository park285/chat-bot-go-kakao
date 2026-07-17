package webhookinbox

import (
	"testing"

	"github.com/park285/shared-go/pkg/workerpool"
)

func TestProcessingTrackerReportsSynchronousFailure(t *testing.T) {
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
