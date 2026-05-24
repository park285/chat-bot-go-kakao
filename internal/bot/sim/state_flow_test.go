package sim

import (
	"context"
	"errors"
	"reflect"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	botresponse "github.com/kapu/chat-bot-go-kakao/internal/bot/response"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

type simTestGuard struct {
	errBySource map[string]error
	calls       []string
}

func (g *simTestGuard) EnsureSafeFrom(input, source string) error {
	g.calls = append(g.calls, source+":"+input)
	if err := g.errBySource[source]; err != nil {
		return err
	}
	return nil
}

type simTestMetrics struct {
	accepted         int
	templateFailures int
}

func (m *simTestMetrics) ObserveBotAskAccepted() {
	m.accepted++
}

func (m *simTestMetrics) ObserveBotTemplateFailure() {
	m.templateFailures++
}

type simTestRuntime struct {
	rejected          bool
	lockDenied        bool
	sendAnswerOK      bool
	structured        bool
	validationErr     error
	enqueued          int
	releases          int
	replies           []string
	answers           []string
	guardFailures     []error
	answerBlocked     []error
	generationErrors  []error
	fallbackReasons   []string
	responseFormat    *cliproxy.ResponseFormat
	renderAnswerFunc  func(string) string
	validateAnswerLog []string
}

func (r *simTestRuntime) SendSimReply(_ context.Context, _ *messageContext, message, _ string) bool {
	r.replies = append(r.replies, message)
	return true
}

func (r *simTestRuntime) SendSimAnswer(_ context.Context, _ *messageContext, answer string) bool {
	r.answers = append(r.answers, answer)
	return r.sendAnswerOK
}

func (r *simTestRuntime) RejectIfBanned(*messageContext) bool {
	return r.rejected
}

func (r *simTestRuntime) HandleAnswerBlocked(_ context.Context, _ *messageContext, err error) {
	r.answerBlocked = append(r.answerBlocked, err)
}

func (r *simTestRuntime) HandleGenerationError(_ context.Context, _ *messageContext, _ string, _ time.Duration, err error) {
	r.generationErrors = append(r.generationErrors, err)
}

func (r *simTestRuntime) HandleGuardFailure(_ context.Context, _ *messageContext, err error) {
	r.guardFailures = append(r.guardFailures, err)
}

func (r *simTestRuntime) AcquireUserLock(context.Context, *messageContext, UserLockScope, time.Duration) (func(), bool) {
	if r.lockDenied {
		return nil, false
	}
	return func() { r.releases++ }, true
}

func (r *simTestRuntime) NewGenerationContext(ctx context.Context, _ time.Duration) (context.Context, context.CancelFunc) {
	return context.WithCancel(ctx)
}

func (r *simTestRuntime) NewSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return context.WithCancel(ctx)
}

func (r *simTestRuntime) ShouldUseStructuredOutputs(parse.CommandKind) bool {
	return r.structured
}

func (r *simTestRuntime) StructuredResponseFormat(parse.CommandKind) *cliproxy.ResponseFormat {
	return r.responseFormat
}

func (r *simTestRuntime) LogStructuredOutputFallback(_ *messageContext, _ parse.CommandKind, reason string, _ error) {
	r.fallbackReasons = append(r.fallbackReasons, reason)
}

func (r *simTestRuntime) RenderAnswerOutput(answer string) string {
	if r.renderAnswerFunc != nil {
		return r.renderAnswerFunc(answer)
	}
	return strings.TrimSpace(answer)
}

func (r *simTestRuntime) EnqueueCommandJob(ctx context.Context, meta *messageContext, release func(), run func(context.Context, *messageContext)) bool {
	r.enqueued++
	_ = ctx
	_ = meta
	_ = release
	_ = run
	return true
}

func (r *simTestRuntime) CommandLockTimeout(jobTimeout time.Duration) time.Duration {
	return jobTimeout + time.Second
}

func (r *simTestRuntime) PromptCacheKey(*messageContext) string {
	return "cache-key"
}

func (r *simTestRuntime) ValidateGeneratedAnswer(answer string) error {
	r.validateAnswerLog = append(r.validateAnswerLog, answer)
	return r.validationErr
}

type simTestGenerator struct {
	result cliproxy.CompletionResult
	err    error
	reqs   []*cliproxy.CompletionRequest
}

func (g *simTestGenerator) Complete(_ context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	g.reqs = append(g.reqs, req)
	if g.err != nil {
		return cliproxy.CompletionResult{}, g.err
	}
	return g.result, nil
}

type simTestStateStore struct {
	state    simstate.SimState
	has      bool
	loadErr  error
	saveErr  error
	resetErr error
	saved    []simstate.SimState
	resets   int
}

func (s *simTestStateStore) Load(context.Context, string, string, string) (simstate.SimState, bool, error) {
	if s.loadErr != nil {
		return simstate.SimState{}, false, s.loadErr
	}
	return s.state, s.has, nil
}

func (s *simTestStateStore) Save(_ context.Context, _ string, _ string, _ string, state simstate.SimState) error {
	if s.saveErr != nil {
		return s.saveErr
	}
	s.saved = append(s.saved, state)
	s.state = state
	s.has = true
	return nil
}

func (s *simTestStateStore) Reset(context.Context, string, string, string) error {
	if s.resetErr != nil {
		return s.resetErr
	}
	s.resets++
	s.state = simstate.SimState{}
	s.has = false
	return nil
}

type simTestSessionStore struct {
	sess      session.Session
	loadErr   error
	appendErr error
	resetErr  error
	appends   []string
	resets    int
}

func (s *simTestSessionStore) Load(context.Context, string, string, string) (session.Session, error) {
	if s.loadErr != nil {
		return session.Session{}, s.loadErr
	}
	return s.sess, nil
}

func (s *simTestSessionStore) AppendTurnPair(_ context.Context, _ string, _ string, _ string, prompt, answer string, _ cliproxy.TokenUsage, _ string) error {
	if s.appendErr != nil {
		return s.appendErr
	}
	s.appends = append(s.appends, prompt+"=>"+answer)
	return nil
}

func (s *simTestSessionStore) Reset(context.Context, string, string, string) error {
	if s.resetErr != nil {
		return s.resetErr
	}
	s.resets++
	return nil
}

type simTestCheckpointStore struct {
	checkpoint simstate.Checkpoint
	has        bool
	loadErr    error
	saveErr    error
	resetErr   error
	saved      []simstate.Checkpoint
	resets     int
}

func (s *simTestCheckpointStore) LoadCheckpoint(context.Context, string, string, string) (simstate.Checkpoint, bool, error) {
	if s.loadErr != nil {
		return simstate.Checkpoint{}, false, s.loadErr
	}
	return s.checkpoint, s.has, nil
}

func (s *simTestCheckpointStore) SaveCheckpoint(_ context.Context, _ string, _ string, _ string, checkpoint simstate.Checkpoint) error {
	if s.saveErr != nil {
		return s.saveErr
	}
	s.saved = append(s.saved, checkpoint)
	return nil
}

func (s *simTestCheckpointStore) ResetCheckpoint(context.Context, string, string, string) error {
	if s.resetErr != nil {
		return s.resetErr
	}
	s.resets++
	return nil
}

type simTestHistoryStore struct {
	records   []simstate.TurnRecord
	loadErr   error
	appendErr error
	resetErr  error
	appended  []simstate.TurnRecord
	resets    int
}

func (s *simTestHistoryStore) Append(_ context.Context, _ string, _ string, _ string, record simstate.TurnRecord) error {
	if s.appendErr != nil {
		return s.appendErr
	}
	s.appended = append(s.appended, record)
	return nil
}

func (s *simTestHistoryStore) LoadAll(context.Context, string, string, string) ([]simstate.TurnRecord, error) {
	if s.loadErr != nil {
		return nil, s.loadErr
	}
	return append([]simstate.TurnRecord(nil), s.records...), nil
}

func (s *simTestHistoryStore) Reset(context.Context, string, string, string) error {
	if s.resetErr != nil {
		return s.resetErr
	}
	s.resets++
	return nil
}

type simTestSerializer struct {
	state simstate.SimState
	err   error
}

func (s simTestSerializer) Export(simstate.SimState) (string, error) {
	return "", nil
}

func (s simTestSerializer) Import(string) (simstate.SimState, error) {
	if s.err != nil {
		return simstate.SimState{}, s.err
	}
	return s.state, nil
}

type simTestRenderer struct {
	rendered string
	err      error
}

func (r simTestRenderer) Render(*botresponse.AssistantResponse, botresponse.RenderContext) (string, error) {
	if r.err != nil {
		return "", r.err
	}
	return r.rendered, nil
}

func simTestPrompts(t *testing.T) *prompt.Store {
	t.Helper()
	store, err := prompt.NewStoreFromYAML(`
sim:
  system: "sim system"
  final_output_rules: "final rules"
  time_context: "time {currentTime}"
  structured:
    system: "structured system"
    time_context: "structured time {currentTime}"
  state:
    header: "state header"
    item: "{label}: {value}"
  state_update:
    system: "state update system"
    user: "state={state}; prompt={prompt}; narrative={narrative}; answer={answer}"
  save:
    system: "save system"
    user: "state={state}\nsession={session}\nhistory={history}\nreason={reason}"
`)
	if err != nil {
		t.Fatalf("create prompt store: %v", err)
	}
	return store
}

func simTestState() simstate.SimState {
	started := time.Date(2026, 5, 24, 10, 0, 0, 0, time.UTC)
	updated := started.Add(time.Minute)
	return simstate.SimState{
		Version: simstate.SaveVersion,
		Session: simstate.SessionMeta{
			Turn:       19,
			StartedAt:  started,
			UpdatedAt:  updated,
			SaveHintAt: 20,
		},
		Protagonist: simstate.ProtagonistState{
			Name:           "Ari",
			Age:            "20",
			NativeLanguage: "Korean",
			Class:          "Scout",
			Livelihood:     "Cartographer",
			Skills:         "Navigation",
			Limits:         "No magic",
		},
		World: simstate.WorldState{
			LocationName: "Seoul",
			Latitude:     37.5,
			Longitude:    127,
			TimeText:     "morning",
			Weather:      "clear",
			MoonPhase:    "new",
			Temperature:  "20C",
			EventName:    "festival",
			Progress:     "near gate",
		},
		Narrative: simstate.NarrativeState{
			Summary:          []string{"met guide"},
			Inventory:        []string{"map"},
			OpenThreads:      []string{"find key"},
			Flags:            map[string]string{"metGuide": "true"},
			Hope:             "reach tower",
			CriticalState:    "safe",
			LanguageMode:     "ko",
			AbsoluteLawShown: true,
		},
	}
}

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
	if got.Narrative.Flags["metGuide"] != "true" || !got.Narrative.AbsoluteLawShown || got.Narrative.Hope != prev.Narrative.Hope {
		t.Fatalf("hydrated narrative = %#v, want copied previous narrative", got.Narrative)
	}

	got.Narrative.Flags["metGuide"] = "changed"
	if prev.Narrative.Flags["metGuide"] != "true" {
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
	if got.Protagonist.Name != prev.Protagonist.Name || got.Narrative.Flags["metGuide"] != "true" {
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
		" empty ": "",
		"bool":    true,
		"number":  3,
		"":        "skip",
	})
	if !changed || flags["empty"] != narrativeFlagEnabledValue || flags["bool"] != "true" || flags["number"] != "3" {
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
	if got.Narrative.Summary[0] != "one" || got.Narrative.Inventory[0] != "rope" || !reflect.DeepEqual(got.Narrative.OpenThreads, []string{"thread", "7"}) || got.Narrative.Flags["ready"] != narrativeFlagEnabledValue {
		t.Fatalf("parseSimulationStateUpdate() = %#v, want normalized narrative fields", got.Narrative)
	}

	if _, err := parseSimulationStateUpdate("not json"); err == nil {
		t.Fatal("parseSimulationStateUpdate(invalid) error = nil, want error")
	}
}

func TestSimPromptComposerComposeAndGuard(t *testing.T) {
	restore := SetCurrentTimeInKST(func() time.Time {
		return time.Date(2026, 5, 24, 14, 30, 0, 0, time.FixedZone("KST", 9*60*60))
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
			{Role: "user", Content: ""},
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
	if messages[4].Role != messageRoleSystem || messages[5].Role != "assistant" || messages[6].Role != messageRoleUser || messages[7].Content != "go north" {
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
	meta := &messageContext{RoomID: "room", ThreadID: "thread", UserID: "user"}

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
	meta := &messageContext{RoomID: "room", ThreadID: "thread", UserID: "user"}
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
	meta := &messageContext{RoomID: "room", ThreadID: "thread", UserID: "user"}
	previous := simTestState()
	checkpoint := &simstate.Checkpoint{
		Version:    simstate.SaveVersion,
		SavedAt:    time.Date(2026, 5, 24, 12, 0, 0, 0, time.UTC),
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
	meta := &messageContext{RoomID: "room", ThreadID: "thread", UserID: "user"}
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
