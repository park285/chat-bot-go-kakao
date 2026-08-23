package observability

import (
	"io"
	"sync/atomic"

	"github.com/park285/shared-go/v2/pkg/obsmetrics"
)

const (
	groundingLabelStatus     = "status"
	groundingStatusSucceeded = "succeeded"
	groundingStatusNoSearch  = "no_search"
	groundingStatusFailed    = "failed"
)

type webSearchMetrics struct {
	providerCalls      atomic.Uint64
	groundingSucceeded atomic.Uint64
	groundingNoSearch  atomic.Uint64
	groundingFailed    atomic.Uint64
}

func newWebSearchMetrics() webSearchMetrics {
	return webSearchMetrics{}
}

func (m *Metrics) ObserveWebSearchCalls(calls int) {
	if m != nil && calls > 0 {
		m.webSearch.providerCalls.Add(uint64(calls))
	}
}

func (m *Metrics) ObserveWebSearchGrounding(status string) {
	if m == nil {
		return
	}

	switch status {
	case groundingStatusSucceeded:
		m.webSearch.groundingSucceeded.Add(1)
	case groundingStatusNoSearch:
		m.webSearch.groundingNoSearch.Add(1)
	default:
		m.webSearch.groundingFailed.Add(1)
	}
}

func (m *Metrics) writeWebSearchMetrics(w io.Writer) bool {
	if m == nil {
		return true
	}

	ok := obsmetrics.WriteCounter(
		w,
		"chat_bot_web_search_tool_calls_total",
		"Provider web_search tool calls observed in completion responses.",
		m.webSearch.providerCalls.Load(),
	)

	return obsmetrics.WriteCounterSeries(
		w,
		"chat_bot_web_search_grounding_total",
		"Pre-generation web search grounding calls by outcome.",
		[]obsmetrics.CounterSeries{
			{Labels: obsmetrics.Labels{groundingLabelStatus: groundingStatusSucceeded}, Value: m.webSearch.groundingSucceeded.Load()},
			{Labels: obsmetrics.Labels{groundingLabelStatus: groundingStatusNoSearch}, Value: m.webSearch.groundingNoSearch.Load()},
			{Labels: obsmetrics.Labels{groundingLabelStatus: groundingStatusFailed}, Value: m.webSearch.groundingFailed.Load()},
		},
	) && ok
}
