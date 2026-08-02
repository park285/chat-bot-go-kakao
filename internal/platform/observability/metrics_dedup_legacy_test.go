package observability

import (
	"strings"
	"sync/atomic"
	"testing"
)

const dedupLegacyGaugeName = "chat_bot_iris_webhook_dedup_legacy_committed_reads"

func TestDedupLegacyCommittedGaugeReadsSourceOnEveryScrape(t *testing.T) {
	t.Parallel()

	metrics := NewMetrics()

	var reads atomic.Uint64

	metrics.SetDedupLegacyCommittedSource(reads.Load)

	body := scrapeMetrics(t, metrics)
	if !hasExactMetricLine(body, dedupLegacyGaugeName+" 0") {
		t.Fatalf("metrics missing %q at 0\n%s", dedupLegacyGaugeName, body)
	}

	reads.Store(3)

	body = scrapeMetrics(t, metrics)
	if !hasExactMetricLine(body, dedupLegacyGaugeName+" 3") {
		t.Fatalf("metrics missing %q at 3; the gauge must re-read the live instance counter\n%s", dedupLegacyGaugeName, body)
	}

	if !strings.Contains(body, "# TYPE "+dedupLegacyGaugeName+" gauge") {
		t.Fatalf("metric %q must be typed as a gauge: the drain verdict reads an instance-local snapshot with max_over_time, not a rate()-corrected increase\n%s", dedupLegacyGaugeName, body)
	}
}

func TestDedupLegacyCommittedGaugeIsOmittedWithoutSource(t *testing.T) {
	t.Parallel()

	if body := scrapeMetrics(t, NewMetrics()); strings.Contains(body, dedupLegacyGaugeName) {
		t.Fatalf("metrics exposed %q without a dedup backend\n%s", dedupLegacyGaugeName, body)
	}
}
