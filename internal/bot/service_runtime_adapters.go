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

func (r serviceRuntime) RecordQuestionUsage(ctx context.Context, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage) bool {
	return recordQuestionUsage(ctx, r.Service, meta, tokenUsage)
}

func (r serviceRuntime) FinalizeQuestionUsage(ctx context.Context, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage, outcome contracts.DeliveryOutcome) bool {
	return finalizeQuestionUsage(ctx, r.Service, meta, tokenUsage, outcome == contracts.DeliveryDuplicate)
}

func (r serviceRuntime) LogAnswerPipelineStage(meta *types.MessageContext, commandKind parse.CommandKind, stage string, extra []slog.Attr) {
	r.logAnswerPipelineStage(meta, commandKind, stage, extra)
}

func (r serviceRuntime) PrepareAnswerOutput(meta *types.MessageContext, promptText string, commandKind parse.CommandKind, model string, completion cliproxy.CompletionResult) (contracts.AnswerOutput, error) {
	out, err := prepareQuestionAnswerOutput(r.Service, meta, promptText, commandKind, model, completion)
	if err != nil {
		return contracts.AnswerOutput{}, fmt.Errorf("prepare service answer output: %w", err)
	}

	return out, nil
}

func (r serviceRuntime) ValidateGeneratedAnswer(answerText string) error {
	if err := validateGeneratedAnswer(answerText); err != nil {
		return fmt.Errorf("validate generated answer: %w", err)
	}

	return nil
}

func (r serviceRuntime) NewPromptComposer(meta *types.MessageContext, prompts *prompt.Store, userTemplates *prompt.UserTemplateStore, guard contracts.PromptGuard, logger *slog.Logger) contracts.PromptComposer {
	return promptcomposer.NewComposer(prompts, userTemplates, guard, logger).
		WithClock(r.currentTime).
		WithPersonaDeveloper(personaDeveloperParts(r.Service, meta, false)).
		WithSkillDeveloper(skillDeveloperPrompt(r.Service))
}

func (r serviceRuntime) NewStructuredPromptComposer(meta *types.MessageContext, prompts *prompt.Store, userTemplates *prompt.UserTemplateStore, guard contracts.PromptGuard, logger *slog.Logger) contracts.PromptComposer {
	return promptcomposer.NewStructuredComposer(prompts, userTemplates, guard, logger).
		WithClock(r.currentTime).
		WithPersonaDeveloper(personaDeveloperParts(r.Service, meta, true)).
		WithSkillDeveloper(skillDeveloperPrompt(r.Service))
}

func answerDepsVal(s *Service) contracts.Deps {
	return contracts.Deps{
		Runtime: serviceRuntime{s},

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

var _ contracts.Runtime = serviceRuntime{}

func (r serviceRuntime) SendSimReply(ctx context.Context, meta *types.MessageContext, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, types.ReplyPolicy{FailureLog: failureLog})
}

func (r serviceRuntime) SendSimAnswer(ctx context.Context, meta *types.MessageContext, text string) bool {
	return r.sendAnswer(ctx, meta, text, false)
}

func (r serviceRuntime) NewSessionAppendContext(ctx context.Context) (context.Context, context.CancelFunc) {
	return r.newSessionAppendContext(ctx)
}

func (r serviceRuntime) LogStructuredOutputFallback(meta *types.MessageContext, commandKind parse.CommandKind, reason string, err error) {
	logStructuredOutputFallback(r.logger, r.logAnswerPipelineStage, meta, commandKind, reason, err)
}

func (r serviceRuntime) RenderAnswerOutput(text string) string {
	return r.renderAnswerOutput(text)
}

func (r serviceRuntime) EnqueueSimJob(ctx context.Context, meta *types.MessageContext, release func(), run func(context.Context, *types.MessageContext)) bool {
	return enqueueCommandJob(ctx, r.Service, "sim", meta, release, run)
}

func (r serviceRuntime) SimLockTimeout(_ time.Duration) time.Duration {
	return commandLockTimeout(r.Service, commandJobTimeout(r.Service, "sim"))
}

func (r serviceRuntime) ValidateSimAnswer(text string) error {
	if err := validateGeneratedAnswer(text); err != nil {
		return fmt.Errorf("validate sim answer: %w", err)
	}

	return nil
}

func (r serviceRuntime) ObserveSessionAppendFailure() {
	if r.metrics != nil {
		r.metrics.ObserveBotSessionAppendFailure()
	}
}

func simDepsVal(s *Service) sim.Deps {
	return sim.Deps{
		Runtime: serviceRuntime{s},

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

var _ sim.Runtime = serviceRuntime{}
