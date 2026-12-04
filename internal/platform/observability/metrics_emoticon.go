package observability

import (
	"io"
	"strconv"
	"sync/atomic"
	"time"

	"github.com/park285/shared-go/v2/pkg/obsmetrics"
)

var emoticonLoadDurationBuckets = []float64{
	0.00001, 0.00005, 0.0001, 0.0005, 0.001, 0.005, 0.01, 0.025, 0.05, 0.1, 0.25, 0.5, 1.0,
}

type emoticonCacheState struct {
	entries int64
	bytes   int64
}

type emoticonMetrics struct {
	cacheRequests *obsmetrics.CounterVec
	cacheEvicts   *obsmetrics.CounterVec
	loadDuration  *obsmetrics.HistogramVec
	cacheState    atomic.Pointer[emoticonCacheState]
}

func newEmoticonMetrics() emoticonMetrics {
	return emoticonMetrics{
		cacheRequests: obsmetrics.NewCounterVec(
			"chat_bot_emoticon_cache_requests_total",
			"Total emoticon image cache lookups by path and result.",
		),
		cacheEvicts: obsmetrics.NewCounterVec(
			"chat_bot_emoticon_cache_evictions_total",
			"Total emoticon image cache evictions by reason.",
		),
		loadDuration: obsmetrics.NewHistogramVec(
			"chat_bot_emoticon_load_duration_seconds",
			"Emoticon image load duration in seconds by path and outcome.",
			emoticonLoadDurationBuckets,
		),
	}
}

func (m *Metrics) ObserveEmoticonCacheLookup(path, result string) {
	if m == nil || m.emoticon.cacheRequests == nil {
		return
	}

	m.emoticon.cacheRequests.Inc(obsmetrics.Labels{
		"path":   boundedEmoticonPath(path),
		"result": boundedEmoticonResult(result),
	})
}

func (m *Metrics) ObserveEmoticonCacheEviction(reason string) {
	if m == nil || m.emoticon.cacheEvicts == nil {
		return
	}

	m.emoticon.cacheEvicts.Inc(obsmetrics.Labels{
		"reason": boundedEmoticonEvictionReason(reason),
	})
}

func (m *Metrics) ObserveEmoticonCacheState(entries int, totalBytes int64) {
	if m == nil {
		return
	}

	m.emoticon.cacheState.Store(&emoticonCacheState{
		entries: max(int64(entries), 0),
		bytes:   max(totalBytes, 0),
	})
}

func (m *Metrics) ObserveEmoticonLoadDuration(path, outcome string, d time.Duration) {
	if m == nil || m.emoticon.loadDuration == nil || d < 0 {
		return
	}

	m.emoticon.loadDuration.Observe(obsmetrics.Labels{
		"path":    boundedEmoticonPath(path),
		"outcome": boundedEmoticonOutcome(outcome),
	}, d.Seconds())
}

func (m *Metrics) writeEmoticonMetrics(w io.Writer) bool {
	if m == nil {
		return true
	}

	if m.emoticon.cacheRequests != nil && !m.emoticon.cacheRequests.WriteExposition(w) {
		return false
	}

	if m.emoticon.cacheEvicts != nil && !m.emoticon.cacheEvicts.WriteExposition(w) {
		return false
	}

	if m.emoticon.loadDuration != nil && !m.emoticon.loadDuration.WriteExposition(w) {
		return false
	}

	var entries, totalBytes int64

	if state := m.emoticon.cacheState.Load(); state != nil {
		entries = state.entries
		totalBytes = state.bytes
	}

	if !obsmetrics.WriteGauge(
		w,
		"chat_bot_emoticon_cache_entries",
		"Current number of entries stored in emoticon in-memory LRU cache.",
		strconv.FormatInt(entries, 10),
	) {
		return false
	}

	return obsmetrics.WriteGauge(
		w,
		"chat_bot_emoticon_cache_bytes",
		"Current total image payload bytes stored in emoticon in-memory LRU cache.",
		strconv.FormatInt(totalBytes, 10),
	)
}

const emoticonMetricOther = "other"

func boundedEmoticonPath(path string) string {
	switch path {
	case "request", "prewarm":
		return path
	default:
		return emoticonMetricOther
	}
}

func boundedEmoticonResult(result string) string {
	switch result {
	case "hit", "miss":
		return result
	default:
		return emoticonMetricOther
	}
}

func boundedEmoticonEvictionReason(reason string) string {
	switch reason {
	case "count", "bytes":
		return reason
	default:
		return emoticonMetricOther
	}
}

func boundedEmoticonOutcome(outcome string) string {
	switch outcome {
	case "hit", "loaded", "coalesced", "error":
		return outcome
	default:
		return emoticonMetricOther
	}
}
