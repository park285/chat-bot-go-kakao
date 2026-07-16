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
	metrics.ObserveWebSearchDecision(websearch.DecisionObservation{
		Status: websearch.DecisionStatusSuccess, Called: true, Duration: 100 * time.Millisecond,
		Selected: true, Reason: websearch.DecisionReasonCurrent,
	})
	metrics.ObserveWebSearchDecision(websearch.DecisionObservation{
		Status: websearch.DecisionStatus("STATUS_SENTINEL"), Called: true,
		Reason: websearch.DecisionReason("REASON_SENTINEL"),
	})
	metrics.ObserveWebSearchResearch(websearch.Observation{
		Status: websearch.StatusSuccess, Called: true, Duration: 250 * time.Millisecond,
		AcceptedSources: 2, RejectedSources: 1,
	})
	metrics.ObserveWebSearchResearch(websearch.Observation{Status: websearch.TerminalStatus("QUERY_SENTINEL"), Called: true})

	body := renderMetrics(t, metrics)

	for _, want := range []string{
		"chat_bot_web_search_decision_calls_total 1",
		"chat_bot_web_search_decision_selected_total 1",
		`chat_bot_web_search_decision_terminal_total{status="success"} 1`,
		`chat_bot_web_search_decision_reason_total{reason="current"} 1`,
		"chat_bot_web_search_research_calls_total 1",
		"chat_bot_web_search_accepted_sources_total 2",
		"chat_bot_web_search_rejected_sources_total 1",
		`chat_bot_web_search_research_terminal_total{status="success"} 1`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("body missing %q:\n%s", want, body)
		}
	}

	for _, sentinel := range []string{"QUERY_SENTINEL", "STATUS_SENTINEL", "REASON_SENTINEL"} {
		if strings.Contains(body, sentinel) {
			t.Fatalf("metric exposed unbounded label %q:\n%s", sentinel, body)
		}
	}
}
