package app

import (
	"context"
	"sync/atomic"
	"testing"
)

func TestEvaluateBotDependencyStatusWithIrisReady(t *testing.T) {
	t.Parallel()

	var irisHits atomic.Int32

	status := evaluateBotDependencyStatusWithIrisReady(t.Context(), nil, nil, func(context.Context) bool {
		irisHits.Add(1)

		return true
	}, nil)

	if !status.Deps.Iris {
		t.Fatal("Deps.Iris = false, want true")
	}

	if got := irisHits.Load(); got != 1 {
		t.Fatalf("iris ready checks = %d, want 1", got)
	}
}
