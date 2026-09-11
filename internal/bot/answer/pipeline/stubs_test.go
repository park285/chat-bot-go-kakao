package pipeline

import (
	"context"
	"fmt"
	"log/slog"
	"sync"
	"time"

	promptguard "github.com/park285/shared-go/v2/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/llmmetrics"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const answerTestQuestion = "question"

type stubRuntime struct {
	mu                  sync.Mutex
	guardFailures       []error
	answerBlocked       []error
	generationErrors    []error
	replySent           []string
	answerSent          []string
	mentionSent         bool
	responseMentionSent bool
	logStages           []string
	prepareOutput       contracts.AnswerOutput
	prepareOutputErr    error
	preparedCompletion  cliproxy.CompletionResult
	responseFormat      *cliproxy.ResponseFormat
	cacheKey            string
	useStructured       bool
	promptComposer      contracts.PromptComposer
	composerMetas       []*types.MessageContext
	events              []string
	recordUsageOK       *bool
	usageFailureReports int
	deliveryConflicts   int
	questionReplyErrors []error
	deliveryOutcome     contracts.DeliveryOutcome
	stagedReply         contracts.StagedReply
	stagedReplyFound    bool
	stagedReplyErr      error
	sentStaged          []contracts.StagedReply
	clearCalls          int
	clearOK             *bool
}

func (s *stubRuntime) HandleGuardFailure(_ context.Context, _ *types.MessageContext, err error) {
	s.guardFailures = append(s.guardFailures, err)
}

func (s *stubRuntime) HandleAnswerBlocked(_ context.Context, _ *types.MessageContext, err error) {
	s.answerBlocked = append(s.answerBlocked, err)
}

func (s *stubRuntime) HandleGenerationError(_ context.Context, _ *types.MessageContext, _ string, _ time.Duration, err error) {
	s.generationErrors = append(s.generationErrors, err)
}

func (s *stubRuntime) SendReplyWithPolicy(_ context.Context, _ *types.MessageContext, msg, _ string) bool {
	s.replySent = append(s.replySent, msg)
	return true
}

func (s *stubRuntime) PrepareMentionedAnswer(_ context.Context, _ *types.MessageContext, answer string) string {
	return answer
}

func (s *stubRuntime) SendAnswer(_ context.Context, _ *types.MessageContext, answer string, mention bool) bool {
	s.events = append(s.events, "send_answer")
	s.answerSent = append(s.answerSent, answer)
	s.mentionSent = mention

	return true
}

func (s *stubRuntime) RecordQuestionUsage(_ context.Context, _ *types.MessageContext, _ cliproxy.TokenUsage) bool {
	s.events = append(s.events, "record_usage")

	if s.recordUsageOK != nil {
		return *s.recordUsageOK
	}

	return true
}

func (s *stubRuntime) FinalizeQuestionUsage(context.Context, *types.MessageContext, cliproxy.TokenUsage, contracts.DeliveryOutcome) bool {
	s.events = append(s.events, "finalize_usage")
	return true
}

func (s *stubRuntime) LogAnswerPipelineStage(_ *types.MessageContext, _ parse.CommandKind, stage string, _ []slog.Attr) {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.logStages = append(s.logStages, stage)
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

func (s *stubRuntime) PrepareAnswerOutput(_ *types.MessageContext, _ string, _ parse.CommandKind, _ string, completion cliproxy.CompletionResult) (contracts.AnswerOutput, error) {
	s.preparedCompletion = completion

	if s.prepareOutputErr != nil {
		return contracts.AnswerOutput{}, s.prepareOutputErr
	}

	if s.prepareOutput.ReplyText != "" {
		return s.prepareOutput, nil
	}

	return contracts.AnswerOutput{ReplyText: completion.Text, StorageText: completion.Text}, nil
}

func (s *stubRuntime) PromptCacheKey(_ *types.MessageContext) string {
	return s.cacheKey
}

func (s *stubRuntime) NewPromptComposer(meta *types.MessageContext, _ *prompt.Store, _ *prompt.UserTemplateStore, _ contracts.PromptGuard, _ *slog.Logger) contracts.PromptComposer {
	s.recordComposerMeta(meta)

	if s.promptComposer != nil {
		return s.promptComposer
	}

	return &stubComposer{}
}

func (s *stubRuntime) NewStructuredPromptComposer(meta *types.MessageContext, _ *prompt.Store, _ *prompt.UserTemplateStore, _ contracts.PromptGuard, _ *slog.Logger) contracts.PromptComposer {
	s.recordComposerMeta(meta)

	if s.promptComposer != nil {
		return s.promptComposer
	}

	return &stubComposer{}
}

var _ contracts.Runtime = (*stubRuntime)(nil)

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

var _ contracts.Generator = (*stubGenerator)(nil)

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
	_ contracts.Generator         = (*stubCountingGenerator)(nil)
	_ contracts.InputTokenCounter = (*stubCountingGenerator)(nil)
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
	_ contracts.SessionStore              = (*stubCompactingSessionStore)(nil)
	_ contracts.GenerationBudgetCompactor = (*stubCompactingSessionStore)(nil)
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

var _ contracts.PromptGuard = (*stubGuard)(nil)

type stubMetrics struct {
	askAccepted          int
	templateFailures     int
	generationFailed     int
	safetyBlocked        int
	sessionAppendFailed  int
	promiseCorrections   []answermetrics.PromiseCorrectionObservation
	llmGenerations       int
	llmInputTokens       int
	llmCachedInputTokens int
	webSearchCalls       int
	inputTokenPreflights []llmmetrics.InputTokenPreflightOutcome
}

func (s *stubMetrics) ObserveInputTokenPreflight(outcome llmmetrics.InputTokenPreflightOutcome, _ llmmetrics.InputTokenPreflightReason) {
	s.inputTokenPreflights = append(s.inputTokenPreflights, outcome)
}

func (s *stubMetrics) ObserveBotAskAccepted()          { s.askAccepted++ }
func (s *stubMetrics) ObserveBotTemplateFailure()      { s.templateFailures++ }
func (s *stubMetrics) ObserveBotGenerationFailure()    { s.generationFailed++ }
func (s *stubMetrics) ObserveBotSafetyBlocked()        { s.safetyBlocked++ }
func (s *stubMetrics) ObserveBotSessionAppendFailure() { s.sessionAppendFailed++ }
func (s *stubMetrics) ObservePromiseCorrection(observation answermetrics.PromiseCorrectionObservation) {
	s.promiseCorrections = append(s.promiseCorrections, observation)
}

func (s *stubMetrics) ObserveLLMGeneration(_ time.Duration, inputTokens, cachedInputTokens, _ int) {
	s.llmGenerations++

	s.llmInputTokens += inputTokens
	s.llmCachedInputTokens += cachedInputTokens
}

func (s *stubMetrics) ObserveWebSearchCalls(calls int) {
	s.webSearchCalls += calls
}

var _ contracts.BotMetrics = (*stubMetrics)(nil)

type stubComposer struct {
	messages []cliproxy.Message
	err      error
	causeErr error
}

func (s *stubComposer) Compose(_ session.Session, _ string) ([]cliproxy.Message, error) {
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

var _ contracts.PromptComposer = (*stubComposer)(nil)
