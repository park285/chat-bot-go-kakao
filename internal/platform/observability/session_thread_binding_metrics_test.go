package observability

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
)

func TestSessionThreadBindingFailureCounterExposesBoundedCodes(t *testing.T) {
	metrics := NewMetrics()
	metrics.ObserveSessionThreadBindingFailure("PTB01")
	metrics.ObserveSessionThreadBindingFailure("PTB01")
	metrics.ObserveSessionThreadBindingFailure("ptb02")
	metrics.ObserveSessionThreadBindingFailure("55P03")
	metrics.ObserveSessionThreadBindingFailure("")
	metrics.ObserveSessionThreadBindingFailure("23505")

	recorder := httptest.NewRecorder()
	metrics.Handler().ServeHTTP(recorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", nil))

	body := recorder.Body.String()

	for _, want := range []string{
		`chat_bot_session_thread_binding_failures_total{code="ptb01"} 2`,
		`chat_bot_session_thread_binding_failures_total{code="ptb02"} 1`,
		`chat_bot_session_thread_binding_failures_total{code="other"} 3`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("metrics body missing %q:\n%s", want, body)
		}
	}

	for _, reject := range []string{`code="23505"`, `code="PTB01"`, `code=""`, `code="55p03"`} {
		if strings.Contains(body, reject) {
			t.Fatalf("metrics body exposed a code outside the bounded set (%s):\n%s", reject, body)
		}
	}
}

func TestSessionThreadBindingFailureCounterZeroStateEmitsNoSeries(t *testing.T) {
	metrics := NewMetrics()

	recorder := httptest.NewRecorder()
	metrics.Handler().ServeHTTP(recorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", nil))

	if body := recorder.Body.String(); strings.Contains(body, `chat_bot_session_thread_binding_failures_total{`) {
		t.Fatalf("counter emitted a labeled series before any observation:\n%s", body)
	}
}
