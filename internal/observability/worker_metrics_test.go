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
				QueueDepth:     3,
				InFlight:       2,
				OldestQueueAge: 1500 * time.Millisecond,
				Outcomes:       map[string]uint64{"stale": 4, "timeout": 5},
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
	} {
		if !strings.Contains(body, expected) {
			t.Fatalf("metrics missing %q\n%s", expected, body)
		}
	}
}
