package session

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestMemoryV2AppendAndIdleCompactionChecksSkipRecentListRead(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.compactTimeout = 5 * time.Second
	store.memoryV2.contextWindows = ai.NewContextWindowResolver(nil, 32000)

	generator := &stubMemoryV2PatchGenerator{
		patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary},
	}

	store.memoryV2.generator = generator

	const sid = "sid-no-bundle-read"

	seedMemoryV2Exchange(t, store, sid, 5000)

	statedbtest.Exec(t, store.db, "UPDATE session_context_items SET body='not-json' WHERE session_id=?1 AND part='recent' AND ordinal=1", sid)

	if err := store.AppendTurnPairIdempotent(t.Context(), sid, "room", "user", "질문", "답변", ai.TokenUsage{InputTokens: 5000, OutputTokens: 300}, unknownMemoryV2TestModel, "message:1"); err != nil {
		t.Fatalf("AppendTurnPairManagedIdempotent() error = %v", err)
	}

	if compacted, err := store.maybeCompactMemoryV2(t.Context(), sid); err != nil || compacted {
		t.Fatalf("maybeCompactMemoryV2() = (%v, %v), want (false, nil)", compacted, err)
	}

	if compacted, err := store.CompactBeforeGeneration(t.Context(), sid, unknownMemoryV2TestModel, 5000, false); err != nil || compacted {
		t.Fatalf("CompactBeforeGeneration() = (%v, %v), want (false, nil)", compacted, err)
	}

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0 below the compaction trigger", generator.calls)
	}

	if _, err := store.Load(t.Context(), sid); err == nil {
		t.Fatal("Load did not decode the corrupted turn; idle checks should not have read it")
	}
}
