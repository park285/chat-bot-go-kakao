package pipeline

import (
	"context"
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/delivery"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/deliverylatency"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/finalization"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/guard"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/validation"
	generationprotect "github.com/kapu/chat-bot-go-kakao/internal/bot/generationprotect"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

func (s Controller) RunAnswerPipeline(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	generationTimeout time.Duration,
	generate contracts.GenerateFunc,
) {
	s.runPipeline(ctx, meta, promptText, commandKind, generationTimeout, generate)
}

//nolint:maintidx,wsl_v5,nlreturn // 답변 수명 주기의 단계별 조기 종료를 한곳에서 조율한다.
func (s Controller) runPipeline(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	generationTimeout time.Duration,
	generate contracts.GenerateFunc,
) {
	pipelineStartedAt := time.Now()
	decodedStructuredOutput := s.Deps.Runtime.ShouldUseStructuredOutputs(commandKind)

	if err := guard.CheckPrompt(s.Deps.Guard, promptText); err != nil {
		s.Deps.Runtime.HandleGuardFailure(ctx, meta, err)

		return
	}

	s.Deps.Runtime.LogAnswerPipelineStage(meta, commandKind, "start", nil)

	if shouldRecordQuestionUsage(commandKind) {
		staged, found, err := s.Deps.Runtime.LoadQuestionReply(ctx, meta)
		if err != nil {
			s.Deps.Runtime.HandleQuestionReplyError(ctx, meta, err)
			return
		}
		if found {
			(delivery.Coordinator{Deps: s.Deps}).Deliver(ctx, meta, promptText, commandKind, staged)
			return
		}
	}

	composer := s.Deps.Runtime.NewPromptComposer(meta, s.Deps.Prompts, s.Deps.UserTemplates, s.Deps.Guard, s.Deps.Logger)
	if decodedStructuredOutput {
		composer = s.Deps.Runtime.NewStructuredPromptComposer(meta, s.Deps.Prompts, s.Deps.UserTemplates, s.Deps.Guard, s.Deps.Logger)
	}

	generator := generation.Engine{Deps: s.Deps}
	messages, err := generator.ComposeMessages(ctx, meta, promptText, commandKind, composer)
	if err != nil {
		generator.HandleComposeError(ctx, meta, composer, err)

		return
	}

	protection, err := generationprotect.NewGenerationProtection(messages)
	if err != nil {
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("create answer generation protection: %w", err))

		return
	}

	answerResult, err := generator.Generate(ctx, meta, promptText, commandKind, generationTimeout, time.Since(pipelineStartedAt), messages, generate)
	if err != nil {
		return
	}
	if shouldRecordQuestionUsage(commandKind) {
		ctx = deliverylatency.Start(ctx, s.Deps.Metrics)
		defer deliverylatency.Finish(ctx)
	}
	outputStartedAt := time.Now()
	parseModel := types.ResolveStoredModel(answerResult.Model, s.Deps.ChatModel)
	output, err := s.Deps.Runtime.PrepareAnswerOutput(meta, promptText, commandKind, parseModel, answerResult)
	if err != nil {
		deliverylatency.Add(ctx, answermetrics.DeliveryPhaseOutputPrepare, time.Since(outputStartedAt))
		deliverylatency.Fail(ctx)
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("prepare answer output: %w", err))

		return
	}

	if err := validation.Outputs(protection, output, decodedStructuredOutput); err != nil {
		deliverylatency.Add(ctx, answermetrics.DeliveryPhaseOutputPrepare, time.Since(outputStartedAt))
		deliverylatency.Fail(ctx)
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, err)

		return
	}
	if delivery.ShouldMention(commandKind) && output.Artifact == nil {
		output.ReplyText = s.Deps.Runtime.PrepareMentionedAnswer(ctx, meta, output.ReplyText)
	}
	deliverylatency.Add(ctx, answermetrics.DeliveryPhaseOutputPrepare, time.Since(outputStartedAt))

	if shouldRecordQuestionUsage(commandKind) {
		stageStartedAt := time.Now()
		staged, err := s.Deps.Runtime.StageQuestionReply(ctx, meta, contracts.StagedReply{
			ReplyText: output.ReplyText, StorageText: output.StorageText, Artifact: output.Artifact,
			Usage: answerResult.Usage, Model: types.ResolveStoredModel(s.Deps.ChatModel, answerResult.Model),
		})
		deliverylatency.Add(ctx, answermetrics.DeliveryPhaseOutboxStage, time.Since(stageStartedAt))
		if err != nil {
			deliverylatency.Fail(ctx)
			s.Deps.Runtime.HandleQuestionReplyError(ctx, meta, err)
			return
		}
		(delivery.Coordinator{Deps: s.Deps}).Deliver(ctx, meta, promptText, commandKind, staged)
		return
	}

	if !(delivery.Coordinator{Deps: s.Deps}).Send(ctx, meta, commandKind, output.ReplyText) {
		return
	}
	writer := finalization.New(s.Deps.Sessions, s.Deps.MetadataRepo, s.Deps.Metrics, s.Deps.Logger, s.Deps.SessionAppendTimeout)

	_ = writer.Finalize(ctx, meta, promptText, output.StorageText, answerResult.Usage, types.ResolveStoredModel(s.Deps.ChatModel, answerResult.Model))
}

func shouldRecordQuestionUsage(commandKind parse.CommandKind) bool {
	return commandKind.IsQuestion()
}
