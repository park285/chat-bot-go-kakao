package question

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"sync/atomic"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

// StatusUnavailable은 조회하지 못한 상태를 성공 값과 구분하는 표시다.
const StatusUnavailable = "확인 불가"

// ReportProcessingFailure는 주입된 처리 실패 reporter를 호출하며, 미지정이면 durable inbox에 실패를 기록한다.
func (d *State) ReportProcessingFailure(ctx context.Context) {
	if d.ReportFailure != nil {
		d.ReportFailure(ctx)

		return
	}

	webhookinbox.ReportProcessingFailure(ctx)
}

// UsageStatus는 저장된 일일 토큰 사용량을 표시한다. 저장소 부재나 조회 실패는 StatusUnavailable로 구분한다.
func (d *State) UsageStatus(ctx context.Context, meta *types.MessageContext) string {
	if d.Usage == nil || meta == nil {
		return StatusUnavailable
	}

	daily, err := d.Usage.Get(ctx, meta.UserID)
	if err != nil {
		return StatusUnavailable
	}

	return fmt.Sprintf("%d 토큰", daily.Tokens)
}

// RecordUsage는 canonical message에 토큰 사용량을 예약하거나 기록한다. 잘못된 토큰과 저장소 실패는 false다.
func (d *State) RecordUsage(ctx context.Context, logger *slog.Logger, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage) bool {
	if d.Usage == nil || meta == nil {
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

	if ledger, ok := d.Usage.(usageLedger); ok {
		_, err = ledger.Reserve(writeCtx, messageID, meta.UserID, tokens)
	} else {
		err = d.Usage.Record(writeCtx, messageID, meta.UserID, tokens)
	}

	cancel()

	if err != nil {
		logUsageFailure(logger, meta, err)

		return false
	}

	return true
}

// FinalizeUsage는 예약한 사용량을 확정한다. 중복 전송의 preserve 값과 저장소 오류를 그대로 보존한다.
func (d *State) FinalizeUsage(ctx context.Context, logger *slog.Logger, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage, preserve bool) bool {
	if d.Usage == nil || meta == nil {
		return true
	}

	tokens, err := usage.CanonicalTokens(int64(tokenUsage.TotalTokens), int64(tokenUsage.InputTokens), int64(tokenUsage.OutputTokens))
	if err != nil || tokens <= 0 || strings.TrimSpace(meta.CanonicalMessageID) == "" {
		return err == nil
	}

	ctx, cancel := d.usageWriteContext(ctx)

	defer cancel()

	ledger, ok := d.Usage.(usageLedger)
	if !ok {
		return true
	}

	if err := ledger.Finalize(ctx, meta.CanonicalMessageID, tokens, preserve); err != nil {
		logUsageFailure(logger, meta, err)

		return false
	}

	return true
}

// LoadPreparationNotice는 세션을 다시 해석하기 전에 이미 저장된 notice만 조회한다.
func (d *State) LoadPreparationNotice(
	ctx context.Context,
	logger *slog.Logger,
	meta *types.MessageContext,
) (usage.StagedReply, bool, error) {
	if meta == nil || strings.TrimSpace(meta.CanonicalMessageID) == "" {
		return usage.StagedReply{}, false, nil
	}

	outbox, ok := d.Usage.(replyOutbox)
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

// LoadReply는 정확한 저장 답변을 조회하고 일반 답변에는 세션 삭제 guard를 적용한다.
func (d *State) LoadReply(ctx context.Context, logger *slog.Logger, meta *types.MessageContext) (usage.StagedReply, bool, error) {
	if meta == nil || strings.TrimSpace(meta.CanonicalMessageID) == "" {
		return usage.StagedReply{}, false, nil
	}

	outbox, ok := d.Usage.(replyOutbox)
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

	if guard, guarded := d.Usage.(replySessionGuard); guarded {
		if err := guard.CheckSessionReplyAllowed(readCtx, meta.ActiveSessionID); err != nil {
			logUsageFailure(logger, meta, err)

			return usage.StagedReply{}, false, fmt.Errorf("guard question reply session: %w", err)
		}
	}

	return staged, found, nil
}

// StageReply는 메시지 ID와 전송 대상을 확정한 답변을 저장한다. DB 호출 시작 flag는 성공 receipt가 아니다.
func (d *State) StageReply(ctx context.Context, logger *slog.Logger, meta *types.MessageContext, staged usage.StagedReply) (usage.StagedReply, error) {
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
		staged.ClientRequestID = irisreply.ClientRequestID(meta, "reply", 0)
		staged.ActiveSessionID = ""
		staged.SessionThreadID = ""
	} else if staged.Artifact != nil {
		staged.ClientRequestID = irisreply.ArtifactClientRequestID(meta, staged.Artifact)
	} else {
		staged.ClientRequestID = irisreply.AnswerClientRequestID(meta)
	}

	if staged.Kind != usage.StagedReplyNotice {
		staged.ActiveSessionID = meta.ActiveSessionID
		staged.SessionThreadID = meta.SessionThreadKey()
	}

	outbox, ok := d.Usage.(replyOutbox)
	if !ok {
		tokenUsage := cliproxy.TokenUsage{InputTokens: staged.InputTokens, OutputTokens: staged.OutputTokens, TotalTokens: staged.TotalTokens, CachedInput: staged.CachedInput, ReasoningOutput: staged.ReasoningOutput}
		if !d.RecordUsage(ctx, logger, meta, tokenUsage) {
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

// MarkReplyDelivered는 확인된 전송의 완료를 저장하거나 기존 usage ledger를 확정한다. 저장소 실패는 false다.
func (d *State) MarkReplyDelivered(ctx context.Context, logger *slog.Logger, meta *types.MessageContext, tokenUsage cliproxy.TokenUsage) bool {
	if meta == nil {
		return true
	}

	if outbox, ok := d.Usage.(replyOutbox); ok {
		writeCtx, cancel := d.usageWriteContext(ctx)
		defer cancel()

		if err := outbox.MarkReplyDelivered(writeCtx, meta.CanonicalMessageID); err != nil {
			logUsageFailure(logger, meta, err)

			return false
		}

		return true
	}

	return d.FinalizeUsage(ctx, logger, meta, tokenUsage, false)
}

// ClearReply는 저장된 답변의 정리 전이를 위임한다. Capability가 없는 기존 경로는 성공한 no-op을 유지한다.
func (d *State) ClearReply(ctx context.Context, logger *slog.Logger, meta *types.MessageContext) bool {
	if meta == nil {
		return true
	}

	outbox, ok := d.Usage.(replyOutbox)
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

// BlockReply는 확인된 terminal conflict를 저장소에 기록한다. Outbox 부재나 기록 실패는 false다.
func (d *State) BlockReply(ctx context.Context, logger *slog.Logger, meta *types.MessageContext) bool {
	if meta == nil {
		return false
	}

	outbox, ok := d.Usage.(replyOutbox)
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

func (d *State) usageWriteContext(ctx context.Context) (context.Context, context.CancelFunc) {
	timeout := d.WriteTimeout
	if timeout <= 0 {
		timeout = d.LookupTimeout
	}

	return context.WithTimeout(context.WithoutCancel(ctx), timeout)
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
