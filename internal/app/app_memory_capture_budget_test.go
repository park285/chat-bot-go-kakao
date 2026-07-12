package app

import (
	"context"
	"testing"
	"time"
)

func TestMemoryExtractionContextReservesCommitBudget(t *testing.T) {
	t.Parallel()

	parent, cancelParent := context.WithTimeout(t.Context(), 200*time.Millisecond)
	defer cancelParent()

	extractionCtx, cancelExtraction, err := memoryExtractionContext(parent, 50*time.Millisecond)
	if err != nil {
		t.Fatalf("memoryExtractionContext() error = %v", err)
	}
	defer cancelExtraction()

	parentDeadline, _ := parent.Deadline()
	extractionDeadline, ok := extractionCtx.Deadline()

	if !ok {
		t.Fatal("extraction context has no deadline")
	}

	reserved := parentDeadline.Sub(extractionDeadline)
	if reserved < 45*time.Millisecond || reserved > 55*time.Millisecond {
		t.Fatalf("commit reserve = %v, want ~50ms", reserved)
	}
}

func TestMemoryExtractionContextRejectsExhaustedCommitReserve(t *testing.T) {
	t.Parallel()

	parent, cancelParent := context.WithTimeout(t.Context(), 20*time.Millisecond)
	defer cancelParent()

	if _, _, err := memoryExtractionContext(parent, 30*time.Millisecond); err == nil {
		t.Fatal("memoryExtractionContext() error = nil, want insufficient budget error")
	}
}
