package observability

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"
)

func TestInboxDiagnosticsExposeDeadLetters(t *testing.T) {
	t.Parallel()

	body := scrapeInboxDiagnostics(t, InboxDiagnostics{
		Transitions: []InboxLabelCount{
			{Label: "succeeded", Count: 7},
			{Label: "retry", Count: 3},
			{Label: "dead", Count: 6},
			{Label: "stale", Count: 1},
			{Label: "claim_lost", Count: 2},
			{Label: "failed", Count: 4},
		},
		DeadReasons: []InboxLabelCount{
			{Label: "permanent", Count: 3},
			{Label: "max_attempts", Count: 2},
			{Label: "decode_failure", Count: 1},
		},
		DeadRows:           5,
		UnresolvedDeadRows: 2,
		OldestRetryAge:     1500 * time.Millisecond,
		OldestDeadAge:      2 * time.Hour,
	})

	for _, expected := range []string{
		`chat_bot_worker_inbox_transitions_total{transition="succeeded"} 7`,
		`chat_bot_worker_inbox_transitions_total{transition="retry"} 3`,
		`chat_bot_worker_inbox_transitions_total{transition="dead"} 6`,
		`chat_bot_worker_inbox_transitions_total{transition="stale"} 1`,
		`chat_bot_worker_inbox_transitions_total{transition="claim_lost"} 2`,
		`chat_bot_worker_inbox_transitions_total{transition="failed"} 4`,
		`chat_bot_worker_inbox_dead_total{reason="permanent"} 3`,
		`chat_bot_worker_inbox_dead_total{reason="max_attempts"} 2`,
		`chat_bot_worker_inbox_dead_total{reason="decode_failure"} 1`,
		`chat_bot_worker_inbox_dead_rows 5`,
		`chat_bot_worker_inbox_unresolved_dead_rows 2`,
		`chat_bot_worker_inbox_oldest_retry_age_seconds 1.5`,
		`chat_bot_worker_inbox_oldest_dead_age_seconds 7200`,
	} {
		if !hasExactMetricLine(body, expected) {
			t.Fatalf("metrics missing %q\n%s", expected, body)
		}
	}
}

func TestInboxDiagnosticsAreOmittedWithoutSource(t *testing.T) {
	t.Parallel()

	if body := scrapeMetrics(t, NewMetrics()); strings.Contains(body, "chat_bot_worker_inbox_") {
		t.Fatalf("metrics exposed inbox diagnostics without a source\n%s", body)
	}
}

func scrapeInboxDiagnostics(t *testing.T, diagnostics InboxDiagnostics) string {
	t.Helper()

	metrics := NewMetrics()
	metrics.SetInboxDiagnosticsSource(func() (InboxDiagnostics, bool) {
		return diagnostics, true
	})

	return scrapeMetrics(t, metrics)
}

func scrapeMetrics(t *testing.T, metrics *Metrics) string {
	t.Helper()

	recorder := httptest.NewRecorder()
	metrics.Handler().ServeHTTP(recorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody))

	return recorder.Body.String()
}
