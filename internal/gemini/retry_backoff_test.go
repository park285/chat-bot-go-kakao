package gemini

import (
	"fmt"
	"math/rand/v2"
	"slices"
	"testing"
	"time"
)

func TestRetryDelay(t *testing.T) {
	t.Parallel()

	tests := []struct {
		attempt int
		wantMin time.Duration
		wantMax time.Duration
	}{
		{attempt: 0, wantMin: 500 * time.Millisecond, wantMax: retryBaseDelay},
		{attempt: 1, wantMin: retryBaseDelay, wantMax: 2 * retryBaseDelay},
		{attempt: 10, wantMin: retryMaxDelay / 2, wantMax: retryMaxDelay},
	}

	for _, tt := range tests {
		t.Run(fmt.Sprintf("attempt_%d", tt.attempt), func(t *testing.T) {
			t.Parallel()

			got := retryDelay(tt.attempt)
			if got < tt.wantMin || got > tt.wantMax {
				t.Fatalf("retryDelay(%d) = %v, want [%v, %v]", tt.attempt, got, tt.wantMin, tt.wantMax)
			}
		})
	}
}

func TestRetryDelay_StatisticalParityWithLegacy(t *testing.T) {
	t.Parallel()

	const samples = 5000

	for attempt := range 4 {
		legacy := sampleDurations(samples, func() time.Duration { return legacyRetryDelay(attempt) })
		actual := sampleDurations(samples, func() time.Duration { return retryDelay(attempt) })

		slices.Sort(legacy)
		slices.Sort(actual)

		for _, p := range []struct {
			name string
			idx  int
		}{
			{"min", 0},
			{"p50", samples / 2},
			{"p99", samples - samples/100},
			{"max", samples - 1},
		} {
			assertWithinTolerance(t, legacy[p.idx], actual[p.idx], 0.05,
				fmt.Sprintf("attempt=%d %s", attempt, p.name))
		}
	}
}

func sampleDurations(n int, f func() time.Duration) []time.Duration {
	out := make([]time.Duration, n)
	for i := range n {
		out[i] = f()
	}

	return out
}

// legacyRetryDelay는 shared-go backoff 마이그레이션 이전의 retryDelay 알고리즘을
// 동결(frozen) 사본으로 보존한다. Parity 검정의 baseline 역할이며 production code가
// 아니므로 향후 retryDelay 동작이 바뀌어도 함수 본문은 그대로 유지해야 한다.
func legacyRetryDelay(attempt int) time.Duration {
	if attempt < 0 {
		attempt = 0
	}

	base := min(retryBaseDelay<<uint(attempt), retryMaxDelay)
	jitter := time.Duration(randIntn64(int64(base / 2)))

	return base/2 + jitter
}

func randIntn64(n int64) int64 {
	return rand.Int64N(n) //nolint:gosec // 테스트 전용 난수 생성.
}

func assertWithinTolerance(t *testing.T, want, got time.Duration, tol float64, label string) {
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
