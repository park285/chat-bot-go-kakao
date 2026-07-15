package observability

import (
	"net/http"
	"slices"
	"strconv"
	"time"

	"github.com/park285/shared-go/pkg/obsmetrics"
)

type WorkerPoolDiagnostics struct {
	QueueDepth                   int
	InFlight                     int
	OldestQueueAge               time.Duration
	Outcomes                     map[string]uint64
	FinalizerQueueDepth          int
	FinalizerInFlight            int
	FinalizerReservations        int
	FinalizerCapacity            int
	FinalizerTimedOut            uint64
	FinalizerCompletedLate       uint64
	FinalizerReservationRejected uint64
	FinalizerPanicked            uint64
}

func (m *Metrics) ObserveBotMemoryCaptureStaleDrop() {
	if m != nil {
		m.botMemoryCaptureStaleDrops.Add(1)
	}
}

func (m *Metrics) ObserveWorkerProfile(expectedHash, observedHash string, observedAt time.Time) {
	if m == nil {
		return
	}

	match := int64(0)

	if expectedHash != "" && expectedHash == observedHash {
		match = 1
	} else {
		m.workerProfileDrift.Add(1)
	}

	m.workerProfileMatch.Store(match)
	m.irisProfileObservedAt.Store(observedAt.UTC().Unix())
}

func (m *Metrics) SetWorkerDiagnosticsSource(source func() map[string]WorkerPoolDiagnostics) {
	if m == nil {
		return
	}

	m.workerDiagnosticsMu.Lock()

	m.workerDiagnosticsSource = source
	m.workerDiagnosticsMu.Unlock()
}

func (m *Metrics) writeWorkerDiagnostics(w http.ResponseWriter) bool {
	m.workerDiagnosticsMu.RLock()

	source := m.workerDiagnosticsSource
	m.workerDiagnosticsMu.RUnlock()

	if source == nil {
		return true
	}

	diagnostics := source()
	lanes := make([]string, 0, len(diagnostics))

	for lane := range diagnostics {
		lanes = append(lanes, lane)
	}

	slices.Sort(lanes)

	outcomes := []string{"success", "rejected", "stale", "panic", "shutdown", "timeout", "canceled"}

	for _, lane := range lanes {
		diagnostic := diagnostics[lane]
		labels := obsmetrics.Labels{"lane": lane}

		if !obsmetrics.WriteGaugeWithLabels(w, "chat_bot_worker_queue_depth", "Current managed worker queue depth.", labels, strconv.Itoa(diagnostic.QueueDepth)) ||
			!obsmetrics.WriteGaugeWithLabels(w, "chat_bot_worker_in_flight", "Current managed worker in-flight jobs.", labels, strconv.Itoa(diagnostic.InFlight)) ||
			!obsmetrics.WriteGaugeWithLabels(w, "chat_bot_worker_oldest_queue_age_seconds", "Age in seconds of the oldest queued managed job.", labels, strconv.FormatFloat(diagnostic.OldestQueueAge.Seconds(), 'g', -1, 64)) ||
			!obsmetrics.WriteGaugeWithLabels(w, "chat_bot_worker_finalizer_queue_depth", "Current managed worker finalizer queue depth.", labels, strconv.Itoa(diagnostic.FinalizerQueueDepth)) ||
			!obsmetrics.WriteGaugeWithLabels(w, "chat_bot_worker_finalizer_in_flight", "Current managed worker finalizer in-flight callbacks.", labels, strconv.Itoa(diagnostic.FinalizerInFlight)) ||
			!obsmetrics.WriteGaugeWithLabels(w, "chat_bot_worker_finalizer_reservations", "Current managed worker finalizer reservations.", labels, strconv.Itoa(diagnostic.FinalizerReservations)) ||
			!obsmetrics.WriteGaugeWithLabels(w, "chat_bot_worker_finalizer_capacity", "Managed worker finalizer reservation capacity.", labels, strconv.Itoa(diagnostic.FinalizerCapacity)) ||
			!obsmetrics.WriteCounterWithLabels(w, "chat_bot_worker_finalizer_timed_out_total", "Managed worker finalizer callbacks that timed out.", labels, diagnostic.FinalizerTimedOut) ||
			!obsmetrics.WriteCounterWithLabels(w, "chat_bot_worker_finalizer_completed_late_total", "Managed worker finalizer callbacks that completed after timeout.", labels, diagnostic.FinalizerCompletedLate) ||
			!obsmetrics.WriteCounterWithLabels(w, "chat_bot_worker_finalizer_reservation_rejected_total", "Managed worker finalizer reservation rejections.", labels, diagnostic.FinalizerReservationRejected) ||
			!obsmetrics.WriteCounterWithLabels(w, "chat_bot_worker_finalizer_panicked_total", "Managed worker finalizer callback panics.", labels, diagnostic.FinalizerPanicked) {
			return false
		}

		for _, outcome := range outcomes {
			if !obsmetrics.WriteCounterWithLabels(w, "chat_bot_worker_outcomes_total", "Managed worker outcomes by lane and cause.", obsmetrics.Labels{"lane": lane, "outcome": outcome}, diagnostic.Outcomes[outcome]) {
				return false
			}
		}
	}

	return true
}
