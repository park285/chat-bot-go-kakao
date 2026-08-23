package sim

import (
	"errors"
	"reflect"
	"testing"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

func TestCommitSimulationTurnAppendsHistoryAndRollsBackOnSendFailure(t *testing.T) {
	stateStore := &simTestStateStore{state: simTestState(), has: true}
	sessionStore := &simTestSessionStore{}
	historyStore := &simTestHistoryStore{}
	runtime := &simTestRuntime{sendAnswerOK: true}
	ctrl := Controller{Deps: Deps{
		Runtime:     runtime,
		Guard:       &simTestGuard{},
		Messages:    nil,
		SimStates:   stateStore,
		SimSessions: sessionStore,
		SimHistory:  historyStore,
	}}
	meta := &types.MessageContext{RoomID: testRoom, ThreadID: testThread, UserID: messageRoleUser}
	next := simTestState()

	next.Session.Turn = 20

	turnState := &simulationTurnState{state: simTestState(), hasState: true}
	turnResult := &simulationTurnResult{narrative: "answer", nextState: next, stateUpdated: true}

	ctrl.commitSimulationTurn(t.Context(), meta, "prompt", turnState, turnResult)

	if !reflect.DeepEqual(runtime.answers, []string{"answer\n\nbot.sim.save.recommended"}) {
		t.Fatalf("answers = %#v, want save recommendation", runtime.answers)
	}

	if !reflect.DeepEqual(sessionStore.appends, []string{"prompt=>answer"}) {
		t.Fatalf("session appends = %#v, want prompt and raw answer", sessionStore.appends)
	}

	if len(historyStore.appended) != 1 || historyStore.appended[0].Turn != 20 || historyStore.appended[0].Reason != "normal_turn" {
		t.Fatalf("history appended = %#v, want normal turn record", historyStore.appended)
	}

	runtime.sendAnswerOK = false
	stateStore.saved = nil

	ctrl.commitSimulationTurn(t.Context(), meta, "prompt", turnState, turnResult)

	if len(stateStore.saved) != 1 || stateStore.saved[0].Session.Turn != turnState.state.Session.Turn {
		t.Fatalf("rollback saved = %#v, want previous state", stateStore.saved)
	}
}

func TestApplyCheckpointStatePersistsHistoryAndRollsBackOnResetFailure(t *testing.T) {
	meta := &types.MessageContext{RoomID: testRoom, ThreadID: testThread, UserID: messageRoleUser}
	previous := simTestState()
	checkpoint := &simstate.Checkpoint{
		Version:    simstate.SaveVersion,
		SavedAt:    time.Date(2026, time.May, 24, 12, 0, 0, 0, time.UTC),
		SourceTurn: 20,
		Reason:     "manual_save",
		State:      simTestState(),
	}

	stateStore := &simTestStateStore{state: previous, has: true}
	sessionStore := &simTestSessionStore{}
	checkpointStore := &simTestCheckpointStore{}
	historyStore := &simTestHistoryStore{}
	ctrl := Controller{Deps: Deps{
		Runtime:        &simTestRuntime{sendAnswerOK: true},
		Guard:          &simTestGuard{},
		SimStates:      stateStore,
		SimSessions:    sessionStore,
		SimCheckpoints: checkpointStore,
		SimHistory:     historyStore,
	}}

	if err := ctrl.applyCheckpointState(t.Context(), meta, &previous, true, checkpoint, true); err != nil {
		t.Fatalf("applyCheckpointState() error = %v", err)
	}

	if len(checkpointStore.saved) != 1 || len(stateStore.saved) != 1 || sessionStore.resets != 1 {
		t.Fatalf("applyCheckpointState() saved checkpoint=%d state=%d resets=%d, want 1 each", len(checkpointStore.saved), len(stateStore.saved), sessionStore.resets)
	}

	if len(historyStore.appended) != 1 || historyStore.appended[0].Reason != "manual_save" {
		t.Fatalf("checkpoint history = %#v, want manual_save record", historyStore.appended)
	}

	resetErr := errors.New("reset failed")

	stateStore = &simTestStateStore{state: previous, has: true}
	sessionStore = &simTestSessionStore{resetErr: resetErr}
	ctrl.Deps.SimStates = stateStore
	ctrl.Deps.SimSessions = sessionStore

	err := ctrl.applyCheckpointState(t.Context(), meta, &previous, true, checkpoint, false)

	if !errors.Is(err, errSimCheckpointSessionReset) || !errors.Is(err, resetErr) {
		t.Fatalf("applyCheckpointState(reset failure) error = %v, want checkpoint reset wrapper", err)
	}

	if len(stateStore.saved) != 2 || stateStore.saved[1].Session.Turn != previous.Session.Turn {
		t.Fatalf("rollback state saves = %#v, want checkpoint save then previous rollback", stateStore.saved)
	}
}

func TestPersistSimulationStateRejectsReviewAndKeepsCurrentState(t *testing.T) {
	t.Parallel()

	const sentinel = "SIM_STATE_SENTINEL"

	current := simTestState()
	next := current

	next.Narrative.Summary = []string{sentinel}

	stateStore := &simTestStateStore{state: current, has: true}
	guard := &simTestGuard{blockedSubstring: sentinel, decision: promptguard.DecisionReview}
	ctrl := Controller{Deps: Deps{
		Runtime:   &simTestRuntime{},
		Guard:     guard,
		SimStates: stateStore,
	}}
	meta := &types.MessageContext{RoomID: testRoom, ThreadID: testThread, UserID: messageRoleUser}

	err := ctrl.persistSimulationState(t.Context(), meta, &next)
	if err == nil {
		t.Fatal("persistSimulationState() error = nil, want Review rejection")
	}

	if len(stateStore.saved) != 0 || !reflect.DeepEqual(stateStore.state, current) {
		t.Fatalf("rejected state changed store: saved=%#v current=%#v", stateStore.saved, stateStore.state)
	}

	requireSimulationGuardRequests(t, guard.requests)
}

func TestApplyCheckpointStateRejectsUnsafeCheckpointBeforeAnyWrite(t *testing.T) {
	t.Parallel()

	const sentinel = "SIM_CHECKPOINT_SENTINEL"

	previous := simTestState()
	checkpoint := &simstate.Checkpoint{
		Version: simstate.SaveVersion, SavedAt: time.Now().UTC(), SourceTurn: 20, Reason: sentinel, State: simTestState(),
	}
	stateStore := &simTestStateStore{state: previous, has: true}
	checkpointStore := &simTestCheckpointStore{}
	sessionStore := &simTestSessionStore{}
	guard := &simTestGuard{blockedSubstring: sentinel, decision: promptguard.DecisionBlock}
	ctrl := Controller{Deps: Deps{
		Runtime: &simTestRuntime{}, Guard: guard, SimStates: stateStore, SimCheckpoints: checkpointStore, SimSessions: sessionStore,
	}}
	meta := &types.MessageContext{RoomID: testRoom, ThreadID: testThread, UserID: messageRoleUser}

	err := ctrl.applyCheckpointState(t.Context(), meta, &previous, true, checkpoint, true)
	if err == nil {
		t.Fatal("applyCheckpointState() error = nil, want checkpoint rejection")
	}

	if len(checkpointStore.saved) != 0 || len(stateStore.saved) != 0 || sessionStore.resets != 0 {
		t.Fatalf("unsafe checkpoint caused writes: checkpoints=%d states=%d resets=%d", len(checkpointStore.saved), len(stateStore.saved), sessionStore.resets)
	}

	requireSimulationGuardRequests(t, guard.requests)
}

func TestLoadSimulationTurnStateExcludesUnsafeLegacyStateWithoutDeletingIt(t *testing.T) {
	t.Parallel()

	const sentinel = "LEGACY_SIM_STATE_SENTINEL"

	legacy := simTestState()

	legacy.World.Progress = sentinel

	stateStore := &simTestStateStore{state: legacy, has: true}
	runtime := &simTestRuntime{}
	guard := &simTestGuard{blockedSubstring: sentinel, decision: promptguard.DecisionReview}
	ctrl := Controller{Deps: Deps{
		Runtime: runtime, Guard: guard, SimStates: stateStore, SimSessions: &simTestSessionStore{},
	}}
	meta := &types.MessageContext{RoomID: testRoom, ThreadID: testThread, UserID: messageRoleUser}

	loaded, ok := ctrl.loadSimulationTurnState(t.Context(), meta)

	if ok || !loaded.hasState {
		t.Fatalf("loadSimulationTurnState() = (%#v, %v), want excluded legacy state", loaded, ok)
	}

	if stateStore.resets != 0 || len(stateStore.saved) != 0 || !reflect.DeepEqual(stateStore.state, legacy) {
		t.Fatalf("legacy state was mutated: resets=%d saved=%#v state=%#v", stateStore.resets, stateStore.saved, stateStore.state)
	}

	if len(runtime.guardFailures) != 1 {
		t.Fatalf("guard failures = %#v, want one reset/recovery response path", runtime.guardFailures)
	}

	requireSimulationGuardRequests(t, guard.requests)
}

func requireSimulationGuardRequests(t *testing.T, requests []promptguard.CheckRequest) {
	t.Helper()

	if len(requests) == 0 {
		t.Fatal("simulation guard requests are empty")
	}

	for _, request := range requests {
		if request.Source != promptguard.SourceSimulationState || request.Enforcement != promptguard.EnforcementPersistent {
			t.Fatalf("simulation guard request = %#v", request)
		}
	}
}

func TestLoadSimulationTurnStateAndResetCommand(t *testing.T) {
	meta := &types.MessageContext{RoomID: testRoom, ThreadID: testThread, UserID: messageRoleUser}
	runtime := &simTestRuntime{sendAnswerOK: true}
	ctrl := Controller{Deps: Deps{
		Runtime: runtime,
		Guard:   &simTestGuard{},
		Prompts: simTestPrompts(t),
	}}

	if _, ok := ctrl.loadSimulationTurnState(t.Context(), meta); ok {
		t.Fatal("loadSimulationTurnState(unavailable) ok = true, want false")
	}

	if len(runtime.replies) != 1 || runtime.replies[0] != "bot.errors.generation_failed" {
		t.Fatalf("unavailable replies = %#v, want generation_failed", runtime.replies)
	}

	terminal := simTestState()

	terminal.Session.Terminal = true
	runtime.replies = make([]string, 0, 1)
	ctrl.Deps.SimStates = &simTestStateStore{state: terminal, has: true}
	ctrl.Deps.SimSessions = &simTestSessionStore{}

	if got, ok := ctrl.loadSimulationTurnState(t.Context(), meta); ok || !got.terminal {
		t.Fatalf("loadSimulationTurnState(terminal) = (%#v, %v), want terminal false", got, ok)
	}

	if runtime.replies[0] != "bot.sim.terminal.done" {
		t.Fatalf("terminal reply = %q, want bot.sim.terminal.done", runtime.replies[0])
	}

	stateStore := &simTestStateStore{}
	sessionStore := &simTestSessionStore{}
	checkpointStore := &simTestCheckpointStore{}
	historyStore := &simTestHistoryStore{}

	ctrl.Deps.SimStates = stateStore
	ctrl.Deps.SimSessions = sessionStore
	ctrl.Deps.SimCheckpoints = checkpointStore
	ctrl.Deps.SimHistory = historyStore
	runtime.replies = make([]string, 0, 1)

	ctrl.handleSimResetCommand(t.Context(), meta, parse.ParsedCommand{})

	if sessionStore.resets != 1 || stateStore.resets != 1 || checkpointStore.resets != 1 || historyStore.resets != 1 {
		t.Fatalf("reset counts session=%d state=%d checkpoint=%d history=%d, want 1 each", sessionStore.resets, stateStore.resets, checkpointStore.resets, historyStore.resets)
	}

	if runtime.replies[len(runtime.replies)-1] != "bot.sim.reset.done" || runtime.releases != 1 {
		t.Fatalf("reset reply=%#v releases=%d, want done and release", runtime.replies, runtime.releases)
	}
}
