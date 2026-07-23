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
	metrics.ObserveKakaoFeedEventDegraded()

	recorder := httptest.NewRecorder()
	metrics.Handler().ServeHTTP(recorder, httptest.NewRequestWithContext(t.Context(), http.MethodGet, "/metrics", nil))

	body := recorder.Body.String()

	for _, want := range []string{
		`chat_bot_kakao_feed_event_total 2`,
		`chat_bot_kakao_feed_event_degraded_total 1`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("metrics body missing %q:\n%s", want, body)
		}
	}
}
