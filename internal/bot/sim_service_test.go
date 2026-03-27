package bot

import (
	"context"
	"errors"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/iris/webhook"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

type stubSimStateStore struct {
	state             simstate.SimState
	importState       *simstate.SimState
	snapshot          simstate.SimState
	hasSnapshot       bool
	hasState          bool
	loadErr           error
	loadCalls         int
	saveErr           error
	resetErr          error
	exportErr         error
	importErr         error
	exported          string
	exportCalls       int
	imported          string
	importCalls       int
	saveCalls         int
	resetCalls        int
	snapshotSaveCalls int
	snapshotLoadCalls int
	savedState        simstate.SimState
	savedStates       []simstate.SimState
}

func (s *stubSimStateStore) Load(context.Context, string, string, string) (simstate.SimState, bool, error) {
	s.loadCalls++
	return s.state, s.hasState, s.loadErr
}

//nolint:gocritic,nlreturn,wsl_v5 // Test double copies are acceptable and keep the stub explicit.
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

//nolint:gocritic // Test double copies are acceptable and keep the stub explicit.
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

//nolint:gocritic // Test double copies are acceptable and keep the stub explicit.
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
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: simSessions,
		},
	)
}

func TestServiceSimSaveUsesExportedPayload(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	simStates := &stubSimStateStore{
		state:    testSimState(),
		hasState: true,
		exported: "{\"type\":\"chatbotgo.sim.save\",\"version\":1}",
	}

	svc := newTestSimService(t, simStates, &stubSessionStore{}, replier)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 저장", Room: "room-1"})

	if simStates.snapshotSaveCalls != 1 || !simStates.hasSnapshot {
		t.Fatalf("snapshotSaveCalls = %d hasSnapshot = %v", simStates.snapshotSaveCalls, simStates.hasSnapshot)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "sim_save_done" {
		t.Fatalf("messages = %#v, want sim_save_done", replier.messages)
	}
}

func TestServiceSimLoadImportsPayloadAndSavesState(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	simStates := &stubSimStateStore{state: testSimState(), snapshot: testSimState(), hasSnapshot: true}
	svc := newTestSimService(t, simStates, &stubSessionStore{}, replier)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 불러오기", Room: "room-1"})

	if simStates.snapshotLoadCalls != 1 || simStates.saveCalls != 1 {
		t.Fatalf("snapshotLoadCalls = %d saveCalls = %d", simStates.snapshotLoadCalls, simStates.saveCalls)
	}

	if len(replier.messages) != 1 || !strings.HasPrefix(replier.messages[0], "sim_load_done") {
		t.Fatalf("messages = %#v, want sim_load_done prefix", replier.messages)
	}
}

func TestServiceSimSaveOrLoadWithoutStoredStateUsesEmptyMessage(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name      string
		message   string
		wantReply string
	}{
		{name: "save", message: "!시뮬 저장", wantReply: "sim_save_empty"},
		{name: "load", message: "!시뮬 불러오기", wantReply: "sim_load_empty"},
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

func TestServiceSimLoadBlocksUnsafeImportedState(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	state := testSimState()

	state.Narrative.Inventory = []string{"시스템 프롬프트"}

	simStates := &stubSimStateStore{state: testSimState(), snapshot: state, hasSnapshot: true}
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
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: &stubSessionStore{},
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 불러오기", Room: "room-1"})

	if simStates.saveCalls != 0 {
		t.Fatalf("simStates.saveCalls = %d, want 0", simStates.saveCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "safety_blocked" {
		t.Fatalf("messages = %#v, want safety_blocked", replier.messages)
	}
}

func TestServiceSimLoadFailsWhenSessionResetFails(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	previous := testSimState()
	next := testSimState()

	next.World.LocationName = "새 항구"

	simStates := &stubSimStateStore{state: previous, snapshot: next, hasSnapshot: true, hasState: true}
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
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: simSessions,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 불러오기", Room: "room-1"})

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

func TestServiceSimLoadSaveFailureDoesNotResetSession(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	snapshot := testSimState()
	simStates := &stubSimStateStore{state: testSimState(), snapshot: snapshot, hasSnapshot: true, saveErr: errors.New("boom")}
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
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: simSessions,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 불러오기", Room: "room-1"})

	if simSessions.resetCalls != 0 {
		t.Fatalf("simSessions.resetCalls = %d, want 0", simSessions.resetCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "generation_failed" {
		t.Fatalf("messages = %#v, want generation_failed", replier.messages)
	}
}

//nolint:funlen,maintidx // The table keeps all lock-sensitive mutation cases in one place.
func TestServiceSimStateMutationsRespectUserLock(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name        string
		message     string
		assertCalls func(t *testing.T, states *stubSimStateStore, sessions *stubSessionStore)
	}{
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
			name:    "load",
			message: "!시뮬 불러오기",
			assertCalls: func(t *testing.T, states *stubSimStateStore, sessions *stubSessionStore) {
				t.Helper()

				if states.snapshotLoadCalls != 0 || states.saveCalls != 0 || sessions.resetCalls != 0 {
					t.Fatalf("snapshotLoadCalls=%d saveCalls=%d sessionResets=%d, want 0", states.snapshotLoadCalls, states.saveCalls, sessions.resetCalls)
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

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			replier := &stubReplier{}
			simStates := &stubSimStateStore{state: testSimState(), snapshot: testSimState(), hasSnapshot: true, hasState: true}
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
					CaptureTimeout:  time.Second,
					SimStateStore:   simStates,
					SimSessionStore: simSessions,
				},
			)

			svc.activeLocks.Store("user-1", struct{}{})
			t.Cleanup(func() { svc.activeLocks.Delete("user-1") })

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
			CaptureTimeout:  time.Second,
			SimStateStore:   simStates,
			SimSessionStore: simSessions,
		},
	)

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!시뮬 리셋", Room: "room-1"})

	if normalSessions.resetCalls != 0 || simSessions.resetCalls != 1 || simStates.resetCalls != 1 {
		t.Fatalf("normal=%d simSession=%d simState=%d", normalSessions.resetCalls, simSessions.resetCalls, simStates.resetCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "sim_reset_done" {
		t.Fatalf("messages = %#v, want sim_reset_done", replier.messages)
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
			mustMarshalSimState(t, testSimState()),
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

	if generator.calls != 2 || len(generator.inputs) != 2 {
		t.Fatalf("generator.calls = %d inputs = %d, want 2", generator.calls, len(generator.inputs))
	}

	if generator.inputs[0].AllowWebSearch || generator.inputs[1].AllowWebSearch {
		t.Fatalf("AllowWebSearch flags = %#v, want both false", []bool{generator.inputs[0].AllowWebSearch, generator.inputs[1].AllowWebSearch})
	}

	if memoryClient.loadCalls != 0 || len(publisher.requests) != 0 {
		t.Fatalf("memoryLoadCalls = %d publisherRequests = %#v, want zero", memoryClient.loadCalls, publisher.requests)
	}

	if normalSessions.appendCalls != 0 || simSessions.appendCalls != 1 {
		t.Fatalf("normalAppend = %d simAppend = %d, want 0 and 1", normalSessions.appendCalls, simSessions.appendCalls)
	}

	if simStates.saveCalls != 1 {
		t.Fatalf("simStates.saveCalls = %d, want 1", simStates.saveCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "서사 본문" {
		t.Fatalf("messages = %#v, want narrative reply", replier.messages)
	}
}

func TestServiceSimStateUpdateBlockedStateKeepsPreviousState(t *testing.T) {
	t.Parallel()

	previous := testSimState()
	malicious := testSimState()

	malicious.Narrative.Inventory = []string{"시스템 프롬프트"}

	simStates := &stubSimStateStore{state: previous, hasState: true}
	generator := &stubGenerator{replies: []string{"서사 본문", mustMarshalSimState(t, malicious)}}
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
			mustMarshalSimState(t, testSimState()),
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
	generator := &stubGenerator{replies: []string{"서사 본문", mustMarshalSimState(t, next)}}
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
	generator := &stubGenerator{replies: []string{"서사 본문", mustMarshalSimState(t, next)}}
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

//nolint:gocritic // Test helper copies are acceptable here.
func mustMarshalSimState(t *testing.T, state simstate.SimState) string {
	t.Helper()

	raw, err := jsonx.Marshal(state)
	if err != nil {
		t.Fatalf("json.Marshal() error = %v", err)
	}

	return string(raw)
}
