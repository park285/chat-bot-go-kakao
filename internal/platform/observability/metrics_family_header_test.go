package observability

import (
	"strings"
	"testing"
	"time"

	"github.com/park285/shared-go/pkg/obsmetrics"
)

func TestExpositionEmitsSingleFamilyHeaderWithLaneSeries(t *testing.T) {
	t.Parallel()

	m := NewMetrics()

	m.ObserveRequest()
	m.ObserveHandlerDuration(40 * time.Millisecond)
	m.SetDiagnosticsSource(func() obsmetrics.WebhookDiagnostics {
		return obsmetrics.WebhookDiagnostics{WorkersConfigured: 8, QueueSize: 100, Pending: 1, InFlight: 1}
	})
	m.SetWorkerDiagnosticsSource(func() map[string]WorkerPoolDiagnostics {
		return map[string]WorkerPoolDiagnostics{
			"command": {QueueDepth: 1, Outcomes: map[string]uint64{"success": 11}, FinalizerPanicked: 1},
			"draw":    {QueueDepth: 2, Outcomes: map[string]uint64{"timeout": 12}, FinalizerPanicked: 2},
			"inbox":   {QueueDepth: 3, Outcomes: map[string]uint64{permanentLabel: 13}, FinalizerPanicked: 3},
		}
	})
	m.SetInboxDiagnosticsSource(func() (InboxDiagnostics, bool) {
		return InboxDiagnostics{
			Transitions: map[string]uint64{"succeeded": 4, "retry": 5},
			DeadReasons: map[string]uint64{permanentLabel: 6},
			DeadRows:    7,
		}, true
	})

	body := renderMetrics(t, m)

	helpCounts, typeCounts := countFamilyHeaders(t, body)

	for _, family := range []string{
		"chat_bot_worker_queue_depth",
		"chat_bot_worker_finalizer_panicked_total",
		"chat_bot_worker_outcomes_total",
		"chat_bot_worker_inbox_transitions_total",
		"chat_bot_worker_inbox_dead_total",
		"chat_bot_worker_inbox_dead_rows",
	} {
		if helpCounts[family] != 1 || typeCounts[family] != 1 {
			t.Fatalf("family %q header count help=%d type=%d, want 1/1:\n%s", family, helpCounts[family], typeCounts[family], body)
		}
	}

	for family, count := range helpCounts {
		if count != 1 {
			t.Fatalf("metric family %q has %d # HELP lines, want exactly 1:\n%s", family, count, body)
		}
	}

	for family, count := range typeCounts {
		if count != 1 {
			t.Fatalf("metric family %q has %d # TYPE lines, want exactly 1:\n%s", family, count, body)
		}
	}

	for _, sample := range []string{
		`chat_bot_worker_queue_depth{lane="command"} 1`,
		`chat_bot_worker_queue_depth{lane="draw"} 2`,
		`chat_bot_worker_queue_depth{lane="inbox"} 3`,
		`chat_bot_worker_finalizer_panicked_total{lane="inbox"} 3`,
		`chat_bot_worker_outcomes_total{lane="command",outcome="success"} 11`,
		`chat_bot_worker_outcomes_total{lane="draw",outcome="timeout"} 12`,
		`chat_bot_worker_outcomes_total{lane="inbox",outcome="permanent"} 13`,
		`chat_bot_worker_inbox_transitions_total{transition="succeeded"} 4`,
		`chat_bot_worker_inbox_transitions_total{transition="retry"} 5`,
		`chat_bot_worker_inbox_dead_total{reason="permanent"} 6`,
		`chat_bot_worker_inbox_dead_rows 7`,
	} {
		if !hasExactMetricLine(body, sample) {
			t.Fatalf("metrics missing %q\n%s", sample, body)
		}
	}
}

// TestExpositionKeepsFamilySamplesContiguous는 같은 family의 시리즈가 다른 family에
// 끊기지 않는지(Prometheus text format의 family grouping 요구) 검증한다.
func TestExpositionKeepsFamilySamplesContiguous(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	m.SetWorkerDiagnosticsSource(func() map[string]WorkerPoolDiagnostics {
		return map[string]WorkerPoolDiagnostics{
			"command": {QueueDepth: 1},
			"draw":    {QueueDepth: 2},
		}
	})

	body := renderMetrics(t, m)

	var (
		seen    = map[string]bool{}
		current string
	)

	for line := range strings.SplitSeq(body, "\n") {
		if line == "" || strings.HasPrefix(line, "# ") {
			continue
		}

		name, _, ok := strings.Cut(line, " ")
		if !ok {
			t.Fatalf("malformed sample line %q", line)
		}

		if idx := strings.IndexByte(name, '{'); idx >= 0 {
			name = name[:idx]
		}

		name = strings.TrimSuffix(strings.TrimSuffix(strings.TrimSuffix(name, "_bucket"), "_sum"), "_count")

		if name == current {
			continue
		}

		if seen[name] {
			t.Fatalf("metric family %q samples are not contiguous:\n%s", name, body)
		}

		seen[name] = true
		current = name
	}
}

func TestWorkerDiagnosticsOmitLaneFamiliesWithoutLanes(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	m.SetWorkerDiagnosticsSource(func() map[string]WorkerPoolDiagnostics { return nil })

	body := renderMetrics(t, m)

	for _, family := range []string{"chat_bot_worker_queue_depth", "chat_bot_worker_outcomes_total"} {
		if strings.Contains(body, family) {
			t.Fatalf("empty lane set must not emit family %q header\n%s", family, body)
		}
	}
}

func countFamilyHeaders(t *testing.T, body string) (map[string]int, map[string]int) {
	t.Helper()

	helpCounts := map[string]int{}
	typeCounts := map[string]int{}

	for line := range strings.SplitSeq(body, "\n") {
		fields := strings.Fields(line)
		switch {
		case strings.HasPrefix(line, "# HELP "):
			if len(fields) < 3 {
				t.Fatalf("malformed HELP line %q", line)
			}

			helpCounts[fields[2]]++
		case strings.HasPrefix(line, "# TYPE "):
			if len(fields) < 4 {
				t.Fatalf("malformed TYPE line %q", line)
			}

			typeCounts[fields[2]]++
		}
	}

	if len(helpCounts) == 0 || len(typeCounts) == 0 {
		t.Fatalf("no family headers found:\n%s", body)
	}

	return helpCounts, typeCounts
}
