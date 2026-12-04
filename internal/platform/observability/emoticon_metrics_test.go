package observability

import (
	"testing"
	"time"
)

func TestEmoticonMetricsExposition(t *testing.T) {
	t.Parallel()

	m := NewMetrics()
	m.ObserveEmoticonCacheLookup("prewarm", "miss")
	m.ObserveEmoticonCacheLookup("prewarm", "hit")
	m.ObserveEmoticonCacheLookup("request", "hit")
	m.ObserveEmoticonCacheLookup("request", "hit")
	m.ObserveEmoticonCacheLookup("unexpected", "weird")
	m.ObserveEmoticonCacheEviction("bytes")
	m.ObserveEmoticonCacheEviction("count")
	m.ObserveEmoticonCacheState(42, 4096)
	m.ObserveEmoticonLoadDuration("request", "hit", 200*time.Microsecond)
	m.ObserveEmoticonLoadDuration("prewarm", "loaded", 15*time.Millisecond)

	body := renderMetrics(t, m)

	for _, sample := range []string{
		`chat_bot_emoticon_cache_requests_total{path="prewarm",result="miss"} 1`,
		`chat_bot_emoticon_cache_requests_total{path="prewarm",result="hit"} 1`,
		`chat_bot_emoticon_cache_requests_total{path="request",result="hit"} 2`,
		`chat_bot_emoticon_cache_requests_total{path="other",result="other"} 1`,
		`chat_bot_emoticon_cache_evictions_total{reason="bytes"} 1`,
		`chat_bot_emoticon_cache_evictions_total{reason="count"} 1`,
		`chat_bot_emoticon_cache_entries 42`,
		`chat_bot_emoticon_cache_bytes 4096`,
		`chat_bot_emoticon_load_duration_seconds_count{outcome="hit",path="request"} 1`,
		`chat_bot_emoticon_load_duration_seconds_count{outcome="loaded",path="prewarm"} 1`,
	} {
		if !hasExactMetricLine(body, sample) {
			t.Fatalf("metrics missing %q\n%s", sample, body)
		}
	}
}
