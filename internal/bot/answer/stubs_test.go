package answer

import (
	"context"
	"fmt"
	"log/slog"
	"sync"
	"time"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type stubRuntime struct {
	mu                  sync.Mutex
	guardFailures       []error
	answerBlocked       []error
	generationErrors    []error
	replySent           []string
	answerSent          []string
	mentionSent         bool
	logStages           []string
	prepareOutput       AnswerOutput
	prepareOutputErr    error
	responseFormat      *cliproxy.ResponseFormat
	cacheKey            string
	useStructured       bool
	promptComposer      PromptComposer
	events              []string
	recordUsageOK       *bool
	usageFailureReports int
	questionReplyErrors []error
	deliveryOutcome     DeliveryOutcome
	stagedReply         StagedReply
	stagedReplyFound    bool
	stagedReplyErr      error
	sentStaged          []StagedReply
	clearCalls          int
	clearOK             *bool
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
	s.events = append(s.events, "send_answer")
	s.answerSent = append(s.answerSent, answer)

	return true
}

func (s *stubRuntime) RecordQuestionUsage(_ context.Context, _ *messageContext, _ cliproxy.TokenUsage) bool {
	s.events = append(s.events, "record_usage")

	if s.recordUsageOK != nil {
		return *s.recordUsageOK
	}

	return true
}

func (s *stubRuntime) FinalizeQuestionUsage(context.Context, *messageContext, cliproxy.TokenUsage, DeliveryOutcome) bool {
	s.events = append(s.events, "finalize_usage")
	return true
}

func (s *stubRuntime) LogAnswerPipelineStage(_ *messageContext, _ parse.CommandKind, stage string, _ []any) {
	s.mu.Lock()
	defer s.mu.Unlock()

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

func (s *stubRuntime) StructuredResponseFormat(_ parse.CommandKind) *cliproxy.ResponseFormat {
	return s.responseFormat
}

func (s *stubRuntime) PrepareAnswerOutput(_ *messageContext, _ string, _ parse.CommandKind, _, rawAnswer string) (AnswerOutput, error) {
	if s.prepareOutputErr != nil {
		return AnswerOutput{}, s.prepareOutputErr
	}

	if s.prepareOutput.ReplyText != "" {
		return s.prepareOutput, nil
	}

	return AnswerOutput{ReplyText: rawAnswer, StorageText: rawAnswer}, nil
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

type stubGenerator struct {
	mu          sync.Mutex
	result      cliproxy.CompletionResult
	err         error
	input       *cliproxy.CompletionRequest
	inputs      []*cliproxy.CompletionRequest
	streamCalls int
}

func (s *stubGenerator) Complete(_ context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	if req != nil {
		copied := *req

		copied.Messages = append([]cliproxy.Message(nil), req.Messages...)
		s.input = &copied
		s.inputs = append(s.inputs, &copied)
	}

	return s.result, s.err
}

func (s *stubGenerator) CompleteStream(ctx context.Context, req *cliproxy.CompletionRequest, _ cliproxy.FirstTokenFunc) (cliproxy.CompletionResult, error) {
	s.mu.Lock()

	s.streamCalls++
	s.mu.Unlock()

	result, err := s.Complete(ctx, req)
	if err != nil {
		return result, fmt.Errorf("complete stub stream: %w", err)
	}

	return result, nil
}

var _ Generator = (*stubGenerator)(nil)

type stubCountingGenerator struct {
	mu            sync.Mutex
	result        cliproxy.CompletionResult
	err           error
	count         int
	counts        []int
	countErr      error
	countCalls    int
	completeCalls int
	countRequests [][]cliproxy.Message
	input         *cliproxy.CompletionRequest
	inputs        []*cliproxy.CompletionRequest
}

func (s *stubCountingGenerator) Complete(_ context.Context, req *cliproxy.CompletionRequest) (cliproxy.CompletionResult, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.completeCalls++

	if req != nil {
		copyReq := *req

		copyReq.Messages = append([]cliproxy.Message(nil), req.Messages...)
		s.input = &copyReq
		s.inputs = append(s.inputs, &copyReq)
	}

	return s.result, s.err
}

func (s *stubCountingGenerator) CountInputTokens(_ context.Context, req *cliproxy.CompletionRequest) (int, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.countCalls++

	if req != nil {
		s.countRequests = append(s.countRequests, append([]cliproxy.Message(nil), req.Messages...))
	}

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

type stubGuard struct {
	err error
}

func (s *stubGuard) Check(promptguard.CheckRequest) (promptguard.Evaluation, error) {
	if s.err != nil {
		return promptguard.Evaluation{}, s.err
	}

	return promptguard.Evaluation{Decision: promptguard.DecisionAllow}, nil
}

var _ PromptGuard = (*stubGuard)(nil)

type stubMetrics struct {
	askAccepted          int
	templateFailures     int
	generationFailed     int
	safetyBlocked        int
	sessionAppendFailed  int
	promiseCorrections   []PromiseCorrectionObservation
	llmGenerations       int
	llmInputTokens       int
	llmCachedInputTokens int
	webSearchCalls       int
}

func (s *stubMetrics) ObserveBotAskAccepted()          { s.askAccepted++ }
func (s *stubMetrics) ObserveBotTemplateFailure()      { s.templateFailures++ }
func (s *stubMetrics) ObserveBotGenerationFailure()    { s.generationFailed++ }
func (s *stubMetrics) ObserveBotSafetyBlocked()        { s.safetyBlocked++ }
func (s *stubMetrics) ObserveBotSessionAppendFailure() { s.sessionAppendFailed++ }
func (s *stubMetrics) ObservePromiseCorrection(observation PromiseCorrectionObservation) {
	s.promiseCorrections = append(s.promiseCorrections, observation)
}

func (s *stubMetrics) ObserveLLMGeneration(_ time.Duration, inputTokens, cachedInputTokens int) {
	s.llmGenerations++

	s.llmInputTokens += inputTokens
	s.llmCachedInputTokens += cachedInputTokens
}

func (s *stubMetrics) ObserveWebSearchCalls(calls int) {
	s.webSearchCalls += calls
}

var _ BotMetrics = (*stubMetrics)(nil)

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

	return []cliproxy.Message{
		{Role: cliproxy.MessageRoleSystem, Content: "test invariant"},
		{Role: cliproxy.MessageRoleDeveloper, Content: "test developer instruction"},
		{Role: cliproxy.MessageRoleUser, Content: "test"},
	}, nil
}

func (s *stubComposer) ValidationCause(_ error) error {
	if s.causeErr != nil {
		return s.causeErr
	}

	return nil
}

var _ PromptComposer = (*stubComposer)(nil)
