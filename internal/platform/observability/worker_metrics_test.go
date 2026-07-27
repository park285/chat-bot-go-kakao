package observability

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"
)

func TestWorkerDiagnosticsExposeQueueAgeAndOutcomeCauses(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.SetWorkerDiagnosticsSource(func() map[string]WorkerPoolDiagnostics {
		return map[string]WorkerPoolDiagnostics{
			"draw": {
				QueueDepth:                   3,
				InFlight:                     2,
				OldestQueueAge:               1500 * time.Millisecond,
				Outcomes:                     map[string]uint64{"stale": 4, "timeout": 5},
				FinalizerQueueDepth:          4,
				FinalizerInFlight:            5,
				FinalizerReservations:        6,
				FinalizerCapacity:            7,
				FinalizerTimedOut:            8,
				FinalizerCompletedLate:       9,
				FinalizerReservationRejected: 10,
				FinalizerPanicked:            11,
			},
		}
	})

	recorder := httptest.NewRecorder()
	metrics.Handler().ServeHTTP(recorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody))

	body := recorder.Body.String()

	for _, expected := range []string{
		`chat_bot_worker_queue_depth{lane="draw"} 3`,
		`chat_bot_worker_in_flight{lane="draw"} 2`,
		`chat_bot_worker_oldest_queue_age_seconds{lane="draw"} 1.5`,
		`chat_bot_worker_outcomes_total{lane="draw",outcome="stale"} 4`,
		`chat_bot_worker_outcomes_total{lane="draw",outcome="timeout"} 5`,
		`chat_bot_worker_finalizer_queue_depth{lane="draw"} 4`,
		`chat_bot_worker_finalizer_in_flight{lane="draw"} 5`,
		`chat_bot_worker_finalizer_reservations{lane="draw"} 6`,
		`chat_bot_worker_finalizer_capacity{lane="draw"} 7`,
		`chat_bot_worker_finalizer_timed_out_total{lane="draw"} 8`,
		`chat_bot_worker_finalizer_completed_late_total{lane="draw"} 9`,
		`chat_bot_worker_finalizer_reservation_rejected_total{lane="draw"} 10`,
		`chat_bot_worker_finalizer_panicked_total{lane="draw"} 11`,
	} {
		if !hasExactMetricLine(body, expected) {
			t.Fatalf("metrics missing %q\n%s", expected, body)
		}
	}
}

func hasExactMetricLine(body, want string) bool {
	for line := range strings.Lines(body) {
		if strings.TrimSuffix(line, "\n") == want {
			return true
		}
	}

	return false
}
