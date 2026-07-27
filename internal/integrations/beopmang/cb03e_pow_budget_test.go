package beopmang

import (
	"errors"
	"testing"
)

func TestCB03ePoWDifficultyCappedToBudget_5929e77f(t *testing.T) {
	t.Parallel()

	if maxPoWDifficulty > 4 {
		t.Fatalf("maxPoWDifficulty = %d, want <= 4 (CPU DoS budget)", maxPoWDifficulty)
	}

	if maxPoWIterations > 2_000_000 {
		t.Fatalf("maxPoWIterations = %d, want <= 2_000_000 (CPU DoS budget)", maxPoWIterations)
	}
}

func TestCB03ePoWRejectsDifficultyAboveCap_5929e77f(t *testing.T) {
	t.Parallel()

	_, err := solvePoW(t.Context(), "challenge", maxPoWDifficulty+1)
	if !errors.Is(err, errPoWDifficultyTooHigh) {
		t.Fatalf("solvePoW(difficulty > cap) error = %v, want errPoWDifficultyTooHigh", err)
	}
}
