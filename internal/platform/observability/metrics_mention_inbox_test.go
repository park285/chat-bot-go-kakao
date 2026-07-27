package observability

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
)

func TestMentionInboxMetricsUseOnlyBoundedLabels(t *testing.T) {
	metrics := NewMetrics()
	metrics.ObserveMentionInboxRecord("stored", 2)
	metrics.ObserveMentionInboxRecord("room-raw-id", 1)
	metrics.ObserveMentionInboxResolve("delivered", 2)
	metrics.ObserveMentionInboxResolve("permanent_failure", 1)
	metrics.ObserveMentionDigestClaim("created")
	metrics.ObserveMentionDigestSend("success")
	metrics.ObserveMentionDigestItems(2)
	metrics.ObserveMentionInboxPolicyBlock("admission", "user", 2)
	metrics.ObserveMentionInboxPolicyBlock("admission", "raw-user-id", 1)
	metrics.ObserveIrisWebhookRouteRejected()
	metrics.SetMentionDigestPending(7)

	recorder := httptest.NewRecorder()
	metrics.Handler().ServeHTTP(recorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", nil))

	body := recorder.Body.String()

	for _, want := range []string{
		`chat_bot_mention_inbox_record_total{result="stored"} 2`,
		`chat_bot_mention_inbox_resolve_total{reason="delivered"} 2`,
		`chat_bot_mention_inbox_resolve_total{reason="permanent_failure"} 1`,
		`chat_bot_mention_digest_claim_total{result="created"} 1`,
		`chat_bot_mention_digest_send_total{result="success"} 1`,
		`chat_bot_mention_inbox_policy_block_total{phase="admission",scope="user"} 2`,
		`chat_bot_iris_webhook_route_rejected_total 1`,
		`chat_bot_mention_digest_pending 7`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("metrics body missing %q:\n%s", want, body)
		}
	}

	if strings.Contains(body, "room-raw-id") || strings.Contains(body, "raw-user-id") {
		t.Fatalf("metrics body contains unbounded label value:\n%s", body)
	}
}
