package session

import (
	"context"
	"fmt"
	"sync/atomic"
	"testing"
	"time"

	"github.com/park285/shared-go/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

type boundedMemoryV2PatchGenerator struct {
	active    atomic.Int32
	maxActive atomic.Int32
	started   chan struct{}
	release   chan struct{}
}

func (g *boundedMemoryV2PatchGenerator) GeneratePatch(ctx context.Context, _ memoryv2.PatchGenInput) (memtypes.Patch, error) {
	active := g.active.Add(1)
	defer g.active.Add(-1)

	for {
		current := g.maxActive.Load()
		if active <= current || g.maxActive.CompareAndSwap(current, active) {
			break
		}
	}

	select {
	case g.started <- struct{}{}:
	default:
	}

	select {
	case <-g.release:
	case <-ctx.Done():
		return memtypes.Patch{}, fmt.Errorf("wait for compaction test release: %w", ctx.Err())
	}

	return memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary}, nil
}

func TestMemoryV2CompactionPoolBoundsConcurrentSessions(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.compactTimeout = time.Second

	if err := store.memoryV2.configureCompactionPool(MemoryV2Options{
		CompactionWorkers:             2,
		CompactionQueueSize:           8,
		CompactionMaxQueueAge:         time.Second,
		CompactionCleanupTimeout:      time.Second,
		CompactionFinalizeConcurrency: 2,
		CompactionFinalizeCapacity:    10,
	}); err != nil {
		t.Fatal(err)
	}

	generator := &boundedMemoryV2PatchGenerator{
		started: make(chan struct{}, 8),
		release: make(chan struct{}),
	}

	store.memoryV2.generator = generator

	sids := []string{"sid-bounded-1", "sid-bounded-2", "sid-bounded-3", "sid-bounded-4", "sid-bounded-5"}
	for _, sid := range sids {
		seedMemoryV2Exchange(t, store, sid, 13000)
		seedMemoryV2Exchange(t, store, sid, 13000)
		appendMemoryV2ForCompactionTest(t, store, sid, "질문", "답변")
	}

	for range 2 {
		select {
		case <-generator.started:
		case <-time.After(time.Second):
			t.Fatal("two compaction workers did not start")
		}
	}

	time.Sleep(20 * time.Millisecond)

	if got := generator.maxActive.Load(); got != 2 {
		t.Fatalf("max concurrent compactions = %d, want 2", got)
	}

	close(generator.release)

	for _, sid := range sids {
		waitForCompactionIdle(t, store, sid)
	}
}

func TestMemoryV2AbortCompactionClearsPendingAndInFlightState(t *testing.T) {
	runtime := &MemoryV2Runtime{
		compactPending:  make(map[string]struct{}),
		compactInFlight: make(map[string]struct{}),
	}

	const sid = "sid-rejected"

	runtime.markPendingCompaction(sid)

	if !runtime.tryStartCompaction(sid) {
		t.Fatal("tryStartCompaction() = false, want true")
	}

	runtime.abortCompaction(sid)

	runtime.compactMu.Lock()
	defer runtime.compactMu.Unlock()

	if _, ok := runtime.compactPending[sid]; ok {
		t.Fatal("compactPending retains aborted sid")
	}

	if _, ok := runtime.compactInFlight[sid]; ok {
		t.Fatal("compactInFlight retains aborted sid")
	}
}

func TestMemoryV2CompactionSnapshotExistsBeforeFirstJob(t *testing.T) {
	store := newTestStore(t)
	if err := store.memoryV2.configureCompactionPool(MemoryV2Options{
		CompactionWorkers:             1,
		CompactionQueueSize:           2,
		CompactionMaxQueueAge:         time.Second,
		CompactionCleanupTimeout:      time.Second,
		CompactionFinalizeConcurrency: 1,
		CompactionFinalizeCapacity:    3,
	}); err != nil {
		t.Fatal(err)
	}

	snapshot, present := store.CompactionPoolSnapshot()
	if !present {
		t.Fatal("CompactionPoolSnapshot() present = false, want zero-state lane")
	}

	if snapshot.QueueDepth != 0 || snapshot.InFlight != 0 || snapshot.OldestQueueAge != 0 {
		t.Fatalf("CompactionPoolSnapshot() = %#v, want zero state", snapshot)
	}

	if snapshot.Outcomes == nil {
		t.Fatal("CompactionPoolSnapshot() Outcomes = nil")
	}

	if snapshot.Outcomes[workerpool.JobOutcomeRejected] != 0 {
		t.Fatalf("rejected outcomes = %d, want 0", snapshot.Outcomes[workerpool.JobOutcomeRejected])
	}
}
