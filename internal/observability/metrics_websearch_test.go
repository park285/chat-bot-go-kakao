package observability

import (
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/websearch"
)

func TestWebSearchMetricsExposeOnlyBoundedStatusAndCounts(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.ObserveWebSearchResearch(websearch.Observation{
		Status: websearch.StatusSuccess, Called: true, Duration: 250 * time.Millisecond,
		AcceptedSources: 2, RejectedSources: 1,
	})
	metrics.ObserveWebSearchResearch(websearch.Observation{Status: websearch.TerminalStatus("QUERY_SENTINEL"), Called: true})

	body := renderMetrics(t, metrics)

	for _, want := range []string{
		"chat_bot_web_search_research_calls_total 1",
		"chat_bot_web_search_accepted_sources_total 2",
		"chat_bot_web_search_rejected_sources_total 1",
		`chat_bot_web_search_research_terminal_total{status="success"} 1`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("body missing %q:\n%s", want, body)
		}
	}

	if strings.Contains(body, "QUERY_SENTINEL") {
		t.Fatalf("metric exposed unbounded status:\n%s", body)
	}
}
