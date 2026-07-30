package observability

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"
)

func TestInboxDiagnosticsExposeDeadLettersWithBoundedLabels(t *testing.T) {
	t.Parallel()

	body := scrapeInboxDiagnostics(t, InboxDiagnostics{
		Transitions: map[string]uint64{
			"succeeded":  7,
			"retry":      3,
			"dead":       6,
			"stale":      1,
			"claim_lost": 2,
			"failed":     4,
		},
		DeadReasons: map[string]uint64{
			permanentLabel:                 3,
			"max_attempts":                 2,
			"decode_failure":               1,
			"room:1234 payload was broken": 9,
		},
		DeadRows:       5,
		OldestRetryAge: 1500 * time.Millisecond,
		OldestDeadAge:  2 * time.Hour,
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
		`chat_bot_worker_inbox_oldest_retry_age_seconds 1.5`,
		`chat_bot_worker_inbox_oldest_dead_age_seconds 7200`,
	} {
		if !hasExactMetricLine(body, expected) {
			t.Fatalf("metrics missing %q\n%s", expected, body)
		}
	}

	if strings.Contains(body, "room:1234") {
		t.Fatalf("metrics leaked an unbounded dead reason label\n%s", body)
	}
}

func TestInboxDeadLetterCountersStayVisibleWhenIdle(t *testing.T) {
	t.Parallel()

	body := scrapeInboxDiagnostics(t, InboxDiagnostics{})

	for _, expected := range []string{
		`chat_bot_worker_inbox_dead_total{reason="permanent"} 0`,
		`chat_bot_worker_inbox_dead_total{reason="max_attempts"} 0`,
		`chat_bot_worker_inbox_dead_total{reason="decode_failure"} 0`,
		`chat_bot_worker_inbox_dead_rows 0`,
	} {
		if !hasExactMetricLine(body, expected) {
			t.Fatalf("metrics missing %q\n%s", expected, body)
		}
	}
}

func TestWorkerOutcomesExposePermanentFailureLabel(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.SetWorkerDiagnosticsSource(func() map[string]WorkerPoolDiagnostics {
		return map[string]WorkerPoolDiagnostics{
			"inbox": {Outcomes: map[string]uint64{"permanent": 2, "failed": 3}},
		}
	})

	body := scrapeMetrics(t, metrics)

	for _, expected := range []string{
		`chat_bot_worker_outcomes_total{lane="inbox",outcome="permanent"} 2`,
		`chat_bot_worker_outcomes_total{lane="inbox",outcome="failed"} 3`,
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
