package bot

import (
	"context"
	"fmt"
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	botanswer "github.com/kapu/chat-bot-go-kakao/internal/bot/answer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/promptcomposer"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

func (r serviceRuntime) LogAnswerPipelineStage(ctx context.Context, meta *types.MessageContext, commandKind parse.CommandKind, stage string, extra []slog.Attr) {
	r.logAnswerPipelineStage(ctx, meta, commandKind, stage, extra)
}

func (r serviceRuntime) PrepareAnswerOutput(ctx context.Context, meta *types.MessageContext, promptText string, commandKind parse.CommandKind, completion ai.CompletionResult) (botanswer.AnswerOutput, error) {
	out, err := prepareQuestionAnswerOutput(ctx, r.Service, meta, promptText, commandKind, completion)
	if err != nil {
		return botanswer.AnswerOutput{}, fmt.Errorf("prepare service answer output: %w", err)
	}

	return out, nil
}

func (r serviceRuntime) NewStructuredPromptComposer(meta *types.MessageContext, prompts *prompt.Store, guard botanswer.PromptGuard, logger *slog.Logger) botanswer.PromptComposer {
	return promptcomposer.NewStructuredComposer(prompts, guard, logger).
		WithClock(r.currentTime).
		WithPersonaDeveloper(personaDeveloperParts(r.Service, meta)).
		WithSkillDeveloper(skillDeveloperPrompt(r.Service))
}

func answerDepsVal(s *Service) botanswer.Deps {
	return botanswer.Deps{
		Runtime: serviceRuntime{s},

		Sessions:  s.sessions,
		Generator: s.generator,
		Guard:     s.guard,
		Messages:  s.messages,
		Prompts:   s.prompts,
		Metrics:   s.metrics,
		Logger:    s.logger,

		MetadataRepo: s.metadataRepo,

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

var _ botanswer.Runtime = serviceRuntime{}
