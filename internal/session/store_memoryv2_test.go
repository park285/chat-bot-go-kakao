package session

import (
	"context"
	"crypto/tls"
	"errors"
	"fmt"
	"net"
	"sync"
	"testing"
	"testing/synctest"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/park285/shared-go/v2/pkg/workerpool"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
)

const (
	unknownMemoryV2TestModel = "unknown-model"
	testNoopSummary          = "noop"
)

type stubMemoryV2PatchGenerator struct {
	calls int
	patch memtypes.Patch
	err   error
	input memoryv2.PatchGenInput
}

type blockingMemoryV2PatchGenerator struct {
	started chan struct{}
	blocked chan struct{}
}

type stagedMemoryV2PatchGenerator struct {
	mu       sync.Mutex
	calls    int
	started  chan int
	blocked  chan struct{}
	firstErr error
}

func (g *stubMemoryV2PatchGenerator) GeneratePatch(_ context.Context, input memoryv2.PatchGenInput) (memtypes.Patch, error) {
	g.calls++

	g.input = input

	return g.patch, g.err
}

func (g *blockingMemoryV2PatchGenerator) GeneratePatch(_ context.Context, _ memoryv2.PatchGenInput) (memtypes.Patch, error) {
	select {
	case g.started <- struct{}{}:
	default:
	}

	<-g.blocked

	return memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary}, nil
}

func (g *stagedMemoryV2PatchGenerator) GeneratePatch(_ context.Context, _ memoryv2.PatchGenInput) (memtypes.Patch, error) {
	g.mu.Lock()

	g.calls++

	call := g.calls
	g.mu.Unlock()

	select {
	case g.started <- call:
	default:
	}

	if call == 1 {
		<-g.blocked

		if g.firstErr != nil {
			return memtypes.Patch{}, g.firstErr
		}
	}

	return memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary}, nil
}

func TestAppendMemoryV2StoresCompletionModel(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	store.memoryV2.generator = nil
	store.memoryV2.defaultModel = "gpt-5.4"

	sid := "session-append-usage"

	err := store.appendMemoryV2WithKey(t.Context(), sid, "room", "user", "질문", "답변", ai.TokenUsage{
		InputTokens:  1234,
		OutputTokens: 56,
	}, "gpt-5.4", "append-usage")
	if err != nil {
		t.Fatalf("appendMemoryV2WithKey() error = %v", err)
	}

	snapshot, err := store.memoryV2.repo.Load(t.Context(), sid)
	if err != nil {
		t.Fatalf("Load() error = %v", err)
	}

	if snapshot.RecentMeta.LastModel != "gpt-5.4" {
		t.Fatalf("LastModel = %q, want %q", snapshot.RecentMeta.LastModel, "gpt-5.4")
	}
}

func TestMaybeCompactMemoryV2SkipsBelowBudgetTrigger(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.budget.TargetTailExchanges = 1
	store.memoryV2.budget.TargetTailTokens = 1000

	generator := &stubMemoryV2PatchGenerator{
		patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary},
	}

	store.memoryV2.generator = generator

	sid := "sid-skip"
	seedMemoryV2Exchange(t, store, sid, 5000)
	seedMemoryV2Exchange(t, store, sid, 5000)

	compacted, err := store.maybeCompactMemoryV2(t.Context(), sid)
	if err != nil {
		t.Fatalf("maybeCompactMemoryV2() error = %v", err)
	}

	if compacted {
		t.Fatalf("compacted = %v, want false when below trigger", compacted)
	}

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0 when below trigger", generator.calls)
	}
}

func TestMaybeCompactMemoryV2RunsWhenLastInputExceedsBudget(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.budget.TargetTailExchanges = 1
	store.memoryV2.budget.TargetTailTokens = 1000

	generator := &stubMemoryV2PatchGenerator{
		patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary},
	}

	store.memoryV2.generator = generator

	sid := "sid-compact"
	seedMemoryV2Exchange(t, store, sid, 13000)
	seedMemoryV2Exchange(t, store, sid, 13000)

	compacted, err := store.maybeCompactMemoryV2(t.Context(), sid)
	if err != nil {
		t.Fatalf("maybeCompactMemoryV2() error = %v", err)
	}

	if !compacted {
		t.Fatal("compacted = false, want true above trigger")
	}

	if generator.calls == 0 {
		t.Fatal("generator.calls = 0, want compaction attempt above trigger")
	}
}

func TestAppendMemoryV2SchedulesCompactionAsynchronously(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.compactTimeout = time.Second
	configureTestMemoryV2CompactionPool(t, store)

	store.memoryV2.generator = &blockingMemoryV2PatchGenerator{
		started: make(chan struct{}, 1),
		blocked: make(chan struct{}),
	}

	sid := "sid-async-compact"
	seedMemoryV2Exchange(t, store, sid, 13000)
	seedMemoryV2Exchange(t, store, sid, 13000)

	blocking, ok := store.memoryV2.generator.(*blockingMemoryV2PatchGenerator)
	if !ok {
		t.Fatal("generator type mismatch")
	}

	done := make(chan error, 1)

	go func() {
		done <- store.appendMemoryV2WithKey(t.Context(), sid, "room", "user", "질문", "답변", ai.TokenUsage{
			InputTokens:  13000,
			OutputTokens: 300,
		}, unknownMemoryV2TestModel, "append-async")
	}()

	select {
	case err := <-done:
		if err != nil {
			t.Fatalf("appendMemoryV2WithKey() error = %v", err)
		}
	case <-time.After(150 * time.Millisecond):
		t.Fatal("appendMemoryV2WithKey() did not return before compaction finished")
	}

	select {
	case <-blocking.started:
	case <-time.After(time.Second):
		t.Fatal("compaction did not start")
	}

	close(blocking.blocked)
}

func TestAppendMemoryV2RerunsCompactionWhenAppendArrivesDuringInFlight(t *testing.T) {
	t.Parallel()

	testCompactionInBubble(t, checkRerunDuringInFlight)
}

func checkRerunDuringInFlight(t *testing.T, store *Store) {
	t.Helper()

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.compactTimeout = time.Second
	store.memoryV2.budget.TargetTailExchanges = 1
	store.memoryV2.budget.TargetTailTokens = 1000
	configureTestMemoryV2CompactionPool(t, store)

	generator := &stagedMemoryV2PatchGenerator{
		started: make(chan int, 2),
		blocked: make(chan struct{}),
	}

	store.memoryV2.generator = generator

	sid := "sid-pending-compact"
	seedMemoryV2Exchange(t, store, sid, 13000)
	seedMemoryV2Exchange(t, store, sid, 13000)

	appendMemoryV2ForCompactionTest(t, store, sid, "질문1", "답변1")
	waitForGeneratorCall(t, generator.started, 1)
	appendMemoryV2ForCompactionTest(t, store, sid, "질문2", "답변2")
	appendMemoryV2ForCompactionTest(t, store, sid, "질문3", "답변3")

	close(generator.blocked)
	joinCompactionWorkers(t, store, sid)

	store.memoryV2.generator = &stubMemoryV2PatchGenerator{
		patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary},
	}

	compacted, err := store.maybeCompactMemoryV2(t.Context(), sid)
	if err != nil {
		t.Fatalf("maybeCompactMemoryV2() error = %v", err)
	}

	if compacted {
		t.Fatal("compacted = true, want background rerun to leave no pending compaction work")
	}
}

func TestAppendMemoryV2KeepsPendingWakeupAcrossIdleTransition(t *testing.T) {
	t.Parallel()

	testCompactionInBubble(t, checkPendingAcrossIdle)
}

func checkPendingAcrossIdle(t *testing.T, store *Store) {
	t.Helper()

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.compactTimeout = time.Second
	store.memoryV2.budget.TargetTailExchanges = 1
	store.memoryV2.budget.TargetTailTokens = 1000
	store.memoryV2.budget.MaxSequentialCompactions = 1
	configureTestMemoryV2CompactionPool(t, store)

	generator := &stagedMemoryV2PatchGenerator{
		started:  make(chan int, 2),
		blocked:  make(chan struct{}),
		firstErr: errors.New("patch generation failed"),
	}

	store.memoryV2.generator = generator

	sid := "sid-idle-race"
	seedMemoryV2Exchange(t, store, sid, 13000)
	seedMemoryV2Exchange(t, store, sid, 13000)

	appendMemoryV2ForCompactionTest(t, store, sid, "질문1", "답변1")
	waitForGeneratorCall(t, generator.started, 1)

	if err := appendMemoryV2ExchangeWithoutScheduling(t.Context(), store, sid); err != nil {
		t.Fatalf("AppendExchange() during in-flight compaction error = %v", err)
	}

	close(generator.blocked)

	waitForGeneratorCall(t, generator.started, 2)
	joinCompactionWorkers(t, store, sid)
}

func testCompactionInBubble(t *testing.T, run func(*testing.T, *Store)) {
	t.Helper()

	synctest.Test(t, func(t *testing.T) {
		mini := miniredis.NewMiniRedis()
		t.Cleanup(mini.Close)

		client, err := valkey.NewClient(valkey.ClientOption{
			InitAddress: []string{"localhost:6379"},
			DialCtxFn: func(context.Context, string, *net.Dialer, *tls.Config) (net.Conn, error) {
				return mini.Dial()
			},
			DisableCache:      true,
			ForceSingleClient: true,
		})
		if err != nil {
			t.Fatal(err)
		}

		t.Cleanup(client.Close)
		run(t, newTestStoreWithClient(t, client))
	})
}

func configureTestMemoryV2CompactionPool(t *testing.T, store *Store) {
	t.Helper()

	err := store.memoryV2.configureCompactionPool(MemoryV2Options{
		CompactionWorkers:             1,
		CompactionQueueSize:           8,
		CompactionMaxQueueAge:         time.Second,
		CompactionCleanupTimeout:      time.Second,
		CompactionFinalizeConcurrency: 1,
		CompactionFinalizeCapacity:    9,
	})
	if err != nil {
		t.Fatalf("configureCompactionPool() error = %v", err)
	}
}

func appendMemoryV2ExchangeWithoutScheduling(ctx context.Context, store *Store, sid string) error {
	err := store.memoryV2.repo.AppendExchange(ctx, memoryv2.AppendParams{
		SID:      sid,
		RoomID:   "room",
		UserID:   "user",
		UserTurn: memtypes.Turn{Role: memtypes.RoleUser, Content: "질문-hook", ReplayTokensEst: 700},
		AssistTurn: memtypes.Turn{
			Role:            memtypes.RoleAssistant,
			Content:         "답변-hook",
			ReplayTokensEst: 700,
		},
		Usage: memtypes.RequestUsage{
			InputTokens:  13000,
			OutputTokens: 300,
		},
		TTLSeconds: store.memoryV2.ttlSeconds,
		Model:      unknownMemoryV2TestModel,
	})
	if err != nil {
		return fmt.Errorf("append pending exchange before idle transition: %w", err)
	}

	store.memoryV2.markPendingCompaction(sid)

	return nil
}

func seedMemoryV2Exchange(t *testing.T, store *Store, sid string, inputTokens int) {
	t.Helper()
	seedMemoryV2ExchangeWithContent(t, store, sid, "질문", "답변", inputTokens)
}

func seedMemoryV2ExchangeWithContent(t *testing.T, store *Store, sid, prompt, answer string, inputTokens int) {
	t.Helper()

	if err := store.memoryV2.repo.AppendExchange(t.Context(), memoryv2.AppendParams{
		SID:      sid,
		RoomID:   "room-1",
		UserID:   "user-1",
		UserTurn: memtypes.Turn{Role: memtypes.RoleUser, Content: prompt, ReplayTokensEst: 700},
		AssistTurn: memtypes.Turn{
			Role:            memtypes.RoleAssistant,
			Content:         answer,
			ReplayTokensEst: 700,
		},
		Usage: memtypes.RequestUsage{
			InputTokens:  inputTokens,
			OutputTokens: 300,
		},
		TTLSeconds: store.memoryV2.ttlSeconds,
		Model:      unknownMemoryV2TestModel,
	}); err != nil {
		t.Fatalf("AppendExchange() error = %v", err)
	}
}

func appendMemoryV2ForCompactionTest(t *testing.T, store *Store, sid, prompt, answer string) {
	t.Helper()

	if err := store.appendMemoryV2WithKey(t.Context(), sid, "room", "user", prompt, answer, ai.TokenUsage{
		InputTokens:  13000,
		OutputTokens: 300,
	}, unknownMemoryV2TestModel, "compaction:"+sid+":"+prompt); err != nil {
		t.Fatalf("appendMemoryV2WithKey(%s) error = %v", prompt, err)
	}
}

func waitForGeneratorCall(t *testing.T, started <-chan int, want int) {
	t.Helper()

	select {
	case call := <-started:
		if call != want {
			t.Fatalf("generator call = %d, want %d", call, want)
		}
	case <-time.After(time.Second):
		t.Fatalf("generator call %d did not start", want)
	}
}

func joinCompactionWorkers(t *testing.T, store *Store, sids ...string) {
	t.Helper()

	pool := store.memoryV2.compactionPool()
	workers := store.memoryV2.compactPoolConfig.Workers
	started := make(chan struct{}, workers)
	release := make(chan struct{})

	defer close(release)

	for range workers {
		result := pool.TrySubmitResult(workerpool.JobSpec{Kind: "join_compaction", Run: func(context.Context) {
			started <- struct{}{}

			<-release
		}})
		if !result.Accepted {
			t.Fatalf("enqueue compaction barrier: %+v", result)
		}
	}

	synctest.Wait()

	if got := len(started); got != workers {
		t.Fatalf("compaction workers at barrier = %d, want %d", got, workers)
	}

	for _, sid := range sids {
		if compactionInFlight(store, sid) {
			t.Fatalf("compaction remained in flight for sid %q", sid)
		}
	}
}

func compactionInFlight(store *Store, sid string) bool {
	store.memoryV2.compactMu.Lock()
	defer store.memoryV2.compactMu.Unlock()

	_, inFlight := store.memoryV2.compactInFlight[sid]

	return inFlight
}
