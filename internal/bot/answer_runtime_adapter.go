package bot

import (
	"context"
	"fmt"
	"log/slog"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

type serviceAnswerRuntime struct{ *Service }

func (r serviceAnswerRuntime) HandleGuardFailure(ctx context.Context, meta *messageContext, err error) {
	r.handleGuardFailure(ctx, meta, err)
}

func (r serviceAnswerRuntime) HandleAnswerBlocked(ctx context.Context, meta *messageContext, err error) {
	r.handleAnswerBlocked(ctx, meta, err)
}

func (r serviceAnswerRuntime) HandleGenerationError(ctx context.Context, meta *messageContext, promptText string, generationTimeout time.Duration, err error) {
	r.handleGenerationError(ctx, meta, promptText, generationTimeout, err)
}

func (r serviceAnswerRuntime) SendReplyWithPolicy(ctx context.Context, meta *messageContext, message, failureLog string) bool {
	return r.sendReplyWithPolicy(ctx, meta, message, replyPolicy{failureLog: failureLog})
}

func (r serviceAnswerRuntime) SendAnswer(ctx context.Context, meta *messageContext, answerText string) bool {
	return r.sendAnswer(ctx, meta, answerText)
}

func (r serviceAnswerRuntime) SendResponseMention(ctx context.Context, meta *messageContext, failureLog string) {
	r.sendResponseMention(ctx, meta, failureLog)
}

func (r serviceAnswerRuntime) LogAnswerPipelineStage(meta *messageContext, commandKind parse.CommandKind, stage string, extra []any) {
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

func (r serviceAnswerRuntime) PrepareAnswerOutput(meta *messageContext, promptText string, commandKind parse.CommandKind, model, rawAnswer string) answer.AnswerOutput {
	out := r.prepareAnswerOutput(meta, promptText, commandKind, model, rawAnswer)
	return answer.AnswerOutput{ReplyText: out.ReplyText, StorageText: out.StorageText}
}

func (r serviceAnswerRuntime) ValidateGeneratedAnswer(answerText string) error {
	if err := validateGeneratedAnswer(answerText); err != nil {
		return fmt.Errorf("validate generated answer: %w", err)
	}

	return nil
}

func (r serviceAnswerRuntime) PromptCacheKey(meta *messageContext) string {
	return promptCacheKey(meta)
}

func (r serviceAnswerRuntime) NewPromptComposer(prompts *prompt.Store, userTemplates *prompt.UserTemplateStore, guard answer.PromptGuard, logger *slog.Logger) answer.PromptComposer {
	return promptcomposer.NewComposer(prompts, userTemplates, guard, logger)
}

func (r serviceAnswerRuntime) NewStructuredPromptComposer(prompts *prompt.Store, userTemplates *prompt.UserTemplateStore, guard answer.PromptGuard, logger *slog.Logger) answer.PromptComposer {
	return promptcomposer.NewStructuredComposer(prompts, userTemplates, guard, logger)
}

func (s *Service) answerDepsVal() answer.Deps {
	s = ensureServiceNilGuards(s)

	return answer.Deps{
		Runtime: serviceAnswerRuntime{s},

		Sessions:      s.sessions,
		Memory:        s.memory,
		Generator:     s.generator,
		Guard:         s.guard,
		Messages:      s.messages,
		Prompts:       s.prompts,
		UserTemplates: s.userTemplates,
		Metrics:       s.metrics,
		Logger:        s.logger,

		MemoryCapture: s.memoryCapture,
		MetadataRepo:  s.metadataRepo,

		StreamGen:               s.streamGen,
		GenerationTimeout:       s.generationTimeout,
		StreamGenerationTimeout: s.streamGenerationTimeout,
		StreamNotifyFirstDelay:  s.streamNotifyFirstDelay,
		StreamNotifySecondDelay: s.streamNotifySecondDelay,
		SessionAppendTimeout:    s.sessionAppendTimeout,
		ImageVisionMinBudget:    s.imageVisionMinBudget,
		LongTermMemoryEnabled:   s.longTermMemoryEnabled,
	}
}

var _ answer.Runtime = serviceAnswerRuntime{}
