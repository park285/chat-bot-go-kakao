package app

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type inboxDiagnosticsStub struct {
	diagnostics webhookinbox.Diagnostics
}

func (stub inboxDiagnosticsStub) Diagnostics() webhookinbox.Diagnostics {
	return stub.diagnostics
}

func TestBindInboxDiagnosticsExposesDeadLetters(t *testing.T) {
	t.Parallel()

	metrics := observability.NewMetrics()
	stub := inboxDiagnosticsStub{diagnostics: webhookinbox.Diagnostics{
		Transitions: map[webhookinbox.TransitionKind]uint64{
			webhookinbox.TransitionDead:      3,
			webhookinbox.TransitionClaimLost: 1,
		},
		DeadReasons: map[webhookinbox.DeadReason]uint64{
			webhookinbox.DeadReasonPermanent:     1,
			webhookinbox.DeadReasonMaxAttempts:   1,
			webhookinbox.DeadReasonDecodeFailure: 1,
		},
		DeadRows:           3,
		UnresolvedDeadRows: 1,
		OldestRetryAge:     5 * time.Second,
		OldestDeadAge:      time.Hour,
	}}
	bindInboxDiagnostics(metrics, stub.Diagnostics)

	body := scrapeAppMetrics(t, metrics)

	for _, expected := range []string{
		`chat_bot_worker_inbox_dead_total{reason="permanent"} 1`,
		`chat_bot_worker_inbox_dead_total{reason="max_attempts"} 1`,
		`chat_bot_worker_inbox_dead_total{reason="decode_failure"} 1`,
		`chat_bot_worker_inbox_transitions_total{transition="dead"} 3`,
		`chat_bot_worker_inbox_transitions_total{transition="claim_lost"} 1`,
		`chat_bot_worker_inbox_dead_rows 3`,
		`chat_bot_worker_inbox_unresolved_dead_rows 1`,
		`chat_bot_worker_inbox_oldest_retry_age_seconds 5`,
		`chat_bot_worker_inbox_oldest_dead_age_seconds 3600`,
	} {
		if !hasMetricLine(body, expected) {
			t.Fatalf("metrics missing %q\n%s", expected, body)
		}
	}
}

func scrapeAppMetrics(t *testing.T, metrics *observability.Metrics) string {
	t.Helper()

	recorder := httptest.NewRecorder()
	metrics.Handler().ServeHTTP(recorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", http.NoBody))

	return recorder.Body.String()
}

func hasMetricLine(body, want string) bool {
	for line := range strings.Lines(body) {
		if strings.TrimSuffix(line, "\n") == want {
			return true
		}
	}

	return false
}
