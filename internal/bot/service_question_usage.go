//nolint:wsl_v5,nlreturn // 짧은 DB adapter 단계의 조기 반환과 내부 위임 오류 전달을 일관되게 유지한다.
package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"sync/atomic"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/answer/delivery"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

func recordQuestionUsage(ctx context.Context, s *Service, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage) bool {
	if s == nil {
		return true
	}
	return s.questionStatus.recordUsage(ctx, s.logger, meta, tokenUsage)
}

func (d *questionStatusDeps) recordUsage(ctx context.Context, logger *slog.Logger, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage) bool {
	if d.usage == nil || meta == nil {
		return true
	}

	tokens, err := usage.CanonicalTokens(int64(tokenUsage.TotalTokens), int64(tokenUsage.InputTokens), int64(tokenUsage.OutputTokens))
	if err != nil {
		logUsageFailure(logger, meta, err)

		return false
	}

	if tokens == 0 {
		return true
	}

	messageID := strings.TrimSpace(meta.CanonicalMessageID)
	if messageID == "" {
		return true
	}

	writeCtx, cancel := d.usageWriteContext(ctx)

	if ledger, ok := d.usage.(questionUsageLedger); ok {
		_, err = ledger.Reserve(writeCtx, messageID, meta.UserID, tokens)
	} else {
		err = d.usage.Record(writeCtx, messageID, meta.UserID, tokens)
	}

	cancel()

	if err != nil {
		logUsageFailure(logger, meta, err)

		return false
	}

	return true
}

func finalizeQuestionUsage(ctx context.Context, s *Service, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage, preserve bool) bool {
	if s == nil {
		return true
	}
	return s.questionStatus.finalizeUsage(ctx, s.logger, meta, tokenUsage, preserve)
}

func (d *questionStatusDeps) finalizeUsage(ctx context.Context, logger *slog.Logger, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage, preserve bool) bool {
	if d.usage == nil || meta == nil {
		return true
	}
	tokens, err := usage.CanonicalTokens(int64(tokenUsage.TotalTokens), int64(tokenUsage.InputTokens), int64(tokenUsage.OutputTokens))
	if err != nil || tokens <= 0 || strings.TrimSpace(meta.CanonicalMessageID) == "" {
		return err == nil
	}
	ctx, cancel := d.usageWriteContext(ctx)
	defer cancel()
	ledger, ok := d.usage.(questionUsageLedger)
	if !ok {
		return true
	}
	if err := ledger.Finalize(ctx, meta.CanonicalMessageID, tokens, preserve); err != nil {
		logUsageFailure(logger, meta, err)
		return false
	}
	return true
}

func logUsageFailure(logger *slog.Logger, meta *types.MessageContext, err error) {
	if logger != nil {
		logger.Error("question_usage_record_failed",
			slog.Any("error", err),
			slog.String("user_id", meta.UserID),
			slog.String("canonical_message_id", meta.CanonicalMessageID),
		)
	}
}

func loadQuestionReply(ctx context.Context, s *Service, meta *types.MessageContext) (usage.StagedReply, bool, error) {
	if s == nil {
		return usage.StagedReply{}, false, nil
	}
	return s.questionStatus.loadReply(ctx, s.logger, meta)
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

	staged, found, err := s.questionStatus.loadPreparationNotice(ctx, s.logger, meta)
	if err != nil {
		(serviceAnswerRuntime{Service: s}).HandleQuestionReplyError(ctx, meta, err)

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

func (d *questionStatusDeps) loadPreparationNotice(
	ctx context.Context,
	logger *slog.Logger,
	meta *types.MessageContext,
) (usage.StagedReply, bool, error) {
	if meta == nil || strings.TrimSpace(meta.CanonicalMessageID) == "" {
		return usage.StagedReply{}, false, nil
	}
	outbox, ok := d.usage.(questionReplyOutbox)
	if !ok {
		return usage.StagedReply{}, false, nil
	}
	readCtx, cancel := d.usageWriteContext(ctx)
	defer cancel()
	staged, found, err := outbox.LoadReply(readCtx, meta.CanonicalMessageID)
	if err != nil {
		logUsageFailure(logger, meta, err)

		return usage.StagedReply{}, false, fmt.Errorf("load preparation notice: %w", err)
	}
	if !found || staged.Kind != usage.StagedReplyNotice {
		return usage.StagedReply{}, false, nil
	}

	return staged, true, nil
}

func (d *questionStatusDeps) loadReply(ctx context.Context, logger *slog.Logger, meta *types.MessageContext) (usage.StagedReply, bool, error) {
	if meta == nil || strings.TrimSpace(meta.CanonicalMessageID) == "" {
		return usage.StagedReply{}, false, nil
	}
	outbox, ok := d.usage.(questionReplyOutbox)
	if !ok {
		return usage.StagedReply{}, false, nil
	}
	readCtx, cancel := d.usageWriteContext(ctx)
	defer cancel()
	staged, found, err := outbox.LoadReply(readCtx, meta.CanonicalMessageID)
	if err != nil {
		logUsageFailure(logger, meta, err)
		return usage.StagedReply{}, false, fmt.Errorf("load exact question reply: %w", err)
	}
	if found && staged.Kind == usage.StagedReplyNotice {
		return staged, true, nil
	}
	if guard, guarded := d.usage.(questionReplySessionGuard); guarded {
		if err := guard.CheckSessionReplyAllowed(readCtx, meta.ActiveSessionID); err != nil {
			logUsageFailure(logger, meta, err)

			return usage.StagedReply{}, false, fmt.Errorf("guard question reply session: %w", err)
		}
	}
	return staged, found, nil
}

func stageQuestionReply(ctx context.Context, s *Service, meta *types.MessageContext, staged usage.StagedReply) (usage.StagedReply, error) {
	if s == nil {
		return staged, nil
	}
	return s.questionStatus.stageReply(ctx, s.logger, meta, staged)
}

func (d *questionStatusDeps) stageReply(ctx context.Context, logger *slog.Logger, meta *types.MessageContext, staged usage.StagedReply) (usage.StagedReply, error) {
	if meta == nil {
		return staged, nil
	}
	if strings.TrimSpace(meta.CanonicalMessageID) == "" || strings.TrimSpace(meta.UserID) == "" || strings.TrimSpace(meta.RoomID) == "" {
		return staged, nil
	}
	staged.CanonicalMessageID = meta.CanonicalMessageID
	staged.UserID = meta.UserID
	staged.RoomID = meta.RoomID
	staged.ThreadID, staged.ThreadScope = meta.OutboundThread()
	if staged.Kind == usage.StagedReplyNotice {
		staged.ClientRequestID = replyClientRequestID(meta, "reply", staged.ReplyText)
		staged.ActiveSessionID = ""
		staged.SessionThreadID = ""
	} else if staged.Artifact != nil {
		staged.ClientRequestID = generatedArtifactClientRequestID(meta, staged.Artifact)
	} else {
		staged.ClientRequestID = generatedAnswerClientRequestID(meta, staged.ReplyText)
	}
	if staged.Kind != usage.StagedReplyNotice {
		staged.ActiveSessionID = meta.ActiveSessionID
		staged.SessionThreadID = meta.SessionThreadKey()
	}
	outbox, ok := d.usage.(questionReplyOutbox)
	if !ok {
		tokenUsage := cliproxy.TokenUsage{InputTokens: staged.InputTokens, OutputTokens: staged.OutputTokens, TotalTokens: staged.TotalTokens, CachedInput: staged.CachedInput, ReasoningOutput: staged.ReasoningOutput}
		if !d.recordUsage(ctx, logger, meta, tokenUsage) {
			return usage.StagedReply{}, errors.New("record question usage")
		}
		return staged, nil
	}
	writeCtx, cancel := d.usageWriteContext(ctx)
	defer cancel()
	if started, ok := ctx.Value(replyStageStartedContextKey{}).(*atomic.Bool); ok {
		started.Store(true)
	}
	result, err := outbox.StageReply(writeCtx, staged)
	if err != nil {
		// thread binding permanent 실패는 HandleQuestionReplyError가 sqlstate와 함께
		// 분류 로그를 남기므로 여기서 중복 방출하지 않는다.
		if !session.IsThreadBindingPermanentError(err) {
			logUsageFailure(logger, meta, err)
		}
		return usage.StagedReply{}, fmt.Errorf("stage exact question reply: %w", err)
	}
	return result, nil
}

func markQuestionReplyDelivered(ctx context.Context, s *Service, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage) bool {
	if s == nil {
		return true
	}
	return s.questionStatus.markReplyDelivered(ctx, s.logger, meta, tokenUsage)
}

func (d *questionStatusDeps) markReplyDelivered(ctx context.Context, logger *slog.Logger, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage) bool {
	if meta == nil {
		return true
	}
	if outbox, ok := d.usage.(questionReplyOutbox); ok {
		writeCtx, cancel := d.usageWriteContext(ctx)
		defer cancel()
		if err := outbox.MarkReplyDelivered(writeCtx, meta.CanonicalMessageID); err != nil {
			logUsageFailure(logger, meta, err)
			return false
		}
		return true
	}
	return d.finalizeUsage(ctx, logger, meta, tokenUsage, false)
}

func clearQuestionReply(ctx context.Context, s *Service, meta *types.MessageContext) bool {
	if s == nil {
		return true
	}
	return s.questionStatus.clearReply(ctx, s.logger, meta)
}

func (d *questionStatusDeps) clearReply(ctx context.Context, logger *slog.Logger, meta *types.MessageContext) bool {
	if meta == nil {
		return true
	}
	outbox, ok := d.usage.(questionReplyOutbox)
	if !ok {
		return true
	}
	writeCtx, cancel := d.usageWriteContext(ctx)
	defer cancel()
	if err := outbox.ClearReply(writeCtx, meta.CanonicalMessageID); err != nil {
		logUsageFailure(logger, meta, err)
		return false
	}
	return true
}

func blockQuestionReply(ctx context.Context, s *Service, meta *types.MessageContext) bool {
	if s == nil {
		return false
	}
	return s.questionStatus.blockReply(ctx, s.logger, meta)
}

func (d *questionStatusDeps) blockReply(ctx context.Context, logger *slog.Logger, meta *types.MessageContext) bool {
	if meta == nil {
		return false
	}
	outbox, ok := d.usage.(questionReplyOutbox)
	if !ok {
		return false
	}
	writeCtx, cancel := d.usageWriteContext(ctx)
	defer cancel()
	if err := outbox.BlockReply(writeCtx, meta.CanonicalMessageID); err != nil {
		logUsageFailure(logger, meta, err)
		return false
	}
	if logger != nil {
		logger.Error("question_reply_delivery_conflict",
			slog.String("canonical_message_id", meta.CanonicalMessageID),
			slog.String("user_id", meta.UserID))
	}

	return true
}

func (d *questionStatusDeps) usageWriteContext(ctx context.Context) (context.Context, context.CancelFunc) {
	timeout := d.writeTimeout
	if timeout <= 0 {
		timeout = d.lookupTimeout
	}
	return context.WithTimeout(context.WithoutCancel(ctx), timeout)
}
