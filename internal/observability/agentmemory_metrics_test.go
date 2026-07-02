package observability

import (
	"strings"
	"testing"
)

func TestObserveAgentMemoryUpsertBatchSizeRecordsHistogram(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	m.ObserveAgentMemoryUpsertBatchSize(3)

	body := renderMetrics(t, m)

	for _, want := range []string{
		`# TYPE chat_bot_agentmemory_upsert_batch_size histogram`,
		`chat_bot_agentmemory_upsert_batch_size_bucket{le="1"} 0`,
		`chat_bot_agentmemory_upsert_batch_size_bucket{le="2"} 0`,
		`chat_bot_agentmemory_upsert_batch_size_bucket{le="4"} 1`,
		`chat_bot_agentmemory_upsert_batch_size_bucket{le="+Inf"} 1`,
		`chat_bot_agentmemory_upsert_batch_size_sum 3`,
		`chat_bot_agentmemory_upsert_batch_size_count 1`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("metrics body missing %q:\n%s", want, body)
		}
	}
}

func TestObserveAgentMemoryPruneCountersExposeTotals(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	m.ObserveAgentMemoryPruned(7)
	m.ObserveAgentMemoryPruned(0)
	m.ObserveAgentMemoryPruneFailure()

	body := renderMetrics(t, m)

	for _, want := range []string{
		`chat_bot_agentmemory_pruned_total 7`,
		`chat_bot_agentmemory_prune_failures_total 1`,
	} {
		if !strings.Contains(body, want) {
			t.Fatalf("metrics body missing %q:\n%s", want, body)
		}
	}
}
