package sim

import (
	"errors"
	"reflect"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

const (
	testThread = "thread"
	testRoom   = "room"
)

func TestHydrateSimulationStateMergesPreviousValues(t *testing.T) {
	prev := simTestState()
	next := simstate.SimState{
		Protagonist: simstate.ProtagonistState{Name: "Bora"},
		World:       simstate.WorldState{LocationName: "Busan"},
		Narrative:   simstate.NarrativeState{Flags: map[string]string{}},
	}

	got := hydrateSimulationState(&prev, &next)
	if got.Version != simstate.SaveVersion || got.Session.Turn != prev.Session.Turn+1 {
		t.Fatalf("hydrated session = %#v, want save version and next turn", got.Session)
	}

	if !got.Session.StartedAt.Equal(prev.Session.StartedAt) || got.Session.UpdatedAt.IsZero() || got.Session.SaveHintAt != prev.Session.SaveHintAt {
		t.Fatalf("hydrated timestamps = %#v, want previous started/save hint and new updated", got.Session)
	}

	if got.Protagonist.Name != "Bora" || got.Protagonist.Class != prev.Protagonist.Class || got.World.LocationName != "Busan" || got.World.Weather != prev.World.Weather {
		t.Fatalf("hydrated state = %#v, want overrides plus previous fields", got)
	}

	if got.Narrative.Flags["metGuide"] != narrativeFlagEnabledValue || !got.Narrative.AbsoluteLawShown || got.Narrative.Hope != prev.Narrative.Hope {
		t.Fatalf("hydrated narrative = %#v, want copied previous narrative", got.Narrative)
	}

	got.Narrative.Flags["metGuide"] = "changed"
	if prev.Narrative.Flags["metGuide"] != narrativeFlagEnabledValue {
		t.Fatal("hydrateSimulationState() reused previous flags map, want copy")
	}

	noHint := hydrateSimulationState(&simstate.SimState{}, &simstate.SimState{})
	if noHint.Session.SaveHintAt != simCheckpointInterval {
		t.Fatalf("default SaveHintAt = %d, want %d", noHint.Session.SaveHintAt, simCheckpointInterval)
	}
}

func TestCheckpointHydrationAndSaveThresholds(t *testing.T) {
	prev := simTestState()

	prev.Session.Turn = 20
	prev.Session.SaveHintAt = 20

	next := simstate.SimState{Narrative: simstate.NarrativeState{Flags: map[string]string{}}}

	got := hydrateCheckpointState(&prev, &next)
	if got.Session.Turn != 20 || got.Session.SaveHintAt != 40 {
		t.Fatalf("hydrateCheckpointState() session = %#v, want same turn and next checkpoint", got.Session)
	}

	if got.Protagonist.Name != prev.Protagonist.Name || got.Narrative.Flags["metGuide"] != narrativeFlagEnabledValue {
		t.Fatalf("hydrateCheckpointState() = %#v, want previous fields merged", got)
	}

	if !shouldRecommendSimSave(&simstate.SimState{Session: simstate.SessionMeta{Turn: 40, SaveHintAt: 20}}) {
		t.Fatal("shouldRecommendSimSave() = false, want true at interval")
	}

	if shouldRecommendSimSave(&simstate.SimState{Session: simstate.SessionMeta{Turn: 0, SaveHintAt: 20}}) {
		t.Fatal("shouldRecommendSimSave() = true, want false without turn")
	}

	if !shouldAutoCheckpointBeforeNextTurn(&simstate.SimState{Session: simstate.SessionMeta{Turn: 20}}) {
		t.Fatal("shouldAutoCheckpointBeforeNextTurn() = false, want true at default threshold")
	}

	if shouldAutoCheckpointBeforeNextTurn(&simstate.SimState{Session: simstate.SessionMeta{Turn: 19, SaveHintAt: 20}}) {
		t.Fatal("shouldAutoCheckpointBeforeNextTurn() = true, want false before threshold")
	}

	if got := nextSimCheckpointTurn(40); got != 60 {
		t.Fatalf("nextSimCheckpointTurn(40) = %d, want 60", got)
	}
}

func TestParseSimulationStateUpdateNormalizationEdges(t *testing.T) {
	flags, changed := normalizeNarrativeFlags(map[string]any{
		"empty":  "",
		"bool":   true,
		"number": 3,
		"":       "skip",
	})
	if !changed || flags["empty"] != narrativeFlagEnabledValue || flags["bool"] != narrativeFlagEnabledValue || flags["number"] != "3" {
		t.Fatalf("normalizeNarrativeFlags(map) = (%#v, %v), want stringified values", flags, changed)
	}

	listFlags, changed := normalizeNarrativeFlags([]any{"alert=", "level: high", 99, ""})
	if !changed || listFlags["alert"] != narrativeFlagEnabledValue || listFlags["level"] != "high" || listFlags["99"] != narrativeFlagEnabledValue {
		t.Fatalf("normalizeNarrativeFlags(list) = (%#v, %v), want parsed flags", listFlags, changed)
	}

	items, changed := normalizeNarrativeStringSlice([]any{" first ", "", 7})
	if !changed || !reflect.DeepEqual(items, []string{"first", "7"}) {
		t.Fatalf("normalizeNarrativeStringSlice() = (%#v, %v), want trimmed values", items, changed)
	}

	raw := `{"version":1,"session":{"turn":1},"protagonist":{},"world":{},"narrative":{"summary":"one","inventory":["rope",""],"openThreads":["thread",7],"flags":{"ready":""}}}`

	got, err := parseSimulationStateUpdate(raw)
	if err != nil {
		t.Fatalf("parseSimulationStateUpdate() error = %v", err)
	}

	if got.Narrative.Summary[0] != "one" || got.Narrative.Inventory[0] != "rope" || !reflect.DeepEqual(got.Narrative.OpenThreads, []string{testThread, "7"}) || got.Narrative.Flags["ready"] != narrativeFlagEnabledValue {
		t.Fatalf("parseSimulationStateUpdate() = %#v, want normalized narrative fields", got.Narrative)
	}

	if _, err := parseSimulationStateUpdate("not json"); err == nil {
		t.Fatal("parseSimulationStateUpdate(invalid) error = nil, want error")
	}
}

func TestSimPromptComposerComposeAndGuard(t *testing.T) {
	restore := SetCurrentTimeInKST(func() time.Time {
		return time.Date(2026, time.May, 24, 14, 30, 0, 0, time.FixedZone("KST", 9*60*60))
	})
	defer restore()

	guard := &simTestGuard{}
	state := simTestState()
	composer := newSimPromptComposer(simTestPrompts(t), guard, nil)

	messages, err := composer.Compose(&state, session.Session{
		Summary: "session summary",
		Turns: []session.Turn{
			{Role: "assistant", Content: "assistant turn"},
			{Role: "tool", Content: "user-like turn"},
			{Role: messageRoleUser, Content: ""},
		},
	}, "go north")
	if err != nil {
		t.Fatalf("Compose() error = %v", err)
	}

	if len(messages) != 8 {
		t.Fatalf("Compose() messages len = %d, want 8: %#v", len(messages), messages)
	}

	if messages[0].Content != "sim system" || !strings.Contains(messages[2].Content, "14:30:00") || !strings.Contains(messages[3].Content, "location: Seoul") {
		t.Fatalf("Compose() system messages = %#v, want rendered prompt pieces", messages[:4])
	}

	if messages[4].Role != messageRoleUser || messages[5].Role != "assistant" || messages[6].Role != messageRoleUser || messages[7].Content != "go north" {
		t.Fatalf("Compose() tail messages = %#v, want session and user prompt", messages[4:])
	}

	structured, err := newStructuredSimPromptComposer(simTestPrompts(t), guard, nil).Compose(&state, session.Session{}, "structured prompt")
	if err != nil {
		t.Fatalf("structured Compose() error = %v", err)
	}

	if structured[0].Content != "structured system" || strings.Contains(structured[0].Content, "final rules") {
		t.Fatalf("structured Compose() first message = %#v, want structured system only", structured[0])
	}

	blockedGuard := &simTestGuard{errBySource: map[string]error{"sim_bundle": errors.New("blocked bundle")}}

	_, err = newSimPromptComposer(simTestPrompts(t), blockedGuard, nil).Compose(&state, session.Session{}, "blocked")

	var validationErr *promptValidationError

	if !errors.As(err, &validationErr) {
		t.Fatalf("Compose() error = %v, want promptValidationError", err)
	}

	stateBlockedGuard := &simTestGuard{errBySource: map[string]error{"sim_state": errors.New("blocked state")}}
	if _, err := newSimPromptComposer(simTestPrompts(t), stateBlockedGuard, nil).Compose(&state, session.Session{}, "blocked"); !errors.As(err, &validationErr) {
		t.Fatalf("Compose() state guard error = %v, want promptValidationError", err)
	}
}

func TestGenerateSimulationStateUpdateHydratesGeneratorOutput(t *testing.T) {
	prev := simTestState()
	generator := &simTestGenerator{result: cliproxy.CompletionResult{Text: `{"version":1,"session":{},"protagonist":{"name":"Bora"},"world":{"locationName":"Busan"},"narrative":{"summary":[],"inventory":[],"openThreads":[],"flags":{}}}`}}
	runtime := &simTestRuntime{sendAnswerOK: true}
	ctrl := Controller{Deps: Deps{
		Runtime:   runtime,
		Generator: generator,
		Guard:     &simTestGuard{},
		Prompts:   simTestPrompts(t),
	}}
	meta := &messageContext{RoomID: testRoom, ThreadID: testThread, UserID: messageRoleUser}

	next, ok := ctrl.generateSimulationStateUpdate(t.Context(), meta, &prev, "go", "narrative")
	if !ok {
		t.Fatal("generateSimulationStateUpdate() ok = false, want true")
	}

	if next.Session.Turn != prev.Session.Turn+1 || next.Protagonist.Name != "Bora" || next.Protagonist.Class != prev.Protagonist.Class {
		t.Fatalf("generateSimulationStateUpdate() = %#v, want hydrated next state", next)
	}

	if len(generator.reqs) != 1 || generator.reqs[0].CacheKey != "cache-key:sim:state-update" || generator.reqs[0].AllowWebSearch {
		t.Fatalf("generator request = %#v, want state update cache key without web search", generator.reqs)
	}

	generator.err = errors.New("generation failed")

	if _, ok := ctrl.generateSimulationStateUpdate(t.Context(), meta, &prev, "go", "narrative"); ok {
		t.Fatal("generateSimulationStateUpdate(generator error) ok = true, want false")
	}
}

func TestCommitSimulationTurnAppendsHistoryAndRollsBackOnSendFailure(t *testing.T) {
	stateStore := &simTestStateStore{state: simTestState(), has: true}
	sessionStore := &simTestSessionStore{}
	historyStore := &simTestHistoryStore{}
	runtime := &simTestRuntime{sendAnswerOK: true}
	ctrl := Controller{Deps: Deps{
		Runtime:     runtime,
		Messages:    nil,
		SimStates:   stateStore,
		SimSessions: sessionStore,
		SimHistory:  historyStore,
	}}
	meta := &messageContext{RoomID: testRoom, ThreadID: testThread, UserID: messageRoleUser}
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

func TestCommitSimulationTurnObservesSessionAppendFailure(t *testing.T) {
	meta := &messageContext{RoomID: testRoom, ThreadID: testThread, UserID: messageRoleUser}
	next := simTestState()

	next.Session.Turn = 20

	turnState := &simulationTurnState{state: simTestState(), hasState: true}
	turnResult := &simulationTurnResult{narrative: "answer", nextState: next, stateUpdated: true}

	t.Run("failure increments counter once", func(t *testing.T) {
		runtime := &simTestRuntime{sendAnswerOK: true}
		ctrl := Controller{Deps: Deps{
			Runtime:     runtime,
			SimStates:   &simTestStateStore{state: simTestState(), has: true},
			SimSessions: &simTestSessionStore{appendErr: errors.New("append failed")},
			SimHistory:  &simTestHistoryStore{},
		}}

		ctrl.commitSimulationTurn(t.Context(), meta, "prompt", turnState, turnResult)

		if runtime.sessionAppendFail != 1 {
			t.Fatalf("sessionAppendFail = %d, want 1", runtime.sessionAppendFail)
		}
	})

	t.Run("success does not increment counter", func(t *testing.T) {
		runtime := &simTestRuntime{sendAnswerOK: true}
		ctrl := Controller{Deps: Deps{
			Runtime:     runtime,
			SimStates:   &simTestStateStore{state: simTestState(), has: true},
			SimSessions: &simTestSessionStore{},
			SimHistory:  &simTestHistoryStore{},
		}}

		ctrl.commitSimulationTurn(t.Context(), meta, "prompt", turnState, turnResult)

		if runtime.sessionAppendFail != 0 {
			t.Fatalf("sessionAppendFail = %d, want 0", runtime.sessionAppendFail)
		}
	})
}

func TestApplyCheckpointStatePersistsHistoryAndRollsBackOnResetFailure(t *testing.T) {
	meta := &messageContext{RoomID: testRoom, ThreadID: testThread, UserID: messageRoleUser}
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

func TestLoadSimulationTurnStateAndResetCommand(t *testing.T) {
	meta := &messageContext{RoomID: testRoom, ThreadID: testThread, UserID: messageRoleUser}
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
	runtime.replies = nil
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
	runtime.replies = nil

	ctrl.handleSimResetCommand(t.Context(), meta, parse.ParsedCommand{})

	if sessionStore.resets != 1 || stateStore.resets != 1 || checkpointStore.resets != 1 || historyStore.resets != 1 {
		t.Fatalf("reset counts session=%d state=%d checkpoint=%d history=%d, want 1 each", sessionStore.resets, stateStore.resets, checkpointStore.resets, historyStore.resets)
	}

	if runtime.replies[len(runtime.replies)-1] != "bot.sim.reset.done" || runtime.releases != 1 {
		t.Fatalf("reset reply=%#v releases=%d, want done and release", runtime.replies, runtime.releases)
	}
}
