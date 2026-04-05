package session

import (
	"context"
	"fmt"
	"sync"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

const unknownMemoryV2TestModel = "unknown-model"

type stubMemoryV2PatchGenerator struct {
	calls int
	patch memoryv2.Patch
	err   error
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

//nolint:gocritic // 테스트 스텁은 production generator 시그니처를 그대로 따른다.
func (g *stubMemoryV2PatchGenerator) GeneratePatch(_ context.Context, _ memoryv2.PatchGenInput) (memoryv2.Patch, error) {
	g.calls++

	return g.patch, g.err
}

//nolint:gocritic // 테스트 스텁은 production generator 시그니처를 그대로 따른다.
func (g *blockingMemoryV2PatchGenerator) GeneratePatch(_ context.Context, _ memoryv2.PatchGenInput) (memoryv2.Patch, error) {
	select {
	case g.started <- struct{}{}:
	default:
	}

	<-g.blocked

	return memoryv2.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: "noop"}, nil
}

//nolint:gocritic // 테스트 스텁은 production generator 시그니처를 그대로 따른다.
func (g *stagedMemoryV2PatchGenerator) GeneratePatch(_ context.Context, _ memoryv2.PatchGenInput) (memoryv2.Patch, error) {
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

	return memoryv2.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: "noop"}, nil
}

//nolint:gocritic // 테스트 스텁은 production generator 시그니처를 그대로 따른다.
func (g *countingMemoryV2PatchGenerator) GeneratePatch(_ context.Context, _ memoryv2.PatchGenInput) (memoryv2.Patch, error) {
	g.mu.Lock()
	g.calls++

	call := g.calls
	g.mu.Unlock()

	select {
	case g.started <- call:
	default:
	}

	return memoryv2.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: "noop"}, nil
}

func TestAppendMemoryV2StoresCompletionModel(t *testing.T) {
	t.Parallel()

	store := newTestStore(t)

	store.memoryV2.generator = nil
	store.memoryV2.defaultModel = "gpt-5.3-codex-spark"

	sid := sessionScopeID("room", "thread", "user")

	err := store.appendMemoryV2(t.Context(), sid, "room", "user", "질문", "답변", cliproxy.TokenUsage{
		InputTokens:  1234,
		OutputTokens: 56,
	}, "gpt-5.4")
	if err != nil {
		t.Fatalf("appendMemoryV2() error = %v", err)
	}

	snapshot, err := store.memoryV2.repo.LoadOrMigrate(t.Context(), sid)
	if err != nil {
		t.Fatalf("LoadOrMigrate() error = %v", err)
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
		patch: memoryv2.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: "noop"},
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
		patch: memoryv2.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: "noop"},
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
		done <- store.appendMemoryV2(t.Context(), sid, "room", "user", "질문", "답변", cliproxy.TokenUsage{
			InputTokens:  13000,
			OutputTokens: 300,
		}, unknownMemoryV2TestModel)
	}()

	select {
	case err := <-done:
		if err != nil {
			t.Fatalf("appendMemoryV2() error = %v", err)
		}
	case <-time.After(150 * time.Millisecond):
		t.Fatal("appendMemoryV2() did not return before compaction finished")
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
		patch: memoryv2.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: "noop"},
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

func appendMemoryV2ExchangeWithoutScheduling(ctx context.Context, store *Store, sid string) error {
	_, err := store.memoryV2.repo.AppendExchange(ctx, memoryv2.AppendParams{
		SID:      sid,
		RoomID:   "room",
		UserID:   "user",
		UserTurn: memoryv2.Turn{Role: memoryv2.RoleUser, Content: "질문-hook", ReplayTokensEst: 700},
		AssistTurn: memoryv2.Turn{
			Role:            memoryv2.RoleAssistant,
			Content:         "답변-hook",
			ReplayTokensEst: 700,
		},
		Usage: memoryv2.RequestUsage{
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

	if _, err := store.memoryV2.repo.AppendExchange(t.Context(), memoryv2.AppendParams{
		SID:      sid,
		RoomID:   "room-1",
		UserID:   "user-1",
		UserTurn: memoryv2.Turn{Role: memoryv2.RoleUser, Content: "질문", ReplayTokensEst: 700},
		AssistTurn: memoryv2.Turn{
			Role:            memoryv2.RoleAssistant,
			Content:         "답변",
			ReplayTokensEst: 700,
		},
		Usage: memoryv2.RequestUsage{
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

	if err := store.appendMemoryV2(t.Context(), sid, "room", "user", prompt, answer, cliproxy.TokenUsage{
		InputTokens:  13000,
		OutputTokens: 300,
	}, unknownMemoryV2TestModel); err != nil {
		t.Fatalf("appendMemoryV2(%s) error = %v", prompt, err)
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
