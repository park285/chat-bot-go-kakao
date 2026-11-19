package session

import (
	"context"
	"errors"
	"fmt"
	"reflect"
	"sync/atomic"
	"testing"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"
	"github.com/park285/shared-go/v2/pkg/workerpool"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

func TestConfigureMemoryV2RequiresExplicitTimeouts(t *testing.T) {
	t.Parallel()

	for _, opts := range []MemoryV2Options{
		{PatchTimeout: time.Second},
		{CompactTimeout: time.Second},
		{PatchTimeout: -time.Second, CompactTimeout: time.Second},
		{PatchTimeout: time.Second, CompactTimeout: -time.Second},
	} {
		store := &Store{memoryV2: &MemoryV2Runtime{}}
		if err := store.ConfigureMemoryV2(opts); err == nil {
			t.Fatal("nonpositive memoryv2 timeout accepted")
		}
	}

	store := newTestStore(t)
	if err := store.ConfigureMemoryV2(MemoryV2Options{
		DefaultModel: unknownMemoryV2TestModel,
		PatchTimeout: time.Second, CompactTimeout: 2 * time.Second,
		CompactionWorkers: 1, CompactionQueueSize: 1,
		CompactionMaxQueueAge: time.Second, CompactionCleanupTimeout: time.Second,
		CompactionFinalizeConcurrency: 1, CompactionFinalizeCapacity: 2,
	}); err != nil {
		t.Fatal(err)
	}

	if store.memoryV2.compactTimeout != 2*time.Second {
		t.Fatalf("compaction timeout silently changed: %v", store.memoryV2.compactTimeout)
	}
}

func TestConfigureMemoryV2RejectsMissingModel(t *testing.T) {
	t.Parallel()

	for _, models := range [][2]string{{"", ""}, {" ", "\t"}} {
		store := newTestStore(t)

		err := store.ConfigureMemoryV2(MemoryV2Options{
			DefaultModel: models[0], PatchModel: models[1],
			PatchTimeout: time.Second, CompactTimeout: time.Second,
			CompactionWorkers: 1, CompactionQueueSize: 1,
			CompactionMaxQueueAge: time.Second, CompactionCleanupTimeout: time.Second,
			CompactionFinalizeConcurrency: 1, CompactionFinalizeCapacity: 2,
		})
		if err == nil {
			t.Fatalf("ConfigureMemoryV2(default=%q, patch=%q) accepted a missing model; default model = %q", models[0], models[1], store.memoryV2.defaultModel)
		}
	}
}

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

	testCompactionInBubble(t, checkConcurrentCompactionBound)
}

func checkConcurrentCompactionBound(t *testing.T, store *Store) {
	t.Helper()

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

	if got := store.memoryV2.compactionPool().Snapshot().QueueDepth; got != len(sids)-2 {
		t.Fatalf("queued sessions = %d, want %d", got, len(sids)-2)
	}

	close(generator.release)
	joinCompactionWorkers(t, store, sids...)

	if got := generator.maxActive.Load(); got != 2 {
		t.Fatalf("max concurrent compactions = %d, want 2", got)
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

func TestMaybeCompactMemoryV2PreservesTurnsWhenGuardOmitsWholePatch(t *testing.T) {
	t.Parallel()

	const (
		itemSentinel      = "PATCH_ITEM_SENTINEL"
		aggregateSentinel = `"merge_version"`
	)

	cases := []struct {
		name    string
		blocked string
	}{
		{name: "item_rejection", blocked: itemSentinel},
		{name: "aggregate_fallback", blocked: aggregateSentinel},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			store := newTestStore(t)

			store.memoryV2.defaultModel = unknownMemoryV2TestModel
			store.memoryV2.budget.TargetTailExchanges = 1
			store.memoryV2.budget.TargetTailTokens = 1000
			store.memoryV2.guard = &memoryV2TestGuard{blocked: tc.blocked, decision: promptguard.DecisionReview}

			sid := "sid-omitted-patch-" + tc.name

			seedMemoryV2Exchange(t, store, sid, 13000)
			seedMemoryV2Exchange(t, store, sid, 13000)

			before, err := store.memoryV2.repo.Load(t.Context(), sid)
			if err != nil {
				t.Fatalf("Load(before) error = %v", err)
			}

			store.memoryV2.generator = &stubMemoryV2PatchGenerator{patch: memtypes.Patch{
				PatchSchemaVersion: 1,
				MergeVersion:       1,
				SegmentSummary:     itemSentinel + " summary",
				UpsertFacts: []memtypes.PatchItem{{
					Text:            itemSentinel + " fact",
					Status:          memoryv2.StatusActive,
					Priority:        memoryv2.PriorityNormal,
					EvidenceTurnIDs: []int64{before.Recent[0].TurnID},
				}},
			}}

			compacted, err := store.maybeCompactMemoryV2(t.Context(), sid)
			if compacted || !errors.Is(err, errMemoryV2PatchFullyOmitted) {
				t.Fatalf("maybeCompactMemoryV2() = (%v, %v), want false/errMemoryV2PatchFullyOmitted", compacted, err)
			}

			after, err := store.memoryV2.repo.Load(t.Context(), sid)
			if err != nil {
				t.Fatalf("Load(after) error = %v", err)
			}

			if !reflect.DeepEqual(after.Recent, before.Recent) || !reflect.DeepEqual(after.State, before.State) {
				t.Fatalf("fully omitted patch mutated stored session: before=%#v after=%#v", before, after)
			}
		})
	}
}
