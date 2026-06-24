package answer

import (
	"context"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

// -- stubRuntime --

type stubRuntime struct {
	guardFailures    []error
	answerBlocked    []error
	generationErrors []error
	replySent        []string
	answerSent       []string
	mentionSent      bool
	logStages        []string
	validateErr      error
	prepareOutput    AnswerOutput
	cacheKey         string
	useStructured    bool
	promptComposer   PromptComposer
}

func (s *stubRuntime) HandleGuardFailure(_ context.Context, _ *messageContext, err error) {
	s.guardFailures = append(s.guardFailures, err)
}

func (s *stubRuntime) HandleAnswerBlocked(_ context.Context, _ *messageContext, err error) {
	s.answerBlocked = append(s.answerBlocked, err)
}

func (s *stubRuntime) HandleGenerationError(_ context.Context, _ *messageContext, _ string, _ time.Duration, err error) {
	s.generationErrors = append(s.generationErrors, err)
}

func (s *stubRuntime) SendReplyWithPolicy(_ context.Context, _ *messageContext, msg, _ string) bool {
	s.replySent = append(s.replySent, msg)
	return true
}

func (s *stubRuntime) SendAnswer(_ context.Context, _ *messageContext, answer string) bool {
	s.answerSent = append(s.answerSent, answer)
	return true
}

func (s *stubRuntime) SendResponseMention(_ context.Context, _ *messageContext, _ string) {
	s.mentionSent = true
}

func (s *stubRuntime) LogAnswerPipelineStage(_ *messageContext, _ parse.CommandKind, stage string, _ []any) {
	s.logStages = append(s.logStages, stage)
}

func (s *stubRuntime) NewSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return ctx, func() {}
}

func (s *stubRuntime) NewGenerationContext(ctx context.Context, _ time.Duration) (context.Context, context.CancelFunc) {
	return ctx, func() {}
}

func (s *stubRuntime) NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return ctx, func() {}
}

func (s *stubRuntime) ShouldUseStructuredOutputs(_ parse.CommandKind) bool {
	return s.useStructured
}

func (s *stubRuntime) PrepareAnswerOutput(_ *messageContext, _ string, _ parse.CommandKind, _, rawAnswer string) AnswerOutput {
	if s.prepareOutput.ReplyText != "" {
		return s.prepareOutput
	}

	return AnswerOutput{ReplyText: rawAnswer, StorageText: rawAnswer}
}

func (s *stubRuntime) ValidateGeneratedAnswer(_ string) error {
	return s.validateErr
}

func (s *stubRuntime) PromptCacheKey(_ *messageContext) string {
	return s.cacheKey
}

func (s *stubRuntime) NewPromptComposer(_ *prompt.Store, _ *prompt.UserTemplateStore, _ PromptGuard, _ *slog.Logger) PromptComposer {
	if s.promptComposer != nil {
		return s.promptComposer
	}

	return &stubComposer{}
}

func (s *stubRuntime) NewStructuredPromptComposer(_ *prompt.Store, _ *prompt.UserTemplateStore, _ PromptGuard, _ *slog.Logger) PromptComposer {
	if s.promptComposer != nil {
		return s.promptComposer
	}

	return &stubComposer{}
}

var _ Runtime = (*stubRuntime)(nil)

// -- stubSessionStore --

type stubSessionStore struct {
	loadSession   session.Session
	loadErr       error
	appendErr     error
	appendCalls   int
	managedCalls  int
	lastManagedID string
	lastUsage     cliproxy.TokenUsage
}

func (s *stubSessionStore) Load(_ context.Context, _, _, _ string) (session.Session, error) {
	return s.loadSession, s.loadErr
}

func (s *stubSessionStore) AppendTurnPair(_ context.Context, _, _, _, _, _ string, usage cliproxy.TokenUsage, _ string) error {
	s.appendCalls++

	s.lastUsage = usage

	return s.appendErr
}

func (s *stubSessionStore) AppendTurnPairManaged(_ context.Context, sessionID, _, _, _, _ string, usage cliproxy.TokenUsage, _ string) error {
	s.managedCalls++

	s.lastManagedID = sessionID
	s.lastUsage = usage

	return s.appendErr
}

func (s *stubSessionStore) Reset(_ context.Context, _, _, _ string) error {
	return nil
}

var _ SessionStore = (*stubSessionStore)(nil)

// -- stubGenerator --

type stubGenerator struct {
	result cliproxy.CompletionResult
	err    error
}

func (s *stubGenerator) Complete(_ context.Context, _ *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	return s.result, s.err
}

var _ Generator = (*stubGenerator)(nil)

type stubCountingGenerator struct {
	result        cliproxy.CompletionResult
	err           error
	count         int
	counts        []int
	countErr      error
	countCalls    int
	completeCalls int
}

func (s *stubCountingGenerator) Complete(_ context.Context, _ *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	s.completeCalls++

	return s.result, s.err
}

func (s *stubCountingGenerator) CountInputTokens(_ context.Context, _ *cliproxy.CompletionRequest) (int, error) {
	s.countCalls++
	if len(s.counts) > 0 {
		index := s.countCalls - 1
		if index >= len(s.counts) {
			index = len(s.counts) - 1
		}

		return s.counts[index], s.countErr
	}

	return s.count, s.countErr
}

var (
	_ Generator         = (*stubCountingGenerator)(nil)
	_ InputTokenCounter = (*stubCountingGenerator)(nil)
)

type stubCompactingSessionStore struct {
	stubSessionStore

	compactCalls int
	compactInput []int
	results      []bool
	err          error
}

func (s *stubCompactingSessionStore) CompactBeforeGeneration(_ context.Context, _, _, _, _ string, inputTokens int) (bool, error) {
	s.compactCalls++

	s.compactInput = append(s.compactInput, inputTokens)

	if s.err != nil {
		return false, s.err
	}

	if len(s.results) == 0 {
		return false, nil
	}

	index := s.compactCalls - 1
	if index >= len(s.results) {
		index = len(s.results) - 1
	}

	return s.results[index], nil
}

var (
	_ SessionStore              = (*stubCompactingSessionStore)(nil)
	_ GenerationBudgetCompactor = (*stubCompactingSessionStore)(nil)
)

// -- stubGuard --

type stubGuard struct {
	err error
}

func (s *stubGuard) EnsureSafeFrom(_, _ string) error {
	return s.err
}

var _ PromptGuard = (*stubGuard)(nil)

// -- stubMetrics --

type stubMetrics struct {
	askAccepted          int
	templateFailures     int
	generationFailed     int
	safetyBlocked        int
	sessionAppendFailed  int
	llmGenerations       int
	llmInputTokens       int
	llmCachedInputTokens int
}

func (s *stubMetrics) ObserveBotAskAccepted()          { s.askAccepted++ }
func (s *stubMetrics) ObserveBotTemplateFailure()      { s.templateFailures++ }
func (s *stubMetrics) ObserveBotGenerationFailure()    { s.generationFailed++ }
func (s *stubMetrics) ObserveBotSafetyBlocked()        { s.safetyBlocked++ }
func (s *stubMetrics) ObserveBotSessionAppendFailure() { s.sessionAppendFailed++ }

func (s *stubMetrics) ObserveLLMGeneration(_ time.Duration, inputTokens, cachedInputTokens int) {
	s.llmGenerations++

	s.llmInputTokens += inputTokens
	s.llmCachedInputTokens += cachedInputTokens
}

var _ BotMetrics = (*stubMetrics)(nil)

// -- stubMemoryClient --

type stubMemoryClient struct {
	ctx       memcapture.Context
	loadErr   error
	enabled   bool
	enableErr error
}

func (s *stubMemoryClient) LoadContext(_ context.Context, _, _, _, _ string) (memcapture.Context, error) {
	return s.ctx, s.loadErr
}

func (s *stubMemoryClient) ResetMemory(_ context.Context, _, _ string) error {
	return nil
}

func (s *stubMemoryClient) IsMemoryEnabled(_ context.Context, _ string) (bool, error) {
	return s.enabled, s.enableErr
}

func (s *stubMemoryClient) SetMemoryEnabled(_ context.Context, _ string, _ bool) error {
	return nil
}

var _ MemoryContextClient = (*stubMemoryClient)(nil)

// -- stubMetadataRepo --

type stubMetadataRepo struct {
	calls int
	err   error
}

func (s *stubMetadataRepo) IncrementTurnCount(_ context.Context, _, _ string) error {
	s.calls++
	return s.err
}

var _ SessionMetadataRepo = (*stubMetadataRepo)(nil)

// -- stubMemoryCapture --

type stubMemoryCapture struct {
	calls int
}

func (s *stubMemoryCapture) Enqueue(_ context.Context, _, _, _, _, _, _, _ string) {
	s.calls++
}

var _ MemoryCaptureCoordinator = (*stubMemoryCapture)(nil)

// -- stubComposer --

type stubComposer struct {
	messages []cliproxy.Message
	err      error
	causeErr error
}

func (s *stubComposer) Compose(_ session.Session, _ []memcapture.Hit, _ []memcapture.Record, _ string) ([]cliproxy.Message, error) {
	if s.err != nil {
		return nil, s.err
	}

	if s.messages != nil {
		return s.messages, nil
	}

	return []cliproxy.Message{{Role: "user", Content: "test"}}, nil
}

func (s *stubComposer) ValidationCause(_ error) error {
	if s.causeErr != nil {
		return s.causeErr
	}

	return nil
}

var _ PromptComposer = (*stubComposer)(nil)

// -- stubMessages: 테스트용 최소 messageprovider --

func testMessages() *messageprovider.Provider {
	p, _ := messageprovider.NewFromYAML("bot:\n  errors:\n    template_failed: template error\n  notify:\n    progress: generating\n    progress_extended: still generating")
	return p
}

// -- 테스트 헬퍼 --

func testMeta() *messageContext {
	return &messageContext{
		RoomID:   "room-test",
		ThreadID: "thread-test",
		UserID:   "user-test",
	}
}

func testMetaManaged(sessionID string) *messageContext {
	return &messageContext{
		RoomID:          "room-test",
		ThreadID:        "thread-test",
		UserID:          "user-test",
		ActiveSessionID: sessionID,
	}
}

func testLogger() *slog.Logger {
	return slog.New(slog.DiscardHandler)
}
