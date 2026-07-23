package observability

import (
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
)

func TestKakaoFeedEventCountersExposed(t *testing.T) {
	metrics := NewMetrics()
	metrics.ObserveKakaoFeedEvent()
	metrics.ObserveKakaoFeedEvent()
	metrics.ObserveKakaoFeedEventDegraded("unknown")
	metrics.ObserveKakaoFeedEventDegraded("schema_error")
	metrics.ObserveKakaoFeedEventDegraded("schema_error")
	metrics.ObserveKakaoFeedEventDegraded("decode_error")
	metrics.ObserveKakaoFeedEventDegraded("recognized")
	metrics.ObserveKakaoFeedEventDegraded("")
	metrics.ObserveKakaoFeedEventDegraded("garbage")

	recorder := httptest.NewRecorder()
	metrics.Handler().ServeHTTP(recorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", nil))

	body := recorder.Body.String()

	for _, want := range []string{
		`chat_bot_kakao_feed_event_total 2`,
		`chat_bot_kakao_feed_event_degraded_total{status="unknown"} 1`,
		`chat_bot_kakao_feed_event_degraded_total{status="schema_error"} 2`,
		`chat_bot_kakao_feed_event_degraded_total{status="decode_error"} 1`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("metrics body missing %q:\n%s", want, body)
		}
	}

	for _, reject := range []string{`status="recognized"`, `status="garbage"`, `status=""`} {
		if strings.Contains(body, reject) {
			t.Fatalf("metrics body exposed a status outside the degraded allow-list (%s):\n%s", reject, body)
		}
	}
}

func TestKakaoFeedDegradedCounterZeroStateEmitsNoSeries(t *testing.T) {
	metrics := NewMetrics()

	recorder := httptest.NewRecorder()
	metrics.Handler().ServeHTTP(recorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", nil))

	if body := recorder.Body.String(); strings.Contains(body, `chat_bot_kakao_feed_event_degraded_total{`) {
		t.Fatalf("degraded counter emitted a labeled series before any observation:\n%s", body)
	}
}
