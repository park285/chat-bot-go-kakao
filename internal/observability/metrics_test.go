package observability

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
)

func TestMetricsHandlerRendersPrometheusText(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.ObserveWebhookRequest()
	metrics.ObserveWebhookAccepted()
	metrics.ObserveBotAskAccepted()
	metrics.ObserveBotAnswerReply()

	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)
	rec := httptest.NewRecorder()

	metrics.Handler().ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("status = %d, want %d", rec.Code, http.StatusOK)
	}

	if got := rec.Header().Get("Content-Type"); got != "text/plain; version=0.0.4; charset=utf-8" {
		t.Fatalf("content-type = %q", got)
	}

	body := rec.Body.String()

	for _, want := range []string{
		"chat_bot_webhook_requests_total 1",
		"chat_bot_webhook_accepted_total 1",
		"chat_bot_bot_ask_accepted_total 1",
		"chat_bot_bot_answer_replies_total 1",
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("body missing %q:\n%s", want, body)
		}
	}
}

func TestMetricsHandlerRendersAllCounters(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.ObserveWebhookUnauthorized()
	metrics.ObserveWebhookBadRequest()
	metrics.ObserveWebhookDuplicate()
	metrics.ObserveWebhookEnqueueFailure()
	metrics.ObserveBotIgnored()
	metrics.ObserveBotUsageReply()
	metrics.ObserveGuardReview()
	metrics.ObserveBotSafetyBlocked()
	metrics.ObserveBotTemplateFailure()
	metrics.ObserveBotGenerationFailure()
	metrics.ObserveBotReplyFailure()
	metrics.ObserveBotAlreadyProcessing()

	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)
	rec := httptest.NewRecorder()
	metrics.Handler().ServeHTTP(rec, req)

	body := rec.Body.String()

	for _, want := range []string{
		"chat_bot_webhook_unauthorized_total 1",
		"chat_bot_webhook_bad_request_total 1",
		"chat_bot_webhook_duplicates_total 1",
		"chat_bot_webhook_enqueue_failures_total 1",
		"chat_bot_bot_ignored_total 1",
		"chat_bot_bot_usage_replies_total 1",
		"chat_bot_guard_reviews_total 1",
		"chat_bot_bot_safety_blocked_total 1",
		"chat_bot_bot_template_failures_total 1",
		"chat_bot_bot_generation_failures_total 1",
		"chat_bot_bot_reply_failures_total 1",
		"chat_bot_bot_already_processing_total 1",
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("body missing %q:\n%s", want, body)
		}
	}
}

func TestSanitizeHelp(t *testing.T) {
	t.Parallel()

	if got := sanitizeHelp("line1\nline2"); got != "line1 line2" {
		t.Fatalf("sanitizeHelp() = %q, want %q", got, "line1 line2")
	}
}
