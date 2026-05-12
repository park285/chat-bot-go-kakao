package app

import (
	"testing"
)

func TestImageCreatorTimeouts_IMA2PrimaryUsesParentBudget(t *testing.T) {
	t.Parallel()

	primaryTimeout, minFallback := imageCreatorTimeouts([]imageCreatorIface{
		&ima2ImageCreatorAdapter{},
		&cliproxyImageCreatorAdapter{},
	})

	if primaryTimeout != 0 {
		t.Fatalf("primaryTimeout = %v, want 0 for ima2 primary", primaryTimeout)
	}

	if minFallback != cliproxyImageFallbackBudget {
		t.Fatalf("minFallback = %v, want %v", minFallback, cliproxyImageFallbackBudget)
	}
}
