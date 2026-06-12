package observability

import (
	"math"
	"strconv"
	"strings"
	"testing"
	"time"
)

type bucketSeries struct {
	le    []float64
	count []uint64
}

type histogramExposition struct {
	buckets   bucketSeries
	infBucket uint64
	sum       float64
	count     uint64
	infSeen   bool
	sumSeen   bool
	countSeen bool
}

func parseHistogramExposition(t *testing.T, body, name string) histogramExposition {
	t.Helper()

	bucketPrefix := name + "_bucket{le=\""
	sumPrefix := name + "_sum "
	countPrefix := name + "_count "

	var exp histogramExposition

	for line := range strings.SplitSeq(body, "\n") {
		switch {
		case strings.HasPrefix(line, bucketPrefix):
			parseBucketLine(t, &exp, line, bucketPrefix)
		case strings.HasPrefix(line, sumPrefix):
			sum, err := strconv.ParseFloat(strings.TrimSpace(strings.TrimPrefix(line, sumPrefix)), 64)
			if err != nil {
				t.Fatalf("sum parse %q: %v", line, err)
			}

			exp.sum = sum
			exp.sumSeen = true
		case strings.HasPrefix(line, countPrefix):
			count, err := strconv.ParseUint(strings.TrimSpace(strings.TrimPrefix(line, countPrefix)), 10, 64)
			if err != nil {
				t.Fatalf("count parse %q: %v", line, err)
			}

			exp.count = count
			exp.countSeen = true
		}
	}

	if !exp.infSeen || !exp.sumSeen || !exp.countSeen {
		t.Fatalf("metric %q missing series: inf=%v sum=%v count=%v\n%s", name, exp.infSeen, exp.sumSeen, exp.countSeen, body)
	}

	return exp
}

func parseBucketLine(t *testing.T, exp *histogramExposition, line, bucketPrefix string) {
	t.Helper()

	rest := strings.TrimPrefix(line, bucketPrefix)

	leText, valueText, ok := strings.Cut(rest, "\"} ")
	if !ok {
		t.Fatalf("malformed bucket line %q", line)
	}

	value, err := strconv.ParseUint(strings.TrimSpace(valueText), 10, 64)
	if err != nil {
		t.Fatalf("bucket value parse %q: %v", line, err)
	}

	if leText == "+Inf" {
		exp.infBucket = value
		exp.infSeen = true

		return
	}

	le, err := strconv.ParseFloat(leText, 64)
	if err != nil {
		t.Fatalf("bucket le parse %q: %v", line, err)
	}

	exp.buckets.le = append(exp.buckets.le, le)
	exp.buckets.count = append(exp.buckets.count, value)
}

func assertHistogramInvariants(t *testing.T, exp histogramExposition, total uint64, wantSum float64) {
	t.Helper()

	// Invariant 1: bucket counts are monotonically non-decreasing in le-order.
	for i := 1; i < len(exp.buckets.count); i++ {
		if exp.buckets.le[i] <= exp.buckets.le[i-1] {
			t.Fatalf("le not ascending at %d: %g after %g", i, exp.buckets.le[i], exp.buckets.le[i-1])
		}

		if exp.buckets.count[i] < exp.buckets.count[i-1] {
			t.Fatalf("bucket count decreased at le=%g: %d < %d (prev le=%g)",
				exp.buckets.le[i], exp.buckets.count[i], exp.buckets.count[i-1], exp.buckets.le[i-1])
		}
	}

	// Invariant 2: +Inf bucket == _count == total observations.
	if exp.infBucket != total {
		t.Fatalf("+Inf bucket = %d, want total %d", exp.infBucket, total)
	}

	if exp.count != total {
		t.Fatalf("_count = %d, want total %d", exp.count, total)
	}

	// The last finite bucket must not exceed +Inf (it is a subset of total).
	if n := len(exp.buckets.count); n > 0 && exp.buckets.count[n-1] > exp.infBucket {
		t.Fatalf("last finite bucket %d exceeds +Inf %d", exp.buckets.count[n-1], exp.infBucket)
	}

	// Invariant 4: _sum equals the sum of observed values within tolerance.
	if math.Abs(exp.sum-wantSum) > 1e-9 {
		t.Fatalf("_sum = %g, want %g (delta %g)", exp.sum, wantSum, math.Abs(exp.sum-wantSum))
	}
}

// TestHistogramExpositionCumulativeInvariants는 _bucket 시리즈를 직접 파싱해
// 누적 버킷 로직의 회귀를 잡는다(substring 존재 검사로는 통과하는 결함).
func TestHistogramExpositionCumulativeInvariants(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name   string
		metric string
		record func(*Metrics) (uint64, float64)
	}{
		{
			name:   "handler_duration",
			metric: "chat_bot_webhook_handler_duration_seconds",
			record: func(m *Metrics) (uint64, float64) {
				return observeDurations(m, (*Metrics).ObserveHandlerDuration, []time.Duration{
					3 * time.Millisecond,   // <= 0.005
					40 * time.Millisecond,  // <= 0.05
					150 * time.Millisecond, // <= 0.25
					2 * time.Second,        // <= 2.5
					45 * time.Second,       // <= 60
					200 * time.Second,      // > 120 (only +Inf)
				})
			},
		},
		{
			name:   "enqueue_wait",
			metric: "chat_bot_webhook_enqueue_wait_seconds",
			record: func(m *Metrics) (uint64, float64) {
				return observeDurations(m, (*Metrics).ObserveEnqueueWait, []time.Duration{
					1 * time.Millisecond,
					8 * time.Millisecond,
					500 * time.Millisecond,
					7 * time.Second,
				})
			},
		},
		{
			name:   "dedup_latency",
			metric: "chat_bot_webhook_dedup_latency_seconds",
			record: func(m *Metrics) (uint64, float64) {
				return observeDurations(m, (*Metrics).ObserveDedupLatency, []time.Duration{
					100 * time.Microsecond,
					5 * time.Millisecond,
					5 * time.Millisecond,
					90 * time.Millisecond,
				})
			},
		},
		{
			name:   "agentmemory_upsert_batch_size",
			metric: "chat_bot_agentmemory_upsert_batch_size",
			record: func(m *Metrics) (uint64, float64) {
				return observeBatchSizes(m, []int{1, 3, 4, 70})
			},
		},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			m := NewMetrics()

			total, wantSum := tc.record(m)

			exp := parseHistogramExposition(t, renderMetrics(t, m), tc.metric)

			assertHistogramInvariants(t, exp, total, wantSum)
		})
	}
}

func observeDurations(m *Metrics, observe func(*Metrics, time.Duration), values []time.Duration) (uint64, float64) {
	var sum float64

	for _, v := range values {
		observe(m, v)

		sum += v.Seconds()
	}

	return uint64(len(values)), sum
}

func observeBatchSizes(m *Metrics, values []int) (uint64, float64) {
	var sum float64

	for _, v := range values {
		m.ObserveAgentMemoryUpsertBatchSize(v)

		sum += float64(v)
	}

	return uint64(len(values)), sum
}

// TestExpositionSingleTypeLinePerFamily는 split-file 렌더링이 family당 # TYPE를
// 정확히 한 번만 내보내는지(중복 없음) 전체 출력에서 검증한다.
func TestExpositionSingleTypeLinePerFamily(t *testing.T) {
	t.Parallel()

	m := NewMetrics()

	m.ObserveRequest()
	m.ObserveHandlerDuration(40 * time.Millisecond)
	m.ObserveEnqueueWait(8 * time.Millisecond)
	m.ObserveDedupLatency(2 * time.Millisecond)
	m.ObserveQueueDepth(3)
	m.ObserveCommandQueueFull()
	m.SetWebhookDiagnosticsSource(func() WebhookDiagnostics {
		return WebhookDiagnostics{WorkersConfigured: 8, QueueSize: 100, Pending: 1, InFlight: 1}
	})

	body := renderMetrics(t, m)

	typeCounts := map[string]int{}

	for line := range strings.SplitSeq(body, "\n") {
		if !strings.HasPrefix(line, "# TYPE ") {
			continue
		}

		fields := strings.Fields(line)
		if len(fields) < 4 {
			t.Fatalf("malformed TYPE line %q", line)
		}

		typeCounts[fields[2]]++
	}

	if len(typeCounts) == 0 {
		t.Fatalf("no # TYPE lines found:\n%s", body)
	}

	for family, count := range typeCounts {
		if count != 1 {
			t.Fatalf("metric family %q has %d # TYPE lines, want exactly 1:\n%s", family, count, body)
		}
	}
}
