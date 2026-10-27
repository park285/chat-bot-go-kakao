package observability

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"
)

func renderMetrics(t *testing.T, m *Metrics) string {
	t.Helper()

	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)
	rec := httptest.NewRecorder()
	m.Handler().ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusOK)
	}

	return rec.Body.String()
}

func hasExactMetricLine(body, want string) bool {
	for line := range strings.Lines(body) {
		if strings.TrimSuffix(line, "\n") == want {
			return true
		}
	}

	return false
}

func TestObserveHandlerDurationRecordsHistogram(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	m.ObserveHandlerDuration(150 * time.Millisecond)
	m.ObserveHandlerDuration(2 * time.Second)

	body := renderMetrics(t, m)

	for _, want := range []string{
		"chat_bot_webhook_handler_duration_seconds_count 2",
		"chat_bot_webhook_handler_duration_seconds_bucket",
		"chat_bot_webhook_handler_duration_seconds_sum ",
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("body missing %q:\n%s", want, body)
		}
	}
}

func TestObserveSessionAppendFailureCounter(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	m.ObserveBotSessionAppendFailure()
	m.ObserveBotSessionAppendFailure()

	if !strings.Contains(renderMetrics(t, m), "chat_bot_bot_session_append_failures_total 2") {
		t.Fatal("session append failure counter not exported")
	}
}
