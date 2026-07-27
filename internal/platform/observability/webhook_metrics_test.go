package observability

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/pkg/obsmetrics"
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

func TestObserveEnqueueWaitRecordsHistogram(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	m.ObserveEnqueueWait(40 * time.Millisecond)

	body := renderMetrics(t, m)

	if !strings.Contains(body, "chat_bot_webhook_enqueue_wait_seconds_count 1") {
		t.Fatalf("enqueue wait count not recorded:\n%s", body)
	}
}

func TestObserveDedupLatencyRecordsHistogram(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	m.ObserveDedupLatency(5 * time.Millisecond)

	body := renderMetrics(t, m)

	if !strings.Contains(body, "chat_bot_webhook_dedup_latency_seconds_count 1") {
		t.Fatalf("dedup latency count not recorded:\n%s", body)
	}
}

func TestObserveQueueDepthSetsGauge(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	m.ObserveQueueDepth(7)
	m.ObserveQueueDepth(3)

	body := renderMetrics(t, m)

	if !strings.Contains(body, "chat_bot_webhook_queue_depth 3") {
		t.Fatalf("queue depth gauge not set to latest value:\n%s", body)
	}
}

func TestWebhookDiagnosticsExportedToMetrics(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	m.SetDiagnosticsSource(func() obsmetrics.WebhookDiagnostics {
		return obsmetrics.WebhookDiagnostics{
			WorkersConfigured: 16,
			QueueSize:         1000,
			Pending:           4,
			InFlight:          2,
			EnqueueRejected:   9,
			QueueFullCount:    5,
			HandlerTimeouts:   3,
		}
	})

	body := renderMetrics(t, m)

	for _, want := range []string{
		"chat_bot_webhook_workers_configured 16",
		"chat_bot_webhook_queue_size 1000",
		"chat_bot_webhook_pending 4",
		"chat_bot_webhook_inflight 2",
		"chat_bot_webhook_enqueue_rejected_total 9",
		"chat_bot_webhook_queue_full_total 5",
		"chat_bot_webhook_handler_timeouts_total 3",
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("body missing %q:\n%s", want, body)
		}
	}
}

func TestWebhookDiagnosticsGaugesMoveWithSource(t *testing.T) {
	t.Parallel()

	pending := 1
	m := NewMetrics()
	m.SetDiagnosticsSource(func() obsmetrics.WebhookDiagnostics {
		return obsmetrics.WebhookDiagnostics{Pending: pending}
	})

	if !strings.Contains(renderMetrics(t, m), "chat_bot_webhook_pending 1") {
		t.Fatal("initial pending not exported")
	}

	pending = 42

	if !strings.Contains(renderMetrics(t, m), "chat_bot_webhook_pending 42") {
		t.Fatal("pending gauge did not move with source")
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
