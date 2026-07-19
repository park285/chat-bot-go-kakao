package observability

import (
	"strings"
	"testing"
)

func TestWebSearchMetricsExposeOnlyObservedNativeToolCalls(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.ObserveWebSearchCalls(3)

	body := renderMetrics(t, metrics)
	if !strings.Contains(body, "chat_bot_web_search_tool_calls_total 3") {
		t.Fatalf("body missing native tool-call count:\n%s", body)
	}

	for _, retired := range []string{
		"chat_bot_web_search_decision_",
		"chat_bot_web_search_research_",
		"chat_bot_web_search_model_calls_total",
		"chat_bot_web_search_accepted_sources_total",
		"chat_bot_web_search_rejected_sources_total",
	} {
		if strings.Contains(body, retired) {
			t.Fatalf("metric exposition still contains retired selective series %q:\n%s", retired, body)
		}
	}
}
