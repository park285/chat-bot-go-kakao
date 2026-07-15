package app

import (
	"testing"

	"github.com/park285/shared-go/pkg/workerpool"
)

func TestConvertWorkerPoolSnapshotIncludesFinalizerDiagnostics(t *testing.T) {
	t.Parallel()

	diagnostics := convertWorkerPoolSnapshot(workerpool.ManagedSnapshot{
		Finalizer: workerpool.ManagedFinalizerSnapshot{
			QueueDepth:          1,
			InFlight:            2,
			Reservations:        3,
			QueueSize:           4,
			TimedOut:            5,
			CompletedLate:       6,
			ReservationRejected: 7,
			Panicked:            8,
		},
	})

	if diagnostics.FinalizerQueueDepth != 1 || diagnostics.FinalizerInFlight != 2 ||
		diagnostics.FinalizerReservations != 3 || diagnostics.FinalizerCapacity != 4 ||
		diagnostics.FinalizerTimedOut != 5 || diagnostics.FinalizerCompletedLate != 6 ||
		diagnostics.FinalizerReservationRejected != 7 || diagnostics.FinalizerPanicked != 8 {
		t.Fatalf("finalizer diagnostics = %+v, want copied snapshot fields", diagnostics)
	}
}
