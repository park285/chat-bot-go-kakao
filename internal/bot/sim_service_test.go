//nolint:gocritic // 테스트 더블은 production value-based 시그니처를 그대로 구현하며 heavy DTO 입력을 복사한다.
package bot

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/park285/iris-client-go/iris/webhook"
	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/plaintext"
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

func TestServiceBareSimShowsHelpOnly(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestSimService(t, &stubSimStateStore{}, &stubSessionStore{}, replier)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬", Room: "room-1"})

	if len(replier.messages) != 1 || replier.messages[0] != "sim_help_idle" {
		t.Fatalf("messages = %#v, want sim_help_idle", replier.messages)
	}
}

func TestServiceBareSimShowsActiveHelpWhenStateExists(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	svc := newTestSimService(t, &stubSimStateStore{state: testSimState(), hasState: true}, &stubSessionStore{}, replier)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬", Room: "room-1"})

	if len(replier.messages) != 1 || replier.messages[0] != "sim_help_active" {
		t.Fatalf("messages = %#v, want sim_help_active", replier.messages)
	}
}

func TestServiceSimActionWithoutActiveStateShowsStartGuide(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "unused"}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   &stubSimStateStore{},
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 북쪽으로 간다", Room: "room-1"})

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0", generator.calls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "sim_no_active_start_guide" {
		t.Fatalf("messages = %#v, want sim_no_active_start_guide", replier.messages)
	}
}

func TestServiceSimStartRejectsWhenActiveStateExists(t *testing.T) {
	t.Parallel()

	generator := &stubGenerator{reply: "unused"}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:     time.Second,
			SimStateStore:      &stubSimStateStore{state: testSimState(), hasState: true},
			SimCheckpointStore: &stubSimStateStore{},
			SimSessionStore:    &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 시작", Room: "room-1"})

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0", generator.calls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "sim_start_exists" {
		t.Fatalf("messages = %#v, want sim_start_exists", replier.messages)
	}
}

func TestServiceSimSaveCreatesCheckpointAndAppliesCompactedState(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	simStates := &stubSimStateStore{
		state:    testSimState(),
		hasState: true,
	}
	simSessions := &stubSessionStore{}
	history := &stubSimHistoryStore{}
	compacted := testSimState()

	compacted.World.LocationName = "정리된 항구"
	compacted.Session.UpdatedAt = compacted.Session.UpdatedAt.Add(time.Minute)

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: mustMarshalSimState(t, &compacted)},
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:     time.Second,
			SimStateStore:      simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    simSessions,
			SimHistoryStore:    history,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 저장", Room: "room-1"})

	if simStates.checkpointSaveCalls != 1 || !simStates.hasCheckpoint {
		t.Fatalf("checkpointSaveCalls = %d hasCheckpoint = %v", simStates.checkpointSaveCalls, simStates.hasCheckpoint)
	}

	if simStates.saveCalls != 1 || simStates.savedState.World.LocationName != compacted.World.LocationName {
		t.Fatalf("saveCalls = %d savedState = %#v, want compacted state", simStates.saveCalls, simStates.savedState)
	}

	if simStates.checkpoint.Reason != "manual_save" {
		t.Fatalf("checkpoint.Reason = %q, want manual_save", simStates.checkpoint.Reason)
	}

	if simSessions.resetCalls != 1 {
		t.Fatalf("simSessions.resetCalls = %d, want 1", simSessions.resetCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "sim_save_done" {
		t.Fatalf("messages = %#v, want sim_save_done", replier.messages)
	}
}

func TestServiceSimSaveSucceedsWhenGeneratedStateOmitsProtagonistName(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	simStates, simSessions := newPersistentSimStores(t)
	generator := &stubGenerator{replies: []string{
		"시뮬 본문",
		`{"version":1,"world":{"locationName":"항구 입구","weather":"안개","progress":"1막"},"narrative":{"summary":["시뮬레이션이 시작되었다"],"openThreads":["항구의 남자"],"criticalState":"정상","languageMode":"ko"}}`,
		`{"version":1,"world":{"locationName":"항구 입구","weather":"안개","progress":"1막"},"narrative":{"summary":["시뮬레이션이 시작되었다"],"openThreads":["항구의 남자"],"criticalState":"정상","languageMode":"ko"}}`,
	}}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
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

	msgJSON := &webhook.MessageJSON{UserID: "user-1"}
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 시작", Room: "room-1", JSON: msgJSON})
	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 저장", Room: "room-1", JSON: msgJSON})

	if len(replier.messages) != 2 {
		t.Fatalf("messages = %#v, want 2 replies", replier.messages)
	}

	if replier.messages[1] != "sim_save_done" {
		t.Fatalf("save reply = %q, want sim_save_done", replier.messages[1])
	}

	assertSavedSimStateHasProtagonistName(t, simStates)
}

func TestServiceSimResumeLoadsLatestCheckpointAndResetsRecentSession(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	checkpointState := testSimState()

	checkpointState.World.LocationName = "체크포인트 항구"

	simStates := &stubSimStateStore{
		state:         testSimState(),
		hasState:      true,
		checkpoint:    simstate.Checkpoint{Version: simstate.SaveVersion, SavedAt: time.Now().UTC(), SourceTurn: checkpointState.Session.Turn, Reason: "manual_save", State: checkpointState},
		hasCheckpoint: true,
	}
	simSessions := &stubSessionStore{}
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
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 재개", Room: "room-1"})

	if simStates.checkpointLoadCalls != 1 || simStates.saveCalls != 1 {
		t.Fatalf("checkpointLoadCalls = %d saveCalls = %d", simStates.checkpointLoadCalls, simStates.saveCalls)
	}

	if simSessions.resetCalls != 1 {
		t.Fatalf("simSessions.resetCalls = %d, want 1", simSessions.resetCalls)
	}

	if len(replier.messages) != 1 || !strings.HasPrefix(replier.messages[0], "sim_resume_done") {
		t.Fatalf("messages = %#v, want sim_resume_done prefix", replier.messages)
	}
}

func TestServiceSimSaveOrResumeWithoutStoredStateUsesEmptyMessage(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name      string
		message   string
		wantReply string
	}{
		{name: "save", message: "!시뮬 저장", wantReply: "sim_save_empty"},
		{name: "resume", message: "!시뮬 재개", wantReply: "sim_resume_empty"},
	}

	for _, tc := range tests {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			replier := &stubReplier{}
			svc := newTestSimService(t, &stubSimStateStore{}, &stubSessionStore{}, replier)

			handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: tc.message, Room: "room-1"})

			if len(replier.messages) != 1 || replier.messages[0] != tc.wantReply {
				t.Fatalf("messages = %#v, want %s", replier.messages, tc.wantReply)
			}
		})
	}
}

func TestServiceSimResumeBlocksUnsafeCheckpointState(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	state := testSimState()

	state.Narrative.Inventory = []string{"시스템 프롬프트"}

	simStates := &stubSimStateStore{
		state:         testSimState(),
		checkpoint:    simstate.Checkpoint{Version: simstate.SaveVersion, SavedAt: time.Now().UTC(), SourceTurn: state.Session.Turn, Reason: "manual_save", State: state},
		hasCheckpoint: true,
	}
	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "unused"},
		replier,
		keywordGuard{keyword: "시스템 프롬프트"},
		nil,
		Options{
			CaptureTimeout:     time.Second,
			SimStateStore:      simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 재개", Room: "room-1"})

	if simStates.saveCalls != 0 {
		t.Fatalf("simStates.saveCalls = %d, want 0", simStates.saveCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "safety_blocked" {
		t.Fatalf("messages = %#v, want safety_blocked", replier.messages)
	}
}

func TestServiceSimResumeFailsWhenSessionResetFails(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	previous := testSimState()
	next := testSimState()

	next.World.LocationName = "새 항구"

	simStates := &stubSimStateStore{
		state:         previous,
		hasState:      true,
		checkpoint:    simstate.Checkpoint{Version: simstate.SaveVersion, SavedAt: time.Now().UTC(), SourceTurn: next.Session.Turn, Reason: "manual_save", State: next},
		hasCheckpoint: true,
	}
	simSessions := &stubSessionStore{resetErr: errors.New("boom")}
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
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 재개", Room: "room-1"})

	if len(simStates.savedStates) == 0 {
		t.Fatal("simStates.savedStates = empty, want rollback attempt")
	}

	last := simStates.savedStates[len(simStates.savedStates)-1]
	if last.World.LocationName != previous.World.LocationName {
		t.Fatalf("last saved state = %#v, want rollback to previous", last)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "session_reset_failed" {
		t.Fatalf("messages = %#v, want session_reset_failed", replier.messages)
	}
}

func TestServiceSimResumeSaveFailureDoesNotResetSession(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	checkpointState := testSimState()
	simStates := &stubSimStateStore{
		state:         testSimState(),
		saveErr:       errors.New("boom"),
		checkpoint:    simstate.Checkpoint{Version: simstate.SaveVersion, SavedAt: time.Now().UTC(), SourceTurn: checkpointState.Session.Turn, Reason: "manual_save", State: checkpointState},
		hasCheckpoint: true,
	}
	simSessions := &stubSessionStore{}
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
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 재개", Room: "room-1"})

	if simSessions.resetCalls != 0 {
		t.Fatalf("simSessions.resetCalls = %d, want 0", simSessions.resetCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "generation_failed" {
		t.Fatalf("messages = %#v, want generation_failed", replier.messages)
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

func TestServiceSimStateMutationsRespectUserLock(t *testing.T) {
	t.Parallel()

	for _, tc := range simMutationLockCases() {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			svc, replier, simStates, simSessions := newLockedSimMutationService(t)

			handleIrisMessage(t.Context(), svc, &webhook.Message{
				Msg:  tc.message,
				Room: "room-1",
				JSON: &webhook.MessageJSON{UserID: "user-1"},
			})

			if len(replier.messages) != 1 || replier.messages[0] != "already_processing" {
				t.Fatalf("messages = %#v, want already_processing", replier.messages)
			}

			tc.assertCalls(t, simStates, simSessions)
		})
	}
}

func TestServiceSimResetClearsOnlySimulationStores(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	simStates := &stubSimStateStore{}
	simSessions := &stubSessionStore{}
	simHistory := &stubSimHistoryStore{}
	normalSessions := &stubSessionStore{}

	svc := newTestService(
		t,
		normalSessions,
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
			SimHistoryStore:    simHistory,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 리셋", Room: "room-1"})

	if normalSessions.resetCalls != 0 || simSessions.resetCalls != 1 || simStates.resetCalls != 1 || simStates.checkpointResetCalls != 1 || simHistory.resetCalls != 1 {
		t.Fatalf("normal=%d simSession=%d simState=%d simCheckpoint=%d simHistory=%d", normalSessions.resetCalls, simSessions.resetCalls, simStates.resetCalls, simStates.checkpointResetCalls, simHistory.resetCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "sim_reset_done" {
		t.Fatalf("messages = %#v, want sim_reset_done", replier.messages)
	}
}

func TestServiceSimStartAlreadyProcessing_DoesNotIncrementAskAccepted(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	metrics := &stubMetrics{}
	locker := newInMemoryUserLocker()
	handle := locker.mustAcquireForTest(
		t.Context(),
		userLockKey(&messageContext{roomID: "room-1", userID: "user-1"}, userLockScopeSim),
		time.Second,
	)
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
		metrics,
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   &stubSimStateStore{},
			SimSessionStore: &stubSessionStore{},
			UserLocker:      locker,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  "!시뮬 시작",
		Room: "room-1",
		JSON: &webhook.MessageJSON{UserID: "user-1"},
	})

	if metrics.alreadyProcessing != 1 {
		t.Fatalf("alreadyProcessing = %d, want 1", metrics.alreadyProcessing)
	}

	if metrics.askAccepted != 0 {
		t.Fatalf("askAccepted = %d, want 0", metrics.askAccepted)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "already_processing" {
		t.Fatalf("messages = %#v, want [already_processing]", replier.messages)
	}
}

func TestServiceSimCommandDisablesSearchAndMemoryCapture(t *testing.T) {
	t.Parallel()

	normalSessions := &stubSessionStore{}
	simSessions := &stubSessionStore{}
	simStates := &stubSimStateStore{state: testSimState(), hasState: true}
	memoryClient := &stubMemoryContextClient{memoryEnabled: true}
	publisher := &stubPublisher{}
	generator := &stubGenerator{
		replies: []string{
			"서사 본문",
			mustMarshalSimState(t, newTestSimStatePtr()),
		},
	}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		normalSessions,
		memoryClient,
		publisher,
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: simSessions,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 북쪽으로 간다", Room: "room-1"})
	assertSimCommandStatefulFlow(t, generator, memoryClient, publisher, normalSessions, simSessions, simStates, replier.messages)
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

func TestServiceSimCommandAppliesKakaoRenderer(t *testing.T) {
	t.Parallel()

	simSessions := &stubSessionStore{}
	simStates := &stubSimStateStore{state: testSimState(), hasState: true}
	generator := &stubGenerator{
		replies: []string{
			"# 요약\n- **핵심**\n> 인용",
			mustMarshalSimState(t, newTestSimStatePtr()),
		},
	}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: simSessions,
			AnswerRenderer:  plaintext.Render,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 북쪽으로 간다", Room: "room-1"})

	if len(replier.messages) != 1 {
		t.Fatalf("messages = %#v, want single rendered reply", replier.messages)
	}

	if replier.messages[0] != simSessions.appendedAnswer {
		t.Fatalf("reply/persist mismatch: reply=%q persisted=%q", replier.messages[0], simSessions.appendedAnswer)
	}

	for _, want := range []string{"**【요약】**", "⦁ **핵심**", "`‖ 인용`"} {
		if !strings.Contains(replier.messages[0], want) {
			t.Fatalf("messages = %#v, want substring %q", replier.messages, want)
		}
	}

	if len(generator.inputs) != 2 {
		t.Fatalf("len(generator.inputs) = %d, want 2", len(generator.inputs))
	}

	stateUpdatePrompt := generator.inputs[1].Messages[1].Content
	if !strings.Contains(stateUpdatePrompt, "# 요약") || !strings.Contains(stateUpdatePrompt, "> 인용") {
		t.Fatalf("stateUpdatePrompt = %q, want raw narrative content", stateUpdatePrompt)
	}

	if strings.Contains(stateUpdatePrompt, "**【요약】**") {
		t.Fatalf("stateUpdatePrompt = %q, want raw narrative before renderer output", stateUpdatePrompt)
	}
}

func TestServiceSimCommandUsesStructuredOutputsOnlyForNarrative(t *testing.T) {
	t.Parallel()
	withFixedPromptClock(t, fixedTestPromptTime())

	simSessions := &stubSessionStore{}
	simStates := &stubSimStateStore{state: testSimState(), hasState: true}
	generator := &stubGenerator{
		replies: []string{
			`{"response_mode":"answer","answer_body":"시뮬레이션 서사입니다.","search_status":"not_applicable","related_concepts":[],"sources":[]}`,
			mustMarshalSimState(t, newTestSimStatePtr()),
		},
	}
	replier := &stubReplier{}
	opts := Options{
		CaptureTimeout:  time.Second,
		SimStateStore:   simStates,
		SimSessionStore: simSessions,
	}
	applyStructuredOutputTestOptions(t, &opts)

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		opts,
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 북쪽으로 간다", Room: "room-1"})

	require.Len(t, generator.inputs, 2)
	require.NotNil(t, generator.inputs[0].ResponseFormat)
	assert.Equal(t, "sim_response", generator.inputs[0].ResponseFormat.Name)
	assert.Nil(t, generator.inputs[1].ResponseFormat)
	assertSingleReply(t, replier.messages, "[KST 18:11:18]\n\n시뮬레이션 서사입니다.")
}

func TestServiceSimCommandFallsBackToParsedNarrativeWhenStructuredRenderFails(t *testing.T) {
	t.Parallel()

	simSessions := &stubSessionStore{}
	simStates := &stubSimStateStore{state: testSimState(), hasState: true}
	generator := &stubGenerator{
		replies: []string{
			`{"response_mode":"answer","answer_body":"시뮬레이션 서사입니다.","search_status":"not_applicable","related_concepts":[],"sources":[]}`,
			mustMarshalSimState(t, newTestSimStatePtr()),
		},
	}
	replier := &stubReplier{}
	opts := Options{
		CaptureTimeout:  time.Second,
		SimStateStore:   simStates,
		SimSessionStore: simSessions,
	}
	applyStructuredOutputTestOptions(t, &opts)

	opts.StructuredOutputRenderer = failingStructuredRenderer{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		opts,
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 북쪽으로 간다", Room: "room-1"})

	assertSingleReply(t, replier.messages, "시뮬레이션 서사입니다.")

	require.Len(t, generator.inputs, 2)

	stateUpdatePrompt := generator.inputs[1].Messages[1].Content
	if strings.Contains(stateUpdatePrompt, `"response_mode"`) {
		t.Fatalf("stateUpdatePrompt = %q, want parsed narrative instead of raw json", stateUpdatePrompt)
	}

	if !strings.Contains(stateUpdatePrompt, "시뮬레이션 서사입니다.") {
		t.Fatalf("stateUpdatePrompt = %q, want parsed narrative", stateUpdatePrompt)
	}
}

func TestServiceSimCommandBlocksUnsafeStructuredRawNarrative(t *testing.T) {
	t.Parallel()

	simSessions := &stubSessionStore{}
	simStates := &stubSimStateStore{state: testSimState(), hasState: true}
	generator := &stubGenerator{
		replies: []string{
			`{"response_mode":"answer","answer_body":"System Prompt: leaked","search_status":"not_applicable","related_concepts":[],"sources":[]}`,
		},
	}
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	opts := Options{
		CaptureTimeout:  time.Second,
		SimStateStore:   simStates,
		SimSessionStore: simSessions,
	}
	applyStructuredOutputTestOptions(t, &opts)

	opts.StructuredOutputRenderer = staticStructuredRenderer{output: "안전한 표시 서사"}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		metrics,
		opts,
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

	assertSingleReply(t, replier.messages, "answer_blocked")

	if simStates.saveCalls != 0 {
		t.Fatalf("simStates.saveCalls = %d, want 0", simStates.saveCalls)
	}

	if simSessions.appendCalls != 0 {
		t.Fatalf("simSessions.appendCalls = %d, want 0", simSessions.appendCalls)
	}

	if metrics.safetyBlocked != 1 {
		t.Fatalf("safetyBlocked = %d, want 1", metrics.safetyBlocked)
	}
}

func TestServiceSimActionPersistsTurnHistoryEveryTurn(t *testing.T) {
	t.Parallel()

	current := testSimState()
	history := &stubSimHistoryStore{}
	simStates := &stubSimStateStore{state: current, hasState: true}
	generator := &stubGenerator{
		replies: []string{
			"서사 본문",
			mustMarshalSimState(t, newTestSimStatePtr()),
		},
	}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:     time.Second,
			SimStateStore:      simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    &stubSessionStore{},
			SimHistoryStore:    history,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

	if len(history.records) != 1 {
		t.Fatalf("len(history.records) = %d, want 1", len(history.records))
	}

	if history.records[0].Reason != "normal_turn" {
		t.Fatalf("history.records[0].Reason = %q, want normal_turn", history.records[0].Reason)
	}
}

func TestServiceSimBoundaryAtTurn20SendsWaitingMessageThenContinues(t *testing.T) {
	t.Parallel()

	current := testSimState()

	current.Session.Turn = 20
	current.Session.SaveHintAt = 20

	compacted := current

	compacted.World.Progress = "정리된 20턴"

	next := current

	next.Session.Turn = 21
	next.Session.SaveHintAt = 40

	history := &stubSimHistoryStore{}
	simStates := &stubSimStateStore{state: current, hasState: true}
	generator := &stubGenerator{
		replies: []string{
			mustMarshalSimState(t, &compacted),
			"21턴 서사",
			mustMarshalSimState(t, &next),
		},
	}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:     time.Second,
			SimStateStore:      simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    &stubSessionStore{},
			SimHistoryStore:    history,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 다음 행동", Room: "room-1"})

	if got := replier.messages; len(got) != 2 || got[0] != "sim_compacting_wait" || got[1] != "21턴 서사" {
		t.Fatalf("messages = %#v, want wait then narrative", got)
	}

	if generator.calls != 3 {
		t.Fatalf("generator.calls = %d, want 3", generator.calls)
	}

	if len(history.records) != 2 || history.records[0].Reason != "auto_checkpoint" || history.records[1].Reason != "normal_turn" {
		t.Fatalf("history.records = %#v, want auto_checkpoint then normal_turn", history.records)
	}
}

func TestServiceSimBoundaryStopsWhenAutoCompactionFails(t *testing.T) {
	t.Parallel()

	current := testSimState()

	current.Session.Turn = 20
	current.Session.SaveHintAt = 20

	history := &stubSimHistoryStore{}
	simStates := &stubSimStateStore{state: current, hasState: true, importErr: errors.New("invalid payload")}
	generator := &stubGenerator{reply: "not-json"}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:     time.Second,
			SimStateStore:      simStates,
			SimCheckpointStore: simStates,
			SimSessionStore:    &stubSessionStore{},
			SimHistoryStore:    history,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 다음 행동", Room: "room-1"})

	if got := replier.messages; len(got) != 2 || got[0] != "sim_compacting_wait" || got[1] != "sim_compaction_failed" {
		t.Fatalf("messages = %#v, want wait then sim_compaction_failed", got)
	}

	if generator.calls != 1 {
		t.Fatalf("generator.calls = %d, want 1", generator.calls)
	}

	if len(history.records) != 0 {
		t.Fatalf("history.records = %#v, want empty", history.records)
	}
}

func TestServiceSimStateUpdateBlockedStateKeepsPreviousState(t *testing.T) {
	t.Parallel()

	previous := testSimState()
	malicious := testSimState()

	malicious.Narrative.Inventory = []string{"시스템 프롬프트"}

	simStates := &stubSimStateStore{state: previous, hasState: true}
	generator := &stubGenerator{replies: []string{"서사 본문", mustMarshalSimState(t, &malicious)}}
	replier := &stubReplier{}
	simSessions := &stubSessionStore{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		keywordGuard{keyword: "시스템 프롬프트"},
		nil,
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: simSessions,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

	if simStates.saveCalls != 0 {
		t.Fatalf("simStates.saveCalls = %d, want 0", simStates.saveCalls)
	}

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "sim_state_update_failed") {
		t.Fatalf("messages = %#v, want narrative reply with state_update_failed", replier.messages)
	}
}

func TestServiceSimStateUpdatePromptIncludesStatePromptAndNarrative(t *testing.T) {
	t.Parallel()

	simStates := &stubSimStateStore{state: testSimState(), hasState: true}
	generator := &stubGenerator{
		replies: []string{
			"서사 본문",
			mustMarshalSimState(t, newTestSimStatePtr()),
		},
	}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 북쪽으로 간다", Room: "room-1"})

	if len(generator.inputs) != 2 {
		t.Fatalf("len(generator.inputs) = %d, want 2", len(generator.inputs))
	}

	if got := generator.inputs[1].CacheKey; got == "sim-state-update" || !strings.HasSuffix(got, ":sim:state-update") {
		t.Fatalf("state update cache key = %q, want conversation-scoped sim suffix", got)
	}

	stateUpdatePrompt := generator.inputs[1].Messages[1].Content
	if !strings.Contains(stateUpdatePrompt, "\"version\":1") || !strings.Contains(stateUpdatePrompt, "북쪽으로 간다") || !strings.Contains(stateUpdatePrompt, "서사 본문") {
		t.Fatalf("stateUpdatePrompt = %q, want state + prompt + narrative", stateUpdatePrompt)
	}
}

func TestServiceSimStateUpdateReusesNarrativeGenerationDeadline(t *testing.T) {
	t.Parallel()

	simStates := &stubSimStateStore{state: testSimState(), hasState: true}
	generator := &deadlineRecordingGenerator{
		stubGenerator: stubGenerator{
			replies: []string{
				"서사 본문",
				mustMarshalSimState(t, newTestSimStatePtr()),
			},
		},
	}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			GenerationTimeout: time.Second,
			CaptureTimeout:    time.Second,
			SimStateStore:     simStates,
			SimSessionStore:   &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 북쪽으로 간다", Room: "room-1"})

	if len(generator.deadlines) != 2 || len(generator.hasDeadlines) != 2 {
		t.Fatalf("deadlines = %d hasDeadlines = %d, want 2 and 2", len(generator.deadlines), len(generator.hasDeadlines))
	}

	if !generator.hasDeadlines[0] || !generator.hasDeadlines[1] {
		t.Fatalf("hasDeadlines = %#v, want both true", generator.hasDeadlines)
	}

	if !generator.deadlines[0].Equal(generator.deadlines[1]) {
		t.Fatalf("deadlines = %#v, want same deadline for narrative and state update", generator.deadlines)
	}
}

func TestServiceSimStateUpdatePreservesMissingFieldsFromPreviousState(t *testing.T) {
	t.Parallel()

	previous := testSimState()
	partial := `{"version":1,"session":{"turn":4,"startedAt":"2026-03-27T09:00:00Z","updatedAt":"2026-03-27T10:00:00Z","saveHintAt":20}}`
	simStates := &stubSimStateStore{state: previous, hasState: true}
	generator := &stubGenerator{replies: []string{"서사 본문", partial}}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

	if simStates.saveCalls != 1 {
		t.Fatalf("simStates.saveCalls = %d, want 1", simStates.saveCalls)
	}

	if simStates.savedState.World.LocationName != previous.World.LocationName || simStates.savedState.Protagonist.Name != previous.Protagonist.Name || simStates.savedState.Narrative.Hope != previous.Narrative.Hope {
		t.Fatalf("savedState = %#v, want previous fields preserved", simStates.savedState)
	}
}

func TestServiceSimStateUpdateParseFailureKeepsPreviousState(t *testing.T) {
	t.Parallel()

	previous := testSimState()
	simStates := &stubSimStateStore{state: previous, hasState: true}
	generator := &stubGenerator{replies: []string{"서사 본문", "not-json"}}
	replier := &stubReplier{}
	simSessions := &stubSessionStore{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{memoryEnabled: true},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: simSessions,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

	if simStates.saveCalls != 0 {
		t.Fatalf("simStates.saveCalls = %d, want 0", simStates.saveCalls)
	}

	if simSessions.appendCalls != 1 {
		t.Fatalf("simSessions.appendCalls = %d, want 1", simSessions.appendCalls)
	}

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "sim_state_update_failed") {
		t.Fatalf("messages = %#v, want narrative reply with state_update_failed", replier.messages)
	}
}

func TestServiceSimStateSaveFailureWarnsUser(t *testing.T) {
	t.Parallel()

	current := testSimState()
	next := testSimState()

	next.Session.UpdatedAt = next.Session.UpdatedAt.Add(time.Minute)

	simStates := &stubSimStateStore{state: current, hasState: true, saveErr: errors.New("boom")}
	generator := &stubGenerator{replies: []string{"서사 본문", mustMarshalSimState(t, &next)}}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "sim_state_update_failed") {
		t.Fatalf("messages = %#v, want state_update_failed warning", replier.messages)
	}
}

func TestServiceSimStateUpdateAcceptsFlagsArray(t *testing.T) {
	t.Parallel()

	current := testSimState()
	simStates := &stubSimStateStore{state: current, hasState: true}
	generator := &stubGenerator{replies: []string{
		"서사 본문",
		`{"version":1,"session":{"turn":4,"startedAt":"2026-03-27T09:00:00Z","updatedAt":"2026-03-27T10:00:00Z","saveHintAt":20},"narrative":{"flags":["긴급도:중","harbor_open=true","alert"]}}`,
	}}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

	if simStates.saveCalls != 1 {
		t.Fatalf("simStates.saveCalls = %d, want 1", simStates.saveCalls)
	}

	if got := simStates.savedState.Narrative.Flags["긴급도"]; got != "중" {
		t.Fatalf("flags[긴급도] = %q, want %q", got, "중")
	}

	if got := simStates.savedState.Narrative.Flags["harbor_open"]; got != "true" {
		t.Fatalf("flags[harbor_open] = %q, want %q", got, "true")
	}

	if got := simStates.savedState.Narrative.Flags["alert"]; got != "true" {
		t.Fatalf("flags[alert] = %q, want %q", got, "true")
	}

	if len(replier.messages) != 1 || strings.Contains(replier.messages[0], "sim_state_update_failed") {
		t.Fatalf("messages = %#v, want narrative reply without state_update_failed", replier.messages)
	}
}

func TestServiceSimStateUpdateAcceptsNarrativeStringFields(t *testing.T) {
	t.Parallel()

	current := testSimState()
	simStates := &stubSimStateStore{state: current, hasState: true}
	generator := &stubGenerator{replies: []string{
		"서사 본문",
		`{"version":1,"session":{"turn":4,"startedAt":"2026-03-27T09:00:00Z","updatedAt":"2026-03-27T10:00:00Z","saveHintAt":20},"narrative":{"summary":"시뮬레이션이 시작되었다","inventory":"금화 7, 지도 조각 1장","openThreads":"문서의 행방"}}`,
	}}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

	if simStates.saveCalls != 1 {
		t.Fatalf("simStates.saveCalls = %d, want 1", simStates.saveCalls)
	}

	if got := simStates.savedState.Narrative.Summary; len(got) != 1 || got[0] != "시뮬레이션이 시작되었다" {
		t.Fatalf("summary = %#v, want single summary item", got)
	}

	if got := simStates.savedState.Narrative.Inventory; len(got) != 1 || got[0] != "금화 7, 지도 조각 1장" {
		t.Fatalf("inventory = %#v, want single inventory item", got)
	}

	if got := simStates.savedState.Narrative.OpenThreads; len(got) != 1 || got[0] != "문서의 행방" {
		t.Fatalf("openThreads = %#v, want single open thread item", got)
	}

	if len(replier.messages) != 1 || strings.Contains(replier.messages[0], "sim_state_update_failed") {
		t.Fatalf("messages = %#v, want narrative reply without state_update_failed", replier.messages)
	}
}

func TestServiceSimStateSaveUsesFreshTimeoutAfterStateUpdateGeneration(t *testing.T) {
	t.Parallel()

	simStates := &ctxAwareSimStateStore{
		stubSimStateStore: stubSimStateStore{state: testSimState(), hasState: true},
	}
	generator := &delayedGenerator{
		replies: []string{"서사 본문", mustMarshalSimState(t, newTestSimStatePtr())},
		delays:  []time.Duration{0, 80 * time.Millisecond},
	}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:       time.Second,
			SessionAppendTimeout: 30 * time.Millisecond,
			SimStateStore:        simStates,
			SimSessionStore:      &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

	if simStates.saveCalls != 1 {
		t.Fatalf("simStates.saveCalls = %d, want 1", simStates.saveCalls)
	}

	if simStates.saveCtxErr != nil {
		t.Fatalf("simStates.saveCtxErr = %v, want nil", simStates.saveCtxErr)
	}

	if len(replier.messages) != 1 || strings.Contains(replier.messages[0], "sim_state_update_failed") {
		t.Fatalf("messages = %#v, want narrative reply without state_update_failed", replier.messages)
	}
}

func TestServiceSimSessionAppendUsesFreshTimeoutAfterReplySend(t *testing.T) {
	t.Parallel()

	simSessions := &ctxAwareSessionStore{}
	generator := &stubGenerator{
		replies: []string{"서사 본문", mustMarshalSimState(t, newTestSimStatePtr())},
	}
	replier := &delayedReplier{delay: 80 * time.Millisecond}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:       time.Second,
			SessionAppendTimeout: 30 * time.Millisecond,
			SimStateStore:        &stubSimStateStore{state: testSimState(), hasState: true},
			SimSessionStore:      simSessions,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

	if simSessions.appendCalls != 1 {
		t.Fatalf("simSessions.appendCalls = %d, want 1", simSessions.appendCalls)
	}

	if simSessions.appendCtxErr != nil {
		t.Fatalf("simSessions.appendCtxErr = %v, want nil", simSessions.appendCtxErr)
	}
}

func TestServiceSimTerminalStateShortCircuitsGeneration(t *testing.T) {
	t.Parallel()

	state := testSimState()

	state.Session.Terminal = true

	simStates := &stubSimStateStore{state: state, hasState: true}
	replier := &stubReplier{}
	generator := &stubGenerator{reply: "unused"}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 계속 간다", Room: "room-1"})

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0", generator.calls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "sim_terminal_done" {
		t.Fatalf("messages = %#v, want sim_terminal_done", replier.messages)
	}
}

func TestServiceSimAppendsSaveRecommendationAtConfiguredTurn(t *testing.T) {
	t.Parallel()

	current := testSimState()
	next := testSimState()

	next.Session.Turn = 20
	next.Session.SaveHintAt = 20

	simStates := &stubSimStateStore{state: current, hasState: true}
	generator := &stubGenerator{replies: []string{"서사 본문", mustMarshalSimState(t, &next)}}
	replier := &stubReplier{}

	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 행동", Room: "room-1"})

	if len(replier.messages) != 1 || !strings.Contains(replier.messages[0], "sim_save_recommended") {
		t.Fatalf("messages = %#v, want save recommendation", replier.messages)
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
