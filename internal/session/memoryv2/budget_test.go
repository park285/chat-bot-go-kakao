package memoryv2

import "testing"

func TestDefaultBudgetPolicyThresholds(t *testing.T) {
	t.Parallel()

	policy := DefaultBudgetPolicy()

	hard, soft, emergency := (&policy).Thresholds(100000, false)
	if hard != 83904 || soft != 55000 || emergency != 81904 {
		t.Fatalf("Thresholds(non-reasoning) = (%d, %d, %d), want (%d, %d, %d)", hard, soft, emergency, 83904, 55000, 81904)
	}

	hard, soft, emergency = (&policy).Thresholds(100000, true)
	if hard != 70904 || soft != 55000 || emergency != 68904 {
		t.Fatalf("Thresholds(reasoning) = (%d, %d, %d), want (%d, %d, %d)", hard, soft, emergency, 70904, 55000, 68904)
	}
}

func TestProjectedNextInput(t *testing.T) {
	t.Parallel()

	if got := ProjectedNextInput(2100, 400, 300); got != 2800 {
		t.Fatalf("ProjectedNextInput() = %d, want 2800", got)
	}
}
