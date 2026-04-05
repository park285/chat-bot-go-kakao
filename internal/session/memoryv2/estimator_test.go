package memoryv2

import "testing"

func TestRoughEstimatorEstimate(t *testing.T) {
	t.Parallel()

	estimator := RoughEstimator{}

	if got := estimator.Estimate(""); got != 0 {
		t.Fatalf("Estimate(empty) = %d, want 0", got)
	}

	if got := estimator.Estimate("abcdef"); got != 2 {
		t.Fatalf("Estimate(ascii) = %d, want 2", got)
	}

	if got := estimator.Estimate("안녕하세요"); got != 2 {
		t.Fatalf("Estimate(korean) = %d, want 2", got)
	}
}
