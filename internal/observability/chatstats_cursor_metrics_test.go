package observability

import (
	"strings"
	"testing"
)

func TestCursorEvictionMetricsRenderCounterAndGauge(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	m.ObserveChatStatsCursorEviction()
	m.ObserveChatStatsCursorEviction()
	m.SetChatStatsCursorEntries(7)

	body := renderMetrics(t, m)

	for _, want := range []string{
		`# TYPE chat_bot_chatstats_cursor_evictions_total counter`,
		`chat_bot_chatstats_cursor_evictions_total 2`,
		`# TYPE chat_bot_chatstats_cursor_entries gauge`,
		`chat_bot_chatstats_cursor_entries 7`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("metrics body missing %q:\n%s", want, body)
		}
	}
}
