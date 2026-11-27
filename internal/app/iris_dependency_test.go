package app

import (
	"context"
	"slices"
	"sync/atomic"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestEvaluateBotDependencyStatusWithIrisReady(t *testing.T) {
	t.Parallel()

	var irisHits atomic.Int32

	status := evaluateBotDependencyStatusWithIrisReady(t.Context(), nil, nil, func(context.Context) bool {
		irisHits.Add(1)

		return true
	})

	if !status.Deps.Iris {
		t.Fatal("Deps.Iris = false, want true")
	}

	if got := irisHits.Load(); got != 1 {
		t.Fatalf("iris ready checks = %d, want 1", got)
	}
}

func TestEvaluateBotDependencyStatusRequiresStateOrigin(t *testing.T) {
	t.Parallel()

	db := statedbtest.Open(t)
	irisReady := func(context.Context) bool { return true }

	status := evaluateBotDependencyStatusWithIrisReady(t.Context(), nil, db, irisReady)
	if status.Deps.StateDB || !slices.Contains(status.Problems, "state-db") {
		t.Fatalf("status without origin = %+v, want state-db problem", status)
	}

	if err := statedb.RecordFreshOrigin(t.Context(), db); err != nil {
		t.Fatal(err)
	}

	status = evaluateBotDependencyStatusWithIrisReady(t.Context(), nil, db, irisReady)
	if !status.Deps.StateDB || slices.Contains(status.Problems, "state-db") {
		t.Fatalf("status with origin = %+v, want healthy state database", status)
	}
}
