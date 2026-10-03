package pipeline

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/contracts"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/delivery"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/deliverylatency"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/guard"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/validation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
)

var errInvalidGenerationPreparation = errors.New("invalid generation preparation result")

// RunAnswerPipeline은 질문 명령(parse.CommandAsk, parse.CommandAskImage)의 답변을 만든다.
// 모든 답변은 exact outbox에 저장한 뒤 delivery.Coordinator로 보낸다.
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
	staged, found, err := s.loadQuestionReply(ctx, meta)
	if err != nil {
		s.Deps.Runtime.HandleQuestionReplyError(ctx, meta, err)

		return
	}
	if found && staged.Kind == contracts.StagedReplyNotice {
		s.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "start", nil)
		(delivery.Coordinator{Deps: s.Deps}).Deliver(ctx, meta, promptText, commandKind, staged)

		return
	}
	if guardErr := guard.CheckPrompt(s.Deps.Guard, promptText); guardErr != nil {
		s.Deps.Runtime.HandleGuardFailure(ctx, meta, guardErr)

		return
	}

	s.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "start", nil)

	if found {
		(delivery.Coordinator{Deps: s.Deps}).Deliver(ctx, meta, promptText, commandKind, staged)

		return
	}

	if s.handleGenerationPreparation(ctx, meta, promptText, commandKind) {
		return
	}

	// 질문 답변은 structured output 한 경로만 쓴다(DEC-20260926-chatbotgo-rollout-flags-retirement).
	composer := s.Deps.Runtime.NewStructuredPromptComposer(meta, s.Deps.Prompts, s.Deps.UserTemplates, s.Deps.Guard, s.Deps.Logger)

	generator := generation.Engine{Deps: s.Deps}
	messages, err := generator.ComposeMessages(ctx, meta, promptText, commandKind, composer)
	if err != nil {
		generator.HandleComposeError(ctx, meta, composer, err)

		return
	}

	protection, err := types.NewGenerationProtection(messages)
	if err != nil {
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("create answer generation protection: %w", err))

		return
	}

	answerResult, err := generator.Generate(ctx, meta, promptText, commandKind, generationTimeout, time.Since(pipelineStartedAt), messages, generate)
	if err != nil {
		return
	}
	ctx = deliverylatency.Start(ctx, s.Deps.Metrics)
	defer deliverylatency.Finish(ctx)
	outputStartedAt := time.Now()
	output, err := s.Deps.Runtime.PrepareAnswerOutput(ctx, meta, promptText, commandKind, answerResult)
	if err != nil {
		deliverylatency.Add(ctx, answermetrics.DeliveryPhaseOutputPrepare, time.Since(outputStartedAt))
		deliverylatency.Fail(ctx)
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("prepare answer output: %w", err))

		return
	}

	if err := validation.Outputs(protection, output); err != nil {
		deliverylatency.Add(ctx, answermetrics.DeliveryPhaseOutputPrepare, time.Since(outputStartedAt))
		deliverylatency.Fail(ctx)
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, err)

		return
	}
	if delivery.ShouldMention(commandKind) && output.Artifact == nil {
		output.ReplyText = s.Deps.Runtime.PrepareMentionedAnswer(ctx, meta, output.ReplyText)
	}
	deliverylatency.Add(ctx, answermetrics.DeliveryPhaseOutputPrepare, time.Since(outputStartedAt))

	stageStartedAt := time.Now()
	stagedAnswer, stageErr := s.Deps.Runtime.StageQuestionReply(ctx, meta, contracts.StagedReply{
		ReplyText: output.ReplyText, StorageText: output.StorageText, Artifact: output.Artifact,
		Usage: answerResult.Usage, Model: types.ResolveStoredModel(s.Deps.ChatModel, answerResult.Model),
	})
	deliverylatency.Add(ctx, answermetrics.DeliveryPhaseOutboxStage, time.Since(stageStartedAt))
	if stageErr != nil {
		deliverylatency.Fail(ctx)
		s.Deps.Runtime.HandleQuestionReplyError(ctx, meta, stageErr)
		return
	}
	(delivery.Coordinator{Deps: s.Deps}).Deliver(ctx, meta, promptText, commandKind, stagedAnswer)
}

// handleGenerationPreparation은 생성 전 실패 안내를 exact outbox에 먼저 저장한다.
// Notice delivery는 일반 생성 답변과 같은 confirmed/unknown 복원 경로를 사용한다.
func (s Controller) handleGenerationPreparation(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
) bool {
	if s.PrepareGeneration == nil {
		return false
	}

	prepared := s.PrepareGeneration(ctx)
	if prepared.Ready {
		if strings.TrimSpace(prepared.ReplyText) != "" {
			s.Deps.Runtime.HandleQuestionReplyError(ctx, meta, fmt.Errorf("%w: ready result includes notice text", errInvalidGenerationPreparation))

			return true
		}

		return false
	}

	if strings.TrimSpace(prepared.ReplyText) == "" {
		s.Deps.Runtime.HandleQuestionReplyError(ctx, meta, fmt.Errorf("%w: notice text is blank", errInvalidGenerationPreparation))

		return true
	}

	staged, err := s.Deps.Runtime.StageQuestionReply(ctx, meta, contracts.StagedReply{
		Kind:      contracts.StagedReplyNotice,
		ReplyText: prepared.ReplyText,
	})
	if err != nil {
		s.Deps.Runtime.HandleQuestionReplyError(ctx, meta, err)

		return true
	}

	(delivery.Coordinator{Deps: s.Deps}).Deliver(ctx, meta, promptText, commandKind, staged)

	return true
}

// loadQuestionReply는 guard 이전에 durable notice를 식별할 수 있도록 exact outbox를 조회한다.
// 호출자는 answer/no-row를 기존 guard 뒤에서만 처리한다.
func (s Controller) loadQuestionReply(ctx context.Context, meta *types.MessageContext) (contracts.StagedReply, bool, error) {
	staged, found, err := s.Deps.Runtime.LoadQuestionReply(ctx, meta)
	if err != nil {
		return contracts.StagedReply{}, false, fmt.Errorf("load question reply before guard: %w", err)
	}

	return staged, found, nil
}
