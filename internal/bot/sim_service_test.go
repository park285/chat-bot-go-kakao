//nolint:gocritic // 테스트 stub은 production interface의 값 전달 시그니처를 그대로 구현한다.
package bot

import (
	"context"
	"fmt"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

type stubSimStateStore struct {
	state                simstate.SimState
	importState          *simstate.SimState
	snapshot             simstate.SimState
	checkpoint           simstate.Checkpoint
	hasCheckpoint        bool
	hasSnapshot          bool
	hasState             bool
	loadErr              error
	loadCalls            int
	saveErr              error
	resetErr             error
	exportErr            error
	importErr            error
	exported             string
	exportCalls          int
	imported             string
	importCalls          int
	saveCalls            int
	resetCalls           int
	snapshotSaveCalls    int
	snapshotLoadCalls    int
	checkpointSaveErr    error
	checkpointLoadErr    error
	checkpointSaveCalls  int
	checkpointLoadCalls  int
	checkpointResetCalls int
	savedState           simstate.SimState
	savedStates          []simstate.SimState
}

type stubSimHistoryStore struct {
	records     []simstate.TurnRecord
	loadErr     error
	appendErr   error
	resetErr    error
	appendCalls int
	resetCalls  int
}

type ctxAwareSimStateStore struct {
	stubSimStateStore

	saveCtxErr error
}

func (s *ctxAwareSimStateStore) Save(ctx context.Context, _, _, _ string, state simstate.SimState) error {
	s.saveCtxErr = ctx.Err()
	if s.saveCtxErr != nil {
		return s.saveCtxErr
	}

	s.saveCalls++

	s.savedState = state
	s.savedStates = append(s.savedStates, state)

	return s.saveErr
}

type delayedGenerator struct {
	replies []string
	delays  []time.Duration
	calls   int
}

func (g *delayedGenerator) Complete(_ context.Context, _ *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	g.calls++

	if len(g.delays) >= g.calls && g.delays[g.calls-1] > 0 {
		time.Sleep(g.delays[g.calls-1])
	}

	if len(g.replies) >= g.calls {
		return cliproxy.CompletionResult{Text: g.replies[g.calls-1]}, nil
	}

	return cliproxy.CompletionResult{}, nil
}

type deadlineRecordingGenerator struct {
	stubGenerator

	deadlines    []time.Time
	hasDeadlines []bool
}

func (g *deadlineRecordingGenerator) Complete(ctx context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	deadline, ok := ctx.Deadline()

	g.deadlines = append(g.deadlines, deadline)
	g.hasDeadlines = append(g.hasDeadlines, ok)

	g.calls++

	copied := cliproxy.CompletionRequest{
		Messages:        append([]cliproxy.Message(nil), req.Messages...),
		InputImages:     cloneInputImages(req.InputImages),
		CacheKey:        req.CacheKey,
		AllowWebSearch:  req.AllowWebSearch,
		ReasoningEffort: req.ReasoningEffort,
	}

	g.input = copied
	g.inputs = append(g.inputs, copied)

	if len(g.errs) >= g.calls && g.errs[g.calls-1] != nil {
		return cliproxy.CompletionResult{}, g.errs[g.calls-1]
	}

	if len(g.replies) >= g.calls {
		return cliproxy.CompletionResult{Text: g.replies[g.calls-1]}, nil
	}

	return cliproxy.CompletionResult{Text: g.reply}, g.err
}

type delayedReplier struct {
	stubReplier

	delay time.Duration
}

func (r *delayedReplier) SendReply(ctx context.Context, command ReplyCommand) error {
	if r.delay > 0 {
		time.Sleep(r.delay)
	}

	if err := ctx.Err(); err != nil {
		return fmt.Errorf("reply context: %w", err)
	}

	r.calls++

	r.messages = append(r.messages, command.Message)
	r.commands = append(r.commands, command)

	return r.err
}

func (s *stubSimStateStore) Load(context.Context, string, string, string) (simstate.SimState, bool, error) {
	s.loadCalls++
	return s.state, s.hasState, s.loadErr
}

func (s *stubSimStateStore) Save(_ context.Context, _, _, _ string, state simstate.SimState) error {
	s.saveCalls++

	s.savedState = state
	s.savedStates = append(s.savedStates, state)

	return s.saveErr
}

func (s *stubSimStateStore) Reset(_ context.Context, _, _, _ string) error {
	s.resetCalls++
	return s.resetErr
}

func (s *stubSimStateStore) SaveSnapshot(_ context.Context, _, _, _ string, state simstate.SimState) error {
	s.snapshotSaveCalls++

	s.snapshot = state
	s.hasSnapshot = true

	return s.saveErr
}

func (s *stubSimStateStore) LoadSnapshot(_ context.Context, _, _, _ string) (simstate.SimState, bool, error) {
	s.snapshotLoadCalls++
	return s.snapshot, s.hasSnapshot, s.loadErr
}

func (s *stubSimStateStore) Export(state simstate.SimState) (string, error) {
	s.exportCalls++

	s.savedState = state
	if s.exported != "" {
		return s.exported, s.exportErr
	}

	return `{"type":"chatbotgo.sim.save","version":1}`, s.exportErr
}

func (s *stubSimStateStore) Import(raw string) (simstate.SimState, error) {
	s.importCalls++

	s.imported = raw
	if s.importErr != nil {
		return simstate.SimState{}, s.importErr
	}

	if s.importState != nil {
		return *s.importState, nil
	}

	return s.state, nil
}

func (s *stubSimStateStore) SaveCheckpoint(_ context.Context, _, _, _ string, checkpoint simstate.Checkpoint) error {
	s.checkpointSaveCalls++

	s.checkpoint = checkpoint
	s.hasCheckpoint = true

	return s.checkpointSaveErr
}

func (s *stubSimStateStore) LoadCheckpoint(_ context.Context, _, _, _ string) (simstate.Checkpoint, bool, error) {
	s.checkpointLoadCalls++
	return s.checkpoint, s.hasCheckpoint, s.checkpointLoadErr
}

func (s *stubSimStateStore) ResetCheckpoint(_ context.Context, _, _, _ string) error {
	s.checkpointResetCalls++

	s.hasCheckpoint = false
	s.checkpoint = simstate.Checkpoint{}

	return s.resetErr
}

func (s *stubSimHistoryStore) Append(_ context.Context, _, _, _ string, record simstate.TurnRecord) error {
	s.appendCalls++

	if s.appendErr != nil {
		return s.appendErr
	}

	if record.Sequence <= 0 {
		record.Sequence = int64(len(s.records) + 1)
	}

	s.records = append(s.records, record)

	return nil
}

func (s *stubSimHistoryStore) LoadAll(_ context.Context, _, _, _ string) ([]simstate.TurnRecord, error) {
	if s.loadErr != nil {
		return nil, s.loadErr
	}

	return append([]simstate.TurnRecord(nil), s.records...), nil
}

func (s *stubSimHistoryStore) Reset(_ context.Context, _, _, _ string) error {
	s.resetCalls++

	s.records = nil

	return s.resetErr
}

func newTestSimService(
	t *testing.T,
	simStates *stubSimStateStore,
	simSessions *stubSessionStore,
	replier *stubReplier,
) *Service {
	t.Helper()

	return newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "unused"},
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:     time.Second,
			SimStateStore:      simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    simSessions,
		},
	)
}

func newPersistentSimStores(t *testing.T) (*simstate.Store, *simstate.SessionStore) {
	t.Helper()

	server := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	t.Cleanup(client.Close)

	return simstate.NewStore(client, time.Minute, 1024), simstate.NewSessionStore(client, time.Minute, 12)
}

func assertSavedSimStateHasProtagonistName(t *testing.T, store *simstate.Store) {
	t.Helper()

	state, ok, loadErr := store.Load(t.Context(), "room-1", "", "user-1")
	if loadErr != nil {
		t.Fatalf("Load() error = %v", loadErr)
	}

	if !ok {
		t.Fatal("Load() ok = false, want true")
	}

	if strings.TrimSpace(state.Protagonist.Name) == "" {
		t.Fatalf("state.Protagonist.Name = %q, want non-empty fallback", state.Protagonist.Name)
	}
}

type simMutationLockCase struct {
	name        string
	message     string
	assertCalls func(t *testing.T, states *stubSimStateStore, sessions *stubSessionStore)
}

func simMutationLockCases() []simMutationLockCase {
	return []simMutationLockCase{
		{
			name:    "save",
			message: "!시뮬 저장",
			assertCalls: func(t *testing.T, states *stubSimStateStore, sessions *stubSessionStore) {
				t.Helper()

				if states.loadCalls != 0 || states.exportCalls != 0 || sessions.resetCalls != 0 {
					t.Fatalf("stateLoads=%d exportCalls=%d sessionResets=%d, want 0", states.loadCalls, states.exportCalls, sessions.resetCalls)
				}
			},
		},
		{
			name:    "resume",
			message: "!시뮬 재개",
			assertCalls: func(t *testing.T, states *stubSimStateStore, sessions *stubSessionStore) {
				t.Helper()

				if states.checkpointLoadCalls != 0 || states.saveCalls != 0 || sessions.resetCalls != 0 {
					t.Fatalf("checkpointLoadCalls=%d saveCalls=%d sessionResets=%d, want 0", states.checkpointLoadCalls, states.saveCalls, sessions.resetCalls)
				}
			},
		},
		{
			name:    "reset",
			message: "!시뮬 리셋",
			assertCalls: func(t *testing.T, states *stubSimStateStore, sessions *stubSessionStore) {
				t.Helper()

				if states.resetCalls != 0 || sessions.resetCalls != 0 {
					t.Fatalf("stateResets=%d sessionResets=%d, want 0", states.resetCalls, sessions.resetCalls)
				}
			},
		},
	}
}

func newLockedSimMutationService(t *testing.T) (*Service, *stubReplier, *stubSimStateStore, *stubSessionStore) {
	t.Helper()

	replier := &stubReplier{}
	simStates := &stubSimStateStore{
		state:         testSimState(),
		hasState:      true,
		checkpoint:    simstate.Checkpoint{Version: simstate.SaveVersion, SavedAt: time.Now().UTC(), SourceTurn: testSimState().Session.Turn, Reason: "manual_save", State: testSimState()},
		hasCheckpoint: true,
	}
	simSessions := &stubSessionStore{}
	locker := newInMemoryUserLocker()
	handle := locker.mustAcquireForTest(t.Context(), userLockKey(&messageContext{roomID: "room-1", userID: "user-1"}, userLockScopeSim), time.Second)
	t.Cleanup(func() {
		if err := handle.Release(t.Context()); err != nil {
			t.Fatalf("Release() error = %v", err)
		}
	})

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "unused"},
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:     time.Second,
			SimStateStore:      simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    simSessions,
			UserLocker:         locker,
		},
	)

	return svc, replier, simStates, simSessions
}

func assertSimCommandStatefulFlow(
	t *testing.T,
	generator *stubGenerator,
	memoryClient *stubMemoryContextClient,
	publisher *stubPublisher,
	normalSessions *stubSessionStore,
	simSessions *stubSessionStore,
	simStates *stubSimStateStore,
	replies []string,
) {
	t.Helper()

	if generator.calls != 2 || len(generator.inputs) != 2 {
		t.Fatalf("generator.calls = %d inputs = %d, want 2", generator.calls, len(generator.inputs))
	}

	if generator.inputs[0].AllowWebSearch || generator.inputs[1].AllowWebSearch {
		t.Fatalf("AllowWebSearch flags = %#v, want both false", []bool{generator.inputs[0].AllowWebSearch, generator.inputs[1].AllowWebSearch})
	}

	if memoryClient.loadCalls != 0 || publisher.requestCount() != 0 {
		t.Fatalf("memoryLoadCalls = %d publisherRequests = %#v, want zero", memoryClient.loadCalls, publisher.snapshotRequests())
	}

	if normalSessions.appendCalls != 0 || simSessions.appendCalls != 1 {
		t.Fatalf("normalAppend = %d simAppend = %d, want 0 and 1", normalSessions.appendCalls, simSessions.appendCalls)
	}

	if simStates.saveCalls != 1 {
		t.Fatalf("simStates.saveCalls = %d, want 1", simStates.saveCalls)
	}

	if len(replies) != 1 || replies[0] != "서사 본문" {
		t.Fatalf("messages = %#v, want narrative reply", replies)
	}
}

func newTestSimStatePtr() *simstate.SimState {
	state := testSimState()
	return &state
}

func mustMarshalSimState(t *testing.T, state *simstate.SimState) string {
	t.Helper()

	raw, err := jsonx.Marshal(state)
	if err != nil {
		t.Fatalf("json.Marshal() error = %v", err)
	}

	return string(raw)
}
