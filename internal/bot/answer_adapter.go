package bot

import (
	"context"
	"fmt"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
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
