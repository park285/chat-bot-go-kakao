package app

import (
	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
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

type inboxDiagnosticsSource interface {
	Diagnostics() webhookinbox.Diagnostics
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

	bindInboxDiagnostics(metrics, inbox)
}

func bindInboxDiagnostics(metrics *observability.Metrics, inbox any) {
	source, ok := inbox.(inboxDiagnosticsSource)
	if !ok {
		return
	}

	metrics.SetInboxDiagnosticsSource(func() (observability.InboxDiagnostics, bool) {
		return convertInboxDiagnostics(source.Diagnostics()), true
	})
}

func convertInboxDiagnostics(diagnostics webhookinbox.Diagnostics) observability.InboxDiagnostics {
	transitions := make(map[string]uint64, len(diagnostics.Transitions))
	for kind, count := range diagnostics.Transitions {
		transitions[string(kind)] = count
	}

	reasons := make(map[string]uint64, len(diagnostics.DeadReasons))
	for reason, count := range diagnostics.DeadReasons {
		reasons[string(reason)] = count
	}

	return observability.InboxDiagnostics{
		Transitions:    transitions,
		DeadReasons:    reasons,
		DeadRows:       diagnostics.DeadRows,
		OldestRetryAge: diagnostics.OldestRetryAge,
		OldestDeadAge:  diagnostics.OldestDeadAge,
	}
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
