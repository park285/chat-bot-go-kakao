package observability

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"

	"github.com/park285/iris-client-go/v4/webhook"
	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"
)

type fixedSignatureDiagnostics struct {
	value webhook.SignatureVersionDiagnostics
}

func (f fixedSignatureDiagnostics) SignatureVersionDiagnostics() webhook.SignatureVersionDiagnostics {
	return f.value
}

func TestMetricsHandlerRendersTextCounters(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.ObserveRequest()
	metrics.ObserveAccepted()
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

func TestMetricsHandlerRendersSignatureDiagnostics(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	BindSignatureDiagnostics(metrics, fixedSignatureDiagnostics{value: webhook.SignatureVersionDiagnostics{
		V3Validated:       3,
		UnknownRejected:   4,
		MalformedRejected: 5,
	}})

	req := httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody)
	rec := httptest.NewRecorder()
	metrics.Handler().ServeHTTP(rec, req)

	for _, want := range []string{
		"chat_bot_webhook_signature_v3_validated_total 3",
		"chat_bot_webhook_signature_unknown_rejected_total 4",
		"chat_bot_webhook_signature_malformed_rejected_total 5",
	} {
		if !strings.Contains(rec.Body.String(), want) {
			t.Fatalf("body missing %q:\n%s", want, rec.Body.String())
		}
	}
}

func TestDrawCountersSnapshot(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.ObserveDrawAccepted()
	metrics.ObserveDrawQueueFull()

	got := metrics.DrawCounters()
	if got.AcceptedCount != 1 || got.QueueFullCount != 1 {
		t.Fatalf("DrawCounters() = %#v, want accepted=1 queueFull=1", got)
	}
}

func TestMetricsHandlerRendersAllCounters(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.ObserveUnauthorized()
	metrics.ObserveBadRequest()
	metrics.ObserveDuplicate()
	metrics.ObserveEnqueueFailure()
	metrics.ObserveBotIgnored()
	metrics.ObserveBotUsageReply()
	metrics.ObserveQuestionHelpCardsThrottled()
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
		"chat_bot_question_help_cards_throttled_total 1",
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

func TestGuardEscalationFailOpenMetricUsesOnlyBoundedStages(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.ObserveGuardEscalationFailOpen("muted_check")
	metrics.ObserveGuardEscalationFailOpen("record")
	metrics.ObserveGuardEscalationFailOpen("record")
	metrics.ObserveGuardEscalationFailOpen("UNBOUNDED_STAGE")

	body := renderMetrics(t, metrics)

	for _, want := range []string{
		`chat_bot_guard_escalation_fail_open_total{stage="muted_check"} 1`,
		`chat_bot_guard_escalation_fail_open_total{stage="record"} 2`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("body missing %q:\n%s", want, body)
		}
	}

	if strings.Contains(body, "UNBOUNDED_STAGE") {
		t.Fatalf("escalation fail-open metric exposed unbounded stage:\n%s", body)
	}
}

func TestGuardEvaluationMetricUsesOnlyBoundedLabels(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.ObserveGuardEvaluation(promptguard.EvaluationEvent{
		Source:       promptguard.SourceMemoryCandidate,
		Decision:     promptguard.DecisionReview,
		CacheHit:     true,
		PolicyDigest: "POLICY_DIGEST_SENTINEL",
		Families:     []string{"FAMILY_SENTINEL"},
		RuleIDs:      []string{"RULE_SENTINEL"},
	})
	metrics.ObserveGuardEvaluation(promptguard.EvaluationEvent{Source: promptguard.Source("UNBOUNDED_SOURCE"), Decision: promptguard.DecisionAllow})
	metrics.ObserveGuardEvaluation(promptguard.EvaluationEvent{Source: promptguard.SourceUserPrompt, Decision: promptguard.Decision("UNBOUNDED_DECISION")})

	body := renderMetrics(t, metrics)
	want := `chat_bot_guard_evaluations_total{cache_hit="true",decision="review",source="memory_candidate"} 1`

	if !strings.Contains(body, want) {
		t.Fatalf("body missing %q:\n%s", want, body)
	}

	for _, forbidden := range []string{"POLICY_DIGEST_SENTINEL", "FAMILY_SENTINEL", "RULE_SENTINEL", "UNBOUNDED_SOURCE", "UNBOUNDED_DECISION"} {
		if strings.Contains(body, forbidden) {
			t.Fatalf("guard metric exposed forbidden label value %q:\n%s", forbidden, body)
		}
	}
}
