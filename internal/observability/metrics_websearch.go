package observability

import (
	"io"
	"sync/atomic"

	"github.com/park285/shared-go/pkg/obsmetrics"
)

type webSearchMetrics struct {
	providerCalls atomic.Uint64
}

func newWebSearchMetrics() webSearchMetrics {
	return webSearchMetrics{}
}

func (m *Metrics) ObserveWebSearchCalls(calls int) {
	if m != nil && calls > 0 {
		m.webSearch.providerCalls.Add(uint64(calls))
	}
}

func (m *Metrics) writeWebSearchMetrics(w io.Writer) bool {
	if m == nil {
		return true
	}

	return obsmetrics.WriteCounter(
		w,
		"chat_bot_web_search_tool_calls_total",
		"Provider web_search tool calls observed in completion responses.",
		m.webSearch.providerCalls.Load(),
	)
}
