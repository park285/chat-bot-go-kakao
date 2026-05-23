package memoryqueue

import (
	"fmt"
	"math/rand/v2"
	"sort"
	"testing"
	"time"
)

func TestConsumerRetryDelay_StatisticalParityWithLegacy(t *testing.T) {
	t.Parallel()

	const samples = 5000

	// consecutive 0~5는 cap 미도달 영역, 6~8은 cap된 영역 (500ms<<6=32s > 30s max)을 모두 cover.
	for consecutive := range 9 {
		legacy := sampleMemoryqueueRetryDurations(samples, func() time.Duration { return legacyConsumerRetryDelay(consecutive) })
		actual := sampleMemoryqueueRetryDurations(samples, func() time.Duration { return consumerRetryDelay(consecutive) })

		sort.Slice(legacy, func(i, j int) bool { return legacy[i] < legacy[j] })
		sort.Slice(actual, func(i, j int) bool { return actual[i] < actual[j] })

		for _, p := range []struct {
			name string
			idx  int
		}{
			{"min", 0},
			{"p50", samples / 2},
			{"p99", samples - samples/100},
			{"max", samples - 1},
		} {
			assertMemoryqueueRetryWithinTolerance(t, legacy[p.idx], actual[p.idx], 0.05,
				fmt.Sprintf("consecutive=%d %s", consecutive, p.name))
		}
	}
}

func TestConsumerRetryDelay_NegativeNormalizedToZero(t *testing.T) {
	t.Parallel()

	for range 100 {
		for _, got := range []time.Duration{consumerRetryDelay(-1), consumerRetryDelay(0)} {
			if got < consumerRetryBaseDelay/2 || got >= consumerRetryBaseDelay {
				t.Fatalf("consumerRetryDelay normalized result = %v, want [%v, %v)", got, consumerRetryBaseDelay/2, consumerRetryBaseDelay)
			}
		}
	}
}

func TestConsumerRetryDelay_RangeBounded(t *testing.T) {
	t.Parallel()

	for consecutive := range 9 {
		for range 100 {
			got := consumerRetryDelay(consecutive)
			if got < consumerRetryBaseDelay/2 || got >= consumerRetryMaxDelay {
				t.Fatalf("consumerRetryDelay(%d) = %v, want [%v, %v)", consecutive, got, consumerRetryBaseDelay/2, consumerRetryMaxDelay)
			}
		}
	}
}

func sampleMemoryqueueRetryDurations(n int, f func() time.Duration) []time.Duration {
	out := make([]time.Duration, n)
	for i := range n {
		out[i] = f()
	}

	return out
}

// legacyConsumerRetryDelay는 shared-go backoff 마이그레이션 이전의 consumerRetryDelay 알고리즘을
// 동결 사본으로 보존한다. parity 검정 baseline 역할이며 향후 production 동작이 바뀌어도
// 본 함수 본문은 그대로 유지해야 한다.
func legacyConsumerRetryDelay(consecutiveErrors int) time.Duration {
	if consecutiveErrors < 0 {
		consecutiveErrors = 0
	}

	base := min(consumerRetryBaseDelay<<uint(consecutiveErrors), consumerRetryMaxDelay)
	jitter := time.Duration(rand.Int64N(int64(base / 2)))

	return base/2 + jitter
}

func assertMemoryqueueRetryWithinTolerance(t *testing.T, want, got time.Duration, tol float64, label string) {
	t.Helper()

	if want == 0 {
		if got != 0 {
			t.Fatalf("%s: want 0, got %v", label, got)
		}

		return
	}

	delta := got - want
	if delta < 0 {
		delta = -delta
	}
	if float64(delta)/float64(want) > tol {
		t.Fatalf("%s: want %v ±%.0f%%, got %v", label, want, tol*100, got)
	}
}
