package observability

import (
	"strings"
	"testing"
)

func TestObserveSessionGhostPruneCountersExposeTotals(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()
	metrics.ObserveSessionGhostPruned(3)
	metrics.ObserveSessionGhostPruned(0)
	metrics.ObserveSessionGhostPrunePartialFailures(2)
	metrics.ObserveSessionGhostPrunePartialFailures(0)

	body := renderMetrics(t, metrics)

	for _, want := range []string{
		`chat_bot_session_ghost_pruned_total 3`,
		`chat_bot_session_ghost_prune_partial_failures_total 2`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("metrics body missing %q:\n%s", want, body)
		}
	}
}
