package bot

import (
	"context"
	"fmt"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/delivery"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

func recordQuestionUsage(ctx context.Context, s *Service, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage) bool {
	if s == nil {
		return true
	}

	return s.questionStatus.RecordUsage(ctx, s.logger, meta, tokenUsage)
}

func finalizeQuestionUsage(ctx context.Context, s *Service, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage, preserve bool) bool {
	if s == nil {
		return true
	}

	return s.questionStatus.FinalizeUsage(ctx, s.logger, meta, tokenUsage, preserve)
}

func loadQuestionReply(ctx context.Context, s *Service, meta *types.MessageContext) (usage.StagedReply, bool, error) {
	if s == nil {
		return usage.StagedReply{}, false, nil
	}

	staged, found, err := s.questionStatus.LoadReply(ctx, s.logger, meta)
	if err != nil {
		return staged, found, fmt.Errorf("load question reply: %w", err)
	}

	return staged, found, nil
}

// resumeQuestionPreparationNotice는 source·session 해석이 바뀌기 전에 이미 선택된 notice만 복원한다.
// Answer와 no-row는 기존 image/text 경로가 guard와 session 해석을 마친 뒤 다시 조회한다.
func resumeQuestionPreparationNotice(
	ctx context.Context,
	s *Service,
	meta *types.MessageContext,
	promptText string,
	commandKind parse.CommandKind,
) bool {
	if s == nil || meta == nil || strings.TrimSpace(meta.UserID) == "" {
		return false
	}

	staged, found, err := s.questionStatus.LoadPreparationNotice(ctx, s.logger, meta)
	if err != nil {
		(serviceRuntime{Service: s}).HandleQuestionReplyError(ctx, meta, err)

		return true
	}

	if !found {
		return false
	}

	if s.rejectIfBanned(meta) {
		return true
	}

	(delivery.Coordinator{Deps: answerDepsVal(s)}).Deliver(
		ctx,
		meta,
		promptText,
		commandKind,
		stagedReplyToAnswer(staged),
	)

	return true
}

func stageQuestionReply(ctx context.Context, s *Service, meta *types.MessageContext, staged usage.StagedReply) (usage.StagedReply, error) {
	if s == nil {
		return staged, nil
	}

	result, err := s.questionStatus.StageReply(ctx, s.logger, meta, staged)
	if err != nil {
		return result, fmt.Errorf("stage question reply: %w", err)
	}

	return result, nil
}

func markQuestionReplyDelivered(ctx context.Context, s *Service, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage) bool {
	if s == nil {
		return true
	}

	return s.questionStatus.MarkReplyDelivered(ctx, s.logger, meta, tokenUsage)
}

func clearQuestionReply(ctx context.Context, s *Service, meta *types.MessageContext) bool {
	if s == nil {
		return true
	}

	return s.questionStatus.ClearReply(ctx, s.logger, meta)
}

func blockQuestionReply(ctx context.Context, s *Service, meta *types.MessageContext) bool {
	if s == nil {
		return false
	}

	return s.questionStatus.BlockReply(ctx, s.logger, meta)
}
