package sim

import (
	"context"
	"strings"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/simstate"
)

type simTestGuard struct {
	errBySource      map[string]error
	blockedSubstring string
	decision         promptguard.Decision
	unavailable      bool
	calls            []string
	requests         []promptguard.CheckRequest
}

func (g *simTestGuard) Check(req promptguard.CheckRequest) (promptguard.Evaluation, error) {
	g.requests = append(g.requests, req)
	if g.unavailable {
		return promptguard.Evaluation{}, promptguard.ErrGuardUnavailable
	}

	source := string(req.Source)

	g.calls = append(g.calls, source+":"+req.Text)

	if g.blockedSubstring != "" && strings.Contains(req.Text, g.blockedSubstring) {
		decision := g.decision
		if decision == "" {
			decision = promptguard.DecisionBlock
		}

		return promptguard.Evaluation{Decision: decision}, &promptguard.BlockedError{Decision: decision}
	}

	if err := g.errBySource[source]; err != nil {
		return promptguard.Evaluation{}, err
	}

	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

type simTestRuntime struct {
	rejected          bool
	lockDenied        bool
	queueFull         bool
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
	sessionAppendFail int
}

func (r *simTestRuntime) SendSimReply(_ context.Context, _ *types.MessageContext, message, _ string) bool {
	r.replies = append(r.replies, message)
	return true
}

func (r *simTestRuntime) NotifyQueueFull(_ context.Context, _ *types.MessageContext, _ string) {
	r.replies = append(r.replies, "bot.errors.queue_full")
}

func (r *simTestRuntime) SendSimAnswer(_ context.Context, _ *types.MessageContext, answer string) bool {
	r.answers = append(r.answers, answer)
	return r.sendAnswerOK
}

func (r *simTestRuntime) RejectIfBanned(*types.MessageContext) bool {
	return r.rejected
}

func (r *simTestRuntime) HandleAnswerBlocked(_ context.Context, _ *types.MessageContext, err error) {
	r.answerBlocked = append(r.answerBlocked, err)
}

func (r *simTestRuntime) HandleGenerationError(_ context.Context, _ *types.MessageContext, _ string, _ time.Duration, err error) {
	r.generationErrors = append(r.generationErrors, err)
}

func (r *simTestRuntime) HandleGuardFailure(_ context.Context, _ *types.MessageContext, err error) {
	r.guardFailures = append(r.guardFailures, err)
}

func (r *simTestRuntime) AcquireUserLock(context.Context, *types.MessageContext, types.LockScope, time.Duration) (func(), bool) {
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

func (r *simTestRuntime) LogStructuredOutputFallback(_ *types.MessageContext, _ parse.CommandKind, reason string, _ error) {
	r.fallbackReasons = append(r.fallbackReasons, reason)
}

func (r *simTestRuntime) RenderAnswerOutput(answer string) string {
	if r.renderAnswerFunc != nil {
		return r.renderAnswerFunc(answer)
	}

	return strings.TrimSpace(answer)
}

func (r *simTestRuntime) EnqueueCommandJob(ctx context.Context, meta *types.MessageContext, release func(), run func(context.Context, *types.MessageContext)) bool {
	r.enqueued++

	if r.queueFull {
		release()

		return false
	}

	run(ctx, meta)
	release()

	return true
}

func (r *simTestRuntime) CommandLockTimeout(jobTimeout time.Duration) time.Duration {
	return jobTimeout + time.Second
}

func (r *simTestRuntime) PromptCacheKey(*types.MessageContext) string {
	return "cache-key"
}

func (r *simTestRuntime) ValidateGeneratedAnswer(answer string) error {
	r.validateAnswerLog = append(r.validateAnswerLog, answer)
	return r.validationErr
}

func (r *simTestRuntime) ObserveSessionAppendFailure() {
	r.sessionAppendFail++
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

func (s *simTestStateStore) Save(_ context.Context, _, _, _ string, state simstate.SimState) error {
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

func (s *simTestSessionStore) AppendTurnPair(_ context.Context, _, _, _, promptText, answer string, _ cliproxy.TokenUsage, _ string) error {
	if s.appendErr != nil {
		return s.appendErr
	}

	s.appends = append(s.appends, promptText+"=>"+answer)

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

func (s *simTestCheckpointStore) SaveCheckpoint(_ context.Context, _, _, _ string, checkpoint simstate.Checkpoint) error {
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

func (s *simTestHistoryStore) Append(_ context.Context, _, _, _ string, record simstate.TurnRecord) error {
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

func simTestState() simstate.SimState {
	started := time.Date(2026, time.May, 24, 10, 0, 0, 0, time.UTC)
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
			Flags:            map[string]string{"metGuide": narrativeFlagEnabledValue},
			Hope:             "reach tower",
			CriticalState:    "safe",
			LanguageMode:     "ko",
			AbsoluteLawShown: true,
		},
	}
}
