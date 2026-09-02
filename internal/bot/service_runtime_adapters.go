package bot

import (
	"context"
	"fmt"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sim"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type serviceAnswerRuntime struct{ *Service }

func (r serviceAnswerRuntime) HandleGuardFailure(ctx context.Context, meta *types.MessageContext, err error) {
	r.handleGuardFailure(ctx, meta, err)
}

func (r serviceAnswerRuntime) HandleAnswerBlocked(ctx context.Context, meta *types.MessageContext, err error) {
	r.handleAnswerBlocked(ctx, meta, err)
}

func (r serviceAnswerRuntime) HandleGenerationError(ctx context.Context, meta *types.MessageContext, promptText string, generationTimeout time.Duration, err error) {
	r.handleGenerationError(ctx, meta, promptText, generationTimeout, err)
}

func (r serviceAnswerRuntime) SendReplyWithPolicy(ctx context.Context, meta *types.MessageContext, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, types.ReplyPolicy{FailureLog: failureLog})
}

func (r serviceAnswerRuntime) RecordQuestionUsage(ctx context.Context, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage) bool {
	return recordQuestionUsage(ctx, r.Service, meta, tokenUsage)
}

func (r serviceAnswerRuntime) FinalizeQuestionUsage(ctx context.Context, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage, outcome contracts.DeliveryOutcome) bool {
	return finalizeQuestionUsage(ctx, r.Service, meta, tokenUsage, outcome == contracts.DeliveryDuplicate)
}

func (r serviceAnswerRuntime) SendResponseMention(ctx context.Context, meta *types.MessageContext, failureLog string) {
	r.sendResponseMention(ctx, meta, failureLog)
}

func (r serviceAnswerRuntime) LogAnswerPipelineStage(meta *types.MessageContext, commandKind parse.CommandKind, stage string, extra []slog.Attr) {
	r.logAnswerPipelineStage(meta, commandKind, stage, extra)
}

func (r serviceAnswerRuntime) NewSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return r.newSessionAppendContext(ctx)
}

func (r serviceAnswerRuntime) NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return r.newGenerationContext(ctx, timeout)
}

func (r serviceAnswerRuntime) NewDependencyContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return r.newDependencyContext(ctx)
}

func (r serviceAnswerRuntime) ShouldUseStructuredOutputs(commandKind parse.CommandKind) bool {
	return r.shouldUseStructuredOutputs(commandKind)
}

func (r serviceAnswerRuntime) StructuredResponseFormat(commandKind parse.CommandKind) *cliproxy.ResponseFormat {
	return r.structuredResponseFormat(commandKind)
}

func (r serviceAnswerRuntime) PrepareAnswerOutput(meta *types.MessageContext, promptText string, commandKind parse.CommandKind, model string, completion cliproxy.CompletionResult) (contracts.AnswerOutput, error) {
	out, err := prepareQuestionAnswerOutput(r.Service, meta, promptText, commandKind, model, completion)
	if err != nil {
		return contracts.AnswerOutput{}, fmt.Errorf("prepare service answer output: %w", err)
	}

	return contracts.AnswerOutput{ReplyText: out.ReplyText, StorageText: out.StorageText, Artifact: out.Artifact}, nil
}

func (r serviceAnswerRuntime) ValidateGeneratedAnswer(answerText string) error {
	if err := validateGeneratedAnswer(answerText); err != nil {
		return fmt.Errorf("validate generated answer: %w", err)
	}

	return nil
}

func (r serviceAnswerRuntime) PromptCacheKey(meta *types.MessageContext) string {
	return promptCacheKey(meta)
}

func (r serviceAnswerRuntime) NewPromptComposer(meta *types.MessageContext, prompts *prompt.Store, userTemplates *prompt.UserTemplateStore, guard contracts.PromptGuard, logger *slog.Logger) contracts.PromptComposer {
	return promptcomposer.NewComposer(prompts, userTemplates, guard, logger).
		WithClock(r.currentTime).
		WithPersonaDeveloper(personaDeveloperParts(r.Service, meta, false)).
		WithSkillDeveloper(skillDeveloperPrompt(r.Service))
}

func (r serviceAnswerRuntime) NewStructuredPromptComposer(meta *types.MessageContext, prompts *prompt.Store, userTemplates *prompt.UserTemplateStore, guard contracts.PromptGuard, logger *slog.Logger) contracts.PromptComposer {
	return promptcomposer.NewStructuredComposer(prompts, userTemplates, guard, logger).
		WithClock(r.currentTime).
		WithPersonaDeveloper(personaDeveloperParts(r.Service, meta, true)).
		WithSkillDeveloper(skillDeveloperPrompt(r.Service))
}

func answerDepsVal(s *Service) contracts.Deps {
	return contracts.Deps{
		Runtime: serviceAnswerRuntime{s},

		Sessions:         s.sessions,
		Generator:        s.generator,
		Guard:            s.guard,
		Messages:         s.messages,
		Prompts:          s.prompts,
		UserTemplates:    s.userTemplates,
		Metrics:          s.metrics,
		LLMMetrics:       s.metrics,
		WebSearchMetrics: s.metrics,
		Logger:           s.logger,

		MetadataRepo: s.metadataRepo,

		StreamGen:               s.streamGen,
		GenerationTimeout:       s.generationTimeout,
		StreamGenerationTimeout: s.streamGenerationTimeout,
		StreamNotifyFirstDelay:  s.streamNotifyFirstDelay,
		StreamNotifySecondDelay: s.streamNotifySecondDelay,
		SessionAppendTimeout:    s.sessionAppendTimeout,
		ImageVisionMinBudget:    s.imageVisionMinBudget,
		ChatModel:               s.defaultChatModel,
		NativeWebSearchEnabled:  s.nativeWebSearchEnabled,

		WebSearchGrounder:         s.webSearchGrounder,
		WebSearchGroundingTimeout: s.webSearchGroundingTimeout,
	}
}

var _ contracts.Runtime = serviceAnswerRuntime{}

type serviceSimRuntime struct{ *Service }

func (r serviceSimRuntime) SendSimReply(ctx context.Context, meta *types.MessageContext, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, types.ReplyPolicy{FailureLog: failureLog})
}

func (r serviceSimRuntime) NotifyQueueFull(ctx context.Context, meta *types.MessageContext, failureLog string) {
	notifyQueueFull(ctx, r.Service, meta, "bot.errors.queue_full", failureLog)
}

func (r serviceSimRuntime) SendSimAnswer(ctx context.Context, meta *types.MessageContext, text string) bool {
	return r.sendAnswer(ctx, meta, text, false)
}

func (r serviceSimRuntime) RejectIfBanned(meta *types.MessageContext) bool {
	return r.rejectIfBanned(meta)
}

func (r serviceSimRuntime) HandleAnswerBlocked(ctx context.Context, meta *types.MessageContext, err error) {
	r.handleAnswerBlocked(ctx, meta, err)
}

func (r serviceSimRuntime) HandleGenerationError(ctx context.Context, meta *types.MessageContext, promptText string, generationTimeout time.Duration, err error) {
	r.handleGenerationError(ctx, meta, promptText, generationTimeout, err)
}

func (r serviceSimRuntime) HandleGuardFailure(ctx context.Context, meta *types.MessageContext, err error) {
	r.handleGuardFailure(ctx, meta, err)
}

func (r serviceSimRuntime) AcquireUserLock(ctx context.Context, meta *types.MessageContext, scope types.LockScope, ttl time.Duration) (func(), bool) {
	return r.acquireUserLock(ctx, meta, scope, ttl)
}

func (r serviceSimRuntime) NewGenerationContext(ctx context.Context, timeout time.Duration) (context.Context, context.CancelFunc) {
	return r.newGenerationContext(ctx, timeout)
}

func (r serviceSimRuntime) NewSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return r.newSessionAppendContext(ctx)
}

func (r serviceSimRuntime) ShouldUseStructuredOutputs(commandKind parse.CommandKind) bool {
	return r.shouldUseStructuredOutputs(commandKind)
}

func (r serviceSimRuntime) StructuredResponseFormat(commandKind parse.CommandKind) *cliproxy.ResponseFormat {
	return r.structuredResponseFormat(commandKind)
}

func (r serviceSimRuntime) LogStructuredOutputFallback(meta *types.MessageContext, commandKind parse.CommandKind, reason string, err error) {
	logStructuredOutputFallback(r.logger, r.logAnswerPipelineStage, meta, commandKind, reason, err)
}

func (r serviceSimRuntime) RenderAnswerOutput(text string) string {
	return r.renderAnswerOutput(text)
}

func (r serviceSimRuntime) EnqueueCommandJob(ctx context.Context, meta *types.MessageContext, release func(), run func(context.Context, *types.MessageContext)) bool {
	return enqueueCommandJob(ctx, r.Service, "sim", meta, release, run)
}

func (r serviceSimRuntime) CommandLockTimeout(_ time.Duration) time.Duration {
	return commandLockTimeout(r.Service, commandJobTimeout(r.Service, "sim"))
}

func (r serviceSimRuntime) PromptCacheKey(meta *types.MessageContext) string {
	return promptCacheKey(meta)
}

func (r serviceSimRuntime) ValidateGeneratedAnswer(text string) error {
	if err := validateGeneratedAnswer(text); err != nil {
		return fmt.Errorf("validate sim answer: %w", err)
	}

	return nil
}

func (r serviceSimRuntime) ObserveSessionAppendFailure() {
	if r.metrics != nil {
		r.metrics.ObserveBotSessionAppendFailure()
	}
}

func simDepsVal(s *Service) sim.Deps {
	return sim.Deps{
		Runtime: serviceSimRuntime{s},

		Generator:                s.generator,
		Guard:                    s.guard,
		Logger:                   s.logger,
		Messages:                 s.messages,
		Metrics:                  s.metrics,
		Prompts:                  s.prompts,
		SimSessions:              s.sim.sessions,
		SimStates:                s.sim.states,
		SimSerializer:            s.sim.serializer,
		SimCheckpoints:           s.sim.checkpoints,
		SimHistory:               s.sim.history,
		StructuredOutputRenderer: s.structuredOutput.renderer,
		GenerationTimeout:        s.generationTimeout,
		ChatModel:                s.defaultChatModel,
		Now:                      s.currentTime,
	}
}

var _ sim.Runtime = serviceSimRuntime{}
