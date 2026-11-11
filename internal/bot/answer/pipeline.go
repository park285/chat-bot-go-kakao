package answer

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/deliverylatency"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/observability/answermetrics"
	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

var errInvalidGenerationPreparation = errors.New("invalid generation preparation result")

// 모든 답변은 exact outbox에 저장한 뒤 DeliveryCoordinator로 보낸다.
//
//nolint:maintidx,wsl_v5 // 답변 수명 주기의 단계별 조기 종료를 한곳에서 조율한다.
func (s Controller) RunAnswerPipeline(
	ctx context.Context,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
	generationTimeout time.Duration,
	generate GenerateFunc,
) {
	pipelineStartedAt := time.Now()
	staged, found, err := s.loadQuestionReply(ctx, meta)
	if err != nil {
		s.Deps.Runtime.HandleQuestionReplyError(ctx, meta, err)

		return
	}
	if found && staged.Kind == usage.StagedReplyNotice {
		s.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "start", nil)
		(DeliveryCoordinator{Deps: s.Deps}).Deliver(ctx, meta, promptText, commandKind, staged)

		return
	}
	if guardErr := checkPrompt(s.Deps.Guard, promptText); guardErr != nil {
		s.Deps.Runtime.HandleGuardFailure(ctx, meta, guardErr)

		return
	}

	s.Deps.Runtime.LogAnswerPipelineStage(ctx, meta, commandKind, "start", nil)

	if found {
		(DeliveryCoordinator{Deps: s.Deps}).Deliver(ctx, meta, promptText, commandKind, staged)

		return
	}

	if s.handleGenerationPreparation(ctx, meta, promptText, commandKind) {
		return
	}

	// 질문 답변은 structured output 한 경로만 쓴다.
	composer := s.Deps.Runtime.NewStructuredPromptComposer(meta, s.Deps.Prompts, s.Deps.Guard, s.Deps.Logger)

	generator := GenerationEngine{Deps: s.Deps}
	messages, err := generator.composeMessages(ctx, meta, promptText, commandKind, composer)
	if err != nil {
		generator.handleComposeError(ctx, meta, composer, err)

		return
	}

	protection, err := prompt.NewGenerationProtection(messages)
	if err != nil {
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("create answer generation protection: %w", err))

		return
	}

	answerResult, err := generator.generateAnswer(ctx, meta, promptText, commandKind, generationTimeout, time.Since(pipelineStartedAt), messages, generate)
	if err != nil {
		return
	}
	ctx = deliverylatency.Start(ctx, s.Deps.Metrics)
	defer deliverylatency.Finish(ctx)
	outputStartedAt := time.Now()
	output, err := s.Deps.Runtime.PrepareAnswerOutput(ctx, meta, promptText, commandKind, answerResult)
	if err != nil {
		deliverylatency.Add(ctx, answermetrics.DeliveryPhaseOutputPrepare, time.Since(outputStartedAt))
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, fmt.Errorf("prepare answer output: %w", err))

		return
	}

	if err := validateOutputs(protection, output); err != nil {
		deliverylatency.Add(ctx, answermetrics.DeliveryPhaseOutputPrepare, time.Since(outputStartedAt))
		s.Deps.Runtime.HandleAnswerBlocked(ctx, meta, err)

		return
	}
	if shouldMention(commandKind, usage.StagedReplyAnswer) && output.Artifact == nil {
		output.ReplyText = s.Deps.Runtime.PrepareMentionedAnswer(ctx, meta, output.ReplyText)
	}
	deliverylatency.Add(ctx, answermetrics.DeliveryPhaseOutputPrepare, time.Since(outputStartedAt))

	stageStartedAt := time.Now()
	stagedAnswer, stageErr := s.Deps.Runtime.StageQuestionReply(ctx, meta, usage.StagedReply{
		ReplyText: output.ReplyText, StorageText: output.StorageText, Artifact: output.Artifact,
		InputTokens: answerResult.Usage.InputTokens, OutputTokens: answerResult.Usage.OutputTokens,
		TotalTokens: answerResult.Usage.TotalTokens, CachedInput: answerResult.Usage.CachedInput,
		ReasoningOutput: answerResult.Usage.ReasoningOutput,
		Model:           types.ResolveStoredModel(s.Deps.ChatModel, answerResult.Model),
	})
	deliverylatency.Add(ctx, answermetrics.DeliveryPhaseOutboxStage, time.Since(stageStartedAt))
	if stageErr != nil {
		s.Deps.Runtime.HandleQuestionReplyError(ctx, meta, stageErr)
		return
	}
	(DeliveryCoordinator{Deps: s.Deps}).Deliver(ctx, meta, promptText, commandKind, stagedAnswer)
}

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

	staged, err := s.Deps.Runtime.StageQuestionReply(ctx, meta, usage.StagedReply{
		Kind:      usage.StagedReplyNotice,
		ReplyText: prepared.ReplyText,
	})
	if err != nil {
		s.Deps.Runtime.HandleQuestionReplyError(ctx, meta, err)

		return true
	}

	(DeliveryCoordinator{Deps: s.Deps}).Deliver(ctx, meta, promptText, commandKind, staged)

	return true
}

// loadQuestionReply는 guard 이전에 durable notice를 식별할 수 있도록 exact outbox를 조회한다.
// 호출자는 answer/no-row를 기존 guard 뒤에서만 처리한다.
func (s Controller) loadQuestionReply(ctx context.Context, meta *types.MessageContext) (usage.StagedReply, bool, error) {
	staged, found, err := s.Deps.Runtime.LoadQuestionReply(ctx, meta)
	if err != nil {
		return usage.StagedReply{}, false, fmt.Errorf("load question reply before guard: %w", err)
	}

	return staged, found, nil
}
