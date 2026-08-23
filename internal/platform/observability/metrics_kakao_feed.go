package observability

import (
	"io"

	"github.com/park285/shared-go/v2/pkg/obsmetrics"
)

func newKakaoFeedDegradedMetric() *obsmetrics.CounterVec {
	return obsmetrics.NewCounterVec(
		"chat_bot_kakao_feed_event_degraded_total",
		"Degraded kakao_feed typed events by bounded status (unknown, schema_error, decode_error).",
	)
}

func (m *Metrics) ObserveKakaoFeedEventDegraded(status string) {
	if m == nil || m.kakaoFeedEventsDegraded == nil || !validKakaoFeedDegradedStatus(status) {
		return
	}

	m.kakaoFeedEventsDegraded.Inc(obsmetrics.Labels{"status": status})
}

func (m *Metrics) writeKakaoFeedMetrics(w io.Writer) bool {
	return m == nil || m.kakaoFeedEventsDegraded == nil || m.kakaoFeedEventsDegraded.WriteExposition(w)
}

func validKakaoFeedDegradedStatus(status string) bool {
	switch status {
	case "unknown", "schema_error", "decode_error":
		return true
	default:
		return false
	}
}
