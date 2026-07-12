package bot

import (
	"context"
	"testing"
	"time"
)

func TestGenerationContextCannotOutliveJob(t *testing.T) {
	t.Parallel()

	jobCtx, cancelJob := context.WithTimeout(t.Context(), 3*time.Second)
	defer cancelJob()

	svc := &Service{serviceRuntimeConfig: &serviceRuntimeConfig{}}
	generationCtx, cancelGeneration := svc.newGenerationContext(jobCtx, 30*time.Second)

	defer cancelGeneration()

	deadline, ok := generationCtx.Deadline()
	if !ok {
		t.Fatal("generation context has no deadline")
	}

	remaining := time.Until(deadline)
	if remaining < 2*time.Second || remaining > 3*time.Second {
		t.Fatalf("generation remaining = %v, want bounded by parent job (~3s)", remaining)
	}
}

func TestGenerationContextUsesSmallerAttemptBudget(t *testing.T) {
	t.Parallel()

	jobCtx, cancelJob := context.WithTimeout(t.Context(), 30*time.Second)
	defer cancelJob()

	svc := &Service{serviceRuntimeConfig: &serviceRuntimeConfig{}}
	generationCtx, cancelGeneration := svc.newGenerationContext(jobCtx, 4*time.Second)

	defer cancelGeneration()

	deadline, ok := generationCtx.Deadline()
	if !ok {
		t.Fatal("generation context has no deadline")
	}

	remaining := time.Until(deadline)
	if remaining < 3*time.Second || remaining > 4*time.Second {
		t.Fatalf("generation remaining = %v, want attempt budget ~4s", remaining)
	}
}

func TestGenerationContextInheritsJobCancellation(t *testing.T) {
	t.Parallel()

	jobCtx, cancelJob := context.WithCancel(t.Context())
	svc := &Service{serviceRuntimeConfig: &serviceRuntimeConfig{}}
	generationCtx, cancelGeneration := svc.newGenerationContext(jobCtx, time.Minute)

	defer cancelGeneration()

	cancelJob()

	select {
	case <-generationCtx.Done():
		if generationCtx.Err() != context.Canceled {
			t.Fatalf("generation context error = %v, want context.Canceled", generationCtx.Err())
		}
	case <-time.After(time.Second):
		t.Fatal("generation context did not inherit job cancellation")
	}
}
