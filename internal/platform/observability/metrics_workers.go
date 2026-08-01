package observability

import (
	"io"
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

type laneGaugeFamily struct {
	name  string
	help  string
	value func(WorkerPoolDiagnostics) string
}

type laneCounterFamily struct {
	name  string
	help  string
	value func(WorkerPoolDiagnostics) uint64
}

var workerOutcomeKinds = []string{"success", "rejected", "stale", "panic", "shutdown", "timeout", "canceled", "failed", permanentLabel}

var workerLaneGaugeFamilies = []laneGaugeFamily{
	{
		name:  "chat_bot_worker_queue_depth",
		help:  "Current managed worker queue depth.",
		value: func(d WorkerPoolDiagnostics) string { return strconv.Itoa(d.QueueDepth) },
	},
	{
		name:  "chat_bot_worker_in_flight",
		help:  "Current managed worker in-flight jobs.",
		value: func(d WorkerPoolDiagnostics) string { return strconv.Itoa(d.InFlight) },
	},
	{
		name: "chat_bot_worker_oldest_queue_age_seconds",
		help: "Age in seconds of the oldest queued managed job.",
		value: func(d WorkerPoolDiagnostics) string {
			return strconv.FormatFloat(d.OldestQueueAge.Seconds(), 'g', -1, 64)
		},
	},
	{
		name:  "chat_bot_worker_finalizer_queue_depth",
		help:  "Current managed worker finalizer queue depth.",
		value: func(d WorkerPoolDiagnostics) string { return strconv.Itoa(d.FinalizerQueueDepth) },
	},
	{
		name:  "chat_bot_worker_finalizer_in_flight",
		help:  "Current managed worker finalizer in-flight callbacks.",
		value: func(d WorkerPoolDiagnostics) string { return strconv.Itoa(d.FinalizerInFlight) },
	},
	{
		name:  "chat_bot_worker_finalizer_reservations",
		help:  "Current managed worker finalizer reservations.",
		value: func(d WorkerPoolDiagnostics) string { return strconv.Itoa(d.FinalizerReservations) },
	},
	{
		name:  "chat_bot_worker_finalizer_capacity",
		help:  "Managed worker finalizer reservation capacity.",
		value: func(d WorkerPoolDiagnostics) string { return strconv.Itoa(d.FinalizerCapacity) },
	},
}

var workerLaneCounterFamilies = []laneCounterFamily{
	{
		name:  "chat_bot_worker_finalizer_timed_out_total",
		help:  "Managed worker finalizer callbacks that timed out.",
		value: func(d WorkerPoolDiagnostics) uint64 { return d.FinalizerTimedOut },
	},
	{
		name:  "chat_bot_worker_finalizer_completed_late_total",
		help:  "Managed worker finalizer callbacks that completed after timeout.",
		value: func(d WorkerPoolDiagnostics) uint64 { return d.FinalizerCompletedLate },
	},
	{
		name:  "chat_bot_worker_finalizer_reservation_rejected_total",
		help:  "Managed worker finalizer reservation rejections.",
		value: func(d WorkerPoolDiagnostics) uint64 { return d.FinalizerReservationRejected },
	},
	{
		name:  "chat_bot_worker_finalizer_panicked_total",
		help:  "Managed worker finalizer callback panics.",
		value: func(d WorkerPoolDiagnostics) uint64 { return d.FinalizerPanicked },
	},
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

	if len(lanes) == 0 {
		return true
	}

	slices.Sort(lanes)

	return writeWorkerLaneGauges(w, lanes, diagnostics) &&
		writeWorkerLaneCounters(w, lanes, diagnostics) &&
		writeWorkerOutcomeCounters(w, lanes, diagnostics)
}

func writeWorkerLaneGauges(w io.Writer, lanes []string, diagnostics map[string]WorkerPoolDiagnostics) bool {
	for _, family := range workerLaneGaugeFamilies {
		series := make([]obsmetrics.GaugeSeries, 0, len(lanes))
		for _, lane := range lanes {
			series = append(series, obsmetrics.GaugeSeries{
				Labels: obsmetrics.Labels{"lane": lane},
				Value:  family.value(diagnostics[lane]),
			})
		}

		if !obsmetrics.WriteGaugeSeries(w, family.name, family.help, series) {
			return false
		}
	}

	return true
}

func writeWorkerLaneCounters(w io.Writer, lanes []string, diagnostics map[string]WorkerPoolDiagnostics) bool {
	for _, family := range workerLaneCounterFamilies {
		series := make([]obsmetrics.CounterSeries, 0, len(lanes))
		for _, lane := range lanes {
			series = append(series, obsmetrics.CounterSeries{
				Labels: obsmetrics.Labels{"lane": lane},
				Value:  family.value(diagnostics[lane]),
			})
		}

		if !obsmetrics.WriteCounterSeries(w, family.name, family.help, series) {
			return false
		}
	}

	return true
}

func writeWorkerOutcomeCounters(w io.Writer, lanes []string, diagnostics map[string]WorkerPoolDiagnostics) bool {
	series := make([]obsmetrics.CounterSeries, 0, len(lanes)*len(workerOutcomeKinds))

	for _, lane := range lanes {
		outcomes := diagnostics[lane].Outcomes

		for _, outcome := range workerOutcomeKinds {
			series = append(series, obsmetrics.CounterSeries{
				Labels: obsmetrics.Labels{"lane": lane, "outcome": outcome},
				Value:  outcomes[outcome],
			})
		}
	}

	return obsmetrics.WriteCounterSeries(
		w,
		"chat_bot_worker_outcomes_total",
		"Managed worker outcomes by lane and cause.",
		series,
	)
}
