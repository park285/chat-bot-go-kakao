package observability

import (
	"strings"
	"testing"
)

func TestQuestionUsagePruneSaturationMetricExposesTotal(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.ObserveQuestionUsagePruneSaturation()
	metrics.ObserveQuestionUsagePruneSaturation()

	body := renderMetrics(t, metrics)
	if !strings.Contains(body, "chat_bot_question_usage_prune_saturated_total 2\n") {
		t.Fatalf("metrics body missing question usage prune saturation total:\n%s", body)
	}
}
