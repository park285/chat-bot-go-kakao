package app

import (
	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
)

type workerPoolSnapshotSource interface {
	WorkerPoolSnapshots() map[string]workerpool.ManagedSnapshot
}

type compactionPoolSnapshotSource interface {
	CompactionPoolSnapshot() (workerpool.ManagedSnapshot, bool)
}

type managedPoolSnapshotSource interface {
	Snapshot() workerpool.ManagedSnapshot
}

func bindWorkerDiagnostics(metrics *observability.Metrics, botRuntime, sessions, inbox any) {
	if metrics == nil {
		return
	}

	metrics.SetWorkerDiagnosticsSource(func() map[string]observability.WorkerPoolDiagnostics {
		result := make(map[string]observability.WorkerPoolDiagnostics, 5)

		if source, ok := botRuntime.(workerPoolSnapshotSource); ok {
			snapshots := source.WorkerPoolSnapshots()
			for lane := range snapshots {
				result[lane] = convertWorkerPoolSnapshot(snapshots[lane])
			}
		}

		if source, ok := sessions.(compactionPoolSnapshotSource); ok {
			if snapshot, present := source.CompactionPoolSnapshot(); present {
				result["compaction"] = convertWorkerPoolSnapshot(snapshot)
			}
		}

		if source, ok := inbox.(managedPoolSnapshotSource); ok {
			result["inbox"] = convertWorkerPoolSnapshot(source.Snapshot())
		}

		return result
	})
}

func convertWorkerPoolSnapshot(snapshot workerpool.ManagedSnapshot) observability.WorkerPoolDiagnostics {
	outcomes := make(map[string]uint64, len(snapshot.Outcomes))
	for outcome, count := range snapshot.Outcomes {
		outcomes[string(outcome)] = count
	}

	return observability.WorkerPoolDiagnostics{
		QueueDepth:                   snapshot.QueueDepth,
		InFlight:                     snapshot.InFlight,
		OldestQueueAge:               snapshot.OldestQueueAge,
		Outcomes:                     outcomes,
		FinalizerQueueDepth:          snapshot.Finalizer.QueueDepth,
		FinalizerInFlight:            snapshot.Finalizer.InFlight,
		FinalizerReservations:        snapshot.Finalizer.Reservations,
		FinalizerCapacity:            snapshot.Finalizer.QueueSize,
		FinalizerTimedOut:            snapshot.Finalizer.TimedOut,
		FinalizerCompletedLate:       snapshot.Finalizer.CompletedLate,
		FinalizerReservationRejected: snapshot.Finalizer.ReservationRejected,
		FinalizerPanicked:            snapshot.Finalizer.Panicked,
	}
}
