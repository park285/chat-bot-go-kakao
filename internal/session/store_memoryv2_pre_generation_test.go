package session

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func TestCompactBeforeGenerationRunsWhenCurrentInputExceedsBudget(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.budget.TargetTailExchanges = 1
	store.memoryV2.budget.TargetTailTokens = 1000

	generator := &stubMemoryV2PatchGenerator{
		patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary},
	}

	store.memoryV2.generator = generator

	sid := "sid-pre-generation-compact"
	seedMemoryV2Exchange(t, store, sid, 1000)
	seedMemoryV2Exchange(t, store, sid, 1000)

	compacted, err := store.CompactBeforeGeneration(t.Context(), sid, "", "", unknownMemoryV2TestModel, 13000, false)
	if err != nil {
		t.Fatalf("CompactBeforeGeneration() error = %v", err)
	}

	if !compacted {
		t.Fatal("compacted = false, want true above current input trigger")
	}

	if generator.calls == 0 {
		t.Fatal("generator.calls = 0, want pre-generation compaction attempt")
	}
}

func TestArgonStillCompactsHistoryBelowProviderInputLimit(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	store.memoryV2.budget.TargetTailExchanges = 1
	store.memoryV2.budget.TargetTailTokens = 1000

	generator := &stubMemoryV2PatchGenerator{
		patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary},
	}

	store.memoryV2.generator = generator

	const sid = "argon-history-compaction"

	seedMemoryV2Exchange(t, store, sid, 1000)
	seedMemoryV2Exchange(t, store, sid, 1000)

	compacted, err := store.CompactBeforeGeneration(t.Context(), sid, "", "", "gemini-4-argon", 200000, true)
	if err != nil || !compacted || generator.calls == 0 {
		t.Fatalf("history compaction = %t, error %v, patch calls %d; want compaction below provider limit", compacted, err, generator.calls)
	}
}

func TestCompactBeforeGenerationFailsWhenEmergencyInputCannotCompact(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.generator = &stubMemoryV2PatchGenerator{
		patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary},
	}

	_, err := store.CompactBeforeGeneration(t.Context(), "sid-no-prefix", "", "", unknownMemoryV2TestModel, 15000, false)
	if err == nil {
		t.Fatal("CompactBeforeGeneration() error = nil, want emergency input failure when no compactable prefix exists")
	}
}

func TestCompactBeforeGenerationTimesOutWaitingForInFlightCompaction(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.compactTimeout = 10 * time.Millisecond
	store.memoryV2.generator = &stubMemoryV2PatchGenerator{
		patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary},
	}

	sid := sessionScopeID("room-pre-generation-busy", "", "")

	store.memoryV2.compactMu.Lock()

	store.memoryV2.compactInFlight[sid] = struct{}{}
	store.memoryV2.compactMu.Unlock()

	_, err := store.CompactBeforeGeneration(t.Context(), "room-pre-generation-busy", "", "", unknownMemoryV2TestModel, 13000, false)
	if !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("CompactBeforeGeneration() error = %v, want context deadline exceeded", err)
	}
}
