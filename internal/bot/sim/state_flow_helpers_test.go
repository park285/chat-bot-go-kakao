package sim

import (
	"context"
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
