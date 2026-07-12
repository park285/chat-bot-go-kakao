package session

import (
	"context"
	"fmt"
	"sync/atomic"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

type boundedMemoryV2PatchGenerator struct {
	active    atomic.Int32
	maxActive atomic.Int32
	started   chan struct{}
	release   chan struct{}
}

func (g *boundedMemoryV2PatchGenerator) GeneratePatch(ctx context.Context, _ memoryv2.PatchGenInput) (memoryv2.Patch, error) {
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
		return memoryv2.Patch{}, fmt.Errorf("wait for compaction test release: %w", ctx.Err())
	}

	return memoryv2.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary}, nil
}

func TestMemoryV2CompactionPoolBoundsConcurrentSessions(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.compactTimeout = time.Second
	store.memoryV2.configureCompactionPool(MemoryV2Options{
		CompactionWorkers:     2,
		CompactionQueueSize:   8,
		CompactionMaxQueueAge: time.Second,
	})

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
