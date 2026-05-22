package bot

import (
	"context"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

type answerPipeline struct {
	svc *Service
}

func (p answerPipeline) run(
	ctx context.Context,
	meta *messageContext,
	promptText string,
	commandKind parse.CommandKind,
	generationTimeout time.Duration,
	generate generateFunc,
) {
	s := answerController{p.svc}
	pipelineStartedAt := time.Now()

	if err := s.guard.EnsureSafeFrom(promptText, "user_prompt"); err != nil {
		s.handleGuardFailure(ctx, meta, err)

		return
	}

	s.logAnswerPipelineStage(meta, commandKind, "start", nil)

	s.resolveMemoryPreference(ctx, meta, commandKind)

	composer := newPromptComposer(s.prompts, s.userTemplates, s.guard, s.logger)
	if s.shouldUseStructuredOutputs(commandKind) {
		composer = newStructuredPromptComposer(s.prompts, s.userTemplates, s.guard, s.logger)
	}

	messages, err := s.composeAnswerMessages(ctx, meta, promptText, commandKind, composer)
	if err != nil {
		s.handleComposeError(ctx, meta, composer, err)

		return
	}

	answerResult, err := s.generateAnswer(ctx, meta, promptText, commandKind, generationTimeout, time.Since(pipelineStartedAt), messages, generate)
	if err != nil {
		return
	}

	parseModel := resolveStoredModel(answerResult.Model, meta.sessionModel)
	output := s.prepareAnswerOutput(meta, promptText, commandKind, parseModel, answerResult.Text)

	if err := validateAnswerOutputs(output); err != nil {
		s.handleAnswerBlocked(ctx, meta, err)

		return
	}

	if !s.sendAnswerAndLog(ctx, meta, commandKind, output.ReplyText) {
		return
	}

	s.finalizeAnswer(ctx, meta, promptText, output.StorageText, answerResult.Text, answerResult.Usage, resolveStoredModel(meta.sessionModel, answerResult.Model))
}
