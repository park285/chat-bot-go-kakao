package session

import (
	"context"
	"fmt"
	"sync"
	"testing"
	"time"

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
	mu      sync.Mutex
	calls   int
	started chan int
	blocked chan struct{}
}

type countingMemoryV2PatchGenerator struct {
	mu      sync.Mutex
	calls   int
	started chan int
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
	}

	return memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary}, nil
}

func (g *countingMemoryV2PatchGenerator) GeneratePatch(_ context.Context, _ memoryv2.PatchGenInput) (memtypes.Patch, error) {
	g.mu.Lock()

	g.calls++

	call := g.calls
	g.mu.Unlock()

	select {
	case g.started <- call:
	default:
	}

	return memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary}, nil
}

func TestAppendMemoryV2StoresCompletionModel(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	store.memoryV2.generator = nil
	store.memoryV2.defaultModel = "gpt-5.4"

	sid := sessionScopeID("room", "thread", "user")

	err := store.appendMemoryV2WithKey(t.Context(), sid, true, "room", "user", "질문", "답변", ai.TokenUsage{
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
		done <- store.appendMemoryV2WithKey(t.Context(), sid, true, "room", "user", "질문", "답변", ai.TokenUsage{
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

	store := newTestStore(t)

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
	waitForCompactionIdle(t, store, sid)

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

	store := newTestStore(t)
	ctx := t.Context()

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.compactTimeout = time.Second
	store.memoryV2.budget.TargetTailExchanges = 1
	store.memoryV2.budget.TargetTailTokens = 1000
	store.memoryV2.budget.MaxSequentialCompactions = 1
	configureTestMemoryV2CompactionPool(t, store)

	generator := &countingMemoryV2PatchGenerator{
		started: make(chan int, 2),
	}

	store.memoryV2.generator = generator

	sid := "sid-idle-race"
	seedMemoryV2Exchange(t, store, sid, 13000)
	seedMemoryV2Exchange(t, store, sid, 13000)

	appendErr := make(chan error, 1)

	installIdleTransitionAppendHook(ctx, store, sid, appendErr)

	appendMemoryV2ForCompactionTest(t, store, sid, "질문1", "답변1")
	waitForGeneratorCall(t, generator.started, 1)

	select {
	case err := <-appendErr:
		if err != nil {
			t.Fatalf("hook AppendExchange() error = %v", err)
		}
	case <-time.After(time.Second):
		t.Fatal("hook AppendExchange() did not run")
	}

	waitForGeneratorCall(t, generator.started, 2)
	waitForCompactionIdle(t, store, sid)
}

func installIdleTransitionAppendHook(ctx context.Context, store *Store, sid string, errCh chan<- error) {
	var once sync.Once

	store.memoryV2.beforeIdle = func(hookSID string) {
		if hookSID != sid {
			return
		}

		once.Do(func() {
			errCh <- appendMemoryV2ExchangeWithoutScheduling(ctx, store, sid)
		})
	}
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
	_, err := store.memoryV2.repo.AppendExchange(ctx, memoryv2.AppendParams{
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
		return fmt.Errorf("append pending exchange during idle transition: %w", err)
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

	if _, err := store.memoryV2.repo.AppendExchange(t.Context(), memoryv2.AppendParams{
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

	if err := store.appendMemoryV2WithKey(t.Context(), sid, true, "room", "user", prompt, answer, ai.TokenUsage{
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

func waitForCompactionIdle(t *testing.T, store *Store, sid string) {
	t.Helper()

	deadline := time.Now().Add(2 * time.Second)
	for time.Now().Before(deadline) {
		if !compactionInFlight(store, sid) {
			return
		}

		time.Sleep(10 * time.Millisecond)
	}

	t.Fatalf("compaction remained in flight for sid %q", sid)
}

func compactionInFlight(store *Store, sid string) bool {
	store.memoryV2.compactMu.Lock()
	defer store.memoryV2.compactMu.Unlock()

	_, inFlight := store.memoryV2.compactInFlight[sid]

	return inFlight
}
